package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.friends.model.SummonFriendSearchModel;
import com.ss.android.ugc.aweme.utils.AtFriendLogPbManager;
import kotlin.Lazy;

/* renamed from: X.1ClO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243911ClO extends C2244551CmQ<SummonFriendSearchModel, InterfaceC2243921ClP> {
    public String a = "";

    public C2243911ClO() {
        bindModel(new SummonFriendSearchModel());
    }

    @Override // X.C2244551CmQ
    public final void showLoading() {
        super.showLoading();
        if (this.mView != 0 && ((SummonFriendSearchModel) this.mModel).LJIIZILJ()) {
            ((InterfaceC2243921ClP) this.mView).LLIIIILZ();
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        String uid;
        super.onSuccess();
        SummonFriendList data = getModel().getData();
        if (data == null) {
            return;
        }
        if (data.getRequestId() == null) {
            this.a = "";
        } else {
            this.a = data.getRequestId();
        }
        C1972707hK.LIZ.LJII(data.getLogPbBean(), this.a);
        if (this.mView != 0) {
            if (data.getItems() != null && data.getLogPbBean() != null) {
                for (SummonFriendItem summonFriendItem : data.getItems()) {
                    if (summonFriendItem.getUser() != null && !TextUtils.isEmpty(summonFriendItem.getUser().getUid()) && !TextUtils.isEmpty(data.getKeyword()) && !TextUtils.isEmpty(getModel().LJIILL())) {
                        Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
                        AtFriendLogPbManager atFriendLogPbManagerLIZ = C14SW.LIZ();
                        if (summonFriendItem.getUser().getUid() == null) {
                            uid = "";
                        } else {
                            uid = summonFriendItem.getUser().getUid();
                        }
                        atFriendLogPbManagerLIZ.LIZIZ(uid, data.getKeyword(), getModel().LJIILL());
                    }
                }
            }
            ((InterfaceC2243921ClP) this.mView).PO0(data.getKeyword(), getModel().LJIILL(), data.getItems());
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        super.onFailed(exc);
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC2243921ClP) k).A4(((SummonFriendSearchModel) this.mModel).LJIILIIL());
        }
    }
}
