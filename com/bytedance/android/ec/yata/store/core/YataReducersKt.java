package com.bytedance.android.ec.yata.store.core;

import X.C0E5Z;
import X.C0E6X;
import X.C2075707xw;
import X.C362240E1z;
import X.C363070E5e;
import X.C363290E6a;
import X.C363640E7j;
import X.C363660E7l;
import X.InterfaceC363090E5g;
import X.InterfaceC363490E6u;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.Facade;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class YataReducersKt {
    public static final List<InterfaceC363490E6u> LJ(InterfaceC363090E5g interfaceC363090E5g) {
        List<String> arrayList;
        Facade facadeLJIIJ;
        YataProtocol yataProtocolLIZIZ = interfaceC363090E5g.LIZIZ();
        InterfaceC363490E6u interfaceC363490E6u = null;
        if (yataProtocolLIZIZ == null || (facadeLJIIJ = yataProtocolLIZIZ.LJIIJ()) == null || (arrayList = facadeLJIIJ.LJIIIIZZ()) == null) {
            arrayList = new ArrayList<>();
        }
        ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(interfaceC363090E5g, 5);
        int size = arrayList.size() - 1;
        InterfaceC363490E6u[] interfaceC363490E6uArr = new InterfaceC363490E6u[arrayList.size()];
        for (int i = 0; i <= size; i++) {
            interfaceC363490E6u = (InterfaceC363490E6u) aLambdaS944S0100000_7.invoke(arrayList.get(i), new C363070E5e(i, interfaceC363490E6u));
            interfaceC363490E6uArr[i] = interfaceC363490E6u;
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.filterNotNull(ArraysKt___ArraysKt.toMutableList(interfaceC363490E6uArr)));
    }

    public static final void LIZ(String str, Map<String, List<String>> map) {
        List<String> listRemove = map.remove(str);
        if (listRemove != null) {
            Iterator<T> it = listRemove.iterator();
            while (it.hasNext()) {
                LIZ((String) it.next(), map);
            }
        }
    }

    public static final C0E6X LIZLLL(String str, InterfaceC363090E5g interfaceC363090E5g) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            YataErrorManager yataErrorManagerLIZLLL = interfaceC363090E5g.LIZ().LIZ().LIZLLL();
            C363660E7l c363660E7l = new C363660E7l(1662, "STRUCTURE_TREE_UPDATE_FAILED");
            c363660E7l.LIZJ();
            c363660E7l.LIZ("updateAtomicFacadeTree_key_null");
            c363660E7l.LJIIIZ = true;
            c363660E7l.LJIIJ = "Facade树更新异常";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7l);
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            AFLambdaS303S0000000_7 aFLambdaS303S0000000_7 = AFLambdaS303S0000000_7.get$arr$(199);
            yaTaLog.getClass();
            YaTaLog.LIZJ("YataReducers", aFLambdaS303S0000000_7);
            return null;
        }
        C0E6X c0e6x = new C0E6X(str, interfaceC363090E5g);
        c0e6x.LJI(null);
        return c0e6x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZJ(YataProtocol yataProtocol, YataProtocol yataProtocol2, C362240E1z c362240E1z, Strategy strategy) {
        List<C363290E6a> listLJFF;
        Map<String, Object> fields;
        Object obj;
        Boolean boolLJIIIZ;
        Object obj2;
        yataProtocol.LJIL(yataProtocol2.getGlobal());
        yataProtocol.LJJ(yataProtocol2.LJIIJJI());
        yataProtocol.LJIJJ(yataProtocol2.LJIIIZ());
        yataProtocol.LJJI(yataProtocol2.LJIILL());
        yataProtocol.LJIIZILJ(yataProtocol2.LJ());
        IYaTaInstance iYaTaInstance = c362240E1z.LIZ;
        C2075707xw c2075707xw = c362240E1z.LIZJ;
        if (yataProtocol.getData() == null) {
            yataProtocol.LJIJI(new LinkedHashMap());
        }
        Map<String, NodeData> data = yataProtocol.getData();
        Map<String, NodeData> data2 = yataProtocol2.getData();
        if (data2 != null) {
            for (Map.Entry<String, NodeData> entry : data2.entrySet()) {
                String key = entry.getKey();
                NodeData value = entry.getValue();
                if (data == 0) {
                    Intrinsics.throwNpe();
                }
                NodeData nodeData = (NodeData) data.get(key);
                if (nodeData != null && (fields = nodeData.getFields()) != null && !fields.isEmpty()) {
                    Map<String, Object> fields2 = value.getFields();
                    if (fields2 == null || fields2.isEmpty()) {
                        value.LJIILJJIL(new LinkedHashMap());
                    }
                    Map<String, Object> fields3 = value.getFields();
                    if (fields3 != 0) {
                        Map<String, Object> fields4 = nodeData.getFields();
                        if (fields4 != null) {
                            obj = fields4.get("custom");
                        } else {
                            obj = null;
                        }
                        Object obj3 = fields3.get("custom");
                        if (obj3 != null && !(obj3 instanceof Map)) {
                            YataErrorManager yataErrorManagerLIZLLL = iYaTaInstance.LIZLLL();
                            C363660E7l c363660E7lLJIIIZ = C363640E7j.LJIIIZ();
                            c363660E7lLJIIIZ.LIZ("custom_not_valid");
                            c363660E7lLJIIIZ.LJIIIZ = true;
                            c363660E7lLJIIIZ.LJIIJ = "custom具有特殊语意，不能作为其他用途使用";
                            c363660E7lLJIIIZ.LJII(value.LJIIJ());
                            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJIIIZ);
                        }
                        if (obj != null) {
                            if (obj3 != null) {
                                HashMap map = new HashMap();
                                if (!(obj instanceof Map)) {
                                    obj = null;
                                }
                                Map map2 = (Map) obj;
                                if (map2 != null) {
                                    map.putAll(map2);
                                }
                                if (!(obj3 instanceof Map)) {
                                    obj3 = null;
                                }
                                Map map3 = (Map) obj3;
                                if (map3 != null) {
                                    map.putAll(map3);
                                }
                                Pair pair = TuplesKt.to("custom", map);
                                fields3.put(pair.getFirst(), pair.getSecond());
                            } else {
                                Pair pair2 = TuplesKt.to("custom", obj);
                                fields3.put(pair2.getFirst(), pair2.getSecond());
                            }
                        }
                        if (c2075707xw != null && !c2075707xw.LIZ.isEmpty()) {
                            C0E5Z c0e5zLJIIIIZZ = value.LJIIIIZZ();
                            if (c0e5zLJIIIIZZ != null) {
                                boolLJIIIZ = c0e5zLJIIIIZZ.LJIIIZ();
                            } else {
                                boolLJIIIZ = null;
                            }
                            if (Intrinsics.areEqual(boolLJIIIZ, Boolean.TRUE) || (c0e5zLJIIIIZZ != null && c0e5zLJIIIIZZ.LJIIZILJ())) {
                                for (Object obj4 : c2075707xw.LIZ) {
                                    if (fields4 != null) {
                                        obj2 = fields4.get(obj4);
                                    } else {
                                        obj2 = null;
                                    }
                                    Object obj5 = fields3.get(obj4);
                                    if (obj2 != null && obj5 == null) {
                                        Pair pair3 = TuplesKt.to(obj4, obj2);
                                        fields3.put(pair3.getFirst(), pair3.getSecond());
                                    }
                                }
                            }
                        }
                    }
                }
                Pair pair4 = TuplesKt.to(key, value);
                data.put(pair4.getFirst(), pair4.getSecond());
            }
        }
        List<C363290E6a> listLJFF2 = yataProtocol2.LJFF();
        if (listLJFF2 != null) {
            for (Object obj6 : listLJFF2) {
                if (yataProtocol.LJFF() == null) {
                    yataProtocol.LJIJ(new ArrayList());
                }
                List<C363290E6a> listLJFF3 = yataProtocol.LJFF();
                if (listLJFF3 != null && !listLJFF3.contains(obj6) && (listLJFF = yataProtocol.LJFF()) != 0) {
                    listLJFF.add(obj6);
                }
            }
        }
        LIZIZ(yataProtocol, strategy, false, c362240E1z.LIZ, yataProtocol2);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.bytedance.android.ec.yata.common.protocol.YataProtocol r14, com.bytedance.android.ec.yata.common.protocol.Strategy r15, boolean r16, com.bytedance.android.ec.yata.common.biz.IYaTaInstance r17, com.bytedance.android.ec.yata.common.protocol.YataProtocol r18) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.store.core.YataReducersKt.LIZIZ(com.bytedance.android.ec.yata.common.protocol.YataProtocol, com.bytedance.android.ec.yata.common.protocol.Strategy, boolean, com.bytedance.android.ec.yata.common.biz.IYaTaInstance, com.bytedance.android.ec.yata.common.protocol.YataProtocol):void");
    }
}
