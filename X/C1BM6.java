package X;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp;
import com.ss.android.ugc.aweme.feed.ui.C2LongClickFrameLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BM6, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BM6 {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("c2_recommend_entry_drag", 1);
    public static volatile boolean LIZIZ;

    public static float[] LIZJ(C2LongClickFrameLayout c2LongClickFrameLayout) {
        float top;
        float f;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (c2LongClickFrameLayout != null) {
            top = c2LongClickFrameLayout.getTop() + c2LongClickFrameLayout.getTranslationY() + c2LongClickFrameLayout.getPaddingTop();
            float paddingBottom = (-c2LongClickFrameLayout.getTranslationY()) + c2LongClickFrameLayout.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = c2LongClickFrameLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                i = marginLayoutParams.bottomMargin;
            } else {
                i = 0;
            }
            f = paddingBottom + i;
        } else {
            top = -1.0f;
            f = -1.0f;
        }
        return new float[]{top, f};
    }

    public static Map LIZLLL(C2LongClickFrameLayout c2LongClickFrameLayout) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (C2RecommendNewEntryLongPressDragExp.LIZJ()) {
            float[] fArrLIZJ = LIZJ(c2LongClickFrameLayout);
            float f = fArrLIZJ[0];
            AhaUtil.Companion.getClass();
            int iLIZIZ = C1865690yXc.LIZIZ(f);
            float f2 = fArrLIZJ[1];
            int iLIZIZ2 = C1865690yXc.LIZIZ(f2);
            linkedHashMap.put("dip_to_search", String.valueOf(iLIZIZ));
            linkedHashMap.put("dip_to_head", String.valueOf(iLIZIZ2));
            linkedHashMap.put("distance_to_search", String.valueOf((int) f));
            linkedHashMap.put("distance_to_head", String.valueOf((int) f2));
        }
        return linkedHashMap;
    }

    public static ObjectAnimator LIZ(View view, float f, long j) {
        if (view == null) {
            return new ObjectAnimator();
        }
        InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.65f, 0.0f, 0.35f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public static ObjectAnimator[] LJ(C2LongClickFrameLayout c2LongClickFrameLayout, float f, float f2) {
        if (c2LongClickFrameLayout == null) {
            return new ObjectAnimator[0];
        }
        InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.65f, 0.0f, 0.35f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c2LongClickFrameLayout, (Property<C2LongClickFrameLayout, Float>) View.SCALE_X, f);
        objectAnimatorOfFloat.setDuration(50L);
        objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c2LongClickFrameLayout, (Property<C2LongClickFrameLayout, Float>) View.SCALE_Y, f2);
        objectAnimatorOfFloat2.setDuration(50L);
        objectAnimatorOfFloat2.setInterpolator(interpolatorC1218690hi4);
        return new ObjectAnimator[]{objectAnimatorOfFloat, objectAnimatorOfFloat2};
    }

    public static float LIZIZ(View view, float f, Integer num) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        int i2;
        int i3;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (num == null) {
            Object parent = view.getParent();
            if (!(parent instanceof FrameLayout) || (view2 = (View) parent) == null || (num = Integer.valueOf(view2.getHeight())) == null) {
                return f;
            }
        }
        int iIntValue = num.intValue();
        int height = iIntValue - view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int i4 = 0;
        if (marginLayoutParams != null) {
            i = marginLayoutParams.bottomMargin;
        } else {
            i = 0;
        }
        int i5 = height - i;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            i2 = marginLayoutParams4.topMargin;
        } else {
            i2 = 0;
        }
        int i6 = i5 - i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parentHeight = ");
        sb.append(iIntValue);
        sb.append(", limitedHeight = ");
        sb.append(i6);
        sb.append("，transY = ");
        sb.append(f);
        sb.append(", height = ");
        sb.append(view.getHeight());
        sb.append(", marginBottom = ");
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            i3 = marginLayoutParams3.bottomMargin;
        } else {
            i3 = 0;
        }
        sb.append(i3);
        sb.append(", marginTop = ");
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
            i4 = marginLayoutParams2.topMargin;
        }
        sb.append(i4);
        StringBuilderCache.release(sb);
        if (f > 0.0f) {
            return 0.0f;
        }
        if (f >= (-i6)) {
            return f;
        }
        return -i6;
    }
}
