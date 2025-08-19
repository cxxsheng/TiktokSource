package X;

import com.ss.android.ugc.aweme.consumption.ConsumptionIllegalArgumentException;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.1Ddn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264681Ddn extends C2244551CmQ<C0G2I, InterfaceC2264711Ddq> {
    public String a;

    @Override // X.C2244551CmQ
    public final void showLoading() {
        K k;
        if (this.mModel != 0 && (k = this.mView) != 0) {
            ((InterfaceC2264711Ddq) k).showLoading();
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        String aid;
        T t2;
        if (this.mView != 0 && (t2 = this.mModel) != 0) {
            if (t2.getData() == null) {
                ((InterfaceC2264711Ddq) this.mView).onDetailFailed(new Exception("数据错误"));
            } else {
                ((InterfaceC2264711Ddq) this.mView).onDetailSuccess((Aweme) this.mModel.getData());
            }
        }
        T t3 = this.mModel;
        if (t3 != 0) {
            int iLIZIZ = C1699250uDA.LIZIZ((Aweme) t3.getData(), false);
            if (iLIZIZ != 0) {
                if (this.mModel.getData() != null && ((Aweme) this.mModel.getData()).getAid() != null) {
                    aid = ((Aweme) this.mModel.getData()).getAid();
                } else {
                    aid = "";
                }
                C2178271A6s.LIZLLL(null, this.a, new ConsumptionIllegalArgumentException(iLIZIZ, aid));
                return;
            }
            C2178271A6s.LIZLLL(null, this.a, null);
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC2264711Ddq) k).onDetailFailed(exc);
        }
        C2178271A6s.LIZLLL(C2178271A6s.LIZ(exc), this.a, exc);
    }
}
