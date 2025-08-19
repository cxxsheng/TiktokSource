package X;

import android.content.Context;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_COMPONENT_DATA_EMPTY;
import com.bytedance.ies.ugc.aweme.dito.log.error.DATA_GSON_PARSE_ERROR;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908950zfO {
    public static BaseDitoModel LIZ(DitoViewModel ditoViewModel, C1910320zhb treeNode, InterfaceC944803fv interfaceC944803fv) {
        String subType;
        C1279410jI0 data;
        C1279410jI0 data2;
        String subType2;
        String subType3;
        String subType4;
        DitoViewModel viewModel = ditoViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        viewModel.g.LJIJJ().setValue(new C1908960zfP(treeNode));
        Map<String, ? extends InterfaceC10706040n> mapLIZ = interfaceC944803fv.LIZ();
        DitoNode ditoNode = treeNode.LIZ;
        if (ditoNode == null || (subType = ditoNode.getSubType()) == null) {
            subType = "";
        }
        InterfaceC10706040n interfaceC10706040n = mapLIZ.get(subType);
        BaseDitoModel<?> baseDitoModel = null;
        String subType5 = null;
        if (interfaceC10706040n != null) {
            BaseDitoModel<?> baseDitoModelInvoke = interfaceC10706040n.LIZIZ().invoke(viewModel, treeNode);
            DitoNode ditoNode2 = treeNode.LIZ;
            if (ditoNode2 != null) {
                data = ditoNode2.getData();
            } else {
                data = null;
            }
            if (data == null) {
                DATA_COMPONENT_DATA_EMPTY data_component_data_empty = DATA_COMPONENT_DATA_EMPTY.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("组件");
                DitoNode ditoNode3 = treeNode.LIZ;
                if (ditoNode3 != null) {
                    subType3 = ditoNode3.getSubType();
                } else {
                    subType3 = null;
                }
                sb.append(subType3);
                sb.append("的data为空");
                String strRelease = StringBuilderCache.release(sb);
                Pair[] pairArr = new Pair[2];
                DitoNode ditoNode4 = treeNode.LIZ;
                if (ditoNode4 != null) {
                    subType4 = ditoNode4.getSubType();
                } else {
                    subType4 = null;
                }
                pairArr[0] = TuplesKt.to("node_sub_type", subType4);
                pairArr[1] = TuplesKt.to("node_tag", treeNode.LIZIZ);
                DitoExtUtilsKt.LJIIJ(viewModel, data_component_data_empty, strRelease, MapsKt__MapsKt.mutableMapOf(pairArr), null, treeNode.LIZIZ);
            }
            DitoNode ditoNode5 = treeNode.LIZ;
            if (ditoNode5 == null || (data2 = ditoNode5.getData()) == null || BaseDitoModel.LIZLLL(baseDitoModelInvoke.getClass()) == null) {
                baseDitoModelInvoke.LJI();
            } else {
                try {
                    ditoNode5.setRawData(baseDitoModelInvoke.LIZ(data2.LIZ));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.pro4.idi", "cmodinn", "java/lang/Exception", ProfileManager.VERSION);
                    DATA_GSON_PARSE_ERROR data_gson_parse_error = DATA_GSON_PARSE_ERROR.LIZ;
                    String stackTraceString = Log.getStackTraceString(e);
                    Pair[] pairArr2 = new Pair[2];
                    DitoNode ditoNode6 = treeNode.LIZ;
                    if (ditoNode6 != null) {
                        subType2 = ditoNode6.getSubType();
                    } else {
                        subType2 = null;
                    }
                    pairArr2[0] = TuplesKt.to("node_sub_type", subType2);
                    pairArr2[1] = TuplesKt.to("node_tag", treeNode.LIZIZ);
                    viewModel = viewModel;
                    DitoExtUtilsKt.LJIIJ(viewModel, data_gson_parse_error, stackTraceString, MapsKt__MapsKt.mutableMapOf(pairArr2), e, treeNode.LIZIZ);
                    C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("createModel: ");
                    DitoNode ditoNode7 = treeNode.LIZ;
                    if (ditoNode7 != null) {
                        subType5 = ditoNode7.getSubType();
                    }
                    sb2.append(subType5);
                    sb2.append("解析rawData失败 ");
                    sb2.append(Log.getStackTraceString(e));
                    c1916670zrq.e("dito_log", StringBuilderCache.release(sb2));
                }
                baseDitoModelInvoke.LJI();
            }
            baseDitoModel = baseDitoModelInvoke;
        }
        C1910940zib<C1908960zfP> c1910940zibLJIJJ = viewModel.g.LJIJJ();
        C1908960zfP c1908960zfP = new C1908960zfP(false, treeNode);
        String name = BaseDitoModel.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        synchronized (c1908960zfP) {
            if (c1908960zfP.LIZIZ == null) {
                c1908960zfP.LIZIZ = new LinkedHashMap();
            }
            Map<String, Object> map = c1908960zfP.LIZIZ;
            if (map != null) {
                map.put(name, baseDitoModel);
            }
        }
        c1910940zibLJIJJ.setValue(c1908960zfP);
        return baseDitoModel;
    }

    public static BaseDitoView<?> LIZIZ(InterfaceC944803fv interfaceC944803fv, Context context, C1910320zhb treeNode, DitoViewModel viewModel, BaseDitoModel<?> model) {
        String subType;
        Function2<Context, C1910320zhb, BaseDitoView<?>> function2LIZ;
        BaseDitoView<?> baseDitoViewInvoke;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(model, "model");
        Map<String, ? extends InterfaceC10706040n> mapLIZ = interfaceC944803fv.LIZ();
        DitoNode ditoNode = treeNode.LIZ;
        if (ditoNode != null) {
            subType = ditoNode.getSubType();
        } else {
            subType = null;
        }
        InterfaceC10706040n interfaceC10706040n = mapLIZ.get(subType);
        if (interfaceC10706040n == null || (function2LIZ = interfaceC10706040n.LIZ()) == null || (baseDitoViewInvoke = function2LIZ.invoke(context, treeNode)) == null) {
            return null;
        }
        baseDitoViewInvoke.LJJJJLL(viewModel, model);
        return baseDitoViewInvoke;
    }
}
