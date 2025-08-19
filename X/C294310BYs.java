package X;

import android.text.TextUtils;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294310BYs {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(boolean z) {
        String str;
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else if (z) {
            str = "link_user";
        } else {
            str = "audience";
        }
        return TuplesKt.to("user_type", str);
    }

    public static void LIZJ(String inviteeId) {
        Intrinsics.checkNotNullParameter(inviteeId, "inviteeId");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("live_type", "voice_live"), LIZ(true), TuplesKt.to("invitee_id", inviteeId));
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, mapMutableMapOf);
        TalkRoomLogUtils.LLFF(mapMutableMapOf);
        LJFF("anchor_audience_connection_mutual_online_info_show", mapMutableMapOf, new Object[0]);
    }

    public static void LJFF(String str, Map map, Object... objArr) {
        boolean z = C0BST.LIZ;
        MiddlewareLiveLogger.inst().sendLog(str, map, IRoom.class, C274780Aj3.class, objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(int r9, boolean r10, boolean r11) {
        /*
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r5 = r0.getLinkUserInfoCenter()
            com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2 r5 = (com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2) r5
            r8 = 1
            r4 = 0
            r7 = 0
            if (r5 == 0) goto L39
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r0 = r5.g
            if (r0 == 0) goto L39
            java.util.Iterator r6 = r0.iterator()
        L1b:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lc2
            java.lang.Object r3 = r6.next()
            r0 = r3
            com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem r0 = (com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem) r0
            long r1 = r0.getPosition()
            int r0 = (int) r1
            if (r0 != r9) goto L1b
        L2f:
            com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem r3 = (com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem) r3
            if (r3 == 0) goto L39
            java.lang.String r3 = r3.getActiveName()
            if (r3 != 0) goto L3b
        L39:
            java.lang.String r3 = ""
        L3b:
            r0 = 6
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "live_type"
            java.lang.String r0 = "voice_live"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r4] = r0
            kotlin.Pair r0 = LIZ(r10)
            r2[r8] = r0
            java.lang.String r1 = "icon_type"
            java.lang.String r0 = "empty"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 2
            r2[r0] = r1
            if (r11 == 0) goto Lbf
            java.lang.String r1 = "on"
        L5d:
            java.lang.String r0 = "is_guide_on"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r2[r0] = r1
            if (r5 == 0) goto L70
            int r0 = r5.LJI()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        L70:
            java.lang.String r1 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "seat_num"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 4
            r2[r0] = r1
            java.lang.String r0 = "seat_name"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
            r0 = 5
            r2[r0] = r1
            java.util.Map r3 = kotlin.collections.MapsKt.mutableMapOf(r2)
            int r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJIILL()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 0
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJLIIL(r1, r0, r3)
            java.lang.Integer r2 = X.C309430Bxq.LJI()
            java.util.List r1 = X.C309430Bxq.LIZJ()
            X.0BzK r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LIZJ
            int r0 = r0.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = X.C297540Bef.LJII(r2, r0, r1)
            if (r1 == 0) goto Lb1
            java.lang.String r0 = "layout_type"
            r3.put(r0, r1)
        Lb1:
            r0 = -1
            if (r9 == r0) goto Lb7
            X.C295180Bar.LJJIIJZLJL(r9, r3)
        Lb7:
            java.lang.String r1 = "anchor_audience_connection_empty_seat_click"
            java.lang.Object[] r0 = new java.lang.Object[r4]
            LJFF(r1, r3, r0)
            return
        Lbf:
            java.lang.String r1 = "off"
            goto L5d
        Lc2:
            r3 = r7
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C294310BYs.LIZIZ(int, boolean, boolean):void");
    }

    public static void LIZLLL(boolean z, String inviteeId, boolean z2, String str, boolean z3, String str2, IMessageBoardInfo iMessageBoardInfo) {
        String str3;
        String str4;
        String str5;
        Object obj;
        String strValueOf;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(inviteeId, "inviteeId");
        HashMap map = new HashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
        if (z) {
            str3 = "voice_live";
        } else {
            str3 = "video_live";
        }
        map.put("live_type", str3);
        if (z2) {
            str4 = "online";
        } else {
            str4 = BuiltinFetcher.BUILTIN_DIR;
        }
        map.put("online_status", str4);
        map.put("enter_from", "live_detail");
        map.put("request_page", str);
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str5 = "anchor";
        } else if (C309430Bxq.LJJJJLI()) {
            str5 = "admin";
        } else {
            str5 = "link_user";
        }
        map.put("user_type", str5);
        inviteeId.toString();
        map.put("invitee_id", inviteeId);
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        String str6 = ProfileManager.VERSION;
        if (!zIsEmpty) {
            map.put("is_task", ProfileManager.VERSION);
            Intrinsics.checkNotNull(str2);
            map.put("activity_name", str2);
        }
        TalkRoomLogUtils.LLFF(map);
        if (!z3) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("if_invitee_subscribe", obj);
        boolean z4 = true;
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJFF() != 1) {
            z4 = false;
        }
        String strLJJJJZI = "";
        if (!z4) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().LJJJJLL());
        }
        map.put("pk_id", strValueOf);
        if (!z4) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_in_pk", obj2);
        if (iMessageBoardInfo != null) {
            map.put("message_text", iMessageBoardInfo.getMsgBoardContent());
            map.put("gift_id", String.valueOf(iMessageBoardInfo.getGiftId()));
            map.put("gift_money", String.valueOf(iMessageBoardInfo.getGiftMoney()));
        }
        if (C309430Bxq.LJJJJLI()) {
            strLJJJJZI = C309430Bxq.LJJJJZI();
            strLJJJJZI.toString();
        }
        map.put("admin_id", strLJJJJZI);
        if (!C309430Bxq.LJJJJLI()) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        map.put("is_admin", obj3);
        if (!C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
            str6 = "0";
        }
        map.put("is_invite_only", str6);
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            map.put("function_type2", "new_audience");
        }
        LJFF("livesdk_anchor_friend_connection_invite", map, new Object[0]);
    }
}
