package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zUC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902010zUC {
    public final PointF LIZ;
    public final PointF LIZIZ;
    public final ViewGroup LIZJ;
    public final Context LIZLLL;
    public HSImageView LJ;
    public final AnimatorSet LJFF;
    public final String LJI;
    public final String LJII;

    public final void LIZIZ(boolean z) {
        if (z) {
            this.LJFF.end();
            this.LJFF.removeAllListeners();
        } else {
            this.LJFF.removeAllListeners();
            this.LJFF.end();
        }
        ArrayList<Animator> childAnimations = this.LJFF.getChildAnimations();
        Intrinsics.checkNotNullExpressionValue(childAnimations, "getChildAnimations(...)");
        Iterator<Animator> it = childAnimations.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            next.removeAllListeners();
            next.cancel();
            if (next instanceof ValueAnimator) {
                ((ValueAnimator) next).removeAllUpdateListeners();
            }
        }
    }

    public final void LIZ(boolean z, boolean z2) {
        Drawable background;
        ViewGroup.LayoutParams layoutParams = null;
        this.LJ = null;
        HSImageView hSImageView = new HSImageView(this.LIZLLL);
        this.LJ = hSImageView;
        this.LIZJ.addView(hSImageView, 0);
        HSImageView hSImageView2 = this.LJ;
        if (hSImageView2 != null && (layoutParams = hSImageView2.getLayoutParams()) != null) {
            layoutParams.width = C1621630sBy.LIZJ(17.0f);
            layoutParams.height = C1621630sBy.LIZJ(17.0f);
        }
        HSImageView hSImageView3 = this.LJ;
        if (hSImageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView3, layoutParams);
        }
        HSImageView hSImageView4 = this.LJ;
        if (hSImageView4 != null) {
            UtilityKotlinExtentionsKt.LJIL(hSImageView4);
        }
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08601c);
        HSImageView hSImageView5 = this.LJ;
        if (hSImageView5 != null) {
            hSImageView5.setBackground(drawableLJIIJJI);
        }
        HSImageView hSImageView6 = this.LJ;
        if (hSImageView6 != null && (background = hSImageView6.getBackground()) != null) {
            background.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.LJI));
        }
        PointF pointF = this.LIZIZ;
        PointF pointF2 = this.LIZ;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZJ, iArr);
        if (!z2 && C1646770sqW.LIZJ()) {
            float fLIZJ = C1646450sq0.LJIILL().LIZJ();
            float f = iArr[0] / fLIZJ;
            pointF2.x = pointF2.x - f;
            float f2 = iArr[1] / fLIZJ;
            pointF2.y = pointF2.y - f2;
            pointF.x -= f;
            pointF.y -= f2;
        } else {
            float f3 = pointF2.x;
            float f4 = iArr[0];
            pointF2.x = f3 - f4;
            float f5 = pointF2.y;
            float f6 = iArr[1];
            pointF2.y = f5 - f6;
            pointF.x -= f4;
            pointF.y -= f6;
        }
        HSImageView hSImageView7 = this.LJ;
        if (hSImageView7 != null) {
            UtilityKotlinExtentionsKt.LJIL(hSImageView7);
            PointF pointF3 = this.LIZ;
            PointF pointF4 = this.LIZIZ;
            float f7 = pointF3.y - pointF4.y;
            float f8 = pointF3.x - pointF4.x;
            final PointF pointF5 = new PointF(pointF3.x, pointF4.y + (0.64f * f7));
            final PointF pointF6 = new PointF(pointF4.x + (f8 * 0.6666667f), pointF4.y + (f7 * 0.26f));
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator<PointF>(pointF5, pointF6) { // from class: X.0DYi
                public final PointF LIZ;
                public final PointF LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(pointF5, "controlPoint1");
                    Intrinsics.checkNotNullParameter(pointF6, "controlPoint2");
                    this.LIZ = pointF5;
                    this.LIZIZ = pointF6;
                }

                @Override // android.animation.TypeEvaluator
                public final PointF evaluate(float f9, PointF pointF7, PointF pointF8) {
                    PointF startValue = pointF7;
                    PointF endValue = pointF8;
                    Intrinsics.checkNotNullParameter(startValue, "startValue");
                    Intrinsics.checkNotNullParameter(endValue, "endValue");
                    PointF pointF9 = new PointF();
                    float f10 = 1 - f9;
                    float f11 = f10 * f10 * f10;
                    float f12 = startValue.x * f11;
                    float f13 = 3 * f9;
                    float f14 = f13 * f10 * f10;
                    PointF pointF10 = this.LIZ;
                    float f15 = f12 + (pointF10.x * f14);
                    float f16 = f13 * f9 * f10;
                    PointF pointF11 = this.LIZIZ;
                    float f17 = f9 * f9 * f9;
                    pointF9.x = f15 + (pointF11.x * f16) + (endValue.x * f17);
                    pointF9.y = (f11 * startValue.y) + (f14 * pointF10.y) + (f16 * pointF11.y) + (f17 * endValue.y);
                    return pointF9;
                }
            }, pointF3, pointF4);
            valueAnimatorOfObject.setDuration(950L);
            valueAnimatorOfObject.setInterpolator(PathInterpolatorCompat.create(0.26f, 1.0f, 0.48f, 1.0f));
            valueAnimatorOfObject.addUpdateListener(new AUListenerS189S0100000_1((Object) hSImageView7, 44));
            Intrinsics.checkNotNull(valueAnimatorOfObject);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(hSImageView7, "rotation", 0.0f, -25.0f);
            objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.26f, 1.0f, 0.48f, 1.0f));
            objectAnimatorOfFloat.setDuration(950L);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            ObjectAnimator duration = ObjectAnimator.ofFloat(hSImageView7, "scaleX", 0.3f, 1.0f).setDuration(200L);
            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(hSImageView7, "scaleY", 0.3f, 1.0f).setDuration(200L);
            Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(hSImageView7, "scaleX", 0.1f, 0.3f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f));
            objectAnimatorOfFloat2.setStartDelay(650L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(hSImageView7, "scaleY", 0.1f, 0.3f);
            objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f));
            objectAnimatorOfFloat3.setDuration(300L);
            objectAnimatorOfFloat3.setStartDelay(650L);
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{duration, duration2, objectAnimatorOfFloat2, objectAnimatorOfFloat3});
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(hSImageView7, "alpha", 0.0f, 1.0f).setDuration(200L);
            Intrinsics.checkNotNullExpressionValue(duration3, "setDuration(...)");
            ObjectAnimator duration4 = ObjectAnimator.ofFloat(hSImageView7, "alpha", 1.0f, 0.0f).setDuration(750L);
            duration4.setStartDelay(200L);
            List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{duration3, duration4});
            ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.LJI)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.LJII)));
            valueAnimatorOfObject2.addUpdateListener(new AUListenerS189S0100000_1((Object) hSImageView7, 43));
            ArrayList arrayList = new ArrayList();
            arrayList.add(valueAnimatorOfObject);
            arrayList.addAll(listListOf);
            arrayList.addAll(listListOf2);
            if (this.LIZ.x != this.LIZIZ.x) {
                arrayList.add(objectAnimatorOfFloat);
            }
            if (z) {
                arrayList.add(valueAnimatorOfObject2);
            }
            this.LJFF.playTogether(arrayList);
            C10951049y.LIZIZ(this.LJFF, new ALambdaS921S0100000_37(this, 53));
            this.LJFF.start();
        }
    }

    public /* synthetic */ C1902010zUC(PointF pointF, PointF pointF2, ViewGroup viewGroup, Context context) {
        this(pointF, pointF2, viewGroup, context, 0);
    }

    public C1902010zUC(PointF startPoint, PointF endPoint, ViewGroup viewContainer, Context context, int i) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = startPoint;
        this.LIZIZ = endPoint;
        this.LIZJ = viewContainer;
        this.LIZLLL = context;
        this.LJFF = new AnimatorSet();
        if (i == 1) {
            str = "#5677FF";
        } else {
            str = "#FF1F65";
        }
        this.LJI = str;
        if (i == 1) {
            str2 = "#6AD2FF";
        } else {
            str2 = "#FFB665";
        }
        this.LJII = str2;
    }
}
