package X;

import com.bytedance.android.annie.bridge.method.abs.LoginResultModel;
import com.bytedance.android.annie.service.userinfo.IUserInfoService;

/* renamed from: X.0mzk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421850mzk implements IUserInfoService.ILoginStatusCallback {
    public final /* synthetic */ IUserInfoService LIZ;
    public final /* synthetic */ C1421840mzj LIZIZ;

    @Override // com.bytedance.android.annie.service.userinfo.IUserInfoService.ILoginStatusCallback
    public final void onFail() {
        C1421840mzj c1421840mzj = this.LIZIZ;
        LoginResultModel loginResultModel = new LoginResultModel();
        loginResultModel.LIZIZ(LoginResultModel.Code.Success);
        loginResultModel.LIZ(Boolean.FALSE);
        LoginResultModel.Status status = LoginResultModel.Status.Cancelled;
        loginResultModel.LIZLLL(status.toString());
        loginResultModel.LIZJ(status.toString());
        c1421840mzj.finishWithResult(loginResultModel);
    }

    @Override // com.bytedance.android.annie.service.userinfo.IUserInfoService.ILoginStatusCallback
    public final void onSuccess() {
        this.LIZ.hasLogin();
        C1421840mzj c1421840mzj = this.LIZIZ;
        LoginResultModel loginResultModel = new LoginResultModel();
        loginResultModel.LIZIZ(LoginResultModel.Code.Success);
        loginResultModel.LIZ(Boolean.FALSE);
        LoginResultModel.Status status = LoginResultModel.Status.Cancelled;
        loginResultModel.LIZLLL(status.toString());
        loginResultModel.LIZJ(status.toString());
        c1421840mzj.finishWithResult(loginResultModel);
    }

    public C1421850mzk(IUserInfoService iUserInfoService, C1421840mzj c1421840mzj) {
        this.LIZ = iUserInfoService;
        this.LIZIZ = c1421840mzj;
    }
}
