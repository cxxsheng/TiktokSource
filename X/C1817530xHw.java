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

/* renamed from: X.0xHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817530xHw {
    public static final C1817530xHw LIZ = new C1817530xHw();
    public static final List<InterfaceC1818630xJi> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new C1814850xDc());

    public static void LIZ(C1817530xHw c1817530xHw, Integer num) {
        JSONObject jSONObject = new JSONObject();
        c1817530xHw.getClass();
        if (num != null) {
            try {
                jSONObject.put("is_first", num.intValue());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.fee8", "lfeshdev1app1", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        LJI("rtv_feed_share_dev_apply", jSONObject);
    }

    public static void LJI(String str, JSONObject jSONObject) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event = ");
        sb.append(str);
        sb.append(", params = ");
        sb.append(jSONObject);
        xrRtcLogger.LJI("FeedShareDevEventHelper", StringBuilderCache.release(sb));
        Iterator<InterfaceC1818630xJi> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(str, jSONObject, null);
        }
        JSONObject jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        JSONObject jSONObject3 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        IXQAppLogApi iXQAppLogApiLIZ = XrApiUtilsKt.LIZ();
        if (iXQAppLogApiLIZ != null) {
            iXQAppLogApiLIZ.onEventV3(str, jSONObject);
        }
        C1825070xU6.LIZ().LIZLLL(str, null, null, jSONObject2);
        C1825070xU6.LIZ().LIZJ(str, null, null, jSONObject3);
    }

    public static void LIZIZ(C1817530xHw c1817530xHw, String str, Integer num, Long l, Integer num2) {
        JSONObject jSONObject = new JSONObject();
        c1817530xHw.getClass();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.fee8", "lfeshdev1app1res", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (num != null) {
            jSONObject.put("is_success", num.intValue());
        }
        if (l != null) {
            jSONObject.put("duration", l.longValue());
        }
        if (num2 != null) {
            jSONObject.put("is_first", num2.intValue());
        }
        LJI("rtv_feed_share_dev_apply_result", jSONObject);
    }

    public static void LIZJ(C1817530xHw c1817530xHw, String str, Long l, Integer num, Integer num2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        c1817530xHw.getClass();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.fee8", "lfeshdev1end", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (l != null) {
            jSONObject.put("duration", l.longValue());
        }
        if (num != null) {
            jSONObject.put("end_reason", num.intValue());
        }
        if (num2 != null) {
            jSONObject.put("get_first_frame", num2.intValue());
        }
        LJI("rtv_feed_share_dev_end", jSONObject);
    }

    public static void LJFF(C1817530xHw c1817530xHw, String str, Integer num, String str2, String str3, String str4) {
        c1817530xHw.getClass();
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.fee8", "lxrmesen", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (num != null) {
            jSONObject.put("msg_type", num.intValue());
        }
        if (str4 != null) {
            jSONObject.put("identifier", str4);
        }
        if (str2 != null) {
            jSONObject.put("sender", str2);
        }
        if (str3 != null) {
            jSONObject.put("receiver", str3);
        }
        LJI("rtv_dev_xr_message_send", jSONObject);
    }

    public static void LIZLLL(C1817530xHw c1817530xHw, String str, Long l, Integer num, Integer num2, String str2, int i) {
        JSONObject params = null;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            l = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            params = new JSONObject();
        }
        c1817530xHw.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        if (str != null) {
            try {
                params.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.fee8", "lfeshdev1firfra", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (num != null) {
            params.put("is_success", num.intValue());
        }
        if (l != null) {
            params.put("duration", l.longValue());
        }
        if (str2 != null) {
            params.put("aweme_type", str2);
        }
        if (num2 != null) {
            params.put("fail_reason", num2.intValue());
        }
        LJI("rtv_feed_share_dev_first_frame", params);
    }

    public static void LJ(String str, Integer num, String str2, String str3, String str4, Integer num2, Long l, Integer num3, Integer num4) {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.fee8", "lxrmerec1", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (num != null) {
            jSONObject.put("msg_type", num.intValue());
        }
        if (str2 != null) {
            jSONObject.put("identifier", str2);
        }
        if (str3 != null) {
            jSONObject.put("sender", str3);
        }
        if (str4 != null) {
            jSONObject.put("receiver", str4);
        }
        if (num2 != null) {
            jSONObject.put("channel", num2.intValue());
        }
        if (l != null) {
            jSONObject.put("latency", l.longValue());
        }
        if (num3 != null) {
            jSONObject.put("is_valid_latency", num3.intValue());
        }
        if (num4 != null) {
            jSONObject.put("order_index", num4.intValue());
        }
        LJI("rtv_dev_xr_message_receive", jSONObject);
    }
}
