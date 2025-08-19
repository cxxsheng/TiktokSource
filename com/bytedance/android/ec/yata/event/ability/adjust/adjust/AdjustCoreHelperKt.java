package com.bytedance.android.ec.yata.event.ability.adjust.adjust;

import X.C01XP;
import X.C0E3G;
import X.C0E62;
import X.C1829820xbl;
import X.C1830300xcX;
import X.C1HYP;
import X.C2406161J1f;
import X.C359060Dvh;
import X.C363060E5d;
import X.C363340E6f;
import X.C363640E7j;
import X.C363660E7l;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS106S1000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class AdjustCoreHelperKt {
    public static final boolean LIZLLL(C363060E5d c363060E5d) {
        Map<String, Object> mapLIZ;
        if (!Intrinsics.areEqual(c363060E5d.LJIIJ(), "adjust") || ((mapLIZ = c363060E5d.LIZ()) != null && !mapLIZ.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final Map<String, Object> LIZ(Map<String, ? extends Object> map) {
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                String key = entry.getKey();
                if ((!Intrinsics.areEqual(key, "__global")) && (!Intrinsics.areEqual(key, "__data")) && (!Intrinsics.areEqual(key, "__biz")) && (!Intrinsics.areEqual(key, "__request")) && (!Intrinsics.areEqual(key, "__uplink")) && (!Intrinsics.areEqual(key, "__adjustExpr")) && (!Intrinsics.areEqual(key, "__local"))) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
        return null;
    }

    public static final boolean LIZJ(List<C363060E5d> list) {
        List<C363060E5d> listLIZ;
        List<C363060E5d> listLJ;
        for (C363060E5d c363060E5d : CollectionsKt___CollectionsKt.filterNotNull(list)) {
            if (LIZLLL(c363060E5d)) {
                return true;
            }
            C359060Dvh c359060DvhLJIIIIZZ = c363060E5d.LJIIIIZZ();
            if (c359060DvhLJIIIIZZ != null && (listLJ = c359060DvhLJIIIIZZ.LJ()) != null && LIZJ(listLJ)) {
                return true;
            }
            C359060Dvh c359060DvhLJIIIIZZ2 = c363060E5d.LJIIIIZZ();
            if (c359060DvhLJIIIIZZ2 != null && (listLIZ = c359060DvhLJIIIIZZ2.LIZ()) != null && LIZJ(listLIZ)) {
                return true;
            }
        }
        return false;
    }

    public static final C01XP LIZIZ(Map<String, ? extends Object> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) entry.getKey(), new char[]{'.'}, false, 0, 6, (Object) null);
                Map mapAsMutableMap = linkedHashMap;
                int i = 0;
                for (Object obj : listSplit$default) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (i == listSplit$default.size() - 1) {
                        mapAsMutableMap.put(obj, value);
                    } else {
                        if (!TypeIntrinsics.isMutableMap(mapAsMutableMap.get(obj))) {
                            mapAsMutableMap.put(obj, new LinkedHashMap());
                        }
                        Object obj2 = mapAsMutableMap.get(obj);
                        if (obj2 != null) {
                            mapAsMutableMap = TypeIntrinsics.asMutableMap(obj2);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
                        }
                    }
                    i = i2;
                }
                arrayList.add(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("source_path", entry.getKey()), TuplesKt.to("target_path", entry.getKey())));
            }
            return new C01XP(linkedHashMap, arrayList);
        }
        return null;
    }

    public static final boolean LJ(Map map, Map map2) {
        boolean zAreEqual;
        if (map == null) {
            return false;
        }
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (TypeIntrinsics.isMutableMap(value)) {
                Map map3 = (Map) value;
                Object obj = map.get(key);
                if (!(obj instanceof Map)) {
                    obj = null;
                }
                zAreEqual = LJ((Map) obj, map3);
            } else {
                zAreEqual = Intrinsics.areEqual(map.get(key), value);
            }
            if (!zAreEqual) {
                return false;
            }
        }
        return true;
    }

    public static final C1HYP LJII(int i, List list, Map map) {
        boolean z;
        Object obj;
        if (list != null && !list.isEmpty()) {
            if (i >= list.size()) {
                return new C1HYP(null, false);
            }
            String str = (String) list.get(i);
            if (str.length() == 0) {
                z = true;
                obj = map;
            } else {
                if (map != null && map.containsKey(str)) {
                    z = true;
                } else {
                    z = false;
                    if (map == null) {
                        obj = null;
                    }
                }
                obj = map.get(str);
            }
            if (i == list.size() - 1) {
                if (z) {
                    if (i == 0 && str.length() == 0 && (obj instanceof Map) && obj != null) {
                        return new C1HYP(LIZ((Map) obj), true);
                    }
                    return new C1HYP(obj, true);
                }
                return new C1HYP(null, false);
            }
            if (obj instanceof Map) {
                return LJII(i + 1, list, (Map) obj);
            }
            return new C1HYP(null, false);
        }
        return new C1HYP(LIZ(map), true);
    }

    public static final boolean LJI(Map map, Object obj, List list, int i) {
        Object obj2;
        if (i >= list.size()) {
            return true;
        }
        String str = (String) list.get(i);
        if (i == list.size() - 1) {
            if (str.length() == 0) {
                obj2 = map;
            } else {
                obj2 = map.get(str);
            }
            if (obj instanceof Map) {
                Map map2 = (Map) obj;
                if (TypeIntrinsics.isMutableMap(obj2)) {
                    ((Map) obj2).putAll(map2);
                    return true;
                }
                if (str.length() > 0) {
                    map.put(str, obj);
                    return true;
                }
            } else if (str.length() > 0) {
                map.put(str, obj);
                return true;
            }
            return false;
        }
        Object obj3 = map.get(str);
        if (!TypeIntrinsics.isMutableMap(obj3)) {
            return false;
        }
        return LJI((Map) obj3, obj, list, i + 1);
    }

    public static final C2406161J1f LJFF(C0E3G c0e3g, String str, C01XP c01xp, C0E62 c0e62) {
        boolean z;
        Map linkedHashMap;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            AFLambdaS304S0000000_8 aFLambdaS304S0000000_8 = AFLambdaS304S0000000_8.get$arr$(67);
            yaTaLog.getClass();
            YaTaLog.LIZJ("adjust_AdjustCoreHelper", aFLambdaS304S0000000_8);
            YataErrorManager yataErrorManagerLIZLLL = c0e3g.LIZIZ.LIZLLL();
            C363660E7l c363660E7lLIZJ = C363640E7j.LIZJ();
            c363660E7lLIZJ.LIZ("renderNodeKey_isNullOrEmpty");
            C363340E6f.LIZ(c363660E7lLIZJ, c0e62);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("adjust要更新的节点【");
            sb.append(c0e62.LJIJJ());
            sb.append("】不在facade中");
            String strRelease = StringBuilderCache.release(sb);
            c363660E7lLIZJ.LJIIIZ = true;
            c363660E7lLIZJ.LJIIJ = strRelease;
            c363660E7lLIZJ.LIZJ();
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLIZJ);
            return new C2406161J1f(false, "renderNodeKey_isNullOrEmpty");
        }
        NodeData nodeDataLIZIZ = c0e3g.LIZIZ(str);
        if (nodeDataLIZIZ == null) {
            YaTaLog yaTaLog2 = YaTaLog.INSTANCE;
            AFLambdaS304S0000000_8 aFLambdaS304S0000000_82 = AFLambdaS304S0000000_8.get$arr$(68);
            yaTaLog2.getClass();
            YaTaLog.LIZJ("adjust_AdjustCoreHelper", aFLambdaS304S0000000_82);
            YataErrorManager yataErrorManagerLIZLLL2 = c0e3g.LIZIZ.LIZLLL();
            C363660E7l c363660E7lLIZJ2 = C363640E7j.LIZJ();
            c363660E7lLIZJ2.LIZ("adjust_node_data_not_found");
            C363340E6f.LIZ(c363660E7lLIZJ2, c0e62);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("adjust找不到要修改的节点【");
            sb2.append(c0e62.LJIJJ());
            sb2.append((char) 12305);
            String strRelease2 = StringBuilderCache.release(sb2);
            c363660E7lLIZJ2.LJIIIZ = true;
            c363660E7lLIZJ2.LJIIJ = strRelease2;
            c363660E7lLIZJ2.LIZJ();
            yataErrorManagerLIZLLL2.LIZIZ(c363660E7lLIZJ2);
            return new C2406161J1f(false, "data为空却要进行adjust操作");
        }
        if (nodeDataLIZIZ.getFields() == null) {
            nodeDataLIZIZ.LJIILJJIL(new LinkedHashMap());
        }
        Iterator it = ((ArrayList) c01xp.LIZ).iterator();
        while (it.hasNext()) {
            final Pair pair = (Pair) it.next();
            List list = (List) pair.getFirst();
            Map<String, Object> map = c01xp.LIZIZ;
            if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            Map<String, Object> mapLJ = c0e62.LJ();
            C1HYP c1hypLJII = LJII(0, list, MapsKt__MapsKt.plus(mapLJ, linkedHashMap));
            if (!c1hypLJII.LIZ) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("doMergeFields Adjust findAdjustFields failed. nodeKey is ");
                sb3.append(str);
                sb3.append(", trigger:");
                sb3.append(c0e62.LJIJ());
                String strRelease3 = StringBuilderCache.release(sb3);
                YaTaLog yaTaLog3 = YaTaLog.INSTANCE;
                Function0<String> function0 = new Function0<String>() { // from class: com.bytedance.android.ec.yata.event.ability.adjust.adjust.AdjustCoreHelperKt$yataDoMergeFields$3$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("去找数据但是数据不存在  sourcePath:");
                        sb4.append(pair.getFirst());
                        sb4.append("  targetPath:");
                        sb4.append(pair.getSecond());
                        return StringBuilderCache.release(sb4);
                    }
                };
                yaTaLog3.getClass();
                YaTaLog.LIZJ("adjust_AdjustCoreHelper", function0);
                C1830300xcX c1830300xcXLIZ = C1829820xbl.LIZ();
                if (c1830300xcXLIZ != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("去找数据但是数据不存在  sourcePath=");
                    sb4.append(pair.getFirst());
                    sb4.append("  targetPath=");
                    sb4.append(pair.getSecond());
                    c1830300xcXLIZ.LJFF("adjust_AdjustCoreHelper", StringBuilderCache.release(sb4));
                    c1830300xcXLIZ.LIZLLL(mapLJ);
                    c1830300xcXLIZ.LJ();
                }
                C363060E5d c363060E5dLJJI = c0e62.LJJI();
                if (c363060E5dLJJI == null || !c363060E5dLJJI.LJIIJJI()) {
                    YataErrorManager yataErrorManagerLIZLLL3 = c0e3g.LIZIZ.LIZLLL();
                    C363660E7l c363660E7lLIZJ3 = C363640E7j.LIZJ();
                    c363660E7lLIZJ3.LIZ("source_value_not_found");
                    C363340E6f.LIZ(c363660E7lLIZJ3, c0e62);
                    c363660E7lLIZJ3.LJIIIIZZ("error_msg", strRelease3);
                    c363660E7lLIZJ3.LJIIIIZZ("source_path", list.toString());
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("adjust source_path:");
                    sb5.append(list);
                    sb5.append("对应的值不存在");
                    String strRelease4 = StringBuilderCache.release(sb5);
                    c363660E7lLIZJ3.LJIIIZ = true;
                    c363660E7lLIZJ3.LJIIJ = strRelease4;
                    yataErrorManagerLIZLLL3.LIZIZ(c363660E7lLIZJ3);
                }
                return new C2406161J1f(false, "targetPath:keyPath在Fields中一定要能取到值");
            }
            List list2 = (List) pair.getSecond();
            c0e62.LJIILIIL();
            Map<String, Object> fields = nodeDataLIZIZ.getFields();
            if (fields == null) {
                Intrinsics.throwNpe();
            }
            if (!LJI(fields, c1hypLJII.LIZIZ, list2, 0)) {
                StringBuilder sb6 = new StringBuilder("数据没有填充成功");
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("renderNodeKey=");
                sb7.append(str);
                sb7.append(", vo=");
                sb7.append(nodeDataLIZIZ.getFields());
                sb7.append(", ");
                sb6.append(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("update_fields=");
                sb8.append(c1hypLJII.LIZIZ);
                sb8.append(", target_path=");
                sb8.append(list2);
                sb8.append('.');
                sb6.append(StringBuilderCache.release(sb8));
                String string = sb6.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
                YaTaLog yaTaLog4 = YaTaLog.INSTANCE;
                ALambdaS106S1000000_8 aLambdaS106S1000000_8 = new ALambdaS106S1000000_8(string, 1);
                yaTaLog4.getClass();
                YaTaLog.LIZJ("adjust_AdjustCoreHelper", aLambdaS106S1000000_8);
                C363060E5d c363060E5dLJJI2 = c0e62.LJJI();
                if (c363060E5dLJJI2 == null || !c363060E5dLJJI2.LJIIJJI()) {
                    YataErrorManager yataErrorManagerLIZLLL4 = c0e3g.LIZIZ.LIZLLL();
                    C363660E7l c363660E7lLIZJ4 = C363640E7j.LIZJ();
                    c363660E7lLIZJ4.LIZ("doMergeFields_adjust_fillAdjustFields_failed");
                    C363340E6f.LIZ(c363660E7lLIZJ4, c0e62);
                    c363660E7lLIZJ4.LJIIIIZZ("error_msg", string);
                    c363660E7lLIZJ4.LJIIIIZZ("target_path", list2.toString());
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("adjust target_path:");
                    sb9.append(list2);
                    sb9.append("对应的位置不存在");
                    String strRelease5 = StringBuilderCache.release(sb9);
                    c363660E7lLIZJ4.LJIIIZ = true;
                    c363660E7lLIZJ4.LJIIJ = strRelease5;
                    yataErrorManagerLIZLLL4.LIZIZ(c363660E7lLIZJ4);
                }
                return new C2406161J1f(false, "doMergeFields_adjust_fillAdjustFields_failed");
            }
        }
        return new C2406161J1f(true, null);
    }
}
