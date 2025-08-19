package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.LinkedHashMap;

/* renamed from: X.0Ba7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294720Ba7 {
    public static final long LIZ() {
        int i;
        if (C294920BaR.LJIIJ().LIZJ) {
            i = C294920BaR.LJIIJ().LIZ;
        } else if (C294920BaR.LJII().LIZJ) {
            i = C294920BaR.LJII().LIZ;
        } else if (C294920BaR.LIZ().LIZJ) {
            i = C294920BaR.LIZ().LIZ;
        } else {
            return 0L;
        }
        return i;
    }

    public static final long LIZIZ() {
        int i;
        if (C294920BaR.LJIIJ().LIZJ) {
            i = C294920BaR.LJIIJ().LIZIZ;
        } else if (C294920BaR.LJII().LIZJ) {
            i = C294920BaR.LJII().LIZIZ;
        } else if (C294920BaR.LIZ().LIZJ) {
            i = C294920BaR.LIZ().LIZIZ;
        } else {
            return 0L;
        }
        return i;
    }

    public static final String LIZJ() {
        C0C3F videoTalkService;
        C294900BaP c294900BaPLJII;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || (videoTalkService = iInteractService.getVideoTalkService()) == null || (c294900BaPLJII = videoTalkService.LJII()) == null || !c294900BaPLJII.LIZJ) {
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if ((iInteractService2 == null || iInteractService2.getInteractAudienceService() == null || !C294920BaR.LJII().LIZJ) && !C294920BaR.LIZ().LIZJ) {
                return "";
            }
            return "rechargeable_normal";
        }
        return "rechargeable_normal";
    }

    public static final void LIZLLL() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C295180Bar.LJJIIZI(C0BTH.LIZ(), linkedHashMap);
        C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, linkedHashMap);
        C0BTH.LJFF(linkedHashMap);
        linkedHashMap.put("function_type2", "live");
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_priority_queue_open_success", linkedHashMap, IRoom.class);
    }

    public static final void LJ(boolean z) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C295180Bar.LJJIIZI(C0BTH.LIZ(), linkedHashMap);
        C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, linkedHashMap);
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        linkedHashMap.put("action_type", str);
        C0BTH.LJFF(linkedHashMap);
        linkedHashMap.put("function_type2", "live");
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_priority_queue_switch", linkedHashMap, IRoom.class);
    }

    public static final void LJFF(long j, long j2) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C295180Bar.LJJIIZI(C0BTH.LIZ(), linkedHashMap);
        C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, linkedHashMap);
        C0BTH.LJFF(linkedHashMap);
        linkedHashMap.put("line_up", String.valueOf(j));
        if (j2 > 0) {
            str = "priority";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        linkedHashMap.put("user_tab", str);
        linkedHashMap.put("function_type2", "live");
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_connection_priority_button_click", linkedHashMap, IRoom.class);
    }
}
