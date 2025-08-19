package X;

import Y.ACListenerS265S0200000_48;
import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.privacy.CloseFriendsCountModel;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor;
import com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.CloseFriendsViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DB0, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DB0 implements IItemClickInterceptor {
    public final List<PermissionItemType> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new PermissionItemType[]{PermissionItemType.CLOSE_FRIENDS, PermissionItemType.FRIEND_AND_MUTUAL_CLOSE_FRIENDS, PermissionItemType.FRIEND_AND_ONE_WAY_CLOSE_FRIENDS});

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    public final int getPriority() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    public final boolean LIZ(C2255821DAz interceptorParams) {
        CloseFriendsViewModel closeFriendsViewModelLIZ;
        CloseFriendsCountModel closeFriendsCountModel;
        Intrinsics.checkNotNullParameter(interceptorParams, "interceptorParams");
        if (!this.LIZIZ.contains(interceptorParams.LIZIZ.LIZIZ) || !interceptorParams.LIZ.isConsumerScene() || (closeFriendsViewModelLIZ = C1300640jqF.LIZ(interceptorParams.LIZ)) == null || (closeFriendsCountModel = closeFriendsViewModelLIZ.b) == null || !closeFriendsCountModel.LJJLIIIJLJLI()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    public final void LIZIZ(final C2255821DAz interceptorParams) {
        DuxAlertDialog duxAlertDialogLIZ;
        Context context;
        Intrinsics.checkNotNullParameter(interceptorParams, "interceptorParams");
        C1DAR c1dar = interceptorParams.LIZIZ;
        if (c1dar != null && (context = c1dar.LIZ) != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.message("密友名单已更新，是否更新该作品为最新密友名单可见？");
            duxAlertDialogBuilder.title("更新为最新密友可见");
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new ACListenerS265S0200000_48(interceptorParams, this, 2), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "确认更新", new ACListenerS265S0200000_48(interceptorParams, this, 3), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.1DBE
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    C1DB0 c1db0 = this;
                    PermissionPanelParams permissionPanelParams = interceptorParams.LIZ;
                    c1db0.getClass();
                    C1DB0.LIZJ("rejct", permissionPanelParams);
                }
            });
            duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
        } else {
            duxAlertDialogLIZ = null;
        }
        LIZJ("show", interceptorParams.LIZ);
        if (duxAlertDialogLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
        }
    }

    public static void LIZJ(String str, PermissionPanelParams permissionPanelParams) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", permissionPanelParams.getExtraMobMap().get("pageEnterFrom"));
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("update_close_friends_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.UpdateCloseFriendsTipsInterceptor", "com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.UpdateCloseFriendsTipsInterceptor", "mobUpdateDialog", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/privacy/permissionpanel/PermissionPanelParams;)V", "0");
    }
}
