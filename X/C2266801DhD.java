package X;

import com.ss.android.ugc.aweme.live.LivePlayActivityV2;

/* renamed from: X.1DhD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2266801DhD implements InterfaceC1161504Zm {
    public final /* synthetic */ LivePlayActivityV2 LIZ;

    public C2266801DhD(LivePlayActivityV2 livePlayActivityV2) {
        this.LIZ = livePlayActivityV2;
    }

    public final boolean LIZ(long j) {
        if (j == -3) {
            LivePlayActivityV2 livePlayActivityV2 = this.LIZ;
            livePlayActivityV2.f.LJIIJ = new C939450aRg(livePlayActivityV2.d.LJIIJJI);
            this.LIZ.f.LJIIJ.LIZLLL();
            this.LIZ.f.LJIIJ.LIZJ();
            return true;
        }
        this.LIZ.hideLoading();
        this.LIZ.z0();
        return false;
    }
}
