package X;

import android.view.View;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import defpackage.v2;
import java.util.HashMap;

/* renamed from: X.0BbT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295560BbT extends C297380BeP {
    @Override // X.C297380BeP, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
    }

    @Override // X.C297380BeP, android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZLLL(this, view);
        } else {
            OperateMonitor.onClick(view, C295560BbT.class.getName());
            LIZLLL(this, view);
        }
    }

    public static void LIZLLL(C295560BbT c295560BbT, View view) {
        String simpleName;
        c295560BbT.getClass();
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ != null) {
            interfaceC314030CCoLIZ.showInviteAndPermitDialog(false, "bottom", -1);
        }
        HashMap map = new HashMap();
        map.put("action_type", "click");
        TalkRoomLogUtils.LJLIL(Integer.valueOf(C309430Bxq.LJ()), map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_anchor", map, IRoom.class);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c295560BbT.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.beh.ToolbarInteractKtvRoomBehavior", "com_bytedance_android_livesdk_ktvimpl_ktvroom_behavior_ToolbarInteractKtvRoomBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
