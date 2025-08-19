package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.LiveAnchorInfo;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.107G, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C107G implements InterfaceC1445490nbs {
    public final /* synthetic */ C107L LIZ;

    @Override // X.InterfaceC1445490nbs
    public final void onCancel() {
    }

    public C107G(C107L c107l) {
        this.LIZ = c107l;
    }

    @Override // X.InterfaceC1445490nbs
    public final void onSuccess(String str, boolean z, boolean z2) {
        C107L c107l = this.LIZ;
        c107l.getClass();
        if (!TextUtils.isEmpty(str) && z) {
            c107l.LIZJ().setRightText(str);
        } else {
            c107l.LIZJ().setRightText("");
        }
        User curUser = AccountProxyService.get().userService().getCurUser();
        LiveAnchorInfo liveAnchorInfo = curUser.getLiveAnchorInfo();
        if (liveAnchorInfo != null) {
            liveAnchorInfo.setScheduledTimeText(str);
            liveAnchorInfo.setProfileSwitch(z2);
            liveAnchorInfo.setGlobalSwitch(z);
        }
        AccountProxyService.get().userService().updateCurUser(curUser, "LiveShowTimeItemModule_updateAnchorInfo");
    }
}
