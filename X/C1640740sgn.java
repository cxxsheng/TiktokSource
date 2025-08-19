package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sgn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640740sgn {
    public static final C1640740sgn LIZ = new C1640740sgn();

    public static void LJIIIIZZ(int i) throws JSONException {
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZJ(i);
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi("ttlive_gift_prop_timeout_report_status", c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    public static void LJIILIIL(int i) throws JSONException {
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZJ(i);
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi("ttlive_gift_send_timeout_report_status", c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    public static void LJI(int i) throws JSONException {
        IRoom room;
        JSONObject jSONObject = new JSONObject();
        LJIJJ(jSONObject, "gift_page_type", Integer.valueOf(i));
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
            String anchorId = room.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            LJIJJ(jSONObject, "anchor_id", anchorId);
            LJIJJ(jSONObject, "room_id", Long.valueOf(room.getId()));
        }
        String strLIZ = C1640780sgr.LIZ("ttlive_gift_panel_red_dot_show");
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZJ(0);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            Object obj = jSONObject.get(next);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            c406200FpX.LIZ(next, obj);
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(strLIZ, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    public final void LJIILL(String str, JSONObject jSONObject) {
        LJIILJJIL(this, C1640780sgr.LIZ(str), jSONObject, 1);
        LJIILJJIL(this, C1640780sgr.LIZIZ(str), jSONObject, 1);
    }

    public final void LJIILLIIL(String str, JSONObject jSONObject) {
        LJIILJJIL(this, C1640780sgr.LIZIZ(str), jSONObject, 1);
        LJIJJ(jSONObject, "duration", 0L);
        LJIILJJIL(this, C1640780sgr.LIZ(str), jSONObject, 1);
    }

    public static void LJFF(int i, long j) {
        String strLIZ = C1640780sgr.LIZ("ttlive_gift_list_status");
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZJ(0);
        new C406200FpX(c1640980shB.LIZ).LIZ("source", Integer.valueOf(i));
        new C406200FpX(c1640980shB.LIZJ).LIZ("duration", Long.valueOf(j));
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(strLIZ, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    public final void LIZ(long j, long j2) {
        IRoom room;
        JSONObject jSONObject = new JSONObject();
        LJIJJ(jSONObject, "gift_id", Long.valueOf(j));
        LJIJJ(jSONObject, "asset_id", Long.valueOf(j2));
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
            LJIJJ(jSONObject, "room_type", Integer.valueOf(room.getOrientation()));
            LJIJJ(jSONObject, "room_id", Long.valueOf(room.getId()));
            String anchorId = room.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            LJIJJ(jSONObject, "anchor_id", anchorId);
        }
        LJIILJJIL(this, C1640780sgr.LIZIZ("ttlive_asset_id_not_found"), jSONObject, 1);
    }

    public final void onAssetMessagePlayEndEvent(EffectMessage effectMessage, String currentUserId) {
        long j;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        Object idString;
        Object idString2;
        String str;
        long jLongValue5;
        Intrinsics.checkNotNullParameter(effectMessage, "effectMessage");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        if (!Boolean.valueOf(effectMessage.f6452O).booleanValue()) {
            return;
        }
        long jLIZIZ = C946800adX.LIZIZ();
        if (((HashMap) effectMessage.B).get(1) != null) {
            Long l = (Long) ((HashMap) effectMessage.B).get(1);
            if (l != null) {
                jLongValue5 = l.longValue();
            } else {
                jLongValue5 = 0;
            }
            j = jLongValue5 - jLIZIZ;
        } else {
            j = 0;
        }
        Long l2 = (Long) ((HashMap) effectMessage.B).get(1);
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        Long l3 = (Long) ((HashMap) effectMessage.B).get(7);
        if (l3 != null) {
            jLongValue2 = l3.longValue();
        } else {
            jLongValue2 = 0;
        }
        long j2 = jLongValue - jLongValue2;
        Long l4 = (Long) ((HashMap) effectMessage.B).get(1);
        if (l4 != null) {
            jLongValue3 = l4.longValue();
        } else {
            jLongValue3 = 0;
        }
        Long l5 = (Long) ((HashMap) effectMessage.B).get(10);
        if (l5 != null) {
            jLongValue4 = l5.longValue();
        } else {
            jLongValue4 = 0;
        }
        long j3 = jLongValue3 - jLongValue4;
        IBaseUser iBaseUser = effectMessage.h;
        if (iBaseUser == null || (idString = iBaseUser.getIdString()) == null) {
            idString = 0L;
        }
        if (Intrinsics.areEqual(currentUserId, idString)) {
            str = "receiver";
        } else {
            IBaseUser iBaseUser2 = effectMessage.i;
            if (iBaseUser2 == null || (idString2 = iBaseUser2.getIdString()) == null) {
                idString2 = 0L;
            }
            if (Intrinsics.areEqual(currentUserId, idString2)) {
                str = "sender";
            } else {
                str = "others";
            }
        }
        C1640980shB c1640980shB = new C1640980shB();
        c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        c406200FpX.LIZ("asset_id", Long.valueOf(effectMessage.b));
        List<Long> list = effectMessage.M;
        Intrinsics.checkNotNullExpressionValue(list, "getRequiredAssetIds(...)");
        c406200FpX.LIZ("required_asset", list);
        c406200FpX.LIZ("all_time", Long.valueOf(j));
        c406200FpX.LIZ("download_time", Long.valueOf(j2));
        c406200FpX.LIZ("wait_time", Long.valueOf(j3));
        String str2 = effectMessage.N;
        Intrinsics.checkNotNullExpressionValue(str2, "getScene(...)");
        c406200FpX.LIZ(Scene.SCENE_SERVICE, str2);
        c406200FpX.LIZ("role", str);
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi("ttlive_gift_asset_message_play", c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
    }

    public static void LJIJJ(JSONObject jSONObject, String key, Object value) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            jSONObject.put(key, value);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.liv552", "safpu", "org/json/JSONException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            C21223317um.LIZJ(4, "LiveGiftMonitor", message, null);
        }
    }

    @JvmStatic
    public static final void LJIIJ(int i, long j, boolean z) throws JSONException {
        String strLIZ = C1640780sgr.LIZ("ttlive_prop_list_status");
        C1640980shB c1640980shB = new C1640980shB();
        new C406200FpX(c1640980shB.LIZ).LIZ("use_uplink", Boolean.valueOf(z));
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZJ(0);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        c406200FpX.LIZ("duration", Long.valueOf(j));
        c406200FpX.LIZ("prop_count", Integer.valueOf(i));
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(strLIZ, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    public final void LJ(int i, int i2, String str) {
        Object anchorId;
        JSONObject jSONObject = new JSONObject();
        LJIJJ(jSONObject, "error_code", Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        LJIJJ(jSONObject, "error_msg", str);
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        IRoom room = null;
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
            LJIJJ(jSONObject, "room_id", Long.valueOf(room.getId()));
            String anchorId2 = room.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId2, "getAnchorId(...)");
            LJIJJ(jSONObject, "anchor_id", anchorId2);
        }
        C1649250suW c1649250suWLIZJ = C1641900sif.LIZJ();
        if ((c1649250suWLIZJ == null || (anchorId = c1649250suWLIZJ.h) == null) && (room == null || (anchorId = room.getAnchorId()) == null)) {
            anchorId = "0";
        }
        LJIJJ(jSONObject, "to_anchor_id", anchorId);
        LJIJJ(jSONObject, "source", Integer.valueOf(i2));
        LJIILLIIL("ttlive_gift_list_status", jSONObject);
    }

    @JvmStatic
    public static final void LJIIIZ(int i, Boolean bool, String str) {
        Object idString;
        IBaseUser iBaseUser;
        IRoom room;
        JSONObject jSONObject = new JSONObject();
        C1640740sgn c1640740sgn = LIZ;
        LJIJJ(jSONObject, "error_code", Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        LJIJJ(jSONObject, "error_msg", str);
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
            LJIJJ(jSONObject, "room_id", Long.valueOf(room.getId()));
            String anchorId = room.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            LJIJJ(jSONObject, "anchor_id", anchorId);
        }
        C1649250suW c1649250suWLIZJ = C1641900sif.LIZJ();
        if (c1649250suWLIZJ == null || (iBaseUser = c1649250suWLIZJ.h) == null || (idString = iBaseUser.getIdString()) == null) {
            idString = 0L;
        }
        LJIJJ(jSONObject, "to_anchor_id", idString);
        LJIJJ(new JSONObject(), "use_uplink", Boolean.valueOf(Intrinsics.areEqual(bool, Boolean.TRUE)));
        c1640740sgn.LJIILLIIL("ttlive_prop_list_status", jSONObject);
    }

    @JvmStatic
    public static final void LIZLLL(long j, List list, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C1640740sgn c1640740sgn = LIZ;
        LJIJJ(jSONObject, "gift_id", Long.valueOf(j));
        if (str == null) {
            str = "";
        }
        LJIJJ(jSONObject, "gift_icon_url", str);
        if (str2 == null) {
            str2 = "";
        }
        LJIJJ(jSONObject, "error_msg", str2);
        LJIJJ(jSONObject, "domain_opt", Integer.valueOf(C21201217rD.LJ().getGiftImageOpt() ? 1 : 0));
        LJIJJ(jSONObject, "domain_check", Integer.valueOf(C1642750sk2.LIZ() ? 1 : 0));
        if (list != null) {
            for (Object obj : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("url_");
                sb.append(0);
                jSONObject.put(StringBuilderCache.release(sb), obj);
            }
        }
        c1640740sgn.LJIILL("ttlive_gift_icon_load_status", jSONObject);
    }

    public static void LJIILJJIL(C1640740sgn c1640740sgn, String str, JSONObject jSONObject, int i) {
        c1640740sgn.getClass();
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZJ(i);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            Object obj = jSONObject.get(next);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            c406200FpX.LIZ(next, obj);
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(str, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    public final void LJIIZILJ(long j, int i, String giftIds, Throwable th) {
        Intrinsics.checkNotNullParameter(giftIds, "giftIds");
        JSONObject jSONObject = new JSONObject();
        LJIJJ(jSONObject, "room_id", Long.valueOf(j));
        LJIJJ(jSONObject, "gift_id", giftIds);
        LJIJJ(jSONObject, "fetch_from", Integer.valueOf(i));
        if (th != null) {
            LJIJJ(jSONObject, "error", String.valueOf(th.getMessage()));
            LJIILJJIL(this, C1640780sgr.LIZIZ("ttlive_gift_detail_status"), jSONObject, 1);
        } else {
            LJIILJJIL(this, C1640780sgr.LIZ("ttlive_gift_detail_status"), jSONObject, 0);
        }
    }

    public final void LJIJ(int i, long j, long j2, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        LJIJJ(jSONObject, "room_id", Long.valueOf(j2));
        LJIJJ(jSONObject, "gift_id", Long.valueOf(j));
        LJIJJ(jSONObject, "action", Integer.valueOf(i));
        if (th != null) {
            LJIJJ(jSONObject, "error", String.valueOf(th.getMessage()));
            LJIILJJIL(this, C1640780sgr.LIZIZ("ttlive_gift_mostly_used_operate_status"), jSONObject, 1);
        } else {
            LJIILJJIL(this, C1640780sgr.LIZ("ttlive_gift_mostly_used_operate_status"), jSONObject, 0);
        }
    }

    public final void LJIJI(int i, long j, Integer num, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        LJIJJ(jSONObject, "room_id", Long.valueOf(j));
        LJIJJ(jSONObject, "sort_strategy", Integer.valueOf(i));
        if (num != null) {
            num.intValue();
            LJIJJ(jSONObject, "new_sort_strategy", num);
        }
        if (th != null) {
            LJIJJ(jSONObject, "error", String.valueOf(th.getMessage()));
            LJIILJJIL(this, C1640780sgr.LIZIZ(" ttlive_gift_mostly_used_pin_status"), jSONObject, 1);
        } else {
            LJIILJJIL(this, C1640780sgr.LIZ(" ttlive_gift_mostly_used_pin_status"), jSONObject, 0);
        }
    }

    public final void LJIIJJI(long j, long j2, Throwable error, IBaseUser toUser) {
        IRoom room;
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        JSONObject jSONObject = new JSONObject();
        LJIJJ(jSONObject, "room_id", Long.valueOf(j2));
        LJIJJ(jSONObject, "gift_id", Long.valueOf(j));
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
            String anchorId = room.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            LJIJJ(jSONObject, "anchor_id", anchorId);
        }
        LJIJJ(jSONObject, "to_anchor_id", toUser.getIdString());
        LJIJJ(jSONObject, "error_code", Integer.valueOf(C21236917wy.LIZ(error)));
        String string = Arrays.toString(error.getStackTrace());
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LJIJJ(jSONObject, "error_msg", string);
        IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(j, null);
        if (iGiftLJIIIIZZ != null) {
            if (C1645240so3.LJ(iGiftLJIIIIZZ)) {
                LJIJJ(jSONObject, "free_display", 1);
            } else {
                LJIJJ(jSONObject, "free_display", 0);
            }
        }
        LJIILLIIL("ttlive_gift_send_status", jSONObject);
    }

    public static void LJIIL(long j, long j2, String str, long j3, IBaseUser toUser) {
        IRoom room;
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        JSONObject jSONObject = new JSONObject();
        LJIJJ(jSONObject, "room_id", Long.valueOf(j2));
        LJIJJ(jSONObject, "gift_id", Long.valueOf(j));
        if (str == null) {
            str = "";
        }
        LJIJJ(jSONObject, "log_id", str);
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
            String anchorId = room.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            LJIJJ(jSONObject, "anchor_id", anchorId);
        }
        LJIJJ(jSONObject, "to_anchor_id", toUser.getIdString());
        IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(j, null);
        if (iGiftLJIIIIZZ != null) {
            if (C1645240so3.LJ(iGiftLJIIIIZZ)) {
                LJIJJ(jSONObject, "free_display", 1);
            } else {
                LJIJJ(jSONObject, "free_display", 0);
            }
        }
        LJIJJ(jSONObject, "duration", Long.valueOf(j3));
        String strLIZ = C1640780sgr.LIZ("ttlive_gift_send_status");
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZJ(0);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            Object obj = jSONObject.get(next);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            c406200FpX.LIZ(next, obj);
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(strLIZ, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    public static void LIZIZ(float f, int i, int i2, long j, long j2, long j3) throws JSONException {
        String strLIZ = C1640780sgr.LIZ("ttlive_gift_asset_download_status");
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZJ(0);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        c406200FpX.LIZ("asset_id", Long.valueOf(j));
        c406200FpX.LIZ("asset_type", Integer.valueOf(i));
        c406200FpX.LIZ("download_total_time", Long.valueOf(j3));
        c406200FpX.LIZ("download_assets_from", Long.valueOf(j2));
        c406200FpX.LIZ("video_asset_type", Integer.valueOf(i2));
        c406200FpX.LIZ("asset_size", Float.valueOf(f));
        c406200FpX.LIZ("predownload_status", Integer.valueOf(((Number) C21201317rE.LJIIIZ.getValue(null, C21201317rE.LIZ[8])).intValue()));
        if (j2 == 1000) {
            c406200FpX.LIZ("free_display", 1);
        } else {
            c406200FpX.LIZ("free_display", 0);
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(strLIZ, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    @JvmStatic
    public static final void LJIJJLI(boolean z, boolean z2, boolean z3, String msg, int i, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        C1640740sgn c1640740sgn = LIZ;
        LJIJJ(jSONObject, "asset_id", Long.valueOf(j));
        LJIJJ(jSONObject, "open_sr", Boolean.valueOf(z));
        LJIJJ(jSONObject, "use_sr", Boolean.valueOf(z2));
        LJIJJ(jSONObject, "msg", msg);
        LJIJJ(jSONObject, "error_code", Integer.valueOf(i));
        if (z3) {
            String strLIZ = C1640780sgr.LIZ("ttlive_gift_open_sr_status");
            C1640980shB c1640980shB = new C1640980shB();
            C1641780siT c1641780siT = c1640980shB.LIZLLL;
            c1641780siT.LIZ(EventModule.LIVE_GIFT);
            c1641780siT.LIZJ(0);
            C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                Object obj = jSONObject.get(next);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                c406200FpX.LIZ(next, obj);
            }
            InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
            C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
            interfaceC1639920sfT.vi(strLIZ, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
            return;
        }
        c1640740sgn.LJIILL("ttlive_gift_open_sr_status", jSONObject);
    }

    public static void LJII(long j, int i, long j2, long j3, int i2, float f, double d, double d2, double d3, boolean z, int i3, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        LJIJJ(jSONObject, "room_id", Long.valueOf(j));
        LJIJJ(jSONObject, "gift_id", Long.valueOf(j2));
        LJIJJ(jSONObject, "is_anchor", Integer.valueOf(i));
        LJIJJ(jSONObject, "asset_id", Long.valueOf(j3));
        LJIJJ(jSONObject, "stay_room_duration", Integer.valueOf(i2));
        LJIJJ(jSONObject, "temperature", Float.valueOf(f));
        LJIJJ(jSONObject, "GPU", Double.valueOf(d2));
        LJIJJ(jSONObject, "CPU", Double.valueOf(d3));
        LJIJJ(jSONObject, "FPS", Double.valueOf(d));
        LJIJJ(jSONObject, "video_asset_type", Integer.valueOf(i3));
        LJIJJ(jSONObject, "enable_sr", Boolean.valueOf(z2));
        if (z) {
            C1640980shB c1640980shB = new C1640980shB();
            C1641780siT c1641780siT = c1640980shB.LIZLLL;
            c1641780siT.LIZ(EventModule.LIVE_GIFT);
            c1641780siT.LIZJ(0);
            C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                Object obj = jSONObject.get(next);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                c406200FpX.LIZ(next, obj);
            }
            InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
            C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
            interfaceC1639920sfT.vi("ttlive_gift_effect_play_perf_status_post", c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
            return;
        }
        C1640980shB c1640980shB2 = new C1640980shB();
        C1641780siT c1641780siT3 = c1640980shB2.LIZLLL;
        c1641780siT3.LIZ(EventModule.LIVE_GIFT);
        c1641780siT3.LIZJ(0);
        C406200FpX c406200FpX2 = new C406200FpX(c1640980shB2.LIZJ);
        Iterator<String> itKeys2 = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
        while (itKeys2.hasNext()) {
            String next2 = itKeys2.next();
            Intrinsics.checkNotNull(next2);
            Object obj2 = jSONObject.get(next2);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            c406200FpX2.LIZ(next2, obj2);
        }
        InterfaceC1639920sfT interfaceC1639920sfT2 = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT4 = c1640980shB2.LIZLLL;
        interfaceC1639920sfT2.vi("ttlive_gift_effect_play_perf_status_during", c1641780siT4.LIZLLL, c1640980shB2.LIZ, c1640980shB2.LIZIZ, c1640980shB2.LIZJ, c1641780siT4.LIZJ);
    }

    public static void LIZJ(boolean z, long j, String str, int i, String str2, int i2, String str3, String str4, Map map, Map map2, boolean z2, boolean z3, boolean z4) {
        String str5;
        Object obj;
        Object obj2;
        String str6 = str2;
        String str7 = str;
        boolean z5 = C1641790siU.LIZ;
        if (map2 == null) {
            map2 = MapsKt__MapsKt.emptyMap();
        }
        C1641790siU.LJFF(map2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String str8 = "";
        if (str7 == null) {
            str7 = "";
        }
        linkedHashMap.put("url", str7);
        if (str6 == null) {
            str6 = "";
        }
        linkedHashMap.put("error_msg", str6);
        linkedHashMap.put("asset_show_extra", Integer.valueOf(i2));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("error_code", Integer.valueOf(i));
        if (str3 == null) {
            str5 = "";
        } else {
            str5 = str3;
        }
        linkedHashMap2.put("gift_player_type", str5);
        String str9 = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap2.put("is_anchor", obj);
        if (!z3) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap2.put("is_gift_receiver", obj2);
        if (!z4) {
            str9 = "0";
        }
        linkedHashMap2.put("is_gift_sender", str9);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("asset_id", Long.valueOf(j));
        if (str4 != null) {
            str8 = str4;
        }
        linkedHashMap3.put("log_id", str8);
        if (TextUtils.equals("TTGiftPlayerImpl", str3) || TextUtils.equals("TTEnginePlayerImpl", str3)) {
            linkedHashMap3.put("gift_ttplayer_hardcore", Integer.valueOf(C1640800sgt.LJI()));
        }
        String strLIZ = C1640780sgr.LIZ("ttlive_gift_asset_show_status");
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        if (z) {
            c1641780siT.LIZJ(0);
        } else {
            c1641780siT.LIZJ(1);
        }
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            c406200FpX.LIZ((String) entry2.getKey(), entry2.getValue());
        }
        C406200FpX c406200FpX2 = new C406200FpX(c1640980shB.LIZIZ);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            c406200FpX2.LIZ((String) entry3.getKey(), entry3.getValue());
        }
        C406200FpX c406200FpX3 = new C406200FpX(c1640980shB.LIZJ);
        for (Map.Entry entry4 : linkedHashMap.entrySet()) {
            c406200FpX3.LIZ((String) entry4.getKey(), entry4.getValue());
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(strLIZ, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
        if (!z) {
            String strLIZIZ = C1640780sgr.LIZIZ("ttlive_gift_asset_show_status");
            C1640980shB c1640980shB2 = new C1640980shB();
            C1641780siT c1641780siT3 = c1640980shB2.LIZLLL;
            c1641780siT3.LIZ(EventModule.LIVE_GIFT);
            c1641780siT3.LIZJ(1);
            C406200FpX c406200FpX4 = new C406200FpX(c1640980shB2.LIZ);
            for (Map.Entry entry5 : linkedHashMap2.entrySet()) {
                c406200FpX4.LIZ((String) entry5.getKey(), entry5.getValue());
            }
            C406200FpX c406200FpX5 = new C406200FpX(c1640980shB2.LIZIZ);
            for (Map.Entry entry6 : linkedHashMap3.entrySet()) {
                c406200FpX5.LIZ((String) entry6.getKey(), entry6.getValue());
            }
            C406200FpX c406200FpX6 = new C406200FpX(c1640980shB2.LIZJ);
            for (Map.Entry entry7 : linkedHashMap.entrySet()) {
                c406200FpX6.LIZ((String) entry7.getKey(), entry7.getValue());
            }
            InterfaceC1639920sfT interfaceC1639920sfT2 = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
            C1641780siT c1641780siT4 = c1640980shB2.LIZLLL;
            interfaceC1639920sfT2.vi(strLIZIZ, c1641780siT4.LIZLLL, c1640980shB2.LIZ, c1640980shB2.LIZIZ, c1640980shB2.LIZJ, c1641780siT4.LIZJ);
        }
    }
}
