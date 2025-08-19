package X;

import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.browser.jsbridge.base.UserInfoResultModel;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import org.json.JSONObject;

/* renamed from: X.0mx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420220mx7 extends AbstractC1410690mhk<JSONObject, UserInfoResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext callContext) {
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.getService(IUserService.class)).user();
        UserAttr userAttr = interfaceC1485280oe3User.getCurrentUser().getUserAttr();
        IUser currentUser = interfaceC1485280oe3User.getCurrentUser();
        UserInfoResultModel userInfoResultModel = new UserInfoResultModel();
        int i = 1;
        if (interfaceC1485280oe3User.isLogin()) {
            userInfoResultModel.LJFF(1);
        } else {
            userInfoResultModel.LJFF(0);
        }
        if (interfaceC1485280oe3User.isLogin()) {
            userInfoResultModel.LIZLLL(String.valueOf(currentUser.getShortId()));
            userInfoResultModel.LJ(currentUser.getIdString());
            userInfoResultModel.LIZJ(currentUser.getSecUid());
            userInfoResultModel.LIZIZ(currentUser.getRealNickName());
        }
        if (userAttr == null || !userAttr.isMuted()) {
            i = 0;
        }
        userInfoResultModel.LJI(Integer.valueOf(i));
        userInfoResultModel.LIZ(UserInfoResultModel.Code.Success);
        finishWithResult(userInfoResultModel);
    }
}
