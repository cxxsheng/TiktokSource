package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.entity.AddictionAvoidConfigKt;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0kHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317620kHd extends AbstractC1318020kIH {
    public static boolean LIZ;

    @Override // X.AbstractC1318020kIH
    public final long LIZLLL(RemindEvent event) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LIZ) {
            numValueOf = 1;
        } else {
            AntiAddictionNoticeComponent.a.getClass();
            C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
            c1317600kHb.LIZ();
            C1317650kHg c1317650kHg = c1317600kHb.LJJIJL;
            if (c1317650kHg == null) {
                c1317650kHg = AddictionAvoidConfigKt.LIZ;
            }
            numValueOf = null;
            switch (C1317730kHo.LIZ[C1317590kHa.LIZIZ(event.LJIIIZ()).ordinal()]) {
                case 1:
                    if (c1317650kHg != null) {
                        numValueOf = Integer.valueOf(c1317650kHg.LJIIIIZZ());
                    }
                    numValueOf = Integer.valueOf(C0G0D.LJI(numValueOf));
                    break;
                case 2:
                    if (c1317650kHg != null) {
                        numValueOf = Integer.valueOf(c1317650kHg.LJI());
                    }
                    numValueOf = Integer.valueOf(C0G0D.LJI(numValueOf));
                    break;
                case 3:
                    if (c1317650kHg != null) {
                        numValueOf = Integer.valueOf(c1317650kHg.LJIIIZ());
                    }
                    numValueOf = Integer.valueOf(C0G0D.LJI(numValueOf));
                    break;
                case 4:
                    if (c1317650kHg != null) {
                        numValueOf = Integer.valueOf(c1317650kHg.LJII());
                    }
                    numValueOf = Integer.valueOf(C0G0D.LJI(numValueOf));
                    break;
                case 5:
                    if (c1317650kHg != null) {
                        numValueOf = Integer.valueOf(c1317650kHg.LJFF());
                    }
                    numValueOf = Integer.valueOf(C0G0D.LJI(numValueOf));
                    break;
                case 6:
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (numValueOf != null) {
            long jLJI = C1316930kGW.LJI(numValueOf);
            AntiAddictionNoticeComponent.a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - AntiAddictionNoticeComponent.k;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BootAvoidManager 热启动 ");
            sb.append(jCurrentTimeMillis);
            sb.append(" 毫秒，阈值 ");
            sb.append(jLJI);
            sb.append(" 毫秒 提醒 ");
            sb.append(event);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            return RangesKt___RangesKt.coerceAtLeast(jLJI - jCurrentTimeMillis, 0L);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("热启动避让，未知的提醒类型 ");
        sb2.append(event);
        CrashlyticsWrapper.log("BootAvoidManager", StringBuilderCache.release(sb2));
        return 0L;
    }

    @Override // X.AbstractC1318020kIH
    public final long LIZJ(RemindEvent event) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LIZ) {
            numValueOf = 1;
        } else {
            AntiAddictionNoticeComponent.a.getClass();
            C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
            c1317600kHb.LIZ();
            C1317650kHg c1317650kHg = c1317600kHb.LJJIJL;
            if (c1317650kHg == null) {
                c1317650kHg = AddictionAvoidConfigKt.LIZ;
            }
            numValueOf = null;
            switch (C1317730kHo.LIZ[C1317590kHa.LIZIZ(event.LJIIIZ()).ordinal()]) {
                case 1:
                    if (c1317650kHg != null) {
                        numValueOf = Integer.valueOf(c1317650kHg.LIZLLL());
                    }
                    numValueOf = Integer.valueOf(C0G0D.LJI(numValueOf));
                    break;
                case 2:
                    if (c1317650kHg != null) {
                        numValueOf = Integer.valueOf(c1317650kHg.LIZIZ());
                    }
                    numValueOf = Integer.valueOf(C0G0D.LJI(numValueOf));
                    break;
                case 3:
                    if (c1317650kHg != null) {
                        numValueOf = Integer.valueOf(c1317650kHg.LJ());
                    }
                    numValueOf = Integer.valueOf(C0G0D.LJI(numValueOf));
                    break;
                case 4:
                    if (c1317650kHg != null) {
                        numValueOf = Integer.valueOf(c1317650kHg.LIZJ());
                    }
                    numValueOf = Integer.valueOf(C0G0D.LJI(numValueOf));
                    break;
                case 5:
                    if (c1317650kHg != null) {
                        numValueOf = Integer.valueOf(c1317650kHg.LIZ());
                    }
                    numValueOf = Integer.valueOf(C0G0D.LJI(numValueOf));
                    break;
                case 6:
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (numValueOf != null) {
            long jLJI = C1316930kGW.LJI(numValueOf);
            Platform.LIZ.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - ((Number) Platform.LIZJ.getValue()).longValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BootAvoidManager 冷启动 ");
            sb.append(jCurrentTimeMillis);
            sb.append(" 毫秒，阈值 ");
            sb.append(jLJI);
            sb.append(" 毫秒 提醒 ");
            sb.append(event);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            return RangesKt___RangesKt.coerceAtLeast(jLJI - jCurrentTimeMillis, 0L);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("冷启动避让，未知的提醒类型 ");
        sb2.append(event);
        CrashlyticsWrapper.log("BootAvoidManager", StringBuilderCache.release(sb2));
        return 0L;
    }
}
