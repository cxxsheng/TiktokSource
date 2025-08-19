package X;

import X.C0VYC;
import X.C804702yQ;
import X.C804720Val;
import X.C804740Van;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS114S1000000_19;
import kotlin.jvm.internal.ALambdaS195S1100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Val, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804720Val {
    public static final Map<String, C804720Val> LJIIIIZZ = new ConcurrentHashMap();
    public static volatile int LJIIIZ;
    public volatile C804730Vam LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public volatile SharedPreferences LIZLLL;
    public volatile long LJ;
    public volatile boolean LJFF;
    public final String LJII = "_Default";
    public volatile int LJI = -1;

    public static final C804720Val LIZJ() {
        Map<String, C804720Val> map = LJIIIIZZ;
        C804720Val c804720Val = (C804720Val) ((ConcurrentHashMap) map).get("_Default");
        if (c804720Val == null) {
            synchronized (map) {
                C804720Val c804720Val2 = (C804720Val) ((ConcurrentHashMap) map).get("_Default");
                if (c804720Val2 != null) {
                    return c804720Val2;
                }
                C804720Val c804720Val3 = new C804720Val();
                ((ConcurrentHashMap) map).put("_Default", c804720Val3);
                return c804720Val3;
            }
        }
        return c804720Val;
    }

    public final SharedPreferences LJFF(Context context) {
        String strRelease;
        if (this.LIZLLL == null) {
            synchronized (this) {
                if (this.LIZLLL == null) {
                    if (Intrinsics.areEqual(this.LJII, "_Default")) {
                        strRelease = "tt_token_time";
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tt_token_time_instance_");
                        sb.append(this.LJII);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    this.LIZLLL = KevaSpAopHook.getSharedPreferences(context, strRelease, 0);
                }
            }
        }
        return this.LIZLLL;
    }

    public final int LIZLLL(Context context) {
        int i;
        if (this.LJI >= 0) {
            return this.LJI;
        }
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                i = Settings.Global.getInt(context.getContentResolver(), "boot_count");
            } else {
                i = -1;
            }
            this.LJI = i;
            return i;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.tim19.RealTimeManager", "getSystemBootTimes", "java/lang/Throwable", ProfileManager.VERSION);
            C0VYC.LIZJ("RealTimeManager", "getSystemBootTimes throws exception", th);
            C804740Van.LIZJ(600000L, "passport_time_get_boot_count_fail", new ALambdaS195S1100000_19(this.LJII, th, 0));
            return -1;
        }
    }

    public final void LJI(Context context) {
        if (this.LIZJ) {
            return;
        }
        synchronized (this) {
            if (this.LIZJ) {
                return;
            }
            SharedPreferences sharedPreferencesLJFF = LJFF(context);
            if (sharedPreferencesLJFF != null) {
                long j = sharedPreferencesLJFF.getLong("serverTimeMillis", 0L);
                long j2 = sharedPreferencesLJFF.getLong("systemTimeMillis", 0L);
                long j3 = sharedPreferencesLJFF.getLong("elapsedRealTimeMillis", 0L);
                int i = sharedPreferencesLJFF.getInt("systemBootTimes", -1);
                if (j > 0 && j2 > 0 && j3 > 0) {
                    this.LIZ = new C804730Vam(j, j2, j3, i);
                }
            }
            this.LIZJ = true;
        }
    }

    public final boolean LJ(long j, Context context) {
        boolean z;
        if (this.LJ > 0 && j > this.LJ && j - this.LJ <= 1800000) {
            return this.LJFF;
        }
        try {
            z = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.tim19.RealTimeManager", "isSystemTimeSyncWithNetwork", "java/lang/Throwable", ProfileManager.VERSION);
            C0VYC.LIZJ("RealTimeManager", "isSystemTimeSyncWithNetwork throws exception", th);
            C804740Van.LIZJ(600000L, "passport_time_get_auto_time_fail", new ALambdaS195S1100000_19(this.LJII, th, 1));
        }
        if (Settings.Global.getInt(context.getContentResolver(), "auto_time") != 1) {
            z = false;
        }
        this.LJ = j;
        this.LJFF = z;
        return z;
    }

    /* JADX WARN: Type inference failed for: r17v0, types: [com.bytedance.sdk.account.time.RealTimeManager$getCurrentTime$4] */
    public final C804702yQ LIZIZ(Context context, boolean z) {
        final long jCurrentTimeMillis;
        long jElapsedRealtime;
        C804730Vam c804730Vam;
        boolean z2;
        long j;
        boolean z3;
        Pair pair;
        boolean z4;
        boolean z5;
        int i;
        LJI(context);
        synchronized (this) {
            jCurrentTimeMillis = System.currentTimeMillis();
            jElapsedRealtime = SystemClock.elapsedRealtime();
            c804730Vam = this.LIZ;
            z2 = this.LIZIZ;
        }
        boolean zLJ = LJ(jCurrentTimeMillis, context);
        if (c804730Vam != null) {
            j = c804730Vam.LIZ;
        } else {
            j = -1;
        }
        if (z2) {
            pair = TuplesKt.to(Boolean.FALSE, -1);
        } else {
            int iLIZLLL = LIZLLL(context);
            if (c804730Vam != null && iLIZLLL != -1 && c804730Vam.LIZLLL == iLIZLLL && jElapsedRealtime >= c804730Vam.LIZJ) {
                z3 = false;
            } else {
                z3 = true;
            }
            pair = TuplesKt.to(Boolean.valueOf(z3), Integer.valueOf(iLIZLLL));
        }
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (zBooleanValue) {
            if (c804730Vam != null && c804730Vam.LIZLLL > iIntValue && iIntValue > 0) {
                z5 = true;
                C804740Van.LIZJ(3600000L, "passport_time_device_probably_changed", new ALambdaS114S1000000_19(this.LJII, 4));
            } else {
                z5 = false;
            }
            z4 = false;
        } else {
            if (c804730Vam != null && Math.abs((jCurrentTimeMillis - jElapsedRealtime) - (c804730Vam.LIZIZ - c804730Vam.LIZJ)) > 60000) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = false;
        }
        if (c804730Vam != null) {
            i = 1;
        } else {
            i = 0;
        }
        if (zLJ) {
            i |= 8;
        }
        if (zBooleanValue) {
            i |= 4;
        }
        if (z2) {
            i |= 16;
        }
        if (z4) {
            i |= 32;
        }
        if (z5) {
            i |= 64;
        }
        if (z) {
            i |= 128;
        }
        final boolean z6 = true;
        final int i2 = i;
        final long j2 = j;
        ?? r17 = new Function2<Long, Integer, C804702yQ>() { // from class: com.bytedance.sdk.account.time.RealTimeManager$getCurrentTime$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ C804702yQ invoke(Long l, Integer num) {
                return invoke(l.longValue(), num.intValue());
            }

            public final C804702yQ invoke(final long j3, final int i3) {
                long j4 = j2;
                int i4 = i2;
                C804702yQ c804702yQ = new C804702yQ(j3, j4, i3, i4);
                if (i4 != C804720Val.LJIIIZ) {
                    C804720Val.LJIIIZ = i2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getCurrentTime finish, result: ");
                    sb.append(j3);
                    sb.append(", ");
                    sb.append("timeSource: ");
                    sb.append(i3);
                    sb.append("， flag: ");
                    String binaryString = Integer.toBinaryString(i2);
                    Intrinsics.checkExpressionValueIsNotNull(binaryString, "Integer.toBinaryString(reportFlags)");
                    sb.append(StringsKt__StringsKt.padStart(binaryString, 8, '0'));
                    C0VYC.LIZ("RealTimeManager", StringBuilderCache.release(sb));
                }
                long jAbs = Math.abs(j3 - jCurrentTimeMillis);
                if (jAbs > 3600000) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Get time failed. System time: ");
                    sb2.append(jCurrentTimeMillis);
                    sb2.append(", Calibrated time: ");
                    sb2.append(j3);
                    sb2.append(", diff: ");
                    sb2.append(jAbs);
                    C0VYC.LJ("RealTimeManager", StringBuilderCache.release(sb2));
                    if (z6) {
                        final String str = this.this$0.LJII;
                        final long j5 = j2;
                        final long j6 = jCurrentTimeMillis;
                        final int i5 = i2;
                        C804740Van.LIZJ(600000L, "passport_time_anomaly", new Function0<JSONObject>() { // from class: com.bytedance.sdk.account.time.RealTimeMonitor$monitorGetTimeAnomaly$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ JSONObject invoke() {
                                int i6;
                                int i7;
                                int i8;
                                int i9;
                                int i10;
                                int i11;
                                Pair[] pairArr = new Pair[13];
                                int i12 = 0;
                                pairArr[0] = TuplesKt.to("instance_name", str);
                                pairArr[1] = TuplesKt.to("result_time", Long.valueOf(j3));
                                pairArr[2] = TuplesKt.to("time_source", Integer.valueOf(i3));
                                pairArr[3] = TuplesKt.to("time_diff", Long.valueOf(Math.abs(j3 - j6)));
                                pairArr[4] = TuplesKt.to("current_system_time", Long.valueOf(j6));
                                pairArr[5] = TuplesKt.to("server_time", Long.valueOf(j5));
                                if ((i5 & 2) != 0) {
                                    i6 = 1;
                                } else {
                                    i6 = 0;
                                }
                                pairArr[6] = TuplesKt.to("has_third_party_time", Integer.valueOf(i6));
                                if ((i5 & 4) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = 0;
                                }
                                pairArr[7] = TuplesKt.to("is_system_rebooted", Integer.valueOf(i7));
                                if ((i5 & 8) != 0) {
                                    i8 = 1;
                                } else {
                                    i8 = 0;
                                }
                                pairArr[8] = TuplesKt.to("is_system_time_reliable", Integer.valueOf(i8));
                                if ((i5 & 16) != 0) {
                                    i9 = 1;
                                } else {
                                    i9 = 0;
                                }
                                pairArr[9] = TuplesKt.to("is_process_still_running", Integer.valueOf(i9));
                                if ((i5 & 32) != 0) {
                                    i10 = 1;
                                } else {
                                    i10 = 0;
                                }
                                pairArr[10] = TuplesKt.to("is_time_probably_changed", Integer.valueOf(i10));
                                if ((i5 & 64) != 0) {
                                    i11 = 1;
                                } else {
                                    i11 = 0;
                                }
                                pairArr[11] = TuplesKt.to("is_device_probably_changed", Integer.valueOf(i11));
                                if ((i5 & 128) != 0) {
                                    i12 = 1;
                                }
                                pairArr[12] = TuplesKt.to("is_loose_mode", Integer.valueOf(i12));
                                return C804740Van.LIZ(pairArr);
                            }
                        });
                    }
                }
                return c804702yQ;
            }
        };
        if (c804730Vam == null) {
            if (zLJ) {
                return r17.invoke(jCurrentTimeMillis, 4);
            }
            return r17.invoke(jCurrentTimeMillis, 4);
        }
        if (z && zLJ) {
            return r17.invoke(jCurrentTimeMillis, 4);
        }
        if (!zBooleanValue) {
            return r17.invoke(c804730Vam.LIZ + (jElapsedRealtime - c804730Vam.LIZJ), 1);
        }
        if (zLJ) {
            return r17.invoke(jCurrentTimeMillis, 4);
        }
        return r17.invoke(c804730Vam.LIZ + (jCurrentTimeMillis - c804730Vam.LIZIZ), 2);
    }

    public final void LIZ(Context context, long j, long j2, long j3) {
        int iLIZLLL = LIZLLL(context);
        boolean zLJ = LJ(j2, context);
        synchronized (this) {
            this.LIZIZ = true;
            this.LIZ = new C804730Vam(j, j2, j3, iLIZLLL);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Time Calibration] System time is quicker by ");
        sb.append(j2 - j);
        sb.append(" ms");
        C0VYC.LIZLLL("RealTimeManager", StringBuilderCache.release(sb));
        SharedPreferences sharedPreferencesLJFF = LJFF(context);
        if (sharedPreferencesLJFF != null) {
            C804730Vam c804730Vam = this.LIZ;
            if (c804730Vam == null) {
                sharedPreferencesLJFF.edit().clear().apply();
            } else {
                sharedPreferencesLJFF.edit().putLong("serverTimeMillis", c804730Vam.LIZ).putLong("systemTimeMillis", c804730Vam.LIZIZ).putLong("elapsedRealTimeMillis", c804730Vam.LIZJ).putInt("systemBootTimes", c804730Vam.LIZLLL).apply();
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("calibrateTime\n");
        sb2.append("serverTimeMillis=");
        sb2.append(j);
        sb2.append('\n');
        sb2.append("currentSystemTimeMillis=");
        sb2.append(j2);
        sb2.append('\n');
        sb2.append("elapsedRealTimeMillis=");
        sb2.append(j3);
        sb2.append('\n');
        sb2.append("systemBootTimes=");
        sb2.append(iLIZLLL);
        sb2.append('\n');
        sb2.append("isSystemTimeSyncWithNetwork=");
        sb2.append(zLJ);
        sb2.append('\n');
        C0VYC.LIZLLL("RealTimeManager", StringBuilderCache.release(sb2));
    }
}
