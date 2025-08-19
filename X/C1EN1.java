package X;

import com.bytedance.android.livesdk.feed.IFeedRepository;

/* renamed from: X.1EN1, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EN1 extends C2284431ENa {
    public boolean K;
    public boolean L;
    public boolean M;

    public final void nJ() {
        IFeedRepository iFeedRepository = this.s;
        if (iFeedRepository != null) {
            iFeedRepository.nJ();
        }
    }

    @Override // X.C2284431ENa
    public final void start() {
        if ((this.M || this.K) && !this.L) {
            super.start();
            this.L = true;
            this.M = false;
        }
    }

    public final void il1(boolean z) {
        IFeedRepository iFeedRepository;
        this.K = z;
        if (!z && this.L && (iFeedRepository = this.s) != null) {
            iFeedRepository.LJJLIIIJL();
        }
        start();
    }

    public C1EN1(IFeedRepository iFeedRepository, InterfaceC2284561ENn interfaceC2284561ENn, InterfaceC2284591ENq interfaceC2284591ENq) {
        super(iFeedRepository, interfaceC2284561ENn, interfaceC2284591ENq);
    }
}
