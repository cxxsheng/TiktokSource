package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.user.api.IUserServiceV2;
import com.bytedance.android.live.user.api.UserSetting;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.07AZ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07AZ extends BaseStatefulMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject p0, CallContext p1) throws Throwable {
        Single<? extends IBaseUser> singleUpdateCurrentUser;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        if (UserSetting.LIZIZ()) {
            IUserServiceV2 iUserServiceV2 = (IUserServiceV2) ServiceManager.getService(IUserServiceV2.class);
            if (iUserServiceV2 != null && (singleUpdateCurrentUser = iUserServiceV2.updateCurrentUser(null, "UpdateUserInfoMethod")) != null) {
                singleUpdateCurrentUser.subscribe(new LiveEmptyObserver());
            }
        } else {
            ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().updateCurrentUser().subscribe(new LiveEmptyObserver());
        }
        finishWithResult(new JSONObject());
    }
}
