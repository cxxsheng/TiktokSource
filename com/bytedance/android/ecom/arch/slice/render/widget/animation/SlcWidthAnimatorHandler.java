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
public final class SlcWidthAnimatorHandler implements InterfaceC1895710zK2 {
    @Override // X.InterfaceC1895710zK2
    public final void LJ(BaseSlcViewManager<?> baseSlcViewManager) {
        SlcViewExtensionsKt.LJIILJJIL(baseSlcViewManager, baseSlcViewManager.getSlcWidthCache$slice_render_release());
    }

    @Override // X.InterfaceC1895710zK2
    public final void LIZ(BaseSlcViewManager<?> baseSlcViewManager, Object obj) {
        boolean z = obj instanceof Number;
        if (z) {
            SlcViewExtensionsKt.LJIILJJIL(baseSlcViewManager, new C0DZ5(C0DZ4.LIZJ(0.0f, obj), 1));
        } else {
            SlcDebug.LIZ(z, null, AFLambdaS335S0000000_37.get$arr$(58));
        }
    }

    @Override // X.InterfaceC1895710zK2
    public final void LIZIZ(BaseSlcViewManager<?> baseSlcViewManager, C1895770zK8 c1895770zK8) {
        Object slcWidthCache$slice_render_release;
        Map<String, Object> mapLIZIZ;
        C1895850zKG c1895850zKG = c1895770zK8.LIZ;
        if (c1895850zKG == null || (mapLIZIZ = c1895850zKG.LIZIZ()) == null || (slcWidthCache$slice_render_release = mapLIZIZ.get("width")) == null) {
            slcWidthCache$slice_render_release = baseSlcViewManager.getSlcWidthCache$slice_render_release();
        }
        SlcViewExtensionsKt.LJIILJJIL(baseSlcViewManager, slcWidthCache$slice_render_release);
    }

    @Override // X.InterfaceC1895710zK2
    public final void LJFF(BaseSlcViewManager<?> baseSlcViewManager, C1895770zK8 c1895770zK8) {
        Object slcWidthCache$slice_render_release;
        Map<String, Object> mapLIZIZ;
        C1895850zKG c1895850zKG = c1895770zK8.LIZIZ;
        if (c1895850zKG == null || (mapLIZIZ = c1895850zKG.LIZIZ()) == null || (slcWidthCache$slice_render_release = mapLIZIZ.get("width")) == null) {
            slcWidthCache$slice_render_release = baseSlcViewManager.getSlcWidthCache$slice_render_release();
        }
        SlcViewExtensionsKt.LJIILJJIL(baseSlcViewManager, slcWidthCache$slice_render_release);
    }

    @Override // X.InterfaceC1895710zK2
    public final boolean LIZJ(BaseSlcViewManager<?> baseSlcViewManager, ValueAnimator valueAnimator, Object obj) {
        int width = baseSlcViewManager.getView().getWidth();
        int iGenWidth$slice_render_release = baseSlcViewManager.genWidth$slice_render_release(SlcCssParser.LIZJ(baseSlcViewManager.getTemplateContext(), obj));
        if (width == iGenWidth$slice_render_release) {
            SlcLogUtil.INSTANCE.d(new ALambdaS921S0100000_37((BaseSlcViewManager) baseSlcViewManager, 20));
            return false;
        }
        valueAnimator.setIntValues(width, iGenWidth$slice_render_release);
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
            obj = mapLIZIZ2.get("width");
        } else {
            obj = null;
        }
        int iGenWidth$slice_render_release = baseSlcViewManager.genWidth$slice_render_release(SlcCssParser.LIZJ(baseSlcViewManager.getTemplateContext(), obj));
        C1895850zKG c1895850zKG2 = c1895770zK8.LIZIZ;
        if (c1895850zKG2 != null && (mapLIZIZ = c1895850zKG2.LIZIZ()) != null) {
            obj2 = mapLIZIZ.get("width");
        }
        int iGenWidth$slice_render_release2 = baseSlcViewManager.genWidth$slice_render_release(SlcCssParser.LIZJ(baseSlcViewManager.getTemplateContext(), obj2));
        if (iGenWidth$slice_render_release == iGenWidth$slice_render_release2) {
            SlcLogUtil.INSTANCE.d(new ALambdaS921S0100000_37((BaseSlcViewManager) baseSlcViewManager, 19));
            return false;
        }
        valueAnimator.setObjectValues(Integer.valueOf(iGenWidth$slice_render_release), Integer.valueOf(iGenWidth$slice_render_release2));
        valueAnimator.setEvaluator(new TypeEvaluator<Object>() { // from class: X.04Fx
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
