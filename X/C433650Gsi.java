package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* renamed from: X.0Gsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433650Gsi extends C0Z3R<C414130G5o, BaseListPresenter<C414130G5o>> {
    public final String a;

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        if (TextUtils.equals("from_discovery_challenge", this.a)) {
            return 9000;
        }
        return i + 3000;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
    public C433650Gsi(AbstractC1023460cdB abstractC1023460cdB, String str) {
        C414130G5o c414130G5o;
        this.mModel = abstractC1023460cdB instanceof C414130G5o ? abstractC1023460cdB : new C414130G5o();
        this.mPresenter = new BaseListPresenter();
        this.a = str;
        if (TextUtils.equals("from_discovery_challenge", str) && (c414130G5o = this.mModel) != null) {
            C414130G5o c414130G5o2 = c414130G5o;
            if (!TextUtils.isEmpty("discovery_challenge_video")) {
                c414130G5o2.f = "discovery_challenge_video";
            }
        }
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        if (i == 1) {
            this.mModel.LJIILL(Boolean.valueOf(z), feedParam.getChallengeId(), feedParam.getAid());
            return;
        }
        PRESENTER presenter = this.mPresenter;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(i);
        objArr[1] = feedParam.getChallengeId();
        objArr[2] = Integer.valueOf(feedParam.getVideoType());
        if (!isDataEmpty()) {
            z = false;
        }
        objArr[3] = Boolean.valueOf(z);
        presenter.sendRequest(objArr);
    }
}
