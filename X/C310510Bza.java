package X;

import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting;

/* renamed from: X.0Bza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310510Bza {
    public static String LIZ() {
        ILinkmicAudienceSetting.LinkmicSettingStatus linkmicSettingStatusLIZ = LiveInfraPluginProperties.CHATROOM_DISTRIBUTE_RANGE.LIZ();
        if (linkmicSettingStatusLIZ != null) {
            int i = C310520Bzb.LIZ[linkmicSettingStatusLIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return "all";
                }
                return "none";
            }
            return "mutual";
        }
        return "none";
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ() {
        /*
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            int r1 = r0.getCurrentScene()
            r0 = 5
            if (r1 == r0) goto L55
            r0 = 9
            if (r1 == r0) goto L52
            r0 = 10
            if (r1 != r0) goto L55
            java.lang.String r1 = "watch"
        L1e:
            java.lang.String r0 = "function_type"
            r4.put(r0, r1)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = com.bytedance.android.live.core.setting.LiveInfraPluginProperties.ENABLE_CHATROOM_DISTRIBUTE_TO_FRIEND
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4f
            java.lang.String r1 = "on"
        L33:
            java.lang.String r0 = "switch_status"
            r4.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            r1 = 1
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r2[r1] = r0
            java.lang.String r0 = "livesdk_guest_link_distribute_switch"
            r3.sendLog(r0, r4, r2)
            return
        L4f:
            java.lang.String r1 = "off"
            goto L33
        L52:
            java.lang.String r1 = "ktv"
            goto L1e
        L55:
            java.lang.String r1 = "radio"
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C310510Bza.LIZIZ():void");
    }
}
