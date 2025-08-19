package androidx.transition;

import X.C0IU1;
import X.C1635390sYA;
import X.C1ARD;
import X.C1ARN;
import X.C1ARO;
import X.C1ARP;
import X.C2231881CGx;
import X.C2232091CHs;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes42.dex */
public class Slide extends Visibility {
    public C1ARP mSlideCalculator;
    public int mSlideEdge;
    public static final TimeInterpolator sDecelerate = new DecelerateInterpolator();
    public static final TimeInterpolator sAccelerate = new AccelerateInterpolator();
    public static final C1ARP sCalculateLeft = new C1ARN() { // from class: X.1ARJ
        @Override // X.C1ARP
        public final float LIZ(View view, ViewGroup viewGroup) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };
    public static final C1ARP sCalculateStart = new C1ARN() { // from class: X.1ARH
        @Override // X.C1ARP
        public final float LIZ(View view, ViewGroup viewGroup) {
            if (ViewCompat.getLayoutDirection(viewGroup) == 1) {
                return view.getTranslationX() + viewGroup.getWidth();
            }
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };
    public static final C1ARP sCalculateTop = new C1ARO() { // from class: X.1ARL
        @Override // X.C1ARP
        public final float LIZIZ(View view, ViewGroup viewGroup) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    };
    public static final C1ARP sCalculateRight = new C1ARN() { // from class: X.1ARK
        @Override // X.C1ARP
        public final float LIZ(View view, ViewGroup viewGroup) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };
    public static final C1ARP sCalculateEnd = new C1ARN() { // from class: X.1ARI
        @Override // X.C1ARP
        public final float LIZ(View view, ViewGroup viewGroup) {
            if (ViewCompat.getLayoutDirection(viewGroup) == 1) {
                return view.getTranslationX() - viewGroup.getWidth();
            }
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };
    public static final C1ARP sCalculateBottom = new C1ARO() { // from class: X.1ARM
        @Override // X.C1ARP
        public final float LIZIZ(View view, ViewGroup viewGroup) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    };

    public int getSlideEdge() {
        return this.mSlideEdge;
    }

    public Slide() {
        this.mSlideCalculator = sCalculateBottom;
        this.mSlideEdge = 80;
        setSlideEdge(80);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureEndValues(C0IU1 c0iu1) {
        super.captureEndValues(c0iu1);
        captureValues(c0iu1);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureStartValues(C0IU1 c0iu1) {
        super.captureStartValues(c0iu1);
        captureValues(c0iu1);
    }

    public Slide(int i) {
        this.mSlideCalculator = sCalculateBottom;
        this.mSlideEdge = 80;
        setSlideEdge(i);
    }

    private void captureValues(C0IU1 c0iu1) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c0iu1.LIZIZ, iArr);
        ((HashMap) c0iu1.LIZ).put("android:slide:screenPosition", iArr);
    }

    public void setSlideEdge(int i) {
        if (i != 3) {
            if (i != 5) {
                if (i != 48) {
                    if (i != 80) {
                        if (i != 8388611) {
                            if (i == 8388613) {
                                this.mSlideCalculator = sCalculateEnd;
                            } else {
                                throw new IllegalArgumentException("Invalid slide direction");
                            }
                        } else {
                            this.mSlideCalculator = sCalculateStart;
                        }
                    } else {
                        this.mSlideCalculator = sCalculateBottom;
                    }
                } else {
                    this.mSlideCalculator = sCalculateTop;
                }
            } else {
                this.mSlideCalculator = sCalculateRight;
            }
        } else {
            this.mSlideCalculator = sCalculateLeft;
        }
        this.mSlideEdge = i;
        C1ARD c1ard = new C1ARD();
        c1ard.LIZIZ = i;
        setPropagation(c1ard);
    }

    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSlideCalculator = sCalculateBottom;
        this.mSlideEdge = 80;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2231881CGx.LJI);
        int iLIZLLL = C2232091CHs.LIZLLL(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        typedArrayObtainStyledAttributes.recycle();
        setSlideEdge(iLIZLLL);
    }

    @Override // androidx.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, C0IU1 c0iu1, C0IU1 c0iu12) {
        if (c0iu12 == null) {
            return null;
        }
        int[] iArr = (int[]) ((HashMap) c0iu12.LIZ).get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return C1635390sYA.LIZ(view, c0iu12, iArr[0], iArr[1], this.mSlideCalculator.LIZ(view, viewGroup), this.mSlideCalculator.LIZIZ(view, viewGroup), translationX, translationY, sDecelerate);
    }

    @Override // androidx.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, C0IU1 c0iu1, C0IU1 c0iu12) {
        if (c0iu1 == null) {
            return null;
        }
        int[] iArr = (int[]) ((HashMap) c0iu1.LIZ).get("android:slide:screenPosition");
        return C1635390sYA.LIZ(view, c0iu1, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.mSlideCalculator.LIZ(view, viewGroup), this.mSlideCalculator.LIZIZ(view, viewGroup), sAccelerate);
    }
}
