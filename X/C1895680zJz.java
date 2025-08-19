package X;

import android.animation.ValueAnimator;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import java.util.Map;

/* renamed from: X.0zJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895680zJz implements InterfaceC1895710zK2 {
    @Override // X.InterfaceC1895710zK2
    public final void LJ(BaseSlcViewManager<?> baseSlcViewManager) {
        baseSlcViewManager.setRotate$slice_render_release(baseSlcViewManager.getSlcRotateCache$slice_render_release());
    }

    @Override // X.InterfaceC1895710zK2
    public final void LIZ(BaseSlcViewManager<?> baseSlcViewManager, Object obj) {
        baseSlcViewManager.setRotate$slice_render_release(C0DZ4.LIZJ(0.0f, obj));
    }

    @Override // X.InterfaceC1895710zK2
    public final void LIZIZ(BaseSlcViewManager<?> baseSlcViewManager, C1895770zK8 c1895770zK8) {
        Object obj;
        Map<String, Object> mapLIZIZ;
        C1895850zKG c1895850zKG = c1895770zK8.LIZ;
        if (c1895850zKG != null && (mapLIZIZ = c1895850zKG.LIZIZ()) != null) {
            obj = mapLIZIZ.get("rotate");
        } else {
            obj = null;
        }
        baseSlcViewManager.setRotate$slice_render_release(C0DZ4.LIZJ(baseSlcViewManager.getSlcRotateCache$slice_render_release(), obj));
    }

    @Override // X.InterfaceC1895710zK2
    public final void LJFF(BaseSlcViewManager<?> baseSlcViewManager, C1895770zK8 c1895770zK8) {
        Object obj;
        Map<String, Object> mapLIZIZ;
        C1895850zKG c1895850zKG = c1895770zK8.LIZIZ;
        if (c1895850zKG != null && (mapLIZIZ = c1895850zKG.LIZIZ()) != null) {
            obj = mapLIZIZ.get("rotate");
        } else {
            obj = null;
        }
        baseSlcViewManager.setRotate$slice_render_release(C0DZ4.LIZJ(baseSlcViewManager.getSlcRotateCache$slice_render_release(), obj));
    }

    @Override // X.InterfaceC1895710zK2
    public final boolean LIZJ(BaseSlcViewManager<?> baseSlcViewManager, ValueAnimator valueAnimator, Object obj) {
        valueAnimator.setFloatValues(baseSlcViewManager.getView().getRotation(), C0DZ4.LIZJ(0.0f, obj));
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
            obj = mapLIZIZ2.get("rotate");
        } else {
            obj = null;
        }
        float fLIZJ = C0DZ4.LIZJ(baseSlcViewManager.getView().getRotation(), obj);
        C1895850zKG c1895850zKG2 = c1895770zK8.LIZIZ;
        if (c1895850zKG2 != null && (mapLIZIZ = c1895850zKG2.LIZIZ()) != null) {
            obj2 = mapLIZIZ.get("rotate");
        }
        valueAnimator.setFloatValues(fLIZJ, C0DZ4.LIZJ(baseSlcViewManager.getView().getRotation(), obj2));
        return true;
    }
}
