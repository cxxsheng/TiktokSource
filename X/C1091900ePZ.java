package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;

/* renamed from: X.0ePZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091900ePZ extends C2244551CmQ<C1091920ePb, InterfaceC1091910ePa> {
    public final Aweme a;

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        super.onSuccess();
        K k = this.mView;
        if (k != 0) {
            AwemeAdStatus data = getModel().getData();
            getModel();
            ((InterfaceC1091910ePa) k).k71(data);
        }
    }

    public C1091900ePZ(Aweme aweme) {
        this.a = aweme;
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        super.onFailed(exc);
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC1091910ePa) k).hs0(exc, getModel().getData(), getModel().a, this.a);
        }
    }
}
