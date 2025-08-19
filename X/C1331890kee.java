package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.interaction.mention.feed.bean.MentionListResponse;

/* renamed from: X.0kee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331890kee extends BaseListPresenter<C410490FwS> {
    public InterfaceC1331920keh a;

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        InterfaceC1331920keh interfaceC1331920keh = this.a;
        if (interfaceC1331920keh != null) {
            interfaceC1331920keh.updateData(((MentionListResponse) this.mModel.getData()).LJJLIIIJLJLI());
        }
        super.onSuccess();
    }
}
