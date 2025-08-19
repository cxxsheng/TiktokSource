package X;

import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0wzQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1806050wzQ implements InterfaceC1806220wzh {
    public final /* synthetic */ InterfaceC1806210wzg LIZ;
    public final /* synthetic */ C1805910wzC LIZIZ;

    public C1806050wzQ(C1805910wzC c1805910wzC, C1805920wzD c1805920wzD) {
        this.LIZIZ = c1805910wzC;
        this.LIZ = c1805920wzD;
    }

    public final void LIZ(int i, String str) {
        AppBrandLogger.i("ShareInfoConverter", "executeClipTask onFail");
        if (this.LIZIZ.LJI.compareAndSet(false, true)) {
            ((C1805920wzD) this.LIZ).LIZ(i, null, str);
        }
    }
}
