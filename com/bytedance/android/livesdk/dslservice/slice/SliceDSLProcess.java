package com.bytedance.android.livesdk.dslservice.slice;

import X.AbstractC2323761Fqt;
import X.C02ZC;
import X.C1896760zLj;
import X.C2286141ETp;
import X.C2323661Fqj;
import X.C2323691Fqm;
import X.C2323721Fqp;
import X.C2323731Fqq;
import X.C2323741Fqr;
import X.C2323751Fqs;
import X.C2323781Fqv;
import X.C2323791Fqw;
import X.C2323821Fqz;
import X.C2323841Fr1;
import X.C2323901Fr7;
import X.C2323971FrE;
import X.C2323981FrF;
import X.C818650VxE;
import X.C950980akH;
import X.C955860as9;
import X.C956230ask;
import X.C956330asu;
import X.C956400at1;
import X.InterfaceC1510040pHz;
import X.InterfaceC2323641Fqh;
import X.InterfaceC283320Awp;
import X.InterfaceC956240asl;
import X.InterfaceC956410at2;
import X.InterfaceC956450at6;
import Y.AConsumerS124S1100000_50;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.ISlcCreateViewNotify;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewResult;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.template.JsonTemplate;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.dslservice.slice.SliceDSLProcess;
import com.bytedance.android.livesdk.dslservice.slice.SliceViewUtilsKt;
import com.bytedance.android.livesdk.dslservice.slice.action.EmptyActionHandler;
import com.bytedance.android.livesdk.dslservice.slice.cache.GlobalExprParseContext;
import com.bytedance.android.livesdk.dslservice.slice.process.LiveSliceTemplateProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS101S1200000_19;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS28S1201000_50;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public final class SliceDSLProcess implements InterfaceC956410at2 {
    public SlcRenderContext LIZ;
    public final LiveSliceTemplateProvider LIZIZ;
    public final C818650VxE<C2323721Fqp> LIZJ;
    public ArrayList<InterfaceC1510040pHz> LIZLLL;
    public final ArrayList<ISlcCreateViewNotify> LJ;
    public final C2323821Fqz LJFF;
    public InterfaceC956450at6 LJI;

    @Override // X.InterfaceC956410at2
    public final boolean LJFF(C2323751Fqs c2323751Fqs, String str) {
        return false;
    }

    public SliceDSLProcess() {
        C2323781Fqv c2323781Fqv = C2323781Fqv.LIZ;
        this.LIZIZ = new LiveSliceTemplateProvider();
        this.LIZJ = new C818650VxE<>(C2323661Fqj.LIZLLL);
        this.LJ = new ArrayList<>();
        C2323821Fqz value = new SettingKey<C2323821Fqz>() { // from class: X.1Fr3
            {
                new C2323821Fqz();
                new C2323821Fqz();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LJFF = value;
    }

    @Override // X.InterfaceC956410at2
    public final void release() {
        C2323661Fqj.LIZLLL.LIZLLL(AFLambdaS377S0000000_19.get$arr$(76));
        this.LJ.clear();
        this.LIZJ.LIZIZ.clear();
        if (!this.LJFF.LIZ()) {
            SlcRenderContext slcRenderContext = this.LIZ;
            if (slcRenderContext != null) {
                slcRenderContext.destroy();
            }
            this.LIZ = null;
        }
    }

    @Override // X.InterfaceC956410at2
    public final void LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJII(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIZ(View view) {
        if (view instanceof InterfaceC283320Awp) {
            ((InterfaceC283320Awp) view).reset();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                Intrinsics.checkNotNull(childAt);
                LJIIIZ(childAt);
            }
        }
    }

    public final SlcRenderContext LJII(Context context) {
        Context context2;
        SlcRenderContext slcRenderContext = this.LIZ;
        if (slcRenderContext != null && Intrinsics.areEqual(slcRenderContext.getContext(), context)) {
            return slcRenderContext;
        }
        if (this.LJFF.LIZ()) {
            SlcRenderContext slcRenderContext2 = C2323971FrE.LIZ;
            if (slcRenderContext2 != null) {
                context2 = slcRenderContext2.getContext();
            } else {
                context2 = null;
            }
            if (Intrinsics.areEqual(context2, context)) {
                C2323661Fqj.LIZLLL.LIZLLL(AFLambdaS377S0000000_19.get$arr$(73));
                SlcRenderContext slcRenderContext3 = C2323971FrE.LIZ;
                if (slcRenderContext3 != null) {
                    this.LIZ = slcRenderContext3;
                    return slcRenderContext3;
                }
            }
        }
        C2323661Fqj.LIZLLL.LIZLLL(AFLambdaS377S0000000_19.get$arr$(74));
        SlcRenderContext slcRenderContext4 = new SlcRenderContext(context, "Live", (SlcExprContext) GlobalExprParseContext.LIZIZ.getValue());
        slcRenderContext4.setTemplateProvider(this.LIZIZ);
        this.LIZ = slcRenderContext4;
        C2323971FrE.LIZ = slcRenderContext4;
        boolean z = false;
        if (this.LJFF.LIZJ()) {
            slcRenderContext4.setEnableLynxTypeface(false);
        }
        SlcDisplayMetrics.Companion.getClass();
        slcRenderContext4.setDisplayMetrics(SlcDisplayMetrics.Companion.LIZ(false));
        slcRenderContext4.setEnableLazyAddChildren(false);
        if (this.LJFF.LIZLLL() == 1) {
            z = true;
        }
        slcRenderContext4.setEnabledViewPool(z);
        return slcRenderContext4;
    }

    @Override // X.InterfaceC956410at2
    public final void LIZJ(Map map, C2323751Fqs key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZJ.LIZLLL(key, new ALambdaS28S1201000_50("", (String) map, (Map<String, ? extends Object>) 1, (int) key, (C2323751Fqs) 0));
    }

    public final void LJIIJJI(C2323751Fqs c2323751Fqs, InterfaceC956240asl interfaceC956240asl) {
        if (interfaceC956240asl instanceof C2323721Fqp) {
            this.LIZJ.LIZIZ(c2323751Fqs, interfaceC956240asl);
            C2323721Fqp c2323721Fqp = (C2323721Fqp) interfaceC956240asl;
            c2323721Fqp.LIZIZ(C2323841Fr1.LIZIZ, false);
            SlcTemplateViewInfo slcTemplateViewInfo = c2323721Fqp.LIZJ;
            Intrinsics.checkNotNullParameter(slcTemplateViewInfo, "<this>");
            C02ZC.LIZ(slcTemplateViewInfo.getView());
            slcTemplateViewInfo.getTemplateContext().setActionHandler(EmptyActionHandler.a);
        }
    }

    @Override // X.InterfaceC956410at2
    public final void LIZLLL(C2323751Fqs key, InterfaceC956240asl interfaceC956240asl) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (interfaceC956240asl instanceof C2323721Fqp) {
            C2323661Fqj c2323661Fqj = C2323661Fqj.LIZLLL;
            c2323661Fqj.LIZLLL(new ALambdaS903S0100000_19(key, 34));
            LJIIJJI(key, interfaceC956240asl);
            C2323721Fqp c2323721Fqp = (C2323721Fqp) interfaceC956240asl;
            if (c2323721Fqp.LIZIZ != 1) {
                c2323721Fqp.LIZIZ = 3;
                c2323661Fqj.LIZLLL(AFLambdaS377S0000000_19.get$arr$(75));
                return;
            }
            LJIIIZ(c2323721Fqp.getView());
            C2323781Fqv c2323781Fqv = C2323781Fqv.LIZ;
            SlcTemplateViewInfo data = c2323721Fqp.LIZJ;
            Intrinsics.checkNotNullParameter(data, "data");
            if (key.LIZIZ.length() == 0 && key.LIZJ.length() == 0) {
                return;
            }
            C2323791Fqw c2323791Fqw = C2323781Fqv.LIZJ;
            c2323791Fqw.getClass();
            if (c2323791Fqw.LIZ(key) == null) {
                c2323791Fqw.LIZIZ().put(key, new LinkedList<>());
            }
            LinkedList<SlcTemplateViewInfo> linkedListLIZ = c2323791Fqw.LIZ(key);
            if (linkedListLIZ == null) {
                return;
            }
            linkedListLIZ.offer(data);
        }
    }

    @Override // X.InterfaceC956410at2
    public final void LIZIZ(Context context, InterfaceC956450at6 interfaceC956450at6, ArrayList<InterfaceC1510040pHz> arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJI = interfaceC956450at6;
        this.LIZLLL = arrayList;
    }

    public final void LJIIJ(C2323721Fqp c2323721Fqp, final SlcTemplateViewInfo slcTemplateViewInfo, C955860as9 c955860as9) {
        ArrayList<InterfaceC1510040pHz> arrayList;
        final C1896760zLj c1896760zLj = new C1896760zLj(null);
        if (c955860as9 != null && (arrayList = c955860as9.LIZ) != null) {
            Iterator<InterfaceC1510040pHz> it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1510040pHz actionInterface = it.next();
                Intrinsics.checkNotNullParameter(actionInterface, "actionInterface");
                String strLIZIZ = actionInterface.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = actionInterface.getName().getText();
                }
                c1896760zLj.LIZIZ.put(strLIZIZ, actionInterface);
            }
        }
        ArrayList<InterfaceC1510040pHz> arrayList2 = this.LIZLLL;
        if (arrayList2 != null) {
            Iterator<InterfaceC1510040pHz> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                InterfaceC1510040pHz actionInterface2 = it2.next();
                Intrinsics.checkNotNullParameter(actionInterface2, "actionInterface");
                String strLIZIZ2 = actionInterface2.LIZIZ();
                if (strLIZIZ2 == null) {
                    strLIZIZ2 = actionInterface2.getName().getText();
                }
                c1896760zLj.LIZIZ.put(strLIZIZ2, actionInterface2);
            }
        }
        slcTemplateViewInfo.getTemplateContext().setActionHandler(new ISlcActionHandler() { // from class: X.0zLi
            @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
            public final void handleAction(IAction action, View targetView) {
                SlcCommonAction slcCommonAction;
                List<IAction> actions;
                Map<String, Object> dataCtx;
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                if ((action instanceof SlcCommonAction) && (actions = (slcCommonAction = (SlcCommonAction) action).getActions()) != null && (!actions.isEmpty())) {
                    List<IAction> actions2 = slcCommonAction.getActions();
                    if (actions2 != null) {
                        final SlcTemplateViewInfo slcTemplateViewInfo2 = slcTemplateViewInfo;
                        C1896760zLj c1896760zLj2 = c1896760zLj;
                        SliceDSLProcess sliceDSLProcess = this;
                        for (IAction iAction : actions2) {
                            if (!iAction.getDisable()) {
                                ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(targetView);
                                if (slcViewManager == null || (dataCtx = slcViewManager.getDataCtx()) == null) {
                                    dataCtx = slcTemplateViewInfo2.getTemplateContext().getDataCtx();
                                }
                                IAction evalAction = slcTemplateViewInfo2.getTemplateContext().getEvalAction(iAction, dataCtx, null);
                                if (C1899120zPX.LIZ.getValue().booleanValue()) {
                                    if (!evalAction.getDisable()) {
                                        sliceDSLProcess.getClass();
                                        c1896760zLj2.LIZ(evalAction, targetView, new InterfaceC1510010pHw() { // from class: X.0pIU
                                            @Override // X.InterfaceC1510010pHw
                                            public final SlcTemplateViewInfo LIZIZ() {
                                                return slcTemplateViewInfo2;
                                            }

                                            @Override // X.InterfaceC1510010pHw
                                            public final View getTargetView() {
                                                return slcTemplateViewInfo2.getView();
                                            }

                                            @Override // X.InterfaceC1510010pHw
                                            public final void LIZJ(int i, Map map) {
                                                SliceViewUtilsKt.LIZ(slcTemplateViewInfo2, "", map, i);
                                            }

                                            @Override // X.InterfaceC1510010pHw
                                            public final void LIZ(String name, Map<String, ? extends Object> map) {
                                                Intrinsics.checkNotNullParameter(name, "name");
                                                SliceViewUtilsKt.LIZIZ(slcTemplateViewInfo2, name, map);
                                            }
                                        });
                                    }
                                } else {
                                    sliceDSLProcess.getClass();
                                    c1896760zLj2.LIZ(evalAction, targetView, new InterfaceC1510010pHw() { // from class: X.0pIU
                                        @Override // X.InterfaceC1510010pHw
                                        public final SlcTemplateViewInfo LIZIZ() {
                                            return slcTemplateViewInfo2;
                                        }

                                        @Override // X.InterfaceC1510010pHw
                                        public final View getTargetView() {
                                            return slcTemplateViewInfo2.getView();
                                        }

                                        @Override // X.InterfaceC1510010pHw
                                        public final void LIZJ(int i, Map map) {
                                            SliceViewUtilsKt.LIZ(slcTemplateViewInfo2, "", map, i);
                                        }

                                        @Override // X.InterfaceC1510010pHw
                                        public final void LIZ(String name, Map<String, ? extends Object> map) {
                                            Intrinsics.checkNotNullParameter(name, "name");
                                            SliceViewUtilsKt.LIZIZ(slcTemplateViewInfo2, name, map);
                                        }
                                    });
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                if (!action.getDisable()) {
                    C1896760zLj c1896760zLj3 = c1896760zLj;
                    SliceDSLProcess sliceDSLProcess2 = this;
                    final SlcTemplateViewInfo slcTemplateViewInfo3 = slcTemplateViewInfo;
                    sliceDSLProcess2.getClass();
                    c1896760zLj3.LIZ(action, targetView, new InterfaceC1510010pHw() { // from class: X.0pIU
                        @Override // X.InterfaceC1510010pHw
                        public final SlcTemplateViewInfo LIZIZ() {
                            return slcTemplateViewInfo3;
                        }

                        @Override // X.InterfaceC1510010pHw
                        public final View getTargetView() {
                            return slcTemplateViewInfo3.getView();
                        }

                        @Override // X.InterfaceC1510010pHw
                        public final void LIZJ(int i, Map map) {
                            SliceViewUtilsKt.LIZ(slcTemplateViewInfo3, "", map, i);
                        }

                        @Override // X.InterfaceC1510010pHw
                        public final void LIZ(String name, Map<String, ? extends Object> map) {
                            Intrinsics.checkNotNullParameter(name, "name");
                            SliceViewUtilsKt.LIZIZ(slcTemplateViewInfo3, name, map);
                        }
                    });
                }
            }
        });
        c2323721Fqp.LJFF = c1896760zLj;
    }

    @Override // X.InterfaceC956410at2
    public final InterfaceC956240asl LIZ(C956230ask template, String data, Context context, C955860as9 c955860as9, InterfaceC2323641Fqh interfaceC2323641Fqh) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIIIZZ(this, template, data, context, c955860as9, interfaceC2323641Fqh);
    }

    @Override // X.InterfaceC956410at2
    public final InterfaceC956240asl LJ(C956230ask template, String data, ViewGroup viewGroup, C955860as9 c955860as9, InterfaceC2323641Fqh interfaceC2323641Fqh) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2323721Fqp c2323721FqpLJIIIIZZ = LJIIIIZZ(this, template, data, context, c955860as9, interfaceC2323641Fqh);
        View view = c2323721FqpLJIIIIZZ.getView();
        C02ZC.LIZ(view);
        viewGroup.addView(view);
        return c2323721FqpLJIIIIZZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.android.livesdk.dslservice.slice.SliceDSLProcess$wrapInnerCallback$1] */
    public static C2323721Fqp LJIIIIZZ(final SliceDSLProcess sliceDSLProcess, final C956230ask c956230ask, String str, Context context, final C955860as9 c955860as9, final InterfaceC2323641Fqh interfaceC2323641Fqh) {
        sliceDSLProcess.getClass();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = str;
        C2323661Fqj c2323661Fqj = C2323661Fqj.LIZLLL;
        c2323661Fqj.LIZLLL(new ALambdaS934S0100000_50(c956230ask, 46));
        final C2286141ETp c2286141ETp = null;
        if (!Intrinsics.areEqual((Object) null, "PreLoad")) {
            c2286141ETp = new C2286141ETp();
        }
        final C2323751Fqs c2323751Fqs = c956230ask.LIZ;
        final ?? r0 = new InterfaceC2323641Fqh() { // from class: com.bytedance.android.livesdk.dslservice.slice.SliceDSLProcess$wrapInnerCallback$1
            @Override // X.InterfaceC2323641Fqh
            public final void LIZ() {
            }

            @Override // X.InterfaceC2323641Fqh
            public final void LIZJ(String type, String reason, Throwable th) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(reason, "reason");
                C2323661Fqj c2323661Fqj2 = C2323661Fqj.LIZLLL;
                String id = c2323751Fqs.LIZ;
                c2323661Fqj2.getClass();
                Intrinsics.checkNotNullParameter(id, "id");
                c2323661Fqj2.LJFF(0, "Slice", "", id);
                c2323661Fqj2.LJ(2, new ALambdaS101S1200000_19(c2323751Fqs, reason, th, 0));
                InterfaceC2323641Fqh interfaceC2323641Fqh2 = interfaceC2323641Fqh;
                if (interfaceC2323641Fqh2 != null) {
                    interfaceC2323641Fqh2.LIZJ(type, reason, th);
                }
            }

            @Override // X.InterfaceC2323641Fqh
            public final void LIZIZ(AbstractC2323761Fqt abstractC2323761Fqt, boolean z, String loadFrom) {
                String str2;
                Intrinsics.checkNotNullParameter(loadFrom, "loadFrom");
                if (loadFrom.length() == 0) {
                    str2 = "UnKnown";
                } else {
                    str2 = loadFrom;
                }
                C2323661Fqj c2323661Fqj2 = C2323661Fqj.LIZLLL;
                c2323661Fqj2.LIZLLL(new ALambdaS144S1100000_19(c2323751Fqs, str2, 4));
                C2286141ETp c2286141ETp2 = c2286141ETp;
                if (c2286141ETp2 != null) {
                    c2286141ETp2.LIZ(new AConsumerS124S1100000_50(c2323751Fqs, str2, 0));
                }
                String id = c2323751Fqs.LIZ;
                Intrinsics.checkNotNullParameter(id, "id");
                c2323661Fqj2.LJFF(1, "Slice", str2, id);
                InterfaceC2323641Fqh interfaceC2323641Fqh2 = interfaceC2323641Fqh;
                if (interfaceC2323641Fqh2 != null) {
                    interfaceC2323641Fqh2.LIZIZ(abstractC2323761Fqt, z, loadFrom);
                }
            }
        };
        SlcRenderContext slcRenderContextLJII = sliceDSLProcess.LJII(context);
        final C2323731Fqq c2323731Fqq = new C2323731Fqq();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ISlcCreateViewNotify iSlcCreateViewNotify = new ISlcCreateViewNotify() { // from class: com.bytedance.android.livesdk.dslservice.slice.SliceDSLProcess$realLoad$createViewCallback$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.ecom.arch.slice.render.ISlcCreateViewNotify
            public final void notifyCreateView(SlcCreateViewResult result) {
                boolean success;
                String errorCode;
                String loadFrom;
                HashMap<String, Object> mapLIZIZ;
                Map<String, ? extends Object> map;
                Intrinsics.checkNotNullParameter(result, "result");
                if (this.LIZ.LJFF.LIZIZ()) {
                    this.LIZ.LJ.remove(this);
                }
                objectRef2.element = result;
                SlcTemplateViewInfo viewInfo = result.getViewInfo();
                Throwable th = null;
                if (viewInfo == null) {
                    r0.LIZJ("Slice", "ViewInfo is null", null);
                    return;
                }
                SlcCreateViewResult slcCreateViewResult = objectRef2.element;
                if (slcCreateViewResult != null) {
                    success = slcCreateViewResult.getSuccess();
                } else {
                    success = true;
                }
                boolean z = !Intrinsics.areEqual(result.getLoadFrom(), "RemoteData");
                C2323721Fqp c2323721FqpLIZ = c2323731Fqq.LIZ(c956230ask.LIZ, viewInfo, c955860as9, new ALambdaS986S0100000_50(this.LIZ, 2));
                if (c2323721FqpLIZ.LIZIZ == 3) {
                    C2323661Fqj.LIZLLL.LIZLLL(AFLambdaS410S0000000_50.get$arr$(20));
                    return;
                }
                try {
                    this.LIZ.LJIIJ(c2323721FqpLIZ, viewInfo, c955860as9);
                    HashMap mapLJII = C950980akH.LJII(objectRef.element);
                    if (mapLJII == null) {
                        mapLJII = new HashMap();
                    }
                    InterfaceC956450at6 interfaceC956450at6 = this.LIZ.LJI;
                    C955860as9 c955860as92 = c955860as9;
                    if (C956400at1.LIZ.getValue().booleanValue()) {
                        if (c955860as92 != null && (map = c955860as92.LIZJ) != null) {
                            mapLJII.put("__local_custom_data", map);
                        }
                        if (interfaceC956450at6 != null && (mapLIZIZ = interfaceC956450at6.LIZIZ()) != null) {
                            mapLJII.put("__local_global_data", mapLIZIZ);
                        }
                    }
                    viewInfo.bindData(JsonTemplate.Companion.buildDataCtx(mapLJII, "data"), String.valueOf(Math.random()));
                    c2323721FqpLIZ.LIZIZ(C2323901Fr7.LIZIZ, false);
                    c2323721FqpLIZ.LIZIZ(C2323691Fqm.LIZIZ, false);
                } catch (Throwable th2) {
                    th = th2;
                    CatcherTrace.reportThrowable(th, "c.b.a.li.dsl1.sl.SliceDSLProcess$realLoad$createViewCallback$1", "notifyCreateView", "java/lang/Throwable", ProfileManager.VERSION);
                    SlcCreateViewResult slcCreateViewResult2 = objectRef2.element;
                    if (slcCreateViewResult2 != null) {
                        slcCreateViewResult2.setErrorCode(th.toString());
                    }
                    success = false;
                }
                String str2 = "";
                if (success) {
                    c2323721FqpLIZ.LIZIZ = 1;
                    InterfaceC2323641Fqh interfaceC2323641Fqh2 = r0;
                    SlcCreateViewResult slcCreateViewResult3 = objectRef2.element;
                    if (slcCreateViewResult3 != null && (loadFrom = slcCreateViewResult3.getLoadFrom()) != null) {
                        str2 = loadFrom;
                    }
                    interfaceC2323641Fqh2.LIZIZ(c2323721FqpLIZ, z, str2);
                    return;
                }
                c2323721FqpLIZ.LIZIZ = 2;
                InterfaceC2323641Fqh interfaceC2323641Fqh3 = r0;
                SlcCreateViewResult slcCreateViewResult4 = objectRef2.element;
                if (slcCreateViewResult4 != null && (errorCode = slcCreateViewResult4.getErrorCode()) != null) {
                    str2 = errorCode;
                }
                interfaceC2323641Fqh3.LIZJ("Slice", str2, th);
            }
        };
        if (sliceDSLProcess.LJFF.LIZIZ()) {
            sliceDSLProcess.LJ.add(iSlcCreateViewNotify);
        }
        C956330asu c956330asu = c956230ask.LIZIZ;
        String str2 = c956330asu.LIZIZ;
        if (str2 == null) {
            str2 = "";
        }
        C2323751Fqs c2323751Fqs2 = c956230ask.LIZ;
        SlcTemplateViewInfo slcTemplateViewInfoCreateView = slcRenderContextLJII.createView(new C2323741Fqr(str2, c2323751Fqs2.LIZ, c2323751Fqs2.LIZJ, c2323751Fqs2, c956330asu.LIZ, new WeakReference(context)), iSlcCreateViewNotify);
        C2323721Fqp c2323721FqpLIZ = c2323731Fqq.LIZ(c956230ask.LIZ, slcTemplateViewInfoCreateView, c955860as9, new ALambdaS986S0100000_50(sliceDSLProcess, 1));
        sliceDSLProcess.LIZJ.LIZ(c956230ask.LIZ, c2323721FqpLIZ);
        C02ZC.LIZ(slcTemplateViewInfoCreateView.getView());
        boolean z = slcTemplateViewInfoCreateView.getView() instanceof ViewGroup;
        C2323981FrF.LIZ.getClass();
        c2323661Fqj.LIZLLL(new ALambdaS934S0100000_50(c956230ask, 47));
        return c2323721FqpLIZ;
    }
}
