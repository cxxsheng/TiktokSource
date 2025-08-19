package com.bytedance.android.live.core.activity;

import X.C936980aNh;
import X.C944720aaB;
import X.InterfaceC919900Zw9;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class ActivityMonitor {
    public static final Boolean LIZ;
    public static final Boolean LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes25.dex */
    public static final class ActivityStatusCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActivityStatusCode[] $VALUES;
        public static final ActivityStatusCode READY;
        public static final ActivityStatusCode SUCCESS;
        public static final ActivityStatusCode UNKNOWN_CODE;
        public int code;

        public static EnumEntries<ActivityStatusCode> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public static ActivityStatusCode[] values() {
            return (ActivityStatusCode[]) $VALUES.clone();
        }

        static {
            ActivityStatusCode activityStatusCode = new ActivityStatusCode("SUCCESS", 0, 1);
            SUCCESS = activityStatusCode;
            ActivityStatusCode activityStatusCode2 = new ActivityStatusCode("UNKNOWN_CODE", 1, -1);
            UNKNOWN_CODE = activityStatusCode2;
            ActivityStatusCode activityStatusCode3 = new ActivityStatusCode("READY", 2, 2);
            READY = activityStatusCode3;
            ActivityStatusCode[] activityStatusCodeArr = {activityStatusCode, activityStatusCode2, activityStatusCode3};
            $VALUES = activityStatusCodeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(activityStatusCodeArr);
        }

        public final void setCode(int i) {
            this.code = i;
        }

        public static ActivityStatusCode valueOf(String str) {
            return (ActivityStatusCode) Enum.valueOf(ActivityStatusCode.class, str);
        }

        public ActivityStatusCode(String str, int i, int i2) {
            this.code = i2;
        }
    }

    @JvmStatic
    public static final boolean enableSLReport() {
        Boolean bool = LIZIZ;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    @JvmStatic
    public static final boolean enableTEAReport() {
        Boolean bool = LIZ;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    static {
        new ActivityMonitor();
        LIZ = new SSettingKey<Boolean>() { // from class: X.0Okg
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        LIZIZ = new SSettingKey<Boolean>() { // from class: X.0Okf
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    @JvmStatic
    public static final void report(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        InterfaceC919900Zw9 interfaceC919900Zw9LJII = C936980aNh.LJII();
        if (interfaceC919900Zw9LJII != null) {
            interfaceC919900Zw9LJII.vi(serviceName, "ACTIVITY", jSONObject, jSONObject2, jSONObject3, "BUSSINESS_API_CALL");
        } else {
            LiveTracingMonitor.LIZLLL(serviceName, LiveTracingMonitor.EventModule.ACTIVITY, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObject, jSONObject2, jSONObject3);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityMonitor_");
        sb.append(serviceName);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Activity->");
        sb2.append(jSONObject);
        sb2.append(":  serviceName= ");
        sb2.append(serviceName);
        sb2.append(",extraLog= ");
        if (jSONObject3 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        ALogger.i(strRelease, StringBuilderCache.release(sb2));
    }

    @JvmStatic
    public static final void report(String str, int i, JSONObject jSONObject, String str2, JSONObject jSONObject2, String str3) {
        report(str, i, jSONObject, str2, "", jSONObject2, str3);
    }

    @JvmStatic
    public static final void report(String str, int i, JSONObject jSONObject, String str2, String str3, JSONObject jSONObject2, String str4) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C944720aaB c944720aaB = new C944720aaB(str, LiveTracingMonitor.EventModule.ACTIVITY);
        c944720aaB.LJIILIIL(i);
        c944720aaB.LJ = jSONObject;
        c944720aaB.LJIIJ(jSONObject2);
        c944720aaB.LIZJ(str2);
        c944720aaB.LIZLLL(str3);
        c944720aaB.LJIIIIZZ = true;
        c944720aaB.LIZ().LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityMonitor_");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Activity->");
        sb2.append(str2);
        sb2.append(":  serviceName= ");
        sb2.append(str);
        sb2.append(", statusCode= ");
        sb2.append(i);
        sb2.append(", extraLog= ");
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        sb2.append(", categoryPrimary= ");
        sb2.append(str2);
        sb2.append(", alogJson = ");
        sb2.append(str4);
        ALogger.i(strRelease, StringBuilderCache.release(sb2));
    }
}
