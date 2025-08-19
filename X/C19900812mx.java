package X;

import com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView;

/* renamed from: X.12mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19900812mx implements InterfaceC2312111FVm {
    public final /* synthetic */ BasePreviewPageView<DATA> LIZ;

    @Override // X.InterfaceC2312111FVm
    public final void LJJJLZIJ() {
    }

    @Override // X.InterfaceC2312111FVm
    public final void onLongPress() {
    }

    @Override // X.InterfaceC2312111FVm
    public final void LIZIZ() {
        this.LIZ.i.onNext(C19900412mt.LIZ);
    }

    @Override // X.InterfaceC2312111FVm
    public final void onClick() {
        this.LIZ.i.onNext(C19900712mw.LIZ);
    }

    @Override // X.InterfaceC2312111FVm
    public final void onExit() {
        this.LIZ.i.onNext(C19900312ms.LIZ);
    }

    public C19900812mx(BasePreviewPageView<DATA> basePreviewPageView) {
        this.LIZ = basePreviewPageView;
    }

    @Override // X.InterfaceC2312111FVm
    public final void LIZ(float f) {
        this.LIZ.i.onNext(new C19900212mr(f));
    }

    @Override // X.InterfaceC2312111FVm
    public final void onScaleEnd(float f) {
        this.LIZ.i.onNext(C19900612mv.LIZ);
    }
}
