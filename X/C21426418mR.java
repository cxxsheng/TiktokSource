package X;

import android.os.SystemClock;
import com.bytedance.android.atm.api.model.trackconfig.AtpConfig;
import com.bytedance.android.atm.api.model.trackconfig.AtpConfigResponse;
import com.bytedance.android.atm.impl.log.ALogProxyImpl;
import com.bytedance.android.atm.impl.utils.TrackConfigSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.18mR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21426418mR {
    public static TrackConfigSource LIZ = TrackConfigSource.None;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;

    public static void LIZJ(long j) {
        InterfaceC547201xz interfaceC547201xz = C21428418ml.LIZJ;
        if (interfaceC547201xz != null) {
            HashMap map = new HashMap();
            map.put("duration", Long.valueOf(SystemClock.elapsedRealtime() - j));
            interfaceC547201xz.LIZ("spider_atm_init", map);
        }
        Lazy lazy = ALogProxyImpl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finished, time cost: ");
        sb.append(SystemClock.elapsedRealtime() - j);
        ALogProxyImpl.LIZIZ("Spider_ATM_SDK_Init", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(int i, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC547201xz interfaceC547201xz = C21428418ml.LIZJ;
        if (interfaceC547201xz != null) {
            HashMap map = new HashMap();
            map.put("status", "error");
            map.put("type", "runtime");
            map.put("error_code", Integer.valueOf(i));
            map.put(MiPushCommandMessage.KEY_REASON, message);
            interfaceC547201xz.LIZ("spider_atm_variable_filling", map);
        }
        Lazy lazy = ALogProxyImpl.LIZ;
        ALogProxyImpl.LIZ("Spider_ATM_SDK_Runtime_Variable_Filling_Error", message);
    }

    public static void LIZLLL(int i, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC547201xz interfaceC547201xz = C21428418ml.LIZJ;
        if (interfaceC547201xz != null) {
            HashMap map = new HashMap();
            map.put("status", "error");
            map.put("error_code", Integer.valueOf(i));
            map.put(MiPushCommandMessage.KEY_REASON, message);
            interfaceC547201xz.LIZ("spider_atm_component_event_report", map);
        }
        Lazy lazy = ALogProxyImpl.LIZ;
        ALogProxyImpl.LIZ("Spider_ATM_SDK_Runtime_Variable_Filling_Error", message);
    }

    public static void LJII(String type, String message) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        LJI = SystemClock.elapsedRealtime();
        InterfaceC547201xz interfaceC547201xz = C21428418ml.LIZJ;
        if (interfaceC547201xz != null) {
            HashMap map = new HashMap();
            map.put("status", "start");
            map.put("type", type);
            interfaceC547201xz.LIZ("spider_atm_content_change", map);
        }
        Lazy lazy = ALogProxyImpl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Spider_ATM_SDK_");
        sb.append("Track_Config_Content_");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "Locale.getDefault()");
        sb.append(StringsKt__StringsJVMKt.capitalize(type, locale));
        sb.append("_Start");
        ALogProxyImpl.LIZIZ(StringBuilderCache.release(sb), message);
    }

    public static void LJI(String type, String message) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC547201xz interfaceC547201xz = C21428418ml.LIZJ;
        if (interfaceC547201xz != null) {
            HashMap map = new HashMap();
            map.put("status", "success");
            map.put("type", type);
            map.put("duration", Long.valueOf(SystemClock.elapsedRealtime() - LJI));
            interfaceC547201xz.LIZ("spider_atm_content_change", map);
        }
        Lazy lazy = ALogProxyImpl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Spider_ATM_SDK_");
        sb.append("Track_Config_Content_");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "Locale.getDefault()");
        sb.append(StringsKt__StringsJVMKt.capitalize(type, locale));
        sb.append("_Finish");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("duration: ");
        sb2.append(SystemClock.elapsedRealtime() - LJI);
        sb2.append(", updated ext: ");
        sb2.append(message);
        ALogProxyImpl.LIZIZ(strRelease, StringBuilderCache.release(sb2));
        LJI = 0L;
    }

    public static void LJIIIIZZ(String status, String str, String str2) {
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC547201xz interfaceC547201xz = C21428418ml.LIZJ;
        if (interfaceC547201xz != null) {
            HashMap map = new HashMap();
            map.put("status", status);
            if (str != null) {
                map.put("stage", str);
            }
            if (str2 != null) {
                map.put("error_reason", str2);
            }
            interfaceC547201xz.LIZ("spider_atm_track_config_gecko_download", map);
        }
    }

    public static void LIZ(int i, String message, boolean z) {
        String strRelease;
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC547201xz interfaceC547201xz = C21428418ml.LIZJ;
        if (interfaceC547201xz != null) {
            HashMap map = new HashMap();
            map.put("status", "error");
            if (z) {
                map.put("duration", Long.valueOf(SystemClock.elapsedRealtime() - LIZLLL));
            }
            map.put("error_code", Integer.valueOf(i));
            map.put(MiPushCommandMessage.KEY_REASON, message);
            interfaceC547201xz.LIZ("spider_atm_data_format", map);
        }
        Lazy lazy = ALogProxyImpl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("duration: ");
            sb2.append(SystemClock.elapsedRealtime() - LIZLLL);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        sb.append("error_code: ");
        sb.append(i);
        sb.append(", reason: ");
        sb.append(message);
        ALogProxyImpl.LIZ("Spider_ATM_SDK_Data_Format_Error", StringBuilderCache.release(sb));
        if (z) {
            LIZLLL = 0L;
        }
    }

    public static void LJFF(Boolean bool, Integer num, boolean z) {
        int i;
        if (z) {
            LIZJ = SystemClock.elapsedRealtime();
        } else {
            LIZIZ = SystemClock.elapsedRealtime();
        }
        InterfaceC547201xz interfaceC547201xz = C21428418ml.LIZJ;
        if (interfaceC547201xz != null) {
            HashMap map = new HashMap();
            map.put("status", "start");
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            map.put("is_from_gecko", Integer.valueOf(i));
            if (bool != null) {
                bool.booleanValue();
                map.put("is_from_gecko_listener", Integer.valueOf(bool.booleanValue() ? 1 : 0));
            }
            if (num != null) {
                map.put("network_retry_count", Integer.valueOf(num.intValue()));
            }
            interfaceC547201xz.LIZ("spider_atm_track_config_request", map);
        }
        Lazy lazy = ALogProxyImpl.LIZ;
        ALogProxyImpl.LIZIZ("Spider_ATM_SDK_Track_Config_Rule_Request_Start", "");
    }

    public static void LJ(AtpConfigResponse response, boolean z, Boolean bool, Integer num, Boolean bool2) {
        long j;
        long j2;
        String str;
        long j3;
        AtpConfig data;
        String atmConfigJson;
        Intrinsics.checkNotNullParameter(response, "response");
        Integer code = response.getCode();
        boolean z2 = false;
        if (code != null && code.intValue() == 0 && (data = response.getData()) != null && (atmConfigJson = data.getAtmConfigJson()) != null && atmConfigJson.length() > 0) {
            z2 = true;
        }
        InterfaceC547201xz interfaceC547201xz = C21428418ml.LIZJ;
        if (interfaceC547201xz != null) {
            HashMap map = new HashMap();
            if (z2) {
                str = "success";
            } else {
                str = "error";
            }
            map.put("status", str);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (z) {
                j3 = LIZJ;
            } else {
                j3 = LIZIZ;
            }
            map.put("duration", Long.valueOf(jElapsedRealtime - j3));
            map.put("is_from_gecko", Integer.valueOf(z ? 1 : 0));
            if (bool != null) {
                bool.booleanValue();
                map.put("is_from_gecko_listener", Integer.valueOf(bool.booleanValue() ? 1 : 0));
            }
            if (num != null) {
                map.put("network_retry_count", Integer.valueOf(num.intValue()));
            }
            if (bool2 != null) {
                bool2.booleanValue();
                map.put("is_from_local", Integer.valueOf(bool2.booleanValue() ? 1 : 0));
            }
            if (!z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code: ");
                sb.append(response.getCode());
                sb.append(", message: ");
                sb.append(response.getMessage());
                map.put(MiPushCommandMessage.KEY_REASON, StringBuilderCache.release(sb));
            }
            interfaceC547201xz.LIZ("spider_atm_track_config_request", map);
        }
        if (z2) {
            Lazy lazy = ALogProxyImpl.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isFromGecko: ");
            sb2.append(z);
            sb2.append(", duration: ");
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (z) {
                j2 = LIZJ;
            } else {
                j2 = LIZIZ;
            }
            sb2.append(jElapsedRealtime2 - j2);
            ALogProxyImpl.LIZIZ("Spider_ATM_SDK_Track_Config_Rule_Request_Finish", StringBuilderCache.release(sb2));
        } else {
            Lazy lazy2 = ALogProxyImpl.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("isFromGecko: ");
            sb3.append(z);
            sb3.append(", duration: ");
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            if (z) {
                j = LIZJ;
            } else {
                j = LIZIZ;
            }
            sb3.append(jElapsedRealtime3 - j);
            sb3.append(", code: ");
            sb3.append(response.getCode());
            sb3.append(", message: ");
            sb3.append(response.getMessage());
            ALogProxyImpl.LIZ("Spider_ATM_SDK_Track_Config_Rule_Request_Error", StringBuilderCache.release(sb3));
        }
        if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
            return;
        }
        if (z) {
            LIZJ = 0L;
        } else {
            LIZIZ = 0L;
        }
    }
}
