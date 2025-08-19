package X;

import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import java.util.Map;

/* renamed from: X.0zJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895660zJx implements InterfaceC1895710zK2 {
    @Override // X.InterfaceC1895710zK2
    public final void LJ(BaseSlcViewManager<?> baseSlcViewManager) {
        baseSlcViewManager.getView().setAlpha(baseSlcViewManager.getSlcOpacityCache$slice_render_release());
    }

    @Override // X.InterfaceC1895710zK2
    public final void LIZ(BaseSlcViewManager<?> baseSlcViewManager, Object obj) {
        float fFloatValue;
        View view = baseSlcViewManager.getView();
        Float fLJ = C0DZ4.LJ(obj);
        if (fLJ != null) {
            fFloatValue = fLJ.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    @Override // X.InterfaceC1895710zK2
    public final void LIZIZ(BaseSlcViewManager<?> baseSlcViewManager, C1895770zK8 c1895770zK8) {
        Object obj;
        Map<String, Object> mapLIZIZ;
        C1895850zKG c1895850zKG = c1895770zK8.LIZ;
        if (c1895850zKG != null && (mapLIZIZ = c1895850zKG.LIZIZ()) != null) {
            obj = mapLIZIZ.get("opacity");
        } else {
            obj = null;
        }
        baseSlcViewManager.getView().setAlpha(C0DZ4.LIZJ(baseSlcViewManager.getSlcOpacityCache$slice_render_release(), obj));
    }

    @Override // X.InterfaceC1895710zK2
    public final void LJFF(BaseSlcViewManager<?> baseSlcViewManager, C1895770zK8 c1895770zK8) {
        Object obj;
        Map<String, Object> mapLIZIZ;
        C1895850zKG c1895850zKG = c1895770zK8.LIZIZ;
        if (c1895850zKG != null && (mapLIZIZ = c1895850zKG.LIZIZ()) != null) {
            obj = mapLIZIZ.get("opacity");
        } else {
            obj = null;
        }
        baseSlcViewManager.getView().setAlpha(C0DZ4.LIZJ(baseSlcViewManager.getSlcOpacityCache$slice_render_release(), obj));
    }

    @Override // X.InterfaceC1895710zK2
    public final boolean LIZJ(BaseSlcViewManager<?> baseSlcViewManager, ValueAnimator valueAnimator, Object obj) {
        valueAnimator.setFloatValues(baseSlcViewManager.getView().getAlpha(), C0DZ4.LIZJ(1.0f, obj));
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
            obj = mapLIZIZ2.get("opacity");
        } else {
            obj = null;
        }
        float fLIZJ = C0DZ4.LIZJ(baseSlcViewManager.getView().getAlpha(), obj);
        C1895850zKG c1895850zKG2 = c1895770zK8.LIZIZ;
        if (c1895850zKG2 != null && (mapLIZIZ = c1895850zKG2.LIZIZ()) != null) {
            obj2 = mapLIZIZ.get("opacity");
        }
        valueAnimator.setFloatValues(fLIZJ, C0DZ4.LIZJ(baseSlcViewManager.getView().getAlpha(), obj2));
        return true;
    }
}
