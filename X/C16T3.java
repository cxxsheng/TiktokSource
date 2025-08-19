package X;

import X.C028L;
import android.os.Looper;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.trade.goods.opt.GoodsLynxTimingApiManager;
import com.ss.android.ugc.aweme.trade.goods.view.DefaultViewLynxViewLoader$loadInternal$1$newSchemaModel$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.16T3, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16T3 implements C16TR {
    public final C16UB LIZ;
    public final InterfaceC19513911Gc LIZIZ;

    @Override // X.C16TR
    public final void reset() {
    }

    static {
        C16PJ.LJI();
    }

    public C16T3(C16QL preRequestJudger, InterfaceC19513911Gc preloadJudger) {
        Intrinsics.checkNotNullParameter(preRequestJudger, "preRequestJudger");
        Intrinsics.checkNotNullParameter(preloadJudger, "preloadJudger");
        this.LIZ = preRequestJudger;
        this.LIZIZ = preloadJudger;
        new AtomicInteger();
        new ConcurrentHashMap();
        new HashMap();
    }

    public final void LIZJ(final IPoiLynxKitDelegate iPoiLynxKitDelegate, final BaseDitoView<?> baseDitoView) {
        View viewRealView = iPoiLynxKitDelegate.realView();
        if (viewRealView == null || viewRealView.getParent() == null) {
            if (C16PJ.LIZ()) {
                baseDitoView.addView(iPoiLynxKitDelegate.realView());
            } else {
                TimonTransmit.android_view_View_post(baseDitoView, new Runnable() { // from class: X.08Yp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        baseDitoView.addView(iPoiLynxKitDelegate.realView());
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, Object> LIZLLL(LynxDitoModel lynxDitoModel, DitoViewModel ditoViewModel) {
        String str;
        Object objLIZJ;
        DitoNode ditoNode;
        Map<String, String> template;
        if (lynxDitoModel != null && (ditoNode = lynxDitoModel.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = ditoViewModel.y.get("dito_trace_session_id");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("trace_session_id", str2);
        if (lynxDitoModel != null && (objLIZJ = lynxDitoModel.LIZJ()) != 0) {
            str3 = objLIZJ;
        }
        linkedHashMap.put("rawData", str3);
        linkedHashMap.put("did_send_pre_request", Integer.valueOf(this.LIZ.LIZ(str) ? 1 : 0));
        GoodsLynxTimingApiManager.LIZ(linkedHashMap, GoodsLynxTimingApiManager.FLAG.COMMON);
        return linkedHashMap;
    }

    public final void LJ(Map<String, Object> map, DitoViewModel ditoViewModel, BaseDitoView<?> baseDitoView) {
        String str = ditoViewModel.y.get("dito_trace_session_id");
        if (str == null) {
            str = "";
        }
        map.put("trace_session_id", str);
        map.put("pageQueryItems", ditoViewModel.A);
        if (C20306114Qu.LIZ()) {
            map.put("imageSimpleCache", 1);
        }
        map.putAll(C1914810zoq.LIZJ(baseDitoView));
    }

    @Override // X.C16TR
    public final void LIZ(DitoViewModel ditoViewModel, IPoiLynxKitDelegate iPoiLynxKitDelegate, LynxDitoModel lynxDitoModel, C16OK c16ok) {
        Object obj;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        if (lynxDitoModel != null && lynxDitoModel.LIZIZ.LIZIZ != null) {
            TraceEvent.beginSection("updateDetailPreData");
            if (iPoiLynxKitDelegate != null) {
                Map<String, Object> mapLIZLLL = LIZLLL(lynxDitoModel, ditoViewModel);
                if (c16ok != null && (obj = c16ok.LIZ) != null) {
                    mapLIZLLL.put("pre_request_data", obj);
                }
                mapLIZLLL.put("did_end_pre_request", 1);
                IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate, null, mapLIZLLL, null, 4, null);
            }
            TraceEvent.endSection("updateDetailPreData");
        }
    }

    public final void LJFF(final IPoiLynxKitDelegate iPoiLynxKitDelegate, final BaseDitoView<?> baseDitoView, final LynxDitoModel lynxDitoModel, final DitoViewModel ditoViewModel) {
        DitoNode ditoNode;
        Map<String, String> template;
        String str;
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            TimonTransmit.android_view_View_post(baseDitoView, new Runnable() { // from class: X.16TT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF(iPoiLynxKitDelegate, baseDitoView, lynxDitoModel, ditoViewModel);
                }
            });
            return;
        }
        if (lynxDitoModel != null && (ditoNode = lynxDitoModel.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null && (str = template.get("url")) != null) {
            List<String> list = C028L.LIZ;
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("force_full_screen", ditoViewModel.y.get("force_full_screen"));
            String str2 = ditoViewModel.y.get("dito_trace_session_id");
            if (str2 == null) {
                str2 = "";
            }
            pairArr[1] = TuplesKt.to("trace_session_id", str2);
            String strLIZ = C028L.LIZ(str, MapsKt__MapsKt.mapOf(pairArr), null, 12);
            if (strLIZ == null) {
                strLIZ = str;
            }
            C1GFB c1gfb = C1GFB.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1gfb.getClass();
            CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, strLIZ);
            String schema = cubeInternalSchemaModelLIZLLL.getSchema();
            Map<String, ? extends Object> mapLIZLLL = LIZLLL(lynxDitoModel, ditoViewModel);
            if (this.LIZIZ.LJJIJIIJI(schema)) {
                this.LIZIZ.LJJIZ(schema, mapLIZLLL);
            }
            if (iPoiLynxKitDelegate != null) {
                C1915560zq3.LIZ(str, iPoiLynxKitDelegate);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LJ(linkedHashMap, ditoViewModel, baseDitoView);
                iPoiLynxKitDelegate.updateGlobalProps(linkedHashMap, cubeInternalSchemaModelLIZLLL);
                iPoiLynxKitDelegate.addCubeListener(new ICubeListener.Base() { // from class: X.16TJ
                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onFirstScreen(CubeContext context) {
                        String str3;
                        Intrinsics.checkNotNullParameter(context, "context");
                        super.onFirstScreen(context);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFirstScreen: ");
                        LynxDitoModel lynxDitoModel2 = lynxDitoModel;
                        if (lynxDitoModel2 != null) {
                            str3 = lynxDitoModel2.LIZIZ.LIZIZ;
                        } else {
                            str3 = null;
                        }
                        sb.append(str3);
                        StringBuilderCache.release(sb);
                        iPoiLynxKitDelegate.syncFlush();
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onLoadSuccess(CubeContext context) {
                        String str3;
                        Intrinsics.checkNotNullParameter(context, "context");
                        super.onLoadSuccess(context);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLoadSuccess: ");
                        LynxDitoModel lynxDitoModel2 = lynxDitoModel;
                        if (lynxDitoModel2 != null) {
                            str3 = lynxDitoModel2.LIZIZ.LIZIZ;
                        } else {
                            str3 = null;
                        }
                        sb.append(str3);
                        StringBuilderCache.release(sb);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onRuntimeReady(CubeContext context) {
                        String str3;
                        Intrinsics.checkNotNullParameter(context, "context");
                        super.onRuntimeReady(context);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onRuntimeReady: ");
                        LynxDitoModel lynxDitoModel2 = lynxDitoModel;
                        if (lynxDitoModel2 != null) {
                            str3 = lynxDitoModel2.LIZIZ.LIZIZ;
                        } else {
                            str3 = null;
                        }
                        sb.append(str3);
                        StringBuilderCache.release(sb);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onFirstLoadPerfReady(CubeContext context, JSONObject jSONObject) {
                        String str3;
                        Intrinsics.checkNotNullParameter(context, "context");
                        super.onFirstLoadPerfReady(context, jSONObject);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFirstLoadPerfReady: ");
                        LynxDitoModel lynxDitoModel2 = lynxDitoModel;
                        if (lynxDitoModel2 != null) {
                            str3 = lynxDitoModel2.LIZIZ.LIZIZ;
                        } else {
                            str3 = null;
                        }
                        sb.append(str3);
                        StringBuilderCache.release(sb);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) {
                        String str3;
                        Intrinsics.checkNotNullParameter(context, "context");
                        super.onReceivedError(context, cubeLynxError);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onReceivedError: ");
                        LynxDitoModel lynxDitoModel2 = lynxDitoModel;
                        if (lynxDitoModel2 != null) {
                            str3 = lynxDitoModel2.LIZIZ.LIZIZ;
                        } else {
                            str3 = null;
                        }
                        sb.append(str3);
                        StringBuilderCache.release(sb);
                    }
                });
                if (iPoiLynxKitDelegate.getDelegateStatus() != DelegateStatus.INIT) {
                    CubeInternalSchemaModel cubeInternalSchemaModelLIZ = C1GFB.LIZ(cubeInternalSchemaModelLIZLLL, (DefaultViewLynxViewLoader$loadInternal$1$newSchemaModel$1) new Function1<String, String>() { // from class: com.ss.android.ugc.aweme.trade.goods.view.DefaultViewLynxViewLoader$loadInternal$1$newSchemaModel$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ String invoke(String str3) {
                            String schema2 = str3;
                            Intrinsics.checkNotNullParameter(schema2, "schema");
                            List<String> list2 = C028L.LIZ;
                            String strLIZ2 = C028L.LIZ(schema2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("preload", "0")), null, 12);
                            if (strLIZ2 != null) {
                                return strLIZ2;
                            }
                            return schema2;
                        }
                    });
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    LJ(linkedHashMap2, ditoViewModel, baseDitoView);
                    iPoiLynxKitDelegate.updateGlobalProps(linkedHashMap2, cubeInternalSchemaModelLIZ);
                    mapLIZLLL.put("preload", Boolean.FALSE);
                    GoodsLynxTimingApiManager.LIZ(mapLIZLLL, GoodsLynxTimingApiManager.FLAG.PRELOAD);
                    IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate, cubeInternalSchemaModelLIZ, mapLIZLLL, null, 4, null);
                    TimonTransmit.android_view_View_post(baseDitoView, new Runnable() { // from class: X.16TY
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZJ(iPoiLynxKitDelegate, baseDitoView);
                        }
                    });
                    return;
                }
                iPoiLynxKitDelegate.load(cubeInternalSchemaModelLIZLLL, new ALambdaS510S0200000_37((Map) mapLIZLLL, (Map<String, Object>) ditoViewModel, (DitoViewModel) 96));
                LIZJ(iPoiLynxKitDelegate, baseDitoView);
            }
        }
    }

    @Override // X.C16TR
    public final void LIZIZ(int i, IPoiLynxKitDelegate iPoiLynxKitDelegate, BaseDitoView<?> viewGroup, LynxDitoModel lynxDitoModel, DitoViewModel ditoViewModel, boolean z, boolean z2) {
        String str;
        DelegateStatus delegateStatus;
        ViewParent parent;
        DelegateStatus delegateStatus2;
        View viewRealView;
        View viewRealView2;
        DitoNode ditoNode;
        Map<String, String> template;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load: ");
        String str2 = null;
        if (lynxDitoModel != null && (ditoNode = lynxDitoModel.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("status = ");
        if (iPoiLynxKitDelegate != null) {
            delegateStatus = iPoiLynxKitDelegate.getDelegateStatus();
        } else {
            delegateStatus = null;
        }
        sb.append(delegateStatus);
        sb.append(", parent = ");
        if (iPoiLynxKitDelegate != null && (viewRealView2 = iPoiLynxKitDelegate.realView()) != null) {
            parent = viewRealView2.getParent();
        } else {
            parent = null;
        }
        sb.append(parent);
        StringBuilderCache.release(sb);
        if (iPoiLynxKitDelegate != null) {
            delegateStatus2 = iPoiLynxKitDelegate.getDelegateStatus();
        } else {
            delegateStatus2 = null;
        }
        if (delegateStatus2 == DelegateStatus.SUCCESS && (viewRealView = iPoiLynxKitDelegate.realView()) != null && viewRealView.getParent() != null) {
            IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate, null, LIZLLL(lynxDitoModel, ditoViewModel), null, 4, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateData: ");
            sb2.append(ThreadMethodProxy.currentThread());
            sb2.append(" - ");
            if (lynxDitoModel != null) {
                str2 = lynxDitoModel.LIZIZ.LIZIZ;
            }
            sb2.append(str2);
            ALog.i("DLynxViewPriorityLoader", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("load: ");
        sb3.append(ThreadMethodProxy.currentThread());
        sb3.append(" - ");
        if (lynxDitoModel != null) {
            str2 = lynxDitoModel.LIZIZ.LIZIZ;
        }
        sb3.append(str2);
        ALog.i("DLynxViewPriorityLoader", StringBuilderCache.release(sb3));
        LJFF(iPoiLynxKitDelegate, viewGroup, lynxDitoModel, ditoViewModel);
    }
}
