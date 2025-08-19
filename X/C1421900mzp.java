package X;

import com.bytedance.android.annie.bridge.method.abs.LogoutResultModel;
import com.bytedance.android.annie.service.userinfo.IUserInfoService;

/* renamed from: X.0mzp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421900mzp implements IUserInfoService.ILogoutStatusCallback {
    public final /* synthetic */ C1421890mzo LIZ;

    @Override // com.bytedance.android.annie.service.userinfo.IUserInfoService.ILogoutStatusCallback
    public final void onSuccess() {
        C1421890mzo c1421890mzo = this.LIZ;
        LogoutResultModel logoutResultModel = new LogoutResultModel();
        logoutResultModel.LIZ(LogoutResultModel.Code.Success);
        logoutResultModel.LIZIZ("loggedOut success");
        c1421890mzo.finishWithResult(logoutResultModel);
    }

    public C1421900mzp(C1421890mzo c1421890mzo) {
        this.LIZ = c1421890mzo;
    }

    @Override // com.bytedance.android.annie.service.userinfo.IUserInfoService.ILogoutStatusCallback
    public final void onFail(String str) {
        C1421890mzo c1421890mzo = this.LIZ;
        LogoutResultModel logoutResultModel = new LogoutResultModel();
        logoutResultModel.LIZ(LogoutResultModel.Code.Success);
        if (str == null) {
            str = "loggedOut Fail";
        }
        logoutResultModel.LIZIZ(str);
        c1421890mzo.finishWithResult(logoutResultModel);
    }
}
