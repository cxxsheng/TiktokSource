package X;

import com.bytedance.android.live.core.resources.IAssetsModel;

/* renamed from: X.0oW8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480370oW8 implements InterfaceC1480270oVy {
    public final /* synthetic */ long LIZ;
    public final /* synthetic */ C1480380oW9 LIZIZ;
    public final /* synthetic */ long LIZJ;

    @Override // X.InterfaceC1480270oVy
    public final String LIZ() {
        return "effect_gift";
    }

    @Override // X.InterfaceC1480270oVy
    public final long getId() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        String strAY0 = this.LIZIZ.a.AY0(this.LIZJ);
        if (strAY0 == null) {
            return "";
        }
        return strAY0;
    }

    public final boolean LIZJ() {
        IAssetsModel iAssetsModelWa = this.LIZIZ.a.Wa(this.LIZJ);
        if (iAssetsModelWa != null) {
            return iAssetsModelWa.isHighCostAsset();
        }
        return false;
    }

    public C1480370oW8(long j, C1480380oW9 c1480380oW9, long j2) {
        this.LIZ = j;
        this.LIZIZ = c1480380oW9;
        this.LIZJ = j2;
    }
}
