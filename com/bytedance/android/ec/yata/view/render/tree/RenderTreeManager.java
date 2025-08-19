package com.bytedance.android.ec.yata.view.render.tree;

import X.AbstractC1829870xbq;
import X.C0E6W;
import X.C0E6Y;
import X.C0E77;
import X.C1829800xbj;
import X.C1829840xbn;
import X.C1829950xby;
import X.C1829960xbz;
import X.C1830000xc3;
import X.C363290E6a;
import X.C363430E6o;
import X.C363640E7j;
import X.C363660E7l;
import X.InterfaceC1829970xc0;
import X.InterfaceC1830010xc4;
import X.InterfaceC1830020xc5;
import X.InterfaceC1830030xc6;
import Y.ASListenerS24S0100000_36;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.store.core.RenderTreeStruct;
import com.bytedance.android.ec.yata.store.core.StructType;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper;
import com.bytedance.android.ec.yata.view.render.controller.manager.exposure.ViewExposureManager;
import com.bytedance.android.ec.yata.view.render.delegate.EmptyViewRenderDelegate;
import com.bytedance.android.ecom.arch.slice.render.ISlcCreateViewNotify;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewResult;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RenderTreeManager implements InterfaceC1829970xc0 {
    public final C1829950xby LIZ = new C1829950xby(this);
    public final ViewExposureManager LIZIZ;
    public final YaTaInstance LIZJ;
    public final InterfaceC1830020xc5 LIZLLL;

    @Override // X.InterfaceC1829970xc0
    public final C1829950xby LJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1829970xc0
    public final YaTaInstance getInstance() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1829970xc0
    public final void LJFF() {
        for (AbsExposureHelper absExposureHelper : ((LinkedHashMap) this.LIZIZ.LIZIZ).values()) {
            absExposureHelper.getClass();
            absExposureHelper.LIZ(null, "onPopupDidShow");
        }
    }

    @Override // X.InterfaceC1829970xc0
    public final void destroy() {
        try {
            this.LIZLLL.destroy();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.tree.RenderTreeManager", "des", "java/lang/Exception", ProfileManager.VERSION);
            YataErrorManager yataErrorManagerLIZLLL = this.LIZJ.LIZLLL();
            C363660E7l c363660E7lLJIIIZ = C363640E7j.LJIIIZ();
            c363660E7lLJIIIZ.LIZ("RenderTreeManager_destroy_crash");
            c363660E7lLJIIIZ.LJ(e);
            c363660E7lLJIIIZ.LJIIIZ = true;
            c363660E7lLJIIIZ.LJIIJ = "RenderTreeManager_destroy_crash";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJIIIZ);
        }
    }

    @Override // X.InterfaceC1829970xc0
    public final int LIZIZ(C0E77 c0e77) {
        C363290E6a c363290E6aLJIIJJI = c0e77.LJIIJJI();
        return LJIIIIZZ(c363290E6aLJIIJJI).LIZJ(c363290E6aLJIIJJI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0xc9] */
    @Override // X.InterfaceC1829970xc0
    public final View LIZLLL(C0E77 c0e77) {
        return LJIIIIZZ(c0e77.LJIIJJI()).LIZLLL(c0e77, new ISlcCreateViewNotify() { // from class: X.0xc9
            @Override // com.bytedance.android.ecom.arch.slice.render.ISlcCreateViewNotify
            public final void notifyCreateView(SlcCreateViewResult slcCreateViewResult) {
                View view;
                String templateName;
                SlcTemplateContext templateContext;
                SlcTemplateContext templateContext2;
                SlcTemplateViewInfo viewInfo = slcCreateViewResult.getViewInfo();
                String templateUrl = null;
                if (viewInfo != null) {
                    view = viewInfo.getView();
                } else {
                    view = null;
                }
                if (slcCreateViewResult.getSuccess() && view != null) {
                    this.LIZ.LIZIZ.LIZ(view);
                }
                if (slcCreateViewResult.getSuccess() && view == null) {
                    YataErrorManager yataErrorManagerLIZLLL = this.LIZ.LIZJ.LIZLLL();
                    C363660E7l c363660E7lLIZ = C363640E7j.LIZ();
                    c363660E7lLIZ.LIZ("check_exposure_view_null");
                    c363660E7lLIZ.LJIIIZ = true;
                    c363660E7lLIZ.LJIIJ = "Slice回调异常 返回创建View成功，但是View为null";
                    SlcTemplateViewInfo viewInfo2 = slcCreateViewResult.getViewInfo();
                    if (viewInfo2 != null && (templateContext2 = viewInfo2.getTemplateContext()) != null) {
                        templateName = templateContext2.getTemplateName();
                    } else {
                        templateName = null;
                    }
                    c363660E7lLIZ.LJIIIIZZ("template_name", templateName);
                    SlcTemplateViewInfo viewInfo3 = slcCreateViewResult.getViewInfo();
                    if (viewInfo3 != null && (templateContext = viewInfo3.getTemplateContext()) != null) {
                        templateUrl = templateContext.getTemplateUrl();
                    }
                    c363660E7lLIZ.LJIIIIZZ("template_url", templateUrl);
                    yataErrorManagerLIZLLL.LIZIZ(c363660E7lLIZ);
                }
            }
        });
    }

    public final EmptyViewRenderDelegate LJII(String str) {
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        ALambdaS105S1000000_7 aLambdaS105S1000000_7 = new ALambdaS105S1000000_7(str, 47);
        yaTaLog.getClass();
        YaTaLog.LIZJ("MainStandardManager", aLambdaS105S1000000_7);
        InterfaceC1830010xc4 interfaceC1830010xc4LIZJ = this.LIZLLL.LIZJ("___empty");
        if (!(interfaceC1830010xc4LIZJ instanceof EmptyViewRenderDelegate)) {
            interfaceC1830010xc4LIZJ = null;
        }
        EmptyViewRenderDelegate emptyViewRenderDelegate = (EmptyViewRenderDelegate) interfaceC1830010xc4LIZJ;
        if (emptyViewRenderDelegate == null) {
            Intrinsics.throwNpe();
        }
        return emptyViewRenderDelegate;
    }

    public final InterfaceC1830010xc4 LJIIIIZZ(C363290E6a c363290E6a) {
        if (c363290E6a == null) {
            YataErrorManager yataErrorManagerLIZLLL = this.LIZJ.LIZLLL();
            C363660E7l c363660E7l = new C363660E7l(3001, "VIEW_RENDER_NOT_FOUND");
            c363660E7l.LIZJ();
            c363660E7l.LIZ("container_is_null");
            c363660E7l.LJIIIZ = true;
            c363660E7l.LJIIJ = "渲染引擎异常 container找不到";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7l);
            return LJII("container 完整数据为null的渲染引擎没有找到");
        }
        if (c363290E6a.LIZIZ().length() == 0) {
            YataErrorManager yataErrorManagerLIZLLL2 = this.LIZJ.LIZLLL();
            C363660E7l c363660E7l2 = new C363660E7l(3001, "VIEW_RENDER_NOT_FOUND");
            c363660E7l2.LIZJ();
            c363660E7l2.LIZ("container.containerType_is_null");
            c363660E7l2.LJIIIZ = true;
            c363660E7l2.LJIIJ = "渲染引擎异常  container.container_type为空";
            yataErrorManagerLIZLLL2.LIZIZ(c363660E7l2);
            return LJII("container.containerType 为null的渲染引擎没有找到");
        }
        String strLIZIZ = c363290E6a.LIZIZ();
        Locale locale = Locale.ENGLISH;
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ENGLISH");
        String lowerCase = strLIZIZ.toLowerCase(locale);
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        InterfaceC1830010xc4 interfaceC1830010xc4LIZJ = this.LIZLLL.LIZJ(lowerCase);
        if (interfaceC1830010xc4LIZJ == null) {
            YataErrorManager yataErrorManagerLIZLLL3 = this.LIZJ.LIZLLL();
            C363660E7l c363660E7l3 = new C363660E7l(3001, "VIEW_RENDER_NOT_FOUND");
            c363660E7l3.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("type-");
            sb.append(lowerCase);
            c363660E7l3.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("渲染引擎异常 ");
            sb2.append(lowerCase);
            sb2.append("对应的引擎缺失");
            String strRelease = StringBuilderCache.release(sb2);
            c363660E7l3.LJIIIZ = true;
            c363660E7l3.LJIIJ = strRelease;
            yataErrorManagerLIZLLL3.LIZIZ(c363660E7l3);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("类型为 ");
            sb3.append(lowerCase);
            sb3.append(" 的渲染引擎没有找到");
            return LJII(StringBuilderCache.release(sb3));
        }
        return interfaceC1830010xc4LIZJ;
    }

    @Override // X.InterfaceC1829970xc0
    public final void LJI(View view, C0E77 c0e77) {
        LJIIIIZZ(c0e77.LJIIJJI()).LIZIZ(view, c0e77);
    }

    public RenderTreeManager(StructType structType, YaTaInstance yaTaInstance, InterfaceC1830020xc5 interfaceC1830020xc5) {
        this.LIZJ = yaTaInstance;
        this.LIZLLL = interfaceC1830020xc5;
        this.LIZIZ = new ViewExposureManager(structType, yaTaInstance);
    }

    @Override // X.InterfaceC1829970xc0
    public final void LIZJ(YataStoreData yataStoreData, RenderTreeStruct renderTreeStruct, C363430E6o c363430E6o) {
        C0E6W c0e6wLIZ = renderTreeStruct.LIZ();
        C1829950xby c1829950xby = this.LIZ;
        c0e6wLIZ.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<C0E77>> entry : c0e6wLIZ.LIZJ.entrySet()) {
            String key = entry.getKey();
            List<C0E77> value = entry.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                C0E6Y c0e6yLJIIIIZZ = ((C0E6Y) it.next()).LJIIIIZZ();
                if (c0e6yLJIIIIZZ != null) {
                    arrayList.add(c0e6yLJIIIIZZ);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ec.yata.store.node.IRenderNode");
                }
            }
            linkedHashMap.put(key, arrayList);
        }
        c1829950xby.LIZIZ(yataStoreData, linkedHashMap, new C1829960xbz(this, c363430E6o, yataStoreData, c0e6wLIZ));
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0xc2] */
    @Override // X.InterfaceC1829970xc0
    public final <VG extends ViewGroup> void LIZ(StructType structType, String str, VG vg, AbstractC1829870xbq<VG> abstractC1829870xbq, final C1830000xc3 c1830000xc3) {
        if (abstractC1829870xbq == null) {
            if (vg instanceof LinearLayout) {
                abstractC1829870xbq = new C1829800xbj(str);
            } else if (vg instanceof RecyclerView) {
                abstractC1829870xbq = new C1829840xbn();
            } else {
                YaTaLog yaTaLog = YaTaLog.INSTANCE;
                ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1((ViewGroup) vg, 5);
                yaTaLog.getClass();
                YaTaLog.LIZJ("MainStandardManager", aLambdaS832S0100000_1);
                YataErrorManager yataErrorManagerLIZLLL = this.LIZJ.LIZLLL();
                C363660E7l c363660E7l = new C363660E7l(3101, "VIEW_POSITION_CONTAINER_NOT_FOUND");
                c363660E7l.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("containerPosition-");
                sb.append(str);
                c363660E7l.LIZ(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("controller null:");
                sb2.append(str);
                c363660E7l.LJIIIIZZ("error_msg", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("不支持容器");
                sb3.append(str);
                sb3.append("对应的View类型");
                String strRelease = StringBuilderCache.release(sb3);
                c363660E7l.LJIIIZ = true;
                c363660E7l.LJIIJ = strRelease;
                yataErrorManagerLIZLLL.LIZIZ(c363660E7l);
                return;
            }
        }
        abstractC1829870xbq.LIZJ(vg, this, this.LIZJ);
        final ViewExposureManager viewExposureManager = this.LIZIZ;
        if (!viewExposureManager.LIZIZ.containsKey(vg)) {
            final ?? r10 = new InterfaceC1830030xc6() { // from class: X.0xc2
                @Override // X.InterfaceC1830030xc6
                public final void LIZIZ(String str2) {
                    List list;
                    C1829980xc1 c1829980xc1 = viewExposureManager.LIZ;
                    if (c1829980xc1 != null && (list = (List) ((LinkedHashMap) c1829980xc1.LIZIZ).get(str2)) != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((Map) it.next()).put(str2, Boolean.FALSE);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1830030xc6
                public final void LIZJ(View view, String str2) {
                    Collection collection;
                    C0E6Y c0e6yLJIIZILJ = viewExposureManager.LJ.LJIIZILJ(str2);
                    if (!(c0e6yLJIIZILJ instanceof C0E77)) {
                        c0e6yLJIIZILJ = null;
                    }
                    C0E77 c0e77 = (C0E77) c0e6yLJIIZILJ;
                    if (c0e77 != null) {
                        C363680E7n c363680E7n = viewExposureManager.LIZJ;
                        c363680E7n.getClass();
                        if (!c0e77.LJJ()) {
                            YaTaLog.INSTANCE.d("AutoExposureActionHelper", new ALambdaS867S0100000_36(c0e77, 0));
                        } else if (view == null) {
                            YataErrorManager yataErrorManagerLIZLLL2 = c363680E7n.LIZJ.LIZLLL();
                            C363660E7l c363660E7lLIZ = C363640E7j.LIZ();
                            c363660E7lLIZ.LIZ("exposureRenderNode_view_null");
                            c363660E7lLIZ.LJIIIZ = true;
                            c363660E7lLIZ.LJIIJ = "YataSDK内部异常，曝光触发传递过来的View为null";
                            yataErrorManagerLIZLLL2.LIZIZ(c363660E7lLIZ);
                            YaTaLog yaTaLog2 = YaTaLog.INSTANCE;
                            ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(c0e77, 1);
                            yaTaLog2.getClass();
                            YaTaLog.LIZJ("AutoExposureActionHelper", aLambdaS867S0100000_36);
                        } else if (!((ArrayList) c363680E7n.LIZ).contains(view)) {
                            YaTaLog yaTaLog3 = YaTaLog.INSTANCE;
                            ALambdaS867S0100000_36 aLambdaS867S0100000_362 = new ALambdaS867S0100000_36(c0e77, 2);
                            yaTaLog3.getClass();
                            YaTaLog.LJI("AutoExposureActionHelper", aLambdaS867S0100000_362);
                            c363680E7n.LIZIZ.put(view, c0e77);
                        } else {
                            YaTaLog.INSTANCE.d("AutoExposureActionHelper", new ALambdaS867S0100000_36(c0e77, 3));
                            c363680E7n.LIZIZ.remove(view);
                            c363680E7n.LIZ(view, c0e77.getKey());
                        }
                        C1829980xc1 c1829980xc1 = viewExposureManager.LIZ;
                        if (c1829980xc1 != null && (collection = (Collection) ((LinkedHashMap) c1829980xc1.LIZIZ).get(str2)) != null && !collection.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            for (Map.Entry entry : ((LinkedHashMap) c1829980xc1.LIZ).entrySet()) {
                                if (((Map) entry.getValue()).containsValue(Boolean.TRUE)) {
                                    arrayList.add(entry.getKey());
                                }
                            }
                            List list = (List) ((LinkedHashMap) c1829980xc1.LIZIZ).get(str2);
                            if (list != null) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    ((Map) it.next()).put(str2, Boolean.TRUE);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (Map.Entry entry2 : ((LinkedHashMap) c1829980xc1.LIZ).entrySet()) {
                                if (((Map) entry2.getValue()).containsValue(Boolean.TRUE)) {
                                    arrayList2.add(entry2.getKey());
                                }
                            }
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                if (!arrayList.contains(next)) {
                                    c1829980xc1.LIZLLL.invoke(next);
                                }
                            }
                        }
                    }
                }
            };
            if (vg instanceof RecyclerView) {
                Map<View, AbsExposureHelper> map = viewExposureManager.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(viewExposureManager.LIZLLL);
                sb4.append('-');
                sb4.append(str);
                final String strRelease2 = StringBuilderCache.release(sb4);
                final YaTaInstance yaTaInstance = viewExposureManager.LJ;
                final RecyclerView recyclerView = (RecyclerView) vg;
                map.put(vg, new AbsExposureHelper(strRelease2, yaTaInstance, c1830000xc3, recyclerView, r10) { // from class: X.0xbw
                    public final YaTaInstance LJIIL;
                    public final RecyclerView LJIILIIL;

                    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
                    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
                    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3  */
                    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
                    /* JADX WARN: Removed duplicated region for block: B:48:0x00ee  */
                    /* JADX WARN: Removed duplicated region for block: B:49:0x00f0  */
                    @Override // com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.util.Map<java.lang.String, android.view.View> LIZIZ(java.lang.String r15, kotlin.jvm.functions.Function1<? super X.C363660E7l, kotlin.Unit> r16) {
                        /*
                            Method dump skipped, instructions count: 257
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1829930xbw.LIZIZ(java.lang.String, kotlin.jvm.functions.Function1):java.util.Map");
                    }

                    {
                        this.LJIIL = yaTaInstance;
                        this.LJIILIIL = recyclerView;
                        recyclerView.addOnScrollListener(new ASListenerS24S0100000_36(this, 0));
                    }
                });
                return;
            }
            if (!(vg instanceof LinearLayout)) {
                return;
            }
            Map<View, AbsExposureHelper> map2 = viewExposureManager.LIZIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(viewExposureManager.LIZLLL);
            sb5.append('-');
            sb5.append(str);
            final String strRelease3 = StringBuilderCache.release(sb5);
            final YaTaInstance yaTaInstance2 = viewExposureManager.LJ;
            final LinearLayout linearLayout = (LinearLayout) vg;
            map2.put(vg, new AbsExposureHelper(strRelease3, yaTaInstance2, c1830000xc3, linearLayout, r10) { // from class: X.0xbx
                public final YaTaInstance LJIIL;
                public final LinearLayout LJIILIIL;

                /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
                @Override // com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.util.Map<java.lang.String, android.view.View> LIZIZ(java.lang.String r10, kotlin.jvm.functions.Function1<? super X.C363660E7l, kotlin.Unit> r11) {
                    /*
                        r9 = this;
                        java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                        r4.<init>()
                        android.widget.LinearLayout r0 = r9.LJIILIIL
                        int r3 = r0.getChildCount()
                        r2 = 0
                    Lc:
                        if (r2 >= r3) goto L9c
                        android.widget.LinearLayout r0 = r9.LJIILIIL     // Catch: java.lang.Throwable -> L18
                        android.view.View r1 = r0.getChildAt(r2)     // Catch: java.lang.Throwable -> L18
                        kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L18
                        goto L2b
                    L18:
                        r7 = move-exception
                        java.lang.String r6 = "c.b.a.e.y.v.ren.con2.man.exp26.LayoutExposureHelper"
                        java.lang.String r5 = "getCurVisibleViewMap"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r5, r1, r0)
                        java.lang.Object r1 = kotlin.ResultKt.createFailure(r7)
                        kotlin.Result.m1866constructorimpl(r1)
                    L2b:
                        boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                        r5 = 0
                        if (r0 == 0) goto L33
                        r1 = r5
                    L33:
                        android.view.View r1 = (android.view.View) r1
                        if (r1 == 0) goto L9a
                        r0 = 2131413956(0x7f0acbc4, float:1.8449148E38)
                        java.lang.Object r6 = r1.getTag(r0)
                    L3e:
                        boolean r0 = r6 instanceof java.lang.String
                        if (r0 == 0) goto L43
                        r5 = r6
                    L43:
                        java.lang.String r5 = (java.lang.String) r5
                        r8 = 1
                        if (r1 == 0) goto L67
                        if (r5 == 0) goto L65
                        boolean r0 = kotlin.text.StringsKt.isBlank(r5)
                        if (r0 != 0) goto L65
                        r0 = 0
                    L51:
                        if (r0 != 0) goto L67
                        com.bytedance.android.ec.yata.YaTaInstance r0 = r9.LJIIL
                        X.0E7p r0 = r0.LJIILJJIL
                        boolean r0 = r0.LJFF
                        boolean r0 = X.C0E3Z.LIZ(r1, r0)
                        if (r0 == 0) goto L62
                        r4.put(r5, r1)
                    L62:
                        int r2 = r2 + 1
                        goto Lc
                    L65:
                        r0 = 1
                        goto L51
                    L67:
                        com.bytedance.android.ec.yata.YaTaInstance r0 = r9.LJIIL
                        com.bytedance.android.ec.yata.common.error.YataErrorManager r7 = r0.LIZLLL()
                        X.0E7l r6 = X.C363640E7j.LIZ()
                        java.lang.String r0 = "check_layout_exposure_view_null_"
                        java.lang.String r0 = r0.concat(r10)
                        r6.LIZ(r0)
                        if (r1 != 0) goto L98
                        r0 = 1
                    L7d:
                        java.lang.String r1 = java.lang.String.valueOf(r0)
                        java.lang.String r0 = "view_is_null"
                        r6.LJIIIIZZ(r0, r1)
                        java.lang.String r0 = "node_key"
                        r6.LJIIIIZZ(r0, r5)
                        r6.LJIIIZ = r8
                        java.lang.String r0 = "YataSDK内部错误，曝光检查遭遇View为null或者nodeKey为空"
                        r6.LJIIJ = r0
                        r11.invoke(r6)
                        r7.LIZIZ(r6)
                        goto L62
                    L98:
                        r0 = 0
                        goto L7d
                    L9a:
                        r6 = r5
                        goto L3e
                    L9c:
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1829940xbx.LIZIZ(java.lang.String, kotlin.jvm.functions.Function1):java.util.Map");
                }

                {
                    this.LJIIL = yaTaInstance2;
                    this.LJIILIIL = linearLayout;
                }
            });
            return;
        }
        YaTaLog yaTaLog2 = YaTaLog.INSTANCE;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("重复注册容器 Position=");
        sb6.append(str);
        String strRelease4 = StringBuilderCache.release(sb6);
        yaTaLog2.getClass();
        YaTaLog.LIZIZ("ViewExposureManager", strRelease4);
    }
}
