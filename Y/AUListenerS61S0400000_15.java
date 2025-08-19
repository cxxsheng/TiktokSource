package Y;

import android.animation.ValueAnimator;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.CommonDynamicIslandLayoutManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class AUListenerS61S0400000_15 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS61S0400000_15 aUListenerS61S0400000_15, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float[] fArr = new float[2];
        ((PathMeasure) aUListenerS61S0400000_15.l0).getPosTan(((Float) animatedValue).floatValue(), fArr, null);
        View view = (View) aUListenerS61S0400000_15.l1;
        Float fLJIIZILJ = ((CommonDynamicIslandLayoutManager) aUListenerS61S0400000_15.l2).LJIIZILJ((View) aUListenerS61S0400000_15.l1, Float.valueOf(fArr[0]));
        Intrinsics.checkNotNull(fLJIIZILJ);
        view.setX(fLJIIZILJ.floatValue());
        View view2 = (View) aUListenerS61S0400000_15.l1;
        Float fLJIJ = CommonDynamicIslandLayoutManager.LJIJ((CommonDynamicIslandLayoutManager) aUListenerS61S0400000_15.l2, Float.valueOf(fArr[1]), (View) aUListenerS61S0400000_15.l1);
        Intrinsics.checkNotNull(fLJIJ);
        view2.setY(fLJIJ.floatValue());
        String str = ((CommonDynamicIslandLayoutManager) aUListenerS61S0400000_15.l2).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bezier update to(");
        sb.append(((View) aUListenerS61S0400000_15.l1).getX());
        sb.append(',');
        sb.append(((View) aUListenerS61S0400000_15.l1).getY());
        sb.append("), pos=");
        sb.append((Integer) aUListenerS61S0400000_15.l3);
        ALogger.i(str, StringBuilderCache.release(sb));
    }

    public static final void onAnimationUpdate$1(AUListenerS61S0400000_15 aUListenerS61S0400000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int width = ((View) aUListenerS61S0400000_15.l0).getWidth();
        int height = ((View) aUListenerS61S0400000_15.l0).getHeight();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        PointF pointF = (PointF) aUListenerS61S0400000_15.l1;
        PointF pointF2 = new PointF(pointF.x - (width / 2), pointF.y - (height / 2));
        PointF pointF3 = (PointF) aUListenerS61S0400000_15.l2;
        float f = pointF3.x;
        float f2 = f + ((pointF2.x - f) * fFloatValue);
        float f3 = pointF3.y;
        float f4 = f3 + ((pointF2.y - f3) * fFloatValue);
        String str = ((CommonDynamicIslandLayoutManager) aUListenerS61S0400000_15.l3).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addUpdateListener startPointLeft=");
        sb.append((PointF) aUListenerS61S0400000_15.l2);
        sb.append(" endPoint=");
        sb.append(pointF2);
        sb.append(" x=");
        sb.append(f2);
        sb.append(", y=");
        sb.append(f4);
        ALogger.i(str, StringBuilderCache.release(sb));
        ((View) aUListenerS61S0400000_15.l0).setX(f2);
        ((View) aUListenerS61S0400000_15.l0).setY(f4);
    }

    public AUListenerS61S0400000_15(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
