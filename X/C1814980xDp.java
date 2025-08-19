package X;

import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814980xDp {
    public static final C1814980xDp LIZ = new C1814980xDp();

    public static void LIZJ(XrRoomInfo xrRoomInfo) {
        String roomId;
        String str;
        Object obj;
        ItemSharingParam itemSharingParam;
        ServerRoom serverRoom;
        String str2 = C1817500xHt.LIZ;
        String strValueOf = String.valueOf(XrUserManager.LIZJ());
        Long sharing_user = null;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        if (xrRoomInfo != null) {
            str = "call";
        } else {
            str = "chat_room";
        }
        XrFeedShareSceneManager.a.getClass();
        String str3 = "anchor";
        if (XrFeedShareSceneManager.LJIL()) {
            obj = "anchor";
        } else {
            obj = "guest";
        }
        if (!XrFeedShareSceneManager.LJIL()) {
            str3 = "guest";
        }
        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
            sharing_user = itemSharingParam.getSharing_user();
        }
        String strValueOf2 = String.valueOf(sharing_user);
        JSONObject jSONObject = new JSONObject();
        if (strValueOf != null) {
            try {
                jSONObject.put("anchor_id", strValueOf);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplinppanse", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (roomId != null) {
            jSONObject.put("room_id", roomId);
        }
        jSONObject.put("function_type", "co_play_watch");
        jSONObject.put("privacy_status", "call");
        jSONObject.put("enter_method", "live_cover");
        jSONObject.put("action_type", "click");
        jSONObject.put("enter_from_merge", str);
        jSONObject.put("user_type", str3);
        jSONObject.put("user_id", strValueOf2);
        jSONObject.put("co_play_user_type", obj);
        C1817500xHt.LJJIIZI("livesdk_co_play_comment_input_panel_show", jSONObject);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(41:0|2|(1:100)(2:6|(1:8)(0))|9|(1:99)(1:13)|14|(1:16)(1:(1:98)(2:85|(2:93|(0)(1:97))(2:87|(1:(0)(0))(1:91))))|17|(1:83)(2:19|(2:80|(1:82)(0))(1:23))|24|(1:79)(1:28)|29|(1:31)(1:78)|32|(1:34)(1:77)|(1:76)|(2:75|(2:48|(1:50)(1:70))(0))(2:41|(4:72|(3:74|48|(0)(0))|75|(0)(0))(3:43|(2:(0)|75)|(0)(0)))|51|(22:66|(1:68)|69|63|(2:140|101)|(1:103)|(1:105)|(1:107)|108|(1:110)|111|(1:113)|(1:115)|(1:117)|138|(4:121|142|122|125)|126|(1:128)|129|(1:131)|136|137)(1:57)|58|(1:69)(1:62)|63|(0)|(0)|(0)|(0)|108|(0)|111|(0)|(0)|(0)|138|(5:119|121|142|122|125)|126|(0)|129|(0)|136|137|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x01d6, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0135 A[Catch: JSONException -> 0x01d8, TryCatch #1 {JSONException -> 0x01d8, blocks: (B:103:0x0135, B:105:0x013c, B:107:0x0143, B:108:0x0148, B:110:0x014f, B:111:0x0158, B:113:0x0169, B:115:0x0170, B:117:0x0177, B:119:0x0182, B:121:0x018c, B:101:0x012e), top: B:140:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013c A[Catch: JSONException -> 0x01d8, TryCatch #1 {JSONException -> 0x01d8, blocks: (B:103:0x0135, B:105:0x013c, B:107:0x0143, B:108:0x0148, B:110:0x014f, B:111:0x0158, B:113:0x0169, B:115:0x0170, B:117:0x0177, B:119:0x0182, B:121:0x018c, B:101:0x012e), top: B:140:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0143 A[Catch: JSONException -> 0x01d8, TryCatch #1 {JSONException -> 0x01d8, blocks: (B:103:0x0135, B:105:0x013c, B:107:0x0143, B:108:0x0148, B:110:0x014f, B:111:0x0158, B:113:0x0169, B:115:0x0170, B:117:0x0177, B:119:0x0182, B:121:0x018c, B:101:0x012e), top: B:140:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014f A[Catch: JSONException -> 0x01d8, TryCatch #1 {JSONException -> 0x01d8, blocks: (B:103:0x0135, B:105:0x013c, B:107:0x0143, B:108:0x0148, B:110:0x014f, B:111:0x0158, B:113:0x0169, B:115:0x0170, B:117:0x0177, B:119:0x0182, B:121:0x018c, B:101:0x012e), top: B:140:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0169 A[Catch: JSONException -> 0x01d8, TryCatch #1 {JSONException -> 0x01d8, blocks: (B:103:0x0135, B:105:0x013c, B:107:0x0143, B:108:0x0148, B:110:0x014f, B:111:0x0158, B:113:0x0169, B:115:0x0170, B:117:0x0177, B:119:0x0182, B:121:0x018c, B:101:0x012e), top: B:140:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0170 A[Catch: JSONException -> 0x01d8, TryCatch #1 {JSONException -> 0x01d8, blocks: (B:103:0x0135, B:105:0x013c, B:107:0x0143, B:108:0x0148, B:110:0x014f, B:111:0x0158, B:113:0x0169, B:115:0x0170, B:117:0x0177, B:119:0x0182, B:121:0x018c, B:101:0x012e), top: B:140:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0177 A[Catch: JSONException -> 0x01d8, TryCatch #1 {JSONException -> 0x01d8, blocks: (B:103:0x0135, B:105:0x013c, B:107:0x0143, B:108:0x0148, B:110:0x014f, B:111:0x0158, B:113:0x0169, B:115:0x0170, B:117:0x0177, B:119:0x0182, B:121:0x018c, B:101:0x012e), top: B:140:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c1 A[Catch: JSONException -> 0x01d6, TryCatch #0 {JSONException -> 0x01d6, blocks: (B:125:0x01b0, B:124:0x01ab, B:126:0x01b9, B:128:0x01c1, B:129:0x01c8, B:131:0x01ce, B:122:0x0191), top: B:138:0x0180, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ce A[Catch: JSONException -> 0x01d6, TRY_LEAVE, TryCatch #0 {JSONException -> 0x01d6, blocks: (B:125:0x01b0, B:124:0x01ab, B:126:0x01b9, B:128:0x01c1, B:129:0x01c8, B:131:0x01ce, B:122:0x0191), top: B:138:0x0180, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f A[PHI: r7
      0x008f: PHI (r7v5 java.lang.String) = (r7v6 java.lang.String), (r7v7 java.lang.String) binds: [B:47:0x008d, B:74:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00db A[PHI: r7
      0x00db: PHI (r7v2 java.lang.String) = (r7v5 java.lang.String), (r7v6 java.lang.String) binds: [B:49:0x0091, B:47:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.android.xr.group.room.XrRoomInfo r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1814980xDp.LIZLLL(com.bytedance.android.xr.group.room.XrRoomInfo):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(47:0|2|(1:38)(1:6)|7|(42:34|(0)(1:37)|15|(1:17)(1:33)|(1:19)(1:32)|20|(1:22)(1:31)|(1:30)(1:26)|27|(2:133|39)|(1:41)|42|(1:44)|135|45|(2:131|47)|54|(1:109)(1:58)|(1:108)(1:62)|63|(1:65)(1:(1:107))|(1:101)(1:69)|(22:98|(1:100)|75|(1:77)(1:97)|(17:93|(0)(1:96)|86|(1:88)(1:92)|89|(2:129|110)|(1:112)|113|(1:115)|116|(1:118)|119|(1:121)|122|(1:124)|127|128)(1:81)|82|(0)|86|(0)(0)|89|(0)|(0)|113|(0)|116|(0)|119|(0)|122|(0)|127|128)(1:73)|74|75|(0)(0)|(3:79|93|(0)(2:82|(2:84|96)(0)))(0)|86|(0)(0)|89|(0)|(0)|113|(0)|116|(0)|119|(0)|122|(0)|127|128)(1:11)|12|(1:14)(0)|15|(0)(0)|(0)(0)|20|(0)(0)|(2:24|30)(0)|27|(0)|(0)|42|(0)|135|45|(0)|54|(2:56|109)(0)|(2:60|108)(0)|63|(0)(0)|(2:67|101)(0)|(3:71|98|(1:74)(0))(0)|75|(0)(0)|(0)(0)|86|(0)(0)|89|(0)|(0)|113|(0)|116|(0)|119|(0)|122|(0)|127|128|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00bf, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0175 A[Catch: JSONException -> 0x01ba, TryCatch #0 {JSONException -> 0x01ba, blocks: (B:112:0x0175, B:113:0x0178, B:115:0x017d, B:116:0x0180, B:118:0x018a, B:119:0x0191, B:121:0x019a, B:122:0x019f, B:124:0x01b4, B:110:0x0170), top: B:129:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x017d A[Catch: JSONException -> 0x01ba, TryCatch #0 {JSONException -> 0x01ba, blocks: (B:112:0x0175, B:113:0x0178, B:115:0x017d, B:116:0x0180, B:118:0x018a, B:119:0x0191, B:121:0x019a, B:122:0x019f, B:124:0x01b4, B:110:0x0170), top: B:129:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x018a A[Catch: JSONException -> 0x01ba, TryCatch #0 {JSONException -> 0x01ba, blocks: (B:112:0x0175, B:113:0x0178, B:115:0x017d, B:116:0x0180, B:118:0x018a, B:119:0x0191, B:121:0x019a, B:122:0x019f, B:124:0x01b4, B:110:0x0170), top: B:129:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x019a A[Catch: JSONException -> 0x01ba, TryCatch #0 {JSONException -> 0x01ba, blocks: (B:112:0x0175, B:113:0x0178, B:115:0x017d, B:116:0x0180, B:118:0x018a, B:119:0x0191, B:121:0x019a, B:122:0x019f, B:124:0x01b4, B:110:0x0170), top: B:129:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b4 A[Catch: JSONException -> 0x01ba, TRY_LEAVE, TryCatch #0 {JSONException -> 0x01ba, blocks: (B:112:0x0175, B:113:0x0178, B:115:0x017d, B:116:0x0180, B:118:0x018a, B:119:0x0191, B:121:0x019a, B:122:0x019f, B:124:0x01b4, B:110:0x0170), top: B:129:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0170 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a A[PHI: r5
      0x008a: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v9 java.lang.String) binds: [B:35:0x0087, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094 A[Catch: JSONException -> 0x00bd, TryCatch #2 {JSONException -> 0x00bd, blocks: (B:41:0x0094, B:42:0x0097, B:44:0x00a7, B:39:0x008f), top: B:133:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a7 A[Catch: JSONException -> 0x00bd, TRY_LEAVE, TryCatch #2 {JSONException -> 0x00bd, blocks: (B:41:0x0094, B:42:0x0097, B:44:0x00a7, B:39:0x008f), top: B:133:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x014f A[PHI: r4
      0x014f: PHI (r4v4 java.lang.String) = (r4v3 java.lang.String), (r4v7 java.lang.String), (r4v7 java.lang.String) binds: [B:94:0x014c, B:83:0x0121, B:85:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.bytedance.android.xr.group.room.XrRoomInfo r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1814980xDp.LJFF(com.bytedance.android.xr.group.room.XrRoomInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01d2 A[Catch: JSONException -> 0x020c, TryCatch #2 {JSONException -> 0x020c, blocks: (B:121:0x01d2, B:123:0x01d7, B:125:0x01dc, B:126:0x01df, B:128:0x01e6, B:129:0x01eb, B:131:0x01f7, B:132:0x0200, B:134:0x0206, B:119:0x01cb), top: B:143:0x01cb }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01d7 A[Catch: JSONException -> 0x020c, TryCatch #2 {JSONException -> 0x020c, blocks: (B:121:0x01d2, B:123:0x01d7, B:125:0x01dc, B:126:0x01df, B:128:0x01e6, B:129:0x01eb, B:131:0x01f7, B:132:0x0200, B:134:0x0206, B:119:0x01cb), top: B:143:0x01cb }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01dc A[Catch: JSONException -> 0x020c, TryCatch #2 {JSONException -> 0x020c, blocks: (B:121:0x01d2, B:123:0x01d7, B:125:0x01dc, B:126:0x01df, B:128:0x01e6, B:129:0x01eb, B:131:0x01f7, B:132:0x0200, B:134:0x0206, B:119:0x01cb), top: B:143:0x01cb }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e6 A[Catch: JSONException -> 0x020c, TryCatch #2 {JSONException -> 0x020c, blocks: (B:121:0x01d2, B:123:0x01d7, B:125:0x01dc, B:126:0x01df, B:128:0x01e6, B:129:0x01eb, B:131:0x01f7, B:132:0x0200, B:134:0x0206, B:119:0x01cb), top: B:143:0x01cb }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01f7 A[Catch: JSONException -> 0x020c, TryCatch #2 {JSONException -> 0x020c, blocks: (B:121:0x01d2, B:123:0x01d7, B:125:0x01dc, B:126:0x01df, B:128:0x01e6, B:129:0x01eb, B:131:0x01f7, B:132:0x0200, B:134:0x0206, B:119:0x01cb), top: B:143:0x01cb }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0206 A[Catch: JSONException -> 0x020c, TRY_LEAVE, TryCatch #2 {JSONException -> 0x020c, blocks: (B:121:0x01d2, B:123:0x01d7, B:125:0x01dc, B:126:0x01df, B:128:0x01e6, B:129:0x01eb, B:131:0x01f7, B:132:0x0200, B:134:0x0206, B:119:0x01cb), top: B:143:0x01cb }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.bytedance.android.xr.group.room.XrRoomInfo r29) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1814980xDp.LJ(com.bytedance.android.xr.group.room.XrRoomInfo):void");
    }

    public static void LJIIIIZZ(XrRoomInfo xrRoomInfo, String effectId, String str, boolean z) throws JSONException {
        boolean z2;
        Object obj;
        String roomId;
        String str2;
        ServerRoom serverRoom;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        String str3 = C1817500xHt.LIZ;
        if (xrRoomInfo != null && xrRoomInfo.LJJIIZI()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str4 = "0";
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        if (xrRoomInfo != null && xrRoomInfo.LJJIIZ()) {
            str4 = ProfileManager.VERSION;
        }
        if (str == null) {
            str = "";
        }
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        if (z) {
            str2 = "not_self";
        } else {
            str2 = "self";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (Intrinsics.areEqual(str, "Search")) {
                str = "搜索";
            }
            jSONObject.put("effect_id", effectId);
            jSONObject.put("tab_name", str);
            jSONObject.put("is_answer", obj);
            jSONObject.put("is_host", str4);
            if (roomId != null) {
                jSONObject.put("room_id", roomId);
            }
            jSONObject.put("to_who", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lvicaldowefe", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1817500xHt.LJJIIZI("video_call_download_effect", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C1814980xDp r9, com.bytedance.android.xr.group.room.XrRoomInfo r10, java.lang.String r11, boolean r12, java.lang.String r13) {
        /*
            r4 = r13
            r8 = 0
            r9.getClass()
            java.lang.String r0 = "effectId"
            r3 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = X.C1817500xHt.LIZ
            r2 = 1
            if (r10 == 0) goto L64
            boolean r0 = r10.LJJIIZI()
            if (r0 != r2) goto L64
            r0 = 1
        L17:
            java.lang.String r7 = "1"
            java.lang.String r1 = "0"
            if (r0 == 0) goto L62
            r6 = r7
        L1e:
            if (r10 == 0) goto L60
            boolean r0 = r10.LJJIIZ()
            if (r0 != r2) goto L60
        L26:
            if (r4 != 0) goto L2a
            java.lang.String r4 = ""
        L2a:
            if (r10 == 0) goto L5e
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r10.LIZJ
            if (r0 == 0) goto L5e
            java.lang.String r5 = r0.getRoomId()
        L34:
            if (r10 == 0) goto L5b
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r10.LIZJ
            if (r0 == 0) goto L5b
            java.lang.Integer r2 = r0.getCallType()
            com.bytedance.android.xr.xrsdk_api.model.CallType r0 = com.bytedance.android.xr.xrsdk_api.model.CallType.Call_TYPE_1V1
            int r1 = r0.getValue()
            if (r2 == 0) goto L5b
            int r0 = r2.intValue()
            if (r0 != r1) goto L5b
            java.lang.String r9 = "personal"
        L4e:
            if (r12 == 0) goto L58
            java.lang.String r10 = "not_self"
        L52:
            r11 = 512(0x200, float:7.175E-43)
            X.C1817500xHt.LJIJJLI(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        L58:
            java.lang.String r10 = "self"
            goto L52
        L5b:
            java.lang.String r9 = "group"
            goto L4e
        L5e:
            r5 = 0
            goto L34
        L60:
            r7 = r1
            goto L26
        L62:
            r6 = r1
            goto L1e
        L64:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1814980xDp.LJI(X.0xDp, com.bytedance.android.xr.group.room.XrRoomInfo, java.lang.String, boolean, java.lang.String):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:0|2|(1:42)(1:6)|7|(1:9)(1:41)|(1:13)|14|(1:18)|(1:20)|21|(12:37|(0)(1:40)|(1:34)(1:36)|35|54|43|(1:45)|46|(1:48)|49|52|53)(1:25)|26|(2:28|(0)(1:32))(0)|(0)(0)|35|54|43|(0)|46|(0)|49|52|53) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a2, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a3, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.b.a.x.bu.ev.xr", "lvicalclefsue", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0061 A[PHI: r3
      0x0061: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String), (r3v4 java.lang.String), (r3v4 java.lang.String) binds: [B:38:0x005e, B:27:0x0038, B:29:0x0044, B:31:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:43:0x0068, B:46:0x0077, B:48:0x0092, B:49:0x0097), top: B:54:0x0068 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(X.C1814980xDp r9, com.bytedance.android.xr.group.room.XrRoomInfo r10, X.C1823080xQt r11, boolean r12, java.lang.String r13) throws org.json.JSONException {
        /*
            r9.getClass()
            java.lang.String r0 = X.C1817500xHt.LIZ
            r1 = 1
            if (r10 == 0) goto L66
            boolean r0 = r10.LJJIIZI()
            if (r0 != r1) goto L66
            r0 = 1
        Lf:
            java.lang.String r7 = "0"
            java.lang.String r4 = "1"
            if (r0 == 0) goto L64
            r8 = r4
        L16:
            if (r10 == 0) goto L1f
            boolean r0 = r10.LJJIIZ()
            if (r0 != r1) goto L1f
            r7 = r4
        L1f:
            java.lang.String r0 = ""
            if (r11 == 0) goto L27
            java.lang.String r9 = r11.LIZ
            if (r9 != 0) goto L28
        L27:
            r9 = r0
        L28:
            if (r13 != 0) goto L2b
            r13 = r0
        L2b:
            r6 = 0
            if (r10 == 0) goto L5d
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r10.LIZJ
            if (r0 == 0) goto L5d
            java.lang.String r3 = r0.getRoomId()
        L36:
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r10.LIZJ
            if (r0 == 0) goto L61
            java.lang.Integer r2 = r0.getCallType()
            com.bytedance.android.xr.xrsdk_api.model.CallType r0 = com.bytedance.android.xr.xrsdk_api.model.CallType.Call_TYPE_1V1
            int r1 = r0.getValue()
            if (r2 == 0) goto L61
            int r0 = r2.intValue()
            if (r0 != r1) goto L61
            java.lang.String r2 = "personal"
        L4e:
            if (r12 == 0) goto L5a
            java.lang.String r1 = "not_self"
        L52:
            java.lang.String r10 = "calling_page"
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            goto L68
        L5a:
            java.lang.String r1 = "self"
            goto L52
        L5d:
            r3 = r6
            if (r10 == 0) goto L61
            goto L36
        L61:
            java.lang.String r2 = "group"
            goto L4e
        L64:
            r8 = r7
            goto L16
        L66:
            r0 = 0
            goto Lf
        L68:
            java.lang.String r0 = "enter_from"
            r5.put(r0, r10)     // Catch: org.json.JSONException -> La2
            java.lang.String r0 = "Search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)     // Catch: org.json.JSONException -> La2
            if (r0 == 0) goto L77
            java.lang.String r13 = "搜索"
        L77:
            java.lang.String r0 = "tab_name"
            r5.put(r0, r13)     // Catch: org.json.JSONException -> La2
            java.lang.String r0 = "effect_id"
            r5.put(r0, r9)     // Catch: org.json.JSONException -> La2
            java.lang.String r0 = "is_answer"
            r5.put(r0, r8)     // Catch: org.json.JSONException -> La2
            java.lang.String r0 = "is_host"
            r5.put(r0, r7)     // Catch: org.json.JSONException -> La2
            java.lang.String r0 = "screen_layout"
            r5.put(r0, r6)     // Catch: org.json.JSONException -> La2
            if (r3 == 0) goto L97
            java.lang.String r0 = "room_id"
            r5.put(r0, r3)     // Catch: org.json.JSONException -> La2
        L97:
            java.lang.String r0 = "chat_type"
            r5.put(r0, r2)     // Catch: org.json.JSONException -> La2
            java.lang.String r0 = "to_who"
            r5.put(r0, r1)     // Catch: org.json.JSONException -> La2
            goto Lac
        La2:
            r3 = move-exception
            java.lang.String r2 = "c.b.a.x.bu.ev.xr"
            java.lang.String r1 = "lvicalclefsue"
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r4)
        Lac:
            java.lang.String r0 = "video_call_click_effect_success"
            X.C1817500xHt.LJJIIZI(r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1814980xDp.LJII(X.0xDp, com.bytedance.android.xr.group.room.XrRoomInfo, X.0xQt, boolean, java.lang.String):void");
    }

    public static void LIZIZ(C1814980xDp c1814980xDp, String enterFrom, String roomId, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        c1814980xDp.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        String str4 = C1817500xHt.LIZ;
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        String strLIZJ = XrRtcMonitorHelper.LIZJ();
        try {
            jSONObject.put("enter_from", enterFrom);
            jSONObject.put("room_id", roomId);
            if (str != null) {
                jSONObject.put("scene_type", str);
            }
            jSONObject.put("chat_type", str2);
            jSONObject.put("media_type", str3);
            if (strLIZJ != null) {
                jSONObject.put("event_page", strLIZJ);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lvicalrec1cale", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1817500xHt.LJJIIZI("video_call_receive_call", jSONObject);
    }

    public static void LIZ(C1814980xDp c1814980xDp, final XrRoomInfo roomInfo, final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String enterFrom, final Long l, final String roomId, final String str7, final String str8, final String str9, final String str10, final String str11, final int i2, final int i3, final long j, final String str12, final String str13, final String str14, final int i4, final JSONObject params) {
        c1814980xDp.getClass();
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(params, "params");
        ThreadExtensionKt.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.xr.business.event.XrEventHelperCompat$logCallEndEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x00bc A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x00c3 A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00ca A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00d1 A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00d8 A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00df A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:42:0x0107 A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:44:0x0110 A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:46:0x0119 A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0122 A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0139 A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0149 A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0152 A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:58:0x015b A[Catch: JSONException -> 0x019d, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            /* JADX WARN: Removed duplicated region for block: B:62:0x017a A[Catch: JSONException -> 0x019d, LOOP:1: B:60:0x0174->B:62:0x017a, LOOP_END, TryCatch #1 {JSONException -> 0x019d, blocks: (B:22:0x00a8, B:24:0x00bc, B:26:0x00c3, B:28:0x00ca, B:30:0x00d1, B:32:0x00d8, B:34:0x00df, B:35:0x00e4, B:37:0x00eb, B:39:0x00f5, B:40:0x00fe, B:42:0x0107, B:44:0x0110, B:46:0x0119, B:48:0x0122, B:49:0x0129, B:51:0x0139, B:52:0x0140, B:54:0x0149, B:56:0x0152, B:58:0x015b, B:59:0x0164, B:60:0x0174, B:62:0x017a, B:63:0x018e), top: B:70:0x00a8 }] */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 427
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.event.XrEventHelperCompat$logCallEndEvent$1.invoke():java.lang.Object");
            }
        });
    }
}
