package X;

import com.GlobalProxyLancet;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrApiUtilsKt;
import com.bytedance.android.xrsdk.api.host.applog.IXQAppLogApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820650xMy {
    public static final C1820650xMy LIZ = new C1820650xMy();
    public static final List<InterfaceC1818630xJi> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1818630xJi() { // from class: X.0xMx
        /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00a5  */
        @Override // X.InterfaceC1818630xJi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(java.lang.String r11, org.json.JSONObject r12, com.bytedance.android.xr.group.room.XrRoomInfo r13) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 422
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1820640xMx.LIZ(java.lang.String, org.json.JSONObject, com.bytedance.android.xr.group.room.XrRoomInfo):void");
        }
    });

    public static void LIZLLL(String str) throws JSONException {
        C1820650xMy c1820650xMy = LIZ;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.mon.xre", "lgapagen", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        LJFF(c1820650xMy, "livesdk_co_game_page_enter", jSONObject, jSONObject2);
    }

    public static void LIZIZ(String str, String str2) throws JSONException {
        C1820650xMy c1820650xMy = LIZ;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.mon.xre", "lcgapags", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str2 != null) {
            jSONObject.put("from_method", str2);
        }
        LJFF(c1820650xMy, "rtv_effect_game_dev_page_show", jSONObject, jSONObject2);
    }

    public static void LJ(String str, String str2) throws JSONException {
        C1820650xMy c1820650xMy = LIZ;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.mon.xre", "lgapagtak", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str2 != null) {
            jSONObject.put("from_method", str2);
        }
        LJFF(c1820650xMy, "livesdk_co_game_page_take", jSONObject, jSONObject2);
    }

    public static void LJFF(C1820650xMy c1820650xMy, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        c1820650xMy.getClass();
        Iterator<InterfaceC1818630xJi> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(str, jSONObject, null);
        }
        IXQAppLogApi iXQAppLogApiLIZ = XrApiUtilsKt.LIZ();
        if (iXQAppLogApiLIZ != null) {
            iXQAppLogApiLIZ.onEventV3(str, jSONObject);
        }
        JSONObject jSONObject3 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        JSONObject jSONObject4 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C1825070xU6.LIZ().LIZLLL(str, jSONObject2, null, jSONObject3);
        C1825070xU6.LIZ().LIZJ(str, jSONObject2, null, jSONObject4);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key->");
        sb.append(str);
        sb.append(',');
        sb.append(jSONObject);
        xrRtcLogger.LJI("XrEffectGameMonitorHelper_xrgame", StringBuilderCache.release(sb));
    }

    public static void LIZ(String str, String str2, String str3, String str4, String str5, String str6, Long l, int i) throws JSONException {
        JSONObject params;
        C1820650xMy c1820650xMy = LIZ;
        JSONObject category = null;
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            str6 = null;
        }
        if ((i & 128) != 0) {
            params = new JSONObject();
        } else {
            params = null;
        }
        if ((i & 256) != 0) {
            category = new JSONObject();
        }
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(category, "category");
        if (str != null) {
            try {
                params.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.mon.xre", "lcgacres", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str2 != null) {
            params.put("game_id", str2);
        }
        if (str3 != null) {
            params.put("game_name", str3);
        }
        if (str4 != null) {
            params.put("is_success", str4);
        }
        if (str5 != null) {
            params.put("error_code", str5);
        }
        if (str6 != null) {
            params.put("error_interval_code", str6);
        }
        if (l != null) {
            params.put("duration", l.longValue());
        }
        LJFF(c1820650xMy, "rtv_effect_game_dev_create_result", params, category);
    }

    public static void LIZJ(String str, String str2, String str3, String str4, Long l, String str5, String str6, String str7) throws JSONException {
        C1820650xMy c1820650xMy = LIZ;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.mon.xre", "lgalores", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str2 != null) {
            jSONObject.put("game_id", str2);
        }
        if (str3 != null) {
            jSONObject.put("game_room_id", str3);
        }
        jSONObject.put("is_success", str4);
        if (l != null) {
            jSONObject.put("duration", l.longValue());
        }
        jSONObject.put("need_download", str5);
        if (str6 != null) {
            jSONObject.put("failed_stage", str6);
        }
        if (str7 != null) {
            jSONObject.put("failed_reason", str7);
        }
        if (l != null) {
            jSONObject.put("duration", l.longValue());
        }
        LJFF(c1820650xMy, "rtv_effect_game_dev_game_load_result", jSONObject, jSONObject2);
    }
}
