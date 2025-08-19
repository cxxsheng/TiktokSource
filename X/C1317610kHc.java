package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindType;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RuleTypeV2;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.entity.AddictionAvoidConfigKt;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.RemindFrequencyController;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.strategy.config.ServerConfigProvider;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.RemindIdentifierUtilsKt;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0kHc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317610kHc implements InterfaceC1316950kGY {
    public static boolean LIZJ;
    public final C1317600kHb LIZ;
    public final RemindFrequencyController LIZIZ;

    @Override // X.InterfaceC1316950kGY
    public final boolean LIZJ(RemindEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        RemindEvent remindEventLJI = this.LIZ.LJI();
        if (remindEventLJI != null && remindEventLJI.LJIIJ() == 3) {
            return this.LIZ.LJIIIIZZ(15L, TimeUnit.MINUTES);
        }
        return this.LIZ.LJIIIIZZ(LJ(event), TimeUnit.MINUTES);
    }

    public static int LJ(RemindEvent remindEvent) {
        if (LIZJ) {
            return 1;
        }
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
        c1317600kHb.LIZ();
        C1317650kHg c1317650kHg = c1317600kHb.LJJIJL;
        if (c1317650kHg == null) {
            c1317650kHg = AddictionAvoidConfigKt.LIZ;
        }
        Integer numValueOf = null;
        if (C1317590kHa.LIZIZ(remindEvent.LJIIIZ()) == RuleTypeV2.UserForce) {
            if (c1317650kHg != null) {
                numValueOf = Integer.valueOf(c1317650kHg.LJIIL());
            }
            return C0G0D.LJI(numValueOf);
        }
        if (c1317650kHg != null) {
            numValueOf = Integer.valueOf(c1317650kHg.LJIIJ());
        }
        return C0G0D.LJI(numValueOf);
    }

    @Override // X.InterfaceC1316950kGY
    public final boolean LIZLLL(int i) {
        C2015507oE c2015507oELIZJ;
        C1317750kHq c1317750kHqLJFF;
        Integer numLIZIZ;
        boolean z = false;
        if (i != 1) {
            return false;
        }
        C1317600kHb c1317600kHb = this.LIZ;
        c1317600kHb.LIZ();
        C1317660kHh c1317660kHh = c1317600kHb.LJJIIZI;
        if (c1317660kHh != null && (c1317750kHqLJFF = c1317660kHh.LJFF()) != null) {
            c2015507oELIZJ = c1317750kHqLJFF.LIZJ();
            if (c2015507oELIZJ != null && (numLIZIZ = c2015507oELIZJ.LIZIZ()) != null && numLIZIZ.intValue() > 0) {
                boolean zLIZLLL = this.LIZIZ.LIZLLL(13);
                boolean zLIZLLL2 = this.LIZIZ.LIZLLL(14);
                boolean zLIZLLL3 = this.LIZIZ.LIZLLL(17);
                if (zLIZLLL || zLIZLLL2 || zLIZLLL3) {
                    z = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("【避让防沉迷视频】当前事件：");
                RemindType.Companion.getClass();
                sb.append(C1317190kGw.LIZ(i));
                sb.append(", 是否需要避让：");
                sb.append(z);
                C1316930kGW.LJ(StringBuilderCache.release(sb));
                return z;
            }
        } else {
            c2015507oELIZJ = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("无效的toast避让防沉迷配置: ");
        sb2.append(c2015507oELIZJ);
        C1316930kGW.LJ(StringBuilderCache.release(sb2));
        return false;
    }

    @Override // X.InterfaceC1316950kGY
    public final long LIZIZ(RemindEvent event) {
        long jLJI;
        Intrinsics.checkNotNullParameter(event, "event");
        C1317600kHb c1317600kHb = this.LIZ;
        c1317600kHb.getClass();
        Platform.LIZ.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - C1317600kHb.LJJJJJ.getLong(c1317600kHb.LIZJ, 0L);
        try {
            C1316930kGW.LJ("getRemindShowGap 距上次提醒展示 " + jCurrentTimeMillis + " 毫秒,  上次展示的提醒 " + c1317600kHb.LJI());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.per2.dis2", "grem2sgap", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("jsonError", "Deserialization fail.");
        }
        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jCurrentTimeMillis, 0L);
        RemindEvent remindEventLJI = this.LIZ.LJI();
        if (remindEventLJI != null && remindEventLJI.LJIIJ() == 3) {
            Long l = 15L;
            if (l != null) {
                l.longValue();
                jLJI = TimeUnit.MILLISECONDS.convert(l.longValue(), TimeUnit.MINUTES);
            } else {
                jLJI = 0;
            }
        } else {
            jLJI = C1316930kGW.LJI(Integer.valueOf(LJ(event)));
        }
        return RangesKt___RangesKt.coerceAtLeast(jLJI - jCoerceAtLeast, 0L);
    }

    @Override // X.InterfaceC1316950kGY
    public final boolean LIZ(int i) {
        C1317640kHf c1317640kHfLIZLLL;
        C1317670kHi c1317670kHiLJIIJ;
        boolean z;
        if (i != 2 && i != 10 && i != 13 && i != 1 && i != 14) {
            return false;
        }
        Date date = new Date();
        C1317540kHV c1317540kHVLIZJ = new ServerConfigProvider(this.LIZ).LIZJ();
        if (c1317540kHVLIZJ != null) {
            LongRange recentTimeRange = c1317540kHVLIZJ.LIZIZ(date);
            C1317600kHb c1317600kHb = this.LIZ;
            c1317600kHb.LIZ();
            C1317660kHh c1317660kHh = c1317600kHb.LJJIIZI;
            if (c1317660kHh != null && (c1317670kHiLJIIJ = c1317660kHh.LJIIJ()) != null) {
                c1317640kHfLIZLLL = c1317670kHiLJIIJ.LIZLLL();
                if (c1317640kHfLIZLLL != null && !c1317640kHfLIZLLL.LJI()) {
                    Integer numLIZ = c1317640kHfLIZLLL.LIZ();
                    Intrinsics.checkNotNull(numLIZ);
                    int iIntValue = numLIZ.intValue();
                    Integer numLIZIZ = c1317640kHfLIZLLL.LIZIZ();
                    Intrinsics.checkNotNull(numLIZIZ);
                    int iIntValue2 = numLIZIZ.intValue();
                    Integer numLJ = c1317640kHfLIZLLL.LJ();
                    Intrinsics.checkNotNull(numLJ);
                    int iIntValue3 = numLJ.intValue();
                    Integer numLJFF = c1317640kHfLIZLLL.LJFF();
                    Intrinsics.checkNotNull(numLJFF);
                    int iIntValue4 = numLJFF.intValue();
                    Integer numLIZJ = c1317640kHfLIZLLL.LIZJ();
                    Intrinsics.checkNotNull(numLIZJ);
                    int iIntValue5 = numLIZJ.intValue();
                    Integer numLIZLLL = c1317640kHfLIZLLL.LIZLLL();
                    Intrinsics.checkNotNull(numLIZLLL);
                    int iIntValue6 = numLIZLLL.intValue();
                    Platform.LIZ.getClass();
                    Intrinsics.checkNotNullParameter(recentTimeRange, "recentTimeRange");
                    LongRange longRange = new LongRange(recentTimeRange.getFirst() - TimeUnit.MINUTES.toMillis(iIntValue6), recentTimeRange.getLast());
                    String str = RemindIdentifierUtilsKt.LIZLLL(longRange).LIZ;
                    long first = longRange.getFirst();
                    long last = longRange.getLast();
                    long time = date.getTime();
                    if (first <= time && time <= last) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("【整点区间避让】当前时间处于整点避让区间: [");
                        sb.append(str);
                        sb.append(']');
                        C1316930kGW.LJ(StringBuilderCache.release(sb));
                        return !this.LIZIZ.LJ(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("【整点区间避让】当前时间不处于整点避让区间: [");
                    sb2.append(str);
                    sb2.append(']');
                    C1316930kGW.LJ(StringBuilderCache.release(sb2));
                    return false;
                }
            } else {
                c1317640kHfLIZLLL = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("无效的整点区间避让配置: ");
            sb3.append(c1317640kHfLIZLLL);
            C1316930kGW.LJ(StringBuilderCache.release(sb3));
        }
        return false;
    }

    public C1317610kHc(C1317600kHb statePersistence, RemindFrequencyController remindFrequencyController) {
        Intrinsics.checkNotNullParameter(statePersistence, "statePersistence");
        Intrinsics.checkNotNullParameter(remindFrequencyController, "remindFrequencyController");
        this.LIZ = statePersistence;
        this.LIZIZ = remindFrequencyController;
    }
}
