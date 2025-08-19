package com.bytedance.android.ec.yata.event.common;

import X.C0D3Q;
import X.C0E6Y;
import X.C1829820xbl;
import X.C1830300xcX;
import X.C363640E7j;
import X.C363660E7l;
import X.InterfaceC352200Dkd;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.expr.IYataExprFunction;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS891S0100000_7;

/* loaded from: classes53.dex */
public final class YataReduceExprFunction implements IYataExprFunction {
    public final IYaTaInstance LIZ;
    public final Function0<Map<String, InterfaceC352200Dkd>> LIZIZ;

    @Override // com.bytedance.android.ec.yata.common.expr.IYataExprFunction
    public final Object execute(List<? extends Object> list) {
        Object orNull;
        Object orNull2;
        Object orNull3;
        Object orNull4;
        Object orNull5;
        Map<String, Object> mapLIZ = null;
        if (list != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            orNull = null;
        }
        if (!(orNull instanceof List)) {
            orNull = null;
        }
        List listEmptyList = (List) orNull;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            Object obj = ((Map) it.next()).get("node_key");
            if (!(obj instanceof String)) {
                obj = null;
            }
            arrayList.add(obj);
        }
        List<C0E6Y> listLJIJI = this.LIZ.LJIJI(new ALambdaS891S0100000_7(arrayList, (List<C0D3Q>) 44));
        if (list != null) {
            orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
        } else {
            orNull2 = null;
        }
        if (!(orNull2 instanceof String)) {
            orNull2 = null;
        }
        String str = (String) orNull2;
        if (str == null) {
            YataErrorManager yataErrorManagerLIZLLL = this.LIZ.LIZLLL();
            C363660E7l c363660E7lLJII = C363640E7j.LJII();
            c363660E7lLJII.LIZ("exprFuncName_is_not_string");
            if (list != null) {
                orNull5 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
            } else {
                orNull5 = null;
            }
            c363660E7lLJII.LJIIIIZZ("error_msg", String.valueOf(orNull5));
            c363660E7lLJII.LJIIIZ = true;
            c363660E7lLJII.LJIIJ = "表达式执行结果类型不匹配";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJII);
        }
        if (list != null) {
            orNull3 = CollectionsKt___CollectionsKt.getOrNull(list, 2);
        } else {
            orNull3 = null;
        }
        if (!(orNull3 instanceof Map)) {
            orNull3 = null;
        }
        Map<String, ? extends Object> mapEmptyMap = (Map) orNull3;
        if (mapEmptyMap == null) {
            YataErrorManager yataErrorManagerLIZLLL2 = this.LIZ.LIZLLL();
            C363660E7l c363660E7lLJII2 = C363640E7j.LJII();
            c363660E7lLJII2.LIZ("upstream_fields_is_not_map");
            if (list != null) {
                orNull4 = CollectionsKt___CollectionsKt.getOrNull(list, 2);
            } else {
                orNull4 = null;
            }
            c363660E7lLJII2.LJIIIIZZ("error_msg", String.valueOf(orNull4));
            c363660E7lLJII2.LJIIIZ = true;
            c363660E7lLJII2.LJIIJ = "表达式执行结果类型不匹配";
            yataErrorManagerLIZLLL2.LIZIZ(c363660E7lLJII2);
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        InterfaceC352200Dkd interfaceC352200Dkd = this.LIZIZ.invoke().get(str);
        if (interfaceC352200Dkd == null) {
            YataErrorManager yataErrorManagerLIZLLL3 = this.LIZ.LIZLLL();
            C363660E7l c363660E7l = new C363660E7l(5003, "EXPRESSION_FUNC_NOT_FOUND");
            c363660E7l.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("self_expr_func_not_found:");
            sb.append(str);
            c363660E7l.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exprFuncName:");
            sb2.append(str);
            c363660E7l.LJIIIIZZ("error_msg", StringBuilderCache.release(sb2));
            c363660E7l.LJIIIZ = true;
            c363660E7l.LJIIJ = "yataReduce自定义函数缺失";
            yataErrorManagerLIZLLL3.LIZIZ(c363660E7l);
        } else {
            mapLIZ = interfaceC352200Dkd.LIZ(listLJIJI, mapEmptyMap);
        }
        C1830300xcX c1830300xcXLIZ = C1829820xbl.LIZ();
        if (c1830300xcXLIZ != null) {
            c1830300xcXLIZ.LJFF("ExprFunctionCenter", "yataReduce");
            c1830300xcXLIZ.LIZIZ("函数入参", list);
            c1830300xcXLIZ.LIZJ("计算结果", mapLIZ);
            c1830300xcXLIZ.LJ();
        }
        return mapLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public YataReduceExprFunction(IYaTaInstance iYaTaInstance, Function0<? extends Map<String, ? extends InterfaceC352200Dkd>> function0) {
        this.LIZ = iYaTaInstance;
        this.LIZIZ = function0;
    }
}
