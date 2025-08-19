package com.bytedance.android.ec.yata.event.ability.adjust.adjustexpr;

import X.C0E3G;
import X.C0E62;
import X.C0E6L;
import X.C0E76;
import X.C1829820xbl;
import X.C1830300xcX;
import X.C2406171J1g;
import X.C363060E5d;
import X.C363340E6f;
import X.C363480E6t;
import X.C363620E7h;
import X.C363640E7j;
import X.C363650E7k;
import X.C363660E7l;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.expr.IExprFunctionAbility;
import com.bytedance.android.ec.yata.common.expr.YataExprResult;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.patch.PatchInfo;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.event.common.YataExprHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;

/* loaded from: classes53.dex */
public final class AdjustUpdateListItem {
    public final IYaTaInstance LIZ;
    public final C0E62 LIZIZ;
    public final C0E3G LIZJ;
    public final Map<String, Object> LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;
    public final List<String> LJI;
    public final C363480E6t LJII;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v87, types: [X.0E62] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [X.0xcX] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    public final C0E76 LIZ() {
        ?? ListOf;
        ?? r11;
        C363660E7l c363660E7lLIZJ;
        String message;
        C2406171J1g c2406171J1gLIZ = YataExprHelper.LIZ(this.LIZ, this.LIZIZ, this.LJFF, MapsKt__MapsKt.plus(this.LIZIZ.LJ(), MapsKt__MapsKt.emptyMap()));
        NodeData nodeDataLIZIZ = null;
        if (c2406171J1gLIZ.LIZ) {
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            AFLambdaS304S0000000_8 aFLambdaS304S0000000_8 = AFLambdaS304S0000000_8.get$arr$(75);
            yaTaLog.getClass();
            YaTaLog.LIZJ("adjustExpr_AdjustUpdateListItem", aFLambdaS304S0000000_8);
            return new C0E76(false, c2406171J1gLIZ.LIZIZ, null, null);
        }
        if (!c2406171J1gLIZ.LIZJ) {
            YaTaLog yaTaLog2 = YaTaLog.INSTANCE;
            AFLambdaS304S0000000_8 aFLambdaS304S0000000_82 = AFLambdaS304S0000000_8.get$arr$(76);
            yaTaLog2.getClass();
            YaTaLog.LJIIIZ("adjustExpr_AdjustUpdateListItem", aFLambdaS304S0000000_82);
            return new C0E76(true, null, Boolean.FALSE, null);
        }
        YaTaLog.INSTANCE.d("adjustExpr_AdjustUpdateListItem", AFLambdaS304S0000000_8.get$arr$(77));
        List<String> list = this.LJI;
        if (list != null) {
            for (String str : list) {
                YataExprResult yataExprResultEvaluate = this.LIZ.LJIIJJI().LIZLLL().evaluate(str, this.LIZIZ.LJ());
                if (yataExprResultEvaluate.LIZ) {
                    YataErrorManager yataErrorManagerLIZLLL = this.LIZ.LIZLLL();
                    C363660E7l c363660E7lLJI = C363640E7j.LJI();
                    c363660E7lLJI.LIZ("preprocess_expr_throwable");
                    C363340E6f.LIZ(c363660E7lLJI, this.LIZIZ);
                    c363660E7lLJI.LJFF(yataExprResultEvaluate);
                    c363660E7lLJI.LJIIIZ = true;
                    c363660E7lLJI.LJIIJ = "表达式执行异常";
                    yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJI);
                    YaTaLog yaTaLog3 = YaTaLog.INSTANCE;
                    ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(yataExprResultEvaluate, 85);
                    Throwable th = yataExprResultEvaluate.LJ;
                    yaTaLog3.getClass();
                    YaTaLog.LIZLLL("adjustExpr_AdjustUpdateListItem", aLambdaS838S0100000_7, th);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preprocess表达式异常 errorExpr=");
                    sb.append(yataExprResultEvaluate.LIZLLL);
                    sb.append("  errorMsg=");
                    Throwable th2 = yataExprResultEvaluate.LJ;
                    if (th2 != null) {
                        message = th2.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    return new C0E76(false, StringBuilderCache.release(sb), Boolean.TRUE, null);
                }
                Object obj = yataExprResultEvaluate.LIZJ;
                if (!(obj instanceof Map)) {
                    obj = null;
                }
                Map<String, ? extends Object> map = (Map) obj;
                C1830300xcX c1830300xcXLIZ = C1829820xbl.LIZ();
                if (c1830300xcXLIZ != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preprocess 执行");
                    sb2.append(str);
                    sb2.append(" 获取数据 输入如下");
                    c1830300xcXLIZ.LJFF("adjustExpr_AdjustUpdateListItem", StringBuilderCache.release(sb2));
                    c1830300xcXLIZ.LIZLLL(map);
                    c1830300xcXLIZ.LJ();
                }
                this.LIZIZ.LJJIIJ(map);
            }
        }
        Map<String, Object> mapLJ = this.LIZIZ.LJ();
        Map<String, NodeData> mapLIZJ = this.LIZJ.LIZJ();
        String strLJIJJ = this.LIZIZ.LJIJJ();
        List<String> list2 = this.LJ;
        if (list2 != null && !list2.isEmpty()) {
            ListOf = new ArrayList();
            if (mapLIZJ != null) {
                for (Map.Entry<String, NodeData> entry : mapLIZJ.entrySet()) {
                    String key = entry.getKey();
                    Map<String, Object> fields = entry.getValue().getFields();
                    if (fields == null && (fields = MapsKt__MapsKt.emptyMap()) == null) {
                        fields = MapsKt__MapsKt.emptyMap();
                    }
                    if (YataExprHelper.LIZIZ(this.LIZ, this.LJ, MapsKt__MapsKt.plus(mapLJ, fields)).LIZJ) {
                        ListOf.add(key);
                    }
                }
            }
        } else {
            ListOf = CollectionsKt__CollectionsJVMKt.listOf(strLJIJJ);
        }
        if (ListOf.isEmpty()) {
            YaTaLog yaTaLog4 = YaTaLog.INSTANCE;
            AFLambdaS304S0000000_8 aFLambdaS304S0000000_83 = AFLambdaS304S0000000_8.get$arr$(78);
            yaTaLog4.getClass();
            YaTaLog.LJIIIZ("adjustExpr_AdjustUpdateListItem", aFLambdaS304S0000000_83);
        } else {
            C1830300xcX c1830300xcXLIZ2 = C1829820xbl.LIZ();
            if (c1830300xcXLIZ2 != null) {
                c1830300xcXLIZ2.LJFF("adjustExpr_AdjustUpdateListItem", "匹配到节点");
                c1830300xcXLIZ2.LIZ("adjustExpr_AdjustUpdateListItem", String.valueOf((Object) ListOf));
                c1830300xcXLIZ2.LJ();
            }
        }
        C363480E6t c363480E6t = this.LJII;
        if (c363480E6t != null && !c363480E6t.LIZJ.isEmpty()) {
            for (String str2 : ListOf) {
                C1830300xcX c1830300xcXLIZ3 = C1829820xbl.LIZ();
                if (c1830300xcXLIZ3 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("nodeKey:");
                    sb3.append(str2);
                    sb3.append(" 执行operations");
                    c1830300xcXLIZ3.LJFF("adjustExpr_AdjustUpdateListItem", StringBuilderCache.release(sb3));
                    r11 = c1830300xcXLIZ3;
                } else {
                    r11 = nodeDataLIZIZ;
                }
                C363480E6t c363480E6t2 = this.LJII;
                if (str2 != null) {
                    nodeDataLIZIZ = this.LIZJ.LIZIZ(str2);
                }
                c363480E6t2.getClass();
                if (nodeDataLIZIZ == null) {
                    YaTaLog yaTaLog5 = YaTaLog.INSTANCE;
                    ALambdaS105S1000000_7 aLambdaS105S1000000_7 = new ALambdaS105S1000000_7(str2, 40);
                    yaTaLog5.getClass();
                    YaTaLog.LIZJ("adjustExpr_AdjustPatchExecutor", aLambdaS105S1000000_7);
                    YataErrorManager yataErrorManagerLIZLLL2 = c363480E6t2.LIZ.LIZLLL();
                    C363660E7l c363660E7lLIZJ2 = C363640E7j.LIZJ();
                    c363660E7lLIZJ2.LIZ("adjust_expr_node_data_not_found");
                    C363340E6f.LIZ(c363660E7lLIZJ2, c363480E6t2.LIZIZ);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("节点");
                    sb4.append(str2);
                    sb4.append("对应的nodeData==null");
                    c363660E7lLIZJ2.LJIIIIZZ("error_msg", StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("adjustExpr找不到要修改的节点【");
                    sb5.append(str2);
                    sb5.append((char) 12305);
                    String strRelease = StringBuilderCache.release(sb5);
                    c363660E7lLIZJ2.LJIIIZ = true;
                    c363660E7lLIZJ2.LJIIJ = strRelease;
                    c363660E7lLIZJ2.LIZJ();
                    yataErrorManagerLIZLLL2.LIZIZ(c363660E7lLIZJ2);
                } else {
                    if (nodeDataLIZIZ.getFields() == null) {
                        nodeDataLIZIZ.LJIILJJIL(new LinkedHashMap());
                    }
                    IExprFunctionAbility iExprFunctionAbilityLIZLLL = c363480E6t2.LIZ.LJIIJJI().LIZLLL();
                    List<PatchInfo> list3 = c363480E6t2.LIZJ;
                    Map<String, Object> fields2 = nodeDataLIZIZ.getFields();
                    if (fields2 == null) {
                        fields2 = MapsKt__MapsKt.emptyMap();
                    }
                    C363650E7k c363650E7kLIZ = new C363620E7h(iExprFunctionAbilityLIZLLL, list3, fields2, mapLJ).LIZ();
                    if (c363650E7kLIZ.LIZ) {
                        nodeDataLIZIZ.LJIILJJIL(c363650E7kLIZ.LIZIZ);
                        if (r11 != 0) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("执行operations成功 nodeKey:");
                            sb6.append(str2);
                            r11.LIZ("", StringBuilderCache.release(sb6));
                            r11.LJ();
                        }
                        nodeDataLIZIZ = null;
                    } else {
                        YataExprResult yataExprResult = c363650E7kLIZ.LIZJ;
                        if (yataExprResult != null) {
                            YataErrorManager yataErrorManagerLIZLLL3 = c363480E6t2.LIZ.LIZLLL();
                            C363660E7l c363660E7lLJI2 = C363640E7j.LJI();
                            c363660E7lLJI2.LIZ("operations_expr_error");
                            C363340E6f.LIZ(c363660E7lLJI2, c363480E6t2.LIZIZ);
                            c363660E7lLJI2.LJFF(yataExprResult);
                            c363660E7lLJI2.LJIIIZ = true;
                            c363660E7lLJI2.LJIIJ = "operations内部表达式执行异常";
                            yataErrorManagerLIZLLL3.LIZIZ(c363660E7lLJI2);
                        }
                        C0E6L c0e6l = c363650E7kLIZ.LIZLLL;
                        if (c0e6l != null && c0e6l.LIZ) {
                            if (c0e6l.LJI) {
                                c363660E7lLIZJ = C363640E7j.LJ();
                                c363660E7lLIZJ.LIZ("adjustExpr_patch_crash");
                                c363660E7lLIZJ.LIZJ();
                            } else {
                                C363060E5d c363060E5dLJJI = c363480E6t2.LIZIZ.LJJI();
                                if (c363060E5dLJJI == null || !c363060E5dLJJI.LJIIJJI()) {
                                    c363660E7lLIZJ = C363640E7j.LIZJ();
                                    c363660E7lLIZJ.LIZ("adjustExpr_patch_error");
                                }
                            }
                            YataErrorManager yataErrorManagerLIZLLL4 = c363480E6t2.LIZ.LIZLLL();
                            C363340E6f.LIZ(c363660E7lLIZJ, c363480E6t2.LIZIZ);
                            c363660E7lLIZJ.LJIIIZ(c0e6l.LJFF);
                            c363660E7lLIZJ.LJIIIIZZ("detail", c0e6l.LJ);
                            c363660E7lLIZJ.LJIIIZ = true;
                            c363660E7lLIZJ.LJIIJ = "adjustExpr执行Patch更新数据失败";
                            yataErrorManagerLIZLLL4.LIZIZ(c363660E7lLIZJ);
                        }
                    }
                }
                YaTaLog yaTaLog6 = YaTaLog.INSTANCE;
                ALambdaS105S1000000_7 aLambdaS105S1000000_72 = new ALambdaS105S1000000_7(str2, 41);
                yaTaLog6.getClass();
                YaTaLog.LIZJ("adjustExpr_AdjustUpdateListItem", aLambdaS105S1000000_72);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("nodeKey:");
                sb7.append(str2);
                sb7.append(" 执行operations失败，返回false，adjust失败");
                String strRelease2 = StringBuilderCache.release(sb7);
                Boolean bool = Boolean.TRUE;
                return new C0E76(false, strRelease2, bool, bool);
            }
        }
        return new C0E76(true, null, Boolean.TRUE, Boolean.valueOf(!ListOf.isEmpty()));
    }

    public AdjustUpdateListItem(IYaTaInstance iYaTaInstance, C0E62 c0e62, C0E3G c0e3g, Map<String, ? extends Object> map, List<String> list, List<String> list2, List<String> list3, C363480E6t c363480E6t) {
        this.LIZ = iYaTaInstance;
        this.LIZIZ = c0e62;
        this.LIZJ = c0e3g;
        this.LIZLLL = map;
        this.LJ = list;
        this.LJFF = list2;
        this.LJI = list3;
        this.LJII = c363480E6t;
    }
}
