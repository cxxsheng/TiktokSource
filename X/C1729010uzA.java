package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutTrackSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.preload.TimeCostTestKt$mob$1;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0uzA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729010uzA {
    public static final C1729030uzC LIZ = new C1729030uzC();
    public static C1729030uzC LIZIZ = new C1729030uzC();
    public static C1729030uzC LIZJ = new C1729030uzC();
    public static boolean LIZLLL;

    public static final Map<String, String> LIZLLL() {
        return LJI(LIZ);
    }

    public static final List<Map<String, String>> LJ() {
        C1729030uzC c1729030uzC = LIZJ;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) c1729030uzC.LJI).entrySet()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("type", entry.getKey());
            linkedHashMap.putAll(LJI((C1729030uzC) entry.getValue()));
            arrayList.add(linkedHashMap);
            for (Map.Entry entry2 : ((LinkedHashMap) ((C1729030uzC) entry.getValue()).LJI).entrySet()) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("type", entry2.getKey());
                linkedHashMap2.put("main_type", entry.getKey());
                linkedHashMap2.putAll(LJI((C1729030uzC) entry2.getValue()));
                arrayList.add(linkedHashMap2);
            }
        }
        return arrayList;
    }

    public static final void LJFF() {
        long jLongValue;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_PROFILE_CELL;
        C1729030uzC c1729030uzC = LIZ;
        StringBuilder sb = new StringBuilder();
        Iterator it = ((LinkedHashMap) c1729030uzC.LIZJ).entrySet().iterator();
        while (it.hasNext()) {
            String tag = (String) ((Map.Entry) it.next()).getKey();
            Intrinsics.checkNotNullParameter(tag, "tag");
            C1729030uzC c1729030uzC2 = LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(tag);
            sb2.append(" average cost = ");
            Long l = (Long) ((LinkedHashMap) c1729030uzC2.LIZJ).get(tag);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            sb2.append(jLongValue);
            sb2.append(" us, run ");
            sb2.append(((LinkedHashMap) c1729030uzC2.LIZLLL).get(tag));
            sb2.append(" times");
            sb.append(StringBuilderCache.release(sb2));
            sb.append("\n");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cache times = ");
        sb3.append(c1729030uzC.LJII);
        sb.append(StringBuilderCache.release(sb3));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        IMLog2.LIZJ(iMModuleTag, string);
        C1729030uzC c1729030uzC3 = LIZ;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new TimeCostTestKt$mob$1(LJI(c1729030uzC3), null), 3, null);
        ((LinkedHashMap) c1729030uzC3.LIZLLL).clear();
        ((LinkedHashMap) c1729030uzC3.LIZJ).clear();
        ((LinkedHashMap) c1729030uzC3.LJ).clear();
        ((LinkedHashMap) c1729030uzC3.LJFF).clear();
        c1729030uzC3.LJII = 0;
        c1729030uzC3.LJIIIIZZ = 0;
    }

    public static final Map<String, String> LJI(C1729030uzC c1729030uzC) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LIZ(c1729030uzC, "createHolder", "create"));
        linkedHashMap.putAll(LIZ(c1729030uzC, "bindHolder", "bind"));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Integer num = (Integer) ((LinkedHashMap) c1729030uzC.LIZLLL).get("createHolder");
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = (Integer) ((LinkedHashMap) c1729030uzC.LIZLLL).get("bindHolder");
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                linkedHashMap2.put("cache_times", String.valueOf(c1729030uzC.LJII));
                linkedHashMap2.put("cache_rate", String.valueOf(c1729030uzC.LJII / iIntValue));
                linkedHashMap2.put("cache_for_cell_rate", String.valueOf(c1729030uzC.LJII / c1729030uzC.LJIIIIZZ));
                linkedHashMap2.put("bind_speed", String.valueOf((c1729030uzC.LIZIZ - c1729030uzC.LIZ) / iIntValue2));
                linkedHashMap2.put("scroll_time", String.valueOf(c1729030uzC.LIZIZ - c1729030uzC.LIZ));
            }
        }
        linkedHashMap.putAll(linkedHashMap2);
        if (((Boolean) ChatLinearLayoutTrackSettings.LIZ.getValue()).booleanValue()) {
            linkedHashMap.putAll(LIZ(c1729030uzC, "measure_item", "measure"));
            linkedHashMap.putAll(LIZ(c1729030uzC, "layout_item", "layout"));
            linkedHashMap.putAll(LIZ(c1729030uzC, "add_item", "add"));
            linkedHashMap.putAll(LIZ(c1729030uzC, "remove_item", "remove"));
        }
        return linkedHashMap;
    }

    public static final void LIZIZ(C1729040uzD tag, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        Pair pair = new Pair(block.invoke(), Long.valueOf((System.nanoTime() - System.nanoTime()) / 1000));
        LJII(LIZ, tag, ((Number) pair.getSecond()).longValue());
        LJII(LIZIZ, tag, ((Number) pair.getSecond()).longValue());
    }

    public static final void LIZJ(String tag, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        Pair pair = new Pair(block.invoke(), Long.valueOf((System.nanoTime() - System.nanoTime()) / 1000));
        LJIIIIZZ(LIZ, tag, ((Number) pair.getSecond()).longValue(), null);
        LJIIIIZZ(LIZIZ, tag, ((Number) pair.getSecond()).longValue(), null);
    }

    public static final void LJII(C1729030uzC c1729030uzC, C1729040uzD c1729040uzD, long j) {
        LJIIIIZZ(c1729030uzC, c1729040uzD.LIZ, j, c1729040uzD.LIZIZ);
        if (c1729040uzD.LIZIZ.length() != 0) {
            C1729030uzC c1729030uzC2 = (C1729030uzC) ((LinkedHashMap) c1729030uzC.LJI).get(c1729040uzD.LIZIZ);
            if (c1729030uzC2 == null) {
                c1729030uzC2 = new C1729030uzC();
                c1729030uzC.LJI.put(c1729040uzD.LIZIZ, c1729030uzC2);
            }
            LJIIIIZZ(c1729030uzC2, c1729040uzD.LIZ, j, null);
            String str = c1729040uzD.LIZJ;
            if (str != null && str.length() != 0) {
                C1729030uzC c1729030uzC3 = (C1729030uzC) ((LinkedHashMap) c1729030uzC2.LJI).get(c1729040uzD.LIZJ);
                if (c1729030uzC3 == null) {
                    c1729030uzC3 = new C1729030uzC();
                    c1729030uzC2.LJI.put(c1729040uzD.LIZJ, c1729030uzC3);
                }
                LJIIIIZZ(c1729030uzC3, c1729040uzD.LIZ, j, null);
            }
        }
    }

    public static final Map<String, String> LIZ(C1729030uzC c1729030uzC, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long l = (Long) ((LinkedHashMap) c1729030uzC.LIZJ).get(str);
        if (l != null) {
            long jLongValue = l.longValue();
            Integer num = (Integer) ((LinkedHashMap) c1729030uzC.LIZLLL).get(str);
            if (num != null) {
                int iIntValue = num.intValue();
                Long l2 = (Long) ((LinkedHashMap) c1729030uzC.LJ).get(str);
                if (l2 != null) {
                    long jLongValue2 = l2.longValue();
                    Object obj = ((LinkedHashMap) c1729030uzC.LJFF).get(str);
                    if (jLongValue > 0 && iIntValue > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str2);
                        sb.append("_average");
                        linkedHashMap.put(StringBuilderCache.release(sb), String.valueOf(jLongValue));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str2);
                        sb2.append("_times");
                        linkedHashMap.put(StringBuilderCache.release(sb2), String.valueOf(iIntValue));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str2);
                        sb3.append("_max");
                        linkedHashMap.put(StringBuilderCache.release(sb3), String.valueOf(jLongValue2));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(str2);
                        sb4.append("_all");
                        linkedHashMap.put(StringBuilderCache.release(sb4), String.valueOf(iIntValue * jLongValue));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(str2);
                        sb5.append("_max_type");
                        String strRelease = StringBuilderCache.release(sb5);
                        if (obj == null) {
                            obj = "";
                        }
                        linkedHashMap.put(strRelease, obj);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static final void LJIIIIZZ(C1729030uzC c1729030uzC, String str, long j, String str2) {
        long jLongValue;
        int iIntValue;
        long jLongValue2;
        long j2;
        Long l = (Long) ((LinkedHashMap) c1729030uzC.LIZJ).get(str);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Integer num = (Integer) ((LinkedHashMap) c1729030uzC.LIZLLL).get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Long l2 = (Long) ((LinkedHashMap) c1729030uzC.LJ).get(str);
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = 0;
        }
        if (jLongValue == 0) {
            j2 = j;
        } else {
            long j3 = iIntValue + 1;
            j2 = (j / j3) + ((jLongValue * iIntValue) / j3);
        }
        c1729030uzC.LIZJ.put(str, Long.valueOf(j2));
        c1729030uzC.LIZLLL.put(str, Integer.valueOf(iIntValue + 1));
        if (jLongValue2 < j) {
            Map<String, String> map = c1729030uzC.LJFF;
            if (str2 == null) {
                str2 = "";
            }
            map.put(str, str2);
            c1729030uzC.LJ.put(str, Long.valueOf(j));
        }
    }
}
