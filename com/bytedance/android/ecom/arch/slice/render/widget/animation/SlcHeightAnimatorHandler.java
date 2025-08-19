package com.bytedance.android.ecom.arch.slice.render.widget.animation;

import X.C0DZ4;
import X.C0DZ5;
import X.C1895770zK8;
import X.C1895850zKG;
import X.InterfaceC1895710zK2;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.css.SlcCssParser;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public final class SlcHeightAnimatorHandler implements InterfaceC1895710zK2 {
    @Override // X.InterfaceC1895710zK2
    public final void LJ(BaseSlcViewManager<?> baseSlcViewManager) {
        SlcViewExtensionsKt.LJIIJJI(baseSlcViewManager, baseSlcViewManager.getSlcHeightCache$slice_render_release());
    }

    @Override // X.InterfaceC1895710zK2
    public final void LIZ(BaseSlcViewManager<?> baseSlcViewManager, Object obj) {
        boolean z = obj instanceof Number;
        if (z) {
            SlcViewExtensionsKt.LJIIJJI(baseSlcViewManager, new C0DZ5(C0DZ4.LIZJ(0.0f, obj), 1));
        } else {
            SlcDebug.LIZ(z, null, AFLambdaS335S0000000_37.get$arr$(57));
        }
    }

    @Override // X.InterfaceC1895710zK2
    public final void LIZIZ(BaseSlcViewManager<?> baseSlcViewManager, C1895770zK8 c1895770zK8) {
        Object slcHeightCache$slice_render_release;
        Map<String, Object> mapLIZIZ;
        C1895850zKG c1895850zKG = c1895770zK8.LIZ;
        if (c1895850zKG == null || (mapLIZIZ = c1895850zKG.LIZIZ()) == null || (slcHeightCache$slice_render_release = mapLIZIZ.get("height")) == null) {
            slcHeightCache$slice_render_release = baseSlcViewManager.getSlcHeightCache$slice_render_release();
        }
        SlcViewExtensionsKt.LJIIJJI(baseSlcViewManager, slcHeightCache$slice_render_release);
    }

    @Override // X.InterfaceC1895710zK2
    public final void LJFF(BaseSlcViewManager<?> baseSlcViewManager, C1895770zK8 c1895770zK8) {
        Object slcHeightCache$slice_render_release;
        Map<String, Object> mapLIZIZ;
        C1895850zKG c1895850zKG = c1895770zK8.LIZIZ;
        if (c1895850zKG == null || (mapLIZIZ = c1895850zKG.LIZIZ()) == null || (slcHeightCache$slice_render_release = mapLIZIZ.get("height")) == null) {
            slcHeightCache$slice_render_release = baseSlcViewManager.getSlcHeightCache$slice_render_release();
        }
        SlcViewExtensionsKt.LJIIJJI(baseSlcViewManager, slcHeightCache$slice_render_release);
    }

    @Override // X.InterfaceC1895710zK2
    public final boolean LIZJ(BaseSlcViewManager<?> baseSlcViewManager, ValueAnimator valueAnimator, Object obj) {
        int height = baseSlcViewManager.getView().getHeight();
        int iGenHeight$slice_render_release = baseSlcViewManager.genHeight$slice_render_release(SlcCssParser.LIZJ(baseSlcViewManager.getTemplateContext(), obj));
        if (height == iGenHeight$slice_render_release) {
            SlcLogUtil.INSTANCE.d(new ALambdaS921S0100000_37((BaseSlcViewManager) baseSlcViewManager, 18));
            return false;
        }
        valueAnimator.setIntValues(height, iGenHeight$slice_render_release);
        return true;
    }

    @Override // X.InterfaceC1895710zK2
    public final boolean LIZLLL(BaseSlcViewManager<?> baseSlcViewManager, ValueAnimator valueAnimator, C1895770zK8 c1895770zK8) {
        Object obj;
        Map<String, Object> mapLIZIZ;
        Map<String, Object> mapLIZIZ2;
        C1895850zKG c1895850zKG = c1895770zK8.LIZ;
        Object obj2 = null;
        if (c1895850zKG != null && (mapLIZIZ2 = c1895850zKG.LIZIZ()) != null) {
            obj = mapLIZIZ2.get("height");
        } else {
            obj = null;
        }
        int iGenHeight$slice_render_release = baseSlcViewManager.genHeight$slice_render_release(SlcCssParser.LIZJ(baseSlcViewManager.getTemplateContext(), obj));
        C1895850zKG c1895850zKG2 = c1895770zK8.LIZIZ;
        if (c1895850zKG2 != null && (mapLIZIZ = c1895850zKG2.LIZIZ()) != null) {
            obj2 = mapLIZIZ.get("height");
        }
        int iGenHeight$slice_render_release2 = baseSlcViewManager.genHeight$slice_render_release(SlcCssParser.LIZJ(baseSlcViewManager.getTemplateContext(), obj2));
        if (iGenHeight$slice_render_release == iGenHeight$slice_render_release2) {
            SlcLogUtil.INSTANCE.d(new ALambdaS921S0100000_37((BaseSlcViewManager) baseSlcViewManager, 17));
            return false;
        }
        valueAnimator.setIntValues(iGenHeight$slice_render_release, iGenHeight$slice_render_release2);
        valueAnimator.setEvaluator(new TypeEvaluator<Object>() { // from class: X.04Fw
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f, Object obj3, Object obj4) {
                int iRound;
                if (!(obj3 instanceof Integer)) {
                    obj3 = null;
                }
                Integer num = (Integer) obj3;
                int iIntValue = 0;
                if (num != null) {
                    iRound = num.intValue();
                } else {
                    iRound = 0;
                }
                if (!(obj4 instanceof Integer)) {
                    obj4 = null;
                }
                Integer num2 = (Integer) obj4;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                }
                if (iRound != iIntValue) {
                    iRound = Math.round(iRound + ((iIntValue - iRound) * f));
                }
                return Integer.valueOf(iRound);
            }
        });
        return true;
    }
}
