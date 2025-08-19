package X;

import android.content.Context;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.log.error.DATA_COMPONENT_DATA_EMPTY;
import com.bytedance.locallife.dito.log.error.DATA_GSON_PARSE_ERROR;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zfM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908930zfM {
    public static BaseDitoModel LIZ(DitoViewModel ditoViewModel, C1910330zhc treeNode, InterfaceC1908820zfB interfaceC1908820zfB) {
        String subType;
        C1279420jI1 data;
        C1279420jI1 data2;
        String subType2;
        String subType3;
        String subType4;
        DitoViewModel viewModel = ditoViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        viewModel.g.LJIJJ().setValue(new C1908940zfN(treeNode));
        Map<String, ? extends InterfaceC1906290zb6> mapLIZ = interfaceC1908820zfB.LIZ();
        DitoNode ditoNode = treeNode.LIZ;
        if (ditoNode == null || (subType = ditoNode.getSubType()) == null) {
            subType = "";
        }
        InterfaceC1906290zb6 interfaceC1906290zb6 = mapLIZ.get(subType);
        BaseDitoModel<?> baseDitoModel = null;
        String subType5 = null;
        if (interfaceC1906290zb6 != null) {
            BaseDitoModel<?> baseDitoModelInvoke = interfaceC1906290zb6.LIZIZ().invoke(viewModel, treeNode);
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
                C1912220zkf.LJIIJ(viewModel, data_component_data_empty, strRelease, MapsKt__MapsKt.mutableMapOf(pairArr), null, treeNode.LIZIZ);
            }
            DitoNode ditoNode5 = treeNode.LIZ;
            if (ditoNode5 == null || (data2 = ditoNode5.getData()) == null || BaseDitoModel.LIZLLL(baseDitoModelInvoke.getClass()) == null) {
                baseDitoModelInvoke.LJI();
            } else {
                try {
                    ditoNode5.setRawData(baseDitoModelInvoke.LIZ(data2.LIZ));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.dit.pro4.idi", "cmodinn", "java/lang/Exception", ProfileManager.VERSION);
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
                    C1912220zkf.LJIIJ(viewModel, data_gson_parse_error, stackTraceString, MapsKt__MapsKt.mutableMapOf(pairArr2), e, treeNode.LIZIZ);
                    C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("createModel: ");
                    DitoNode ditoNode7 = treeNode.LIZ;
                    if (ditoNode7 != null) {
                        subType5 = ditoNode7.getSubType();
                    }
                    sb2.append(subType5);
                    sb2.append("解析rawData失败 ");
                    sb2.append(Log.getStackTraceString(e));
                    c1916390zrO.e("dito_log", StringBuilderCache.release(sb2));
                }
                baseDitoModelInvoke.LJI();
            }
            baseDitoModel = baseDitoModelInvoke;
        }
        C1910980zif<C1908940zfN> c1910980zifLJIJJ = viewModel.g.LJIJJ();
        C1908940zfN c1908940zfN = new C1908940zfN(false, treeNode);
        String name = BaseDitoModel.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
        synchronized (c1908940zfN) {
            if (c1908940zfN.LIZIZ == null) {
                c1908940zfN.LIZIZ = new LinkedHashMap();
            }
            Map<String, Object> map = c1908940zfN.LIZIZ;
            if (map != null) {
                map.put(name, baseDitoModel);
            }
        }
        c1910980zifLJIJJ.setValue(c1908940zfN);
        return baseDitoModel;
    }

    public static BaseDitoView<?> LIZIZ(InterfaceC1908820zfB interfaceC1908820zfB, Context context, C1910330zhc treeNode, DitoViewModel viewModel, BaseDitoModel<?> model) {
        String subType;
        Function2<Context, C1910330zhc, BaseDitoView<?>> function2LIZ;
        BaseDitoView<?> baseDitoViewInvoke;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(model, "model");
        Map<String, ? extends InterfaceC1906290zb6> mapLIZ = interfaceC1908820zfB.LIZ();
        DitoNode ditoNode = treeNode.LIZ;
        if (ditoNode != null) {
            subType = ditoNode.getSubType();
        } else {
            subType = null;
        }
        InterfaceC1906290zb6 interfaceC1906290zb6 = mapLIZ.get(subType);
        if (interfaceC1906290zb6 == null || (function2LIZ = interfaceC1906290zb6.LIZ()) == null || (baseDitoViewInvoke = function2LIZ.invoke(context, treeNode)) == null) {
            return null;
        }
        baseDitoViewInvoke.LJJJJI(viewModel, model);
        return baseDitoViewInvoke;
    }
}
