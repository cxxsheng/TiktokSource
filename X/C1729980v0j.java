package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.AcbExitTaskEnable;
import com.ss.android.ugc.aweme.im.sdk.resource.StraExitConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729980v0j {
    public static C384030Eus LIZ;

    public static void LIZ(String str, List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                StraExitConfig straExitConfig = (StraExitConfig) it.next();
                String exitTrigger = straExitConfig.getExitTrigger();
                StraExitConfig.Companion.getClass();
                if (Intrinsics.areEqual(exitTrigger, StraExitConfig.EXIT_TRIGGER_CLICK)) {
                    LJ(str, straExitConfig, false);
                } else if (Intrinsics.areEqual(straExitConfig.getExitTrigger(), StraExitConfig.EXIT_TRIGGER_SHOW_NOT_CLICK) || Intrinsics.areEqual(straExitConfig.getExitTrigger(), StraExitConfig.EXIT_TRIGGER_FOREVER_AFTER_EXIT_COUNT) || Intrinsics.areEqual(straExitConfig.getExitTrigger(), StraExitConfig.EXIT_TRIGGER_SHOW_COUNT_NOT_CLICK)) {
                    if (straExitConfig.isValidData()) {
                        LJFF(str, straExitConfig, new C1730000v0l());
                    }
                }
            }
        }
    }

    public static String LIZIZ(String str, StraExitConfig straExitConfig) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("common_exit_");
        sb.append(straExitConfig.getKey());
        sb.append('_');
        sb.append(straExitConfig.getExitTrigger());
        String strRelease = StringBuilderCache.release(sb);
        String dimension = straExitConfig.getDimension();
        StraExitConfig.Companion.getClass();
        if (Intrinsics.areEqual(dimension, StraExitConfig.DIMENSION_CONVERSATION)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append('_');
            if (str == null) {
                str = "-123";
            }
            sb2.append(str);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public static C1730000v0l LIZJ(String str, StraExitConfig straExitConfig) {
        String strLJJJJLI;
        String strLIZIZ = LIZIZ(str, straExitConfig);
        String dimension = straExitConfig.getDimension();
        StraExitConfig.Companion.getClass();
        if (Intrinsics.areEqual(dimension, StraExitConfig.DIMENSION_DEVICE)) {
            strLJJJJLI = C1754050vdY.LJ().LIZIZ.getString(strLIZIZ, "");
        } else {
            strLJJJJLI = C1754050vdY.LJ().LJJJJLI(strLIZIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExitRuleUtil getRecord json ");
        sb.append(strLIZIZ);
        sb.append(' ');
        sb.append(strLJJJJLI);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (strLJJJJLI != null && strLJJJJLI.length() != 0) {
            return (C1730000v0l) GsonUtil.LJII(C1730000v0l.class, strLJJJJLI);
        }
        return null;
    }

    public static void LJI(String str, List list) {
        Object next;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                StraExitConfig straExitConfig = (StraExitConfig) it.next();
                String exitTrigger = straExitConfig.getExitTrigger();
                StraExitConfig.Companion.getClass();
                if (Intrinsics.areEqual(exitTrigger, StraExitConfig.EXIT_TRIGGER_SHOW_NOT_CLICK) || Intrinsics.areEqual(straExitConfig.getExitTrigger(), StraExitConfig.EXIT_TRIGGER_SHOW_COUNT_NOT_CLICK)) {
                    if (LJ(str, straExitConfig, !Intrinsics.areEqual(straExitConfig.getExitTrigger(), StraExitConfig.EXIT_TRIGGER_SHOW_COUNT_NOT_CLICK))) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                String exitTrigger2 = ((StraExitConfig) next).getExitTrigger();
                                StraExitConfig.Companion.getClass();
                                if (Intrinsics.areEqual(exitTrigger2, StraExitConfig.EXIT_TRIGGER_FOREVER_AFTER_EXIT_COUNT)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        StraExitConfig straExitConfig2 = (StraExitConfig) next;
                        if (straExitConfig2 != null) {
                            LJ(str, straExitConfig2, true);
                        }
                    }
                }
            }
        }
    }

    public static Pair LIZLLL(String str, List list) {
        Map<String, C1729990v0k> map;
        C1730000v0l c1730000v0l;
        if (list == null) {
            return new Pair(Boolean.FALSE, null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            StraExitConfig straExitConfig = (StraExitConfig) it.next();
            if (!straExitConfig.isValidData()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exitConfig is invalid：");
                sb.append(FormatExtensionKtKt.toJSONString(straExitConfig));
                sb.append(' ');
                IMLog.i(StringBuilderCache.release(sb));
            } else {
                String exitTrigger = straExitConfig.getExitTrigger();
                StraExitConfig.Companion.getClass();
                if (Intrinsics.areEqual(exitTrigger, StraExitConfig.EXIT_TRIGGER_TASK_FINISH)) {
                    if (((Boolean) AcbExitTaskEnable.LIZ.getValue()).booleanValue()) {
                        if (LIZ == null) {
                            C384030Eus c384030Eus = (C384030Eus) GsonUtil.LJII(C384030Eus.class, C1754050vdY.LJ().LJJJJLI("key_task_finish_data"));
                            LIZ = c384030Eus;
                            if (c384030Eus == null) {
                                LIZ = new C384030Eus();
                            }
                        }
                        C384030Eus c384030Eus2 = LIZ;
                        if (c384030Eus2 != null && (map = c384030Eus2.LIZ) != null) {
                            C1729990v0k c1729990v0k = (C1729990v0k) ((LinkedHashMap) map).get(straExitConfig.getKey());
                            if (c1729990v0k == null) {
                                continue;
                            } else {
                                if (Intrinsics.areEqual(straExitConfig.getDimension(), StraExitConfig.DIMENSION_CONVERSATION)) {
                                    c1730000v0l = (C1730000v0l) ((LinkedHashMap) c1729990v0k.LIZIZ).get(str);
                                } else {
                                    c1730000v0l = c1729990v0k.LIZ;
                                }
                                if (c1730000v0l != null) {
                                    IMModuleTag iMModuleTag = IMModuleTag.ActionBar;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("exit btn ");
                                    sb2.append(straExitConfig.getKey());
                                    sb2.append(" count:");
                                    sb2.append(c1730000v0l.LIZ());
                                    sb2.append(" threshold:");
                                    sb2.append(straExitConfig.getThreshold());
                                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (c1730000v0l.LIZ() >= straExitConfig.getThreshold() && jCurrentTimeMillis > c1730000v0l.LIZIZ()) {
                                        double dLIZIZ = ((jCurrentTimeMillis - c1730000v0l.LIZIZ()) * 1.0d) / 86400000;
                                        if (dLIZIZ < straExitConfig.getExitDays()) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("exit btn ");
                                            sb3.append(straExitConfig.getKey());
                                            sb3.append(" duration:");
                                            sb3.append(dLIZIZ);
                                            sb3.append(" exitDays:");
                                            sb3.append(straExitConfig.getExitDays());
                                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                                            return new Pair(Boolean.TRUE, straExitConfig);
                                        }
                                        c1730000v0l.LIZJ(0);
                                        c1730000v0l.LIZLLL(0L);
                                        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                                        String strLIZ = C397001Zl.LIZ(LIZ);
                                        if (strLIZ == null) {
                                            strLIZ = "";
                                        }
                                        c1754050vdYLJ.LJLLI("key_task_finish_data", strLIZ);
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    C1730000v0l c1730000v0lLIZJ = LIZJ(str, straExitConfig);
                    if (c1730000v0lLIZJ == null) {
                        c1730000v0lLIZJ = new C1730000v0l();
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    IMModuleTag iMModuleTag2 = IMModuleTag.ActionBar;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("exit btn ");
                    sb4.append(straExitConfig.getKey());
                    sb4.append(" count:");
                    sb4.append(c1730000v0lLIZJ.LIZ());
                    sb4.append(" threshold:");
                    sb4.append(straExitConfig.getThreshold());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
                    if (c1730000v0lLIZJ.LIZ() >= straExitConfig.getThreshold() && jCurrentTimeMillis2 > c1730000v0lLIZJ.LIZIZ()) {
                        double dLIZIZ2 = ((jCurrentTimeMillis2 - c1730000v0lLIZJ.LIZIZ()) * 1.0d) / 86400000;
                        if (dLIZIZ2 < straExitConfig.getExitDays()) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("exit btn ");
                            sb5.append(straExitConfig.getKey());
                            sb5.append(" duration:");
                            sb5.append(dLIZIZ2);
                            sb5.append(" exitDays:");
                            sb5.append(straExitConfig.getExitDays());
                            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
                            return new Pair(Boolean.TRUE, straExitConfig);
                        }
                        if (straExitConfig.isValidData()) {
                            LJFF(str, straExitConfig, new C1730000v0l());
                        }
                    }
                }
            }
        }
        return new Pair(Boolean.FALSE, null);
    }

    public static boolean LJ(String str, StraExitConfig straExitConfig, boolean z) {
        if (!straExitConfig.isValidData()) {
            return false;
        }
        C1730000v0l c1730000v0lLIZJ = LIZJ(str, straExitConfig);
        if (c1730000v0lLIZJ == null) {
            c1730000v0lLIZJ = new C1730000v0l();
        }
        if (c1730000v0lLIZJ.LIZ() >= straExitConfig.getThreshold() || (z && DateUtils.isSameDay(c1730000v0lLIZJ.LIZIZ()))) {
            return false;
        }
        c1730000v0lLIZJ.LIZJ(c1730000v0lLIZJ.LIZ() + 1);
        Long lValueOf = Long.valueOf(TimeUtils.getTodayEndTime() - 2);
        Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
        if (!z) {
            lValueOf = lValueOf2;
        }
        c1730000v0lLIZJ.LIZLLL(lValueOf.longValue());
        LJFF(str, straExitConfig, c1730000v0lLIZJ);
        if (c1730000v0lLIZJ.LIZ() != straExitConfig.getThreshold()) {
            return false;
        }
        return true;
    }

    public static void LJFF(String str, StraExitConfig straExitConfig, C1730000v0l c1730000v0l) {
        String strLIZIZ = LIZIZ(str, straExitConfig);
        String strLJIIL = GsonUtil.LJIIL(c1730000v0l);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExitRuleUtil setRecord json ");
        sb.append(strLIZIZ);
        sb.append(' ');
        sb.append(strLJIIL);
        IMLog.i(StringBuilderCache.release(sb));
        String dimension = straExitConfig.getDimension();
        StraExitConfig.Companion.getClass();
        if (Intrinsics.areEqual(dimension, StraExitConfig.DIMENSION_DEVICE)) {
            C1754050vdY.LJ().LIZIZ.storeString(strLIZIZ, strLJIIL);
        } else {
            C1754050vdY.LJ().LJLLI(strLIZIZ, strLJIIL);
        }
    }
}
