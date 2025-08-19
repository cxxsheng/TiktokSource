package X;

import Y.ACListenerS239S0200000_3;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.IFastMatchData;
import com.bytedance.android.livesdk.chatroom.ui.AnchorFastMatchGuideDialog;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0BnF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302860BnF {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final ChatMatchViewModel LIZJ;
    public AnchorFastMatchGuideDialog LIZLLL;

    public static void LIZ(C302860BnF c302860BnF, String jumpType) {
        Collection<ILinkPlayerInfoBridge> onlineUserList;
        String idString;
        String str;
        AnchorFastMatchGuideDialog anchorFastMatchGuideDialog;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(jumpType, "jumpType");
        RxBus.LIZJ().LIZ(new C291770BOy(true));
        IFastMatchData value = c302860BnF.LIZJ.d.getValue();
        if (value != null) {
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("jump_type", jumpType);
            jSONObject.put("match_room_id", value.getMatchedRoomId());
            jSONObject.put("match_room_scene", value.getScene());
            String str2 = null;
            C0CKT.LJIJJ(LinkMonitorData.FastMatchJumpMonitorData, jSONObject, 0, null, false, 28);
            Bundle bundle = new Bundle();
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (filter != null && (map = filter.getMap()) != null) {
                str2 = map.get("enter_from_merge");
            }
            ChatMatchViewModel chatMatchViewModel = c302860BnF.LIZJ;
            if (LiveInfraPluginProperties.LIVE_ROOM_FIRST_FAST_MATCH.LIZ().booleanValue()) {
                ChatMatchWidget.r = true;
            } else {
                String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
                if (linkUserInfoCenter != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
                    for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : onlineUserList) {
                        if (iLinkPlayerInfoBridge.getUser() != null) {
                            IBaseUser user = iLinkPlayerInfoBridge.getUser();
                            if (user != null) {
                                idString = user.getIdString();
                            } else {
                                idString = null;
                            }
                            if (Intrinsics.areEqual(idString, currentUserIdStr)) {
                                ChatMatchWidget.r = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter().G(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
                                break;
                            }
                        }
                    }
                    ChatMatchWidget.r = true;
                } else {
                    ChatMatchWidget.r = true;
                }
            }
            Integer value2 = chatMatchViewModel.i.getValue();
            if (value2 != null && value2.intValue() == 1) {
                str = "shake";
            } else {
                str = "match";
            }
            bundle.putString("match_type", C302890BnI.LIZIZ(chatMatchViewModel.h.getValue(), chatMatchViewModel.i.getValue()).getValue());
            bundle.putString("enter_from_merge", "live_detail");
            bundle.putString("enter_method", str);
            bundle.putString("request_id", value.getRequestId());
            if (chatMatchViewModel.v) {
                str2 = "live_take_end";
            }
            bundle.putString("previous_page", str2);
            if (!chatMatchViewModel.v) {
                C285720B1r c285720B1r = new C285720B1r(value.getMatchedRoomId(), "live_detail", bundle);
                c285720B1r.LJIIIIZZ = "sourceJumpToOtherChatMatchVm";
                RxBus.LIZJ().LIZ(c285720B1r);
                ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).moveOrderedSongToOtherRoom(value.getMatchedRoomId());
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
            Bundle bundle3 = new Bundle();
            bundle3.putBundle("enter_room_data", bundle2);
            bundle3.putLong("match_room_id", value.getMatchedRoomId());
            if (c302860BnF.LIZLLL == null) {
                AnchorFastMatchGuideDialog.Builder builder = new AnchorFastMatchGuideDialog.Builder(c302860BnF.LIZ, 2);
                builder.setLayouId(R.layout.__res_0x7f0d3ad3);
                builder.setTitle(C1621630sBy.LJJIII(R.string.__res_0x7f11b3f9));
                builder.setContent(C1621630sBy.LJJIII(R.string.__res_0x7f118e98));
                builder.setContentGravity(17);
                builder.setCanceledOnTouchOutside(false);
                builder.setLeftButton(C1621630sBy.LJJIII(R.string.__res_0x7f11920c), new DialogInterface.OnClickListener() { // from class: X.0BnG
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialog, int i) {
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                        dialog.dismiss();
                    }
                });
                builder.setRightButton(C1621630sBy.LJJIII(R.string.__res_0x7f11a378), new ACListenerS239S0200000_3(c302860BnF, bundle3, 13));
                c302860BnF.LIZLLL = builder.create();
            }
            AnchorFastMatchGuideDialog anchorFastMatchGuideDialog2 = c302860BnF.LIZLLL;
            if ((anchorFastMatchGuideDialog2 != null && anchorFastMatchGuideDialog2.isShowing()) || (anchorFastMatchGuideDialog = c302860BnF.LIZLLL) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(anchorFastMatchGuideDialog);
        }
    }

    public C302860BnF(Context context, DataCenter dataCenter, ChatMatchViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        this.LIZJ = vm;
    }
}
