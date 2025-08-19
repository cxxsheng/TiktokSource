package X;

import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.JsBridgeException;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07J2, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07J2 extends BaseStatelessMethod<C07J3, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(C07J3 c07j3, CallContext context) throws JsBridgeException {
        String idStr;
        C07J3 params = c07j3;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!NetworkUtils.isNetworkAvailable(context.getContext())) {
            ToastUtil.centerToast(R.string.__res_0x7f11947c);
            terminate();
        }
        User userLIZ = params.LIZ();
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        String idString = currentUser.getIdString();
        if (userLIZ != null) {
            idStr = userLIZ.getIdStr();
        } else {
            idStr = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveProfileManageDialogV2(context2, currentRoom, userLIZ, companion.compareEqual(idString, idStr), params.LIZIZ(), true, null, Bundle.EMPTY, false, null));
        return Unit.INSTANCE;
    }
}
