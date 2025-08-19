package androidx.transition;

import X.C0IU1;
import X.C2231831CGs;
import X.C2231881CGx;
import X.C2232091CHs;
import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes43.dex */
public abstract class Visibility extends Transition {
    public static final String[] sTransitionProperties = {"android:visibility:visibility", "android:visibility:parent"};
    public int mMode;

    public Animator onAppear(ViewGroup viewGroup, View view, C0IU1 c0iu1, C0IU1 c0iu12) {
        return null;
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, C0IU1 c0iu1, C0IU1 c0iu12) {
        return null;
    }

    public int getMode() {
        return this.mMode;
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    public Visibility() {
        this.mMode = 3;
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(C0IU1 c0iu1) {
        captureValues(c0iu1);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(C0IU1 c0iu1) {
        captureValues(c0iu1);
    }

    public void setMode(int i) {
        if ((i & (-4)) == 0) {
            this.mMode = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    private void captureValues(C0IU1 c0iu1) {
        int visibility = c0iu1.LIZIZ.getVisibility();
        ((HashMap) c0iu1.LIZ).put("android:visibility:visibility", Integer.valueOf(visibility));
        ((HashMap) c0iu1.LIZ).put("android:visibility:parent", c0iu1.LIZIZ.getParent());
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c0iu1.LIZIZ, iArr);
        ((HashMap) c0iu1.LIZ).put("android:visibility:screenLocation", iArr);
    }

    public boolean isVisible(C0IU1 c0iu1) {
        if (c0iu1 == null) {
            return false;
        }
        int iIntValue = ((Integer) ((HashMap) c0iu1.LIZ).get("android:visibility:visibility")).intValue();
        Object obj = ((HashMap) c0iu1.LIZ).get("android:visibility:parent");
        if (iIntValue != 0 || obj == null) {
            return false;
        }
        return true;
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMode = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2231881CGx.LIZLLL);
        int iLIZLLL = C2232091CHs.LIZLLL(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "transitionVisibilityMode", 0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (iLIZLLL != 0) {
            setMode(iLIZLLL);
        }
    }

    @Override // androidx.transition.Transition
    public boolean isTransitionRequired(C0IU1 c0iu1, C0IU1 c0iu12) {
        if (c0iu1 == null) {
            if (c0iu12 == null) {
                return false;
            }
        } else if (c0iu12 != null && ((HashMap) c0iu12.LIZ).containsKey("android:visibility:visibility") != ((HashMap) c0iu1.LIZ).containsKey("android:visibility:visibility")) {
            return false;
        }
        C2231831CGs visibilityChangeInfo = getVisibilityChangeInfo(c0iu1, c0iu12);
        if (!visibilityChangeInfo.LIZ) {
            return false;
        }
        if (visibilityChangeInfo.LIZJ != 0 && visibilityChangeInfo.LIZLLL != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private X.C2231831CGs getVisibilityChangeInfo(X.C0IU1 r8, X.C0IU1 r9) {
        /*
            r7 = this;
            X.1CGs r5 = new X.1CGs
            r5.<init>()
            r6 = 0
            r5.LIZ = r6
            r5.LIZIZ = r6
            java.lang.String r1 = "android:visibility:parent"
            r4 = 0
            r3 = -1
            java.lang.String r2 = "android:visibility:visibility"
            if (r8 == 0) goto L77
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.LIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L77
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.LIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r5.LIZJ = r0
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.LIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r5.LJ = r0
        L38:
            if (r9 == 0) goto L72
            java.util.Map<java.lang.String, java.lang.Object> r0 = r9.LIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L72
            java.util.Map<java.lang.String, java.lang.Object> r0 = r9.LIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r5.LIZLLL = r0
            java.util.Map<java.lang.String, java.lang.Object> r0 = r9.LIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r5.LJFF = r0
        L60:
            r4 = 1
            if (r8 == 0) goto L7c
            if (r9 == 0) goto L87
            int r3 = r5.LIZJ
            int r2 = r5.LIZLLL
            if (r3 != r2) goto L90
            android.view.ViewGroup r1 = r5.LJ
            android.view.ViewGroup r0 = r5.LJFF
            if (r1 != r0) goto L90
            return r5
        L72:
            r5.LIZLLL = r3
            r5.LJFF = r4
            goto L60
        L77:
            r5.LIZJ = r3
            r5.LJ = r4
            goto L38
        L7c:
            int r0 = r5.LIZLLL
            if (r0 != 0) goto L85
            r5.LIZIZ = r4
            r5.LIZ = r4
            return r5
        L85:
            if (r9 != 0) goto L98
        L87:
            int r0 = r5.LIZJ
            if (r0 != 0) goto L98
            r5.LIZIZ = r6
            r5.LIZ = r4
            return r5
        L90:
            if (r3 == r2) goto La0
            if (r3 != 0) goto L99
            r5.LIZIZ = r6
            r5.LIZ = r4
        L98:
            return r5
        L99:
            if (r2 != 0) goto L98
            r5.LIZIZ = r4
            r5.LIZ = r4
            return r5
        La0:
            android.view.ViewGroup r0 = r5.LJFF
            if (r0 != 0) goto La9
            r5.LIZIZ = r6
            r5.LIZ = r4
            return r5
        La9:
            android.view.ViewGroup r0 = r5.LJ
            if (r0 != 0) goto L98
            r5.LIZIZ = r4
            r5.LIZ = r4
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.getVisibilityChangeInfo(X.0IU1, X.0IU1):X.1CGs");
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, C0IU1 c0iu1, C0IU1 c0iu12) {
        C2231831CGs visibilityChangeInfo = getVisibilityChangeInfo(c0iu1, c0iu12);
        if (visibilityChangeInfo.LIZ) {
            if (visibilityChangeInfo.LJ != null || visibilityChangeInfo.LJFF != null) {
                if (visibilityChangeInfo.LIZIZ) {
                    return onAppear(viewGroup, c0iu1, visibilityChangeInfo.LIZJ, c0iu12, visibilityChangeInfo.LIZLLL);
                }
                return onDisappear(viewGroup, c0iu1, visibilityChangeInfo.LIZJ, c0iu12, visibilityChangeInfo.LIZLLL);
            }
            return null;
        }
        return null;
    }

    public Animator onAppear(ViewGroup viewGroup, C0IU1 c0iu1, int i, C0IU1 c0iu12, int i2) {
        if ((this.mMode & 1) != 1 || c0iu12 == null) {
            return null;
        }
        if (c0iu1 == null) {
            View view = (View) c0iu12.LIZIZ.getParent();
            if (getVisibilityChangeInfo(getMatchedTransitionValues(view, false), getTransitionValues(view, false)).LIZ) {
                return null;
            }
        }
        return onAppear(viewGroup, c0iu12.LIZIZ, c0iu1, c0iu12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b7, code lost:
    
        if (r8.mCanRemoveViews != false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.animation.Animator onDisappear(android.view.ViewGroup r9, X.C0IU1 r10, int r11, X.C0IU1 r12, int r13) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.onDisappear(android.view.ViewGroup, X.0IU1, int, X.0IU1, int):android.animation.Animator");
    }
}
