package X;

import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409970mga extends AbstractC1409960mgZ<C1409980mgb, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        C1409980mgb params = (C1409980mgb) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null && currentUser.getSecret() == 1) {
            ToastUtil.centerToast(R.string.__res_0x7f11a815);
            finishWithFailure();
        } else {
            ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).closeAndRestartBroadcast(context.getContext(), !Intrinsics.areEqual(params.LIZ(), Boolean.TRUE));
            finishWithSuccess();
        }
    }
}
