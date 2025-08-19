package X;

import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294320BYt {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(int r5) {
        /*
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
            com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2 r0 = (com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2) r0
            if (r0 == 0) goto L34
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r0 = r0.g
            java.util.Iterator r4 = r0.iterator()
        L16:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3b
            java.lang.Object r3 = r4.next()
            r0 = r3
            com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem r0 = (com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem) r0
            long r1 = r0.getPosition()
            int r0 = (int) r1
            if (r0 != r5) goto L16
        L2a:
            com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem r3 = (com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem) r3
            if (r3 == 0) goto L34
            java.lang.String r0 = r3.getActiveName()
            if (r0 != 0) goto L36
        L34:
            java.lang.String r0 = ""
        L36:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            return r0
        L3b:
            r3 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C294320BYt.LJFF(int):boolean");
    }

    public static void LIZJ(int i, boolean z, boolean z2, boolean z3) {
        Object obj;
        String str;
        HashMap map = new HashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(C309430Bxq.LJ()), null, map);
        map.put("seat_num", String.valueOf(i));
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_guest", obj);
        if (!z2) {
            str2 = "0";
        }
        map.put("is_first_edit", str2);
        if (z3) {
            str = "administrator";
        } else {
            str = "anchor";
        }
        map.put("user_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_seat_name_setting_click", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJ(int i, String seatName, boolean z, boolean z2) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(seatName, "seatName");
        HashMap map = new HashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(C309430Bxq.LJ()), null, map);
        map.put("seat_name", seatName);
        map.put("seat_num", String.valueOf(i));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_guest", str);
        if (z2) {
            str2 = "administrator";
        } else {
            str2 = "anchor";
        }
        map.put("user_type", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_seat_name_delete", map, IRoom.class, C274780Aj3.class);
    }

    public static void LIZ(String button_type, boolean z, boolean z2, boolean z3, int i) {
        Object obj;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(button_type, "button_type");
        HashMap map = new HashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(C309430Bxq.LJ()), null, map);
        map.put("seat_num", String.valueOf(i));
        String str3 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_guest", obj);
        if (!z2) {
            str3 = "0";
        }
        map.put("is_first_edit", str3);
        map.put("button_type", button_type);
        if (z3) {
            str = "administrator";
        } else {
            str = "anchor";
        }
        map.put("user_type", str);
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 28) {
            str2 = "avatar";
        } else {
            str2 = "classic";
        }
        map.put("play_layout", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_seat_name_edit", map, IRoom.class, C274780Aj3.class);
    }
}
