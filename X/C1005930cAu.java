package X;

import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page.model.KolFeedModel;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005930cAu extends BaseListPresenter<KolFeedModel> {
    public C0Z31 a;
    public boolean b;

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        EventBusWrapper.post(new C20222813xn("FOLLOW"));
        C0Z31 c0z31 = this.a;
        if (c0z31 != null) {
            c0z31.Sn(this.b);
        }
        this.b = false;
        super.onSuccess();
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        EventBusWrapper.post(new C20222813xn("FOLLOW"));
        C0Z31 c0z31 = this.a;
        if (c0z31 != null) {
            c0z31.Sn(this.b);
        }
        this.b = false;
        super.onFailed(e);
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... params) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        C0Z31 c0z31 = this.a;
        if (c0z31 != null) {
            if (this.b && ((AbstractC1023460cdB) this.mModel).isHasMore()) {
                z = true;
            } else {
                z = false;
            }
            this.b = z;
            c0z31.Sn(z);
        }
        return super.sendRequest(params[0]);
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.InterfaceC1023640cdT
    public final void onItemDeletedNew(int i, String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        InterfaceC1023630cdS interfaceC1023630cdS = this.mItemDeletedView;
        if (interfaceC1023630cdS != null) {
            interfaceC1023630cdS.onItemDeletedNew(i, aid);
        }
    }
}
