package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import org.json.JSONObject;

/* renamed from: X.1HkX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370781HkX {
    public static String LJIJ = "safe_mode_v2_config";
    public static final C2370781HkX LJIJI = new C2370781HkX();
    public Context LIZ;
    public boolean LIZJ;
    public InterfaceC2371021Hkv LIZIZ = new InterfaceC2371021Hkv() { // from class: X.0jtM
        @Override // X.InterfaceC2371021Hkv
        public final void clearData(String[] strArr) {
        }

        @Override // X.InterfaceC2371021Hkv
        public final String getDid() {
            return null;
        }

        @Override // X.InterfaceC2371021Hkv
        public final String getUid() {
            return null;
        }

        @Override // X.InterfaceC2371021Hkv
        public final boolean isAppForeground() {
            return false;
        }

        @Override // X.InterfaceC2371021Hkv
        public final void loge(String str, String str2, int i) {
        }

        @Override // X.InterfaceC2371021Hkv
        public final void loge(String str, String str2, Throwable th, int i) {
        }

        @Override // X.InterfaceC2371021Hkv
        public final void logi(String str, String str2, int i) {
        }

        @Override // X.InterfaceC2371021Hkv
        public final void report(String str, JSONObject jSONObject) {
        }

        @Override // X.InterfaceC2371021Hkv
        public final void reportException(int i, Throwable th) {
        }

        @Override // X.InterfaceC2371021Hkv
        public final void reportStack(String str, String str2, String str3, String str4) {
        }

        @Override // X.InterfaceC2371021Hkv
        public final void rollBackABAndSettings(JsonObject jsonObject, long j, boolean z) {
        }
    };
    public final C2371061Hkz LIZLLL = new C1258950il0<Keva>() { // from class: X.1Hkz
        @Override // X.C1258950il0
        public final Keva LIZIZ() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(C2370781HkX.LJIJ, 1);
        }
    };
    public final C2371001Hkt LJ = new C1258950il0<Boolean>() { // from class: X.1Hkt
        @Override // X.C1258950il0
        public final Boolean LIZIZ() {
            return Boolean.valueOf(LIZ().getBoolean("enable", true));
        }
    };
    public final C2370931Hkm LJFF = new C1258950il0<Integer>() { // from class: X.1Hkm
        @Override // X.C1258950il0
        public final Integer LIZIZ() {
            return Integer.valueOf(LIZ().getInt("maxCrashCount", 3));
        }
    };
    public final C2370941Hkn LJI = new C1258950il0<Long>() { // from class: X.1Hkn
        @Override // X.C1258950il0
        public final Long LIZIZ() {
            return Long.valueOf(LIZ().getLong("maxStartStageDuration", 180000L));
        }
    };
    public final C2370951Hko LJII = new C1258950il0<Long>() { // from class: X.1Hko
        @Override // X.C1258950il0
        public final Long LIZIZ() {
            return Long.valueOf(LIZ().getLong("requestQuietPeriod", 600000L));
        }
    };
    public final C2370961Hkp LJIIIIZZ = new C1258950il0<Long>() { // from class: X.1Hkp
        @Override // X.C1258950il0
        public final Long LIZIZ() {
            return Long.valueOf(LIZ().getLong("protectedPeriod", 86400000L));
        }
    };
    public long LJIIIZ = 0;
    public final C2370971Hkq LJIIJ = new C1258950il0<Long>() { // from class: X.1Hkq
        @Override // X.C1258950il0
        public final Long LIZIZ() {
            return Long.valueOf(LIZ().getLong("accumulativeCrashCount", 2L));
        }
    };
    public final C2370981Hkr LJIIJJI = new C1258950il0<Long>() { // from class: X.1Hkr
        @Override // X.C1258950il0
        public final Long LIZIZ() {
            return Long.valueOf(LIZ().getLong("maxCrashInQuietCount", 5L));
        }
    };
    public final C2370901Hkj LJIIL = new C1258950il0<Long>() { // from class: X.1Hkj
        @Override // X.C1258950il0
        public final Long LIZIZ() {
            return Long.valueOf(LIZ().getLong("smartRequestQuietPeriod", 5400000L));
        }
    };
    public final C2370911Hkk LJIILIIL = new C1258950il0<Long>() { // from class: X.1Hkk
        @Override // X.C1258950il0
        public final Long LIZIZ() {
            return Long.valueOf(LIZ().getLong("smartAccumulativeCrashCount", 2L));
        }
    };
    public final C2370921Hkl LJIILJJIL = new C1258950il0<Long>() { // from class: X.1Hkl
        @Override // X.C1258950il0
        public final Long LIZIZ() {
            return Long.valueOf(LIZ().getLong("smartMaxCrashInQuietCount", 5L));
        }
    };
    public final C2371011Hku LJIILL = new C1258950il0<String>() { // from class: X.1Hku
        @Override // X.C1258950il0
        public final String LIZIZ() {
            return LIZ().getString("cloudExceptionList", "");
        }
    };
    public final C2370891Hki LJIILLIIL = new C1258950il0<Double>() { // from class: X.1Hki
        @Override // X.C1258950il0
        public final Double LIZIZ() {
            return Double.valueOf(LIZ().getDouble("stackSameThreshold", -1.0d));
        }
    };
    public final C2370991Hks LJIIZILJ = new C1258950il0<Boolean>() { // from class: X.1Hks
        @Override // X.C1258950il0
        public final Boolean LIZIZ() {
            return Boolean.valueOf(LIZ().getBoolean("isConfigFileLazyReadEnable", false));
        }
    };

    public final long LIZ() {
        return LIZ().longValue();
    }

    public final long LIZIZ() {
        return LIZ().longValue();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SafeModeConfig{enable=");
        sb.append(this.LJ);
        sb.append(", maxCrashCount=");
        sb.append(this.LJFF);
        sb.append(", maxStartStageDuration=");
        sb.append(this.LJI);
        sb.append(", requestQuietPeriod=");
        sb.append(this.LJII);
        sb.append(", protectedPeriod=");
        sb.append(this.LJIIIIZZ);
        sb.append(", accumulativeCrashCount=");
        sb.append(this.LJIIJ);
        sb.append(", maxCrashInQuietCount=");
        sb.append(this.LJIIJJI);
        sb.append(", smartRequestQuietPeriod=");
        sb.append(this.LJIIL);
        sb.append(", smartAccumulativeCrashCount=");
        sb.append(this.LJIILIIL);
        sb.append(", smartMaxCrashInQuietCount=");
        sb.append(this.LJIILJJIL);
        sb.append(", cloudExceptionList=");
        sb.append(this.LJIILL);
        sb.append(", stackSameThreshold=");
        sb.append(this.LJIILLIIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final synchronized void LIZJ() {
        if (!this.LIZJ) {
            LIZJ(Boolean.valueOf(LIZ().getBoolean("enable", LIZ().booleanValue())));
            LIZJ(Integer.valueOf(LIZ().getInt("maxCrashCount", LIZ().intValue())));
            LIZJ(Long.valueOf(LIZ().getLong("maxStartStageDuration", LIZ().longValue())));
            LIZJ(Long.valueOf(LIZ().getLong("requestQuietPeriod", LIZ().longValue())));
            LIZJ(Long.valueOf(LIZ().getLong("protectedPeriod", LIZ().longValue())));
            LIZJ(Long.valueOf(LIZ().getLong("accumulativeCrashCount", LIZ().longValue())));
            LIZJ(Long.valueOf(LIZ().getLong("maxCrashInQuietCount", LIZ().longValue())));
            LIZJ(Long.valueOf(LIZ().getLong("smartRequestQuietPeriod", LIZ().longValue())));
            LIZJ(Long.valueOf(LIZ().getLong("smartAccumulativeCrashCount", LIZ().longValue())));
            LIZJ(Long.valueOf(LIZ().getLong("smartMaxCrashInQuietCount", LIZ().longValue())));
            LIZJ(LIZ().getString("cloudExceptionList", LIZ()));
            LIZJ(Double.valueOf(LIZ().getDouble("stackSameThreshold", LIZ().doubleValue())));
            this.LIZJ = true;
        }
    }

    public final void LIZLLL() {
        LIZ().storeBoolean("enable", LIZ().booleanValue());
        LIZ().storeInt("maxCrashCount", LIZ().intValue());
        LIZ().storeLong("maxStartStageDuration", LIZ().longValue());
        LIZ().storeLong("requestQuietPeriod", LIZ().longValue());
        LIZ().storeLong("protectedPeriod", LIZ().longValue());
        LIZ().storeLong("accumulativeCrashCount", LIZ().longValue());
        LIZ().storeLong("maxCrashInQuietCount", LIZ().longValue());
        LIZ().storeLong("smartRequestQuietPeriod", LIZ().longValue());
        LIZ().storeLong("smartAccumulativeCrashCount", LIZ().longValue());
        LIZ().storeLong("smartMaxCrashInQuietCount", LIZ().longValue());
        LIZ().storeString("cloudExceptionList", LIZ());
        LIZ().storeDouble("stackSameThreshold", LIZ().doubleValue());
        LIZ().storeBoolean("isConfigFileLazyReadEnable", LIZ().booleanValue());
    }
}
