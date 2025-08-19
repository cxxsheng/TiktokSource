package X;

import com.bytedance.android.livehostapi.business.IHostLiveAd;

/* renamed from: X.19GM, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19GM {
    public static final /* synthetic */ int LJ = 0;
    public C19FI LIZ;
    public IHostLiveAd LIZIZ;
    public InterfaceC927250a80 LIZJ;
    public Runnable LIZLLL;

    public final IHostLiveAd LIZ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = (IHostLiveAd) C624702Pa.LJIIIZ("com.ss.android.ugc.aweme.live_ad.LiveAdHostService", new Object[0]);
        }
        return this.LIZIZ;
    }

    public final InterfaceC927250a80 LIZIZ() {
        if (this.LIZJ == null) {
            this.LIZJ = (InterfaceC927250a80) C624702Pa.LJIIIZ("com.ss.android.ugc.aweme.live_ad.LiveAdInternalServiceImpl", new Object[0]);
        }
        return this.LIZJ;
    }
}
