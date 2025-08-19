package com.bytedance.android.ec.hybrid.popup;

import X.AbstractC589550Mxa;
import X.C0N17;
import X.C0N1J;
import X.C0N2H;
import X.C0N2I;
import X.C0N2J;
import X.C0N2K;
import X.C0N2L;
import X.C0N2N;
import X.C0N2O;
import X.C0N2Q;
import X.C0N2V;
import X.C582530MmG;
import X.C589400MxL;
import X.C591600N2d;
import X.InterfaceC582490MmC;
import X.InterfaceC589480MxT;
import X.InterfaceC589560Mxb;
import X.InterfaceC591590N2c;
import Y.AComparatorS68S0000000_14;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECHybridSettings;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.BGFilterUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.popup.ECPopupManager;
import com.bytedance.android.ec.hybrid.popup.tools.EventInterceptorDialog;
import com.bytedance.android.ec.hybrid.service.ECAppStateManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS476S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECPopupManager implements InterfaceC589480MxT, InterfaceC582490MmC {
    public final FrameLayout a;
    public final FrameLayout b;
    public final ECAppStateManager c;
    public final C582530MmG d;
    public final boolean e;
    public Function3<? super String, ? super String, ? super String, Unit> f;
    public final LinkedList<C0N2H> g;
    public final Map<String, C0N2I> h;
    public final Lazy i;
    public final FrameLayout j;
    public final FrameLayout k;
    public final List<C0N2I> l;

    /* renamed from: m, reason: collision with root package name */
    public final List<C0N2I> f5317m;
    public C0N2J n;
    public boolean o;
    public final List<C0N2I> p;
    public final boolean q;
    public final WeakReference<C0N1J> r;

    @Override // X.C0N15
    public final ViewGroup LJ() {
        return this.b;
    }

    @Override // X.InterfaceC582490MmC
    public final void release() {
        clear(false);
        ECAppStateManager eCAppStateManager = this.c;
        eCAppStateManager.getClass();
        eCAppStateManager.LIZ.remove(this);
        this.f = AFLambdaS476S0000000_14.get$arr$(0);
    }

    @Override // X.InterfaceC582490MmC
    public final void LJII() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 3);
            jSONObject.put("schema", "emptyHolder");
            C0N2Q.LIZ.getClass();
            C0N2V c0n2vLIZ = C0N2Q.LIZ(jSONObject);
            if (c0n2vLIZ != null) {
                C0N2J c0n2j = new C0N2J(this, C0N2Q.LIZJ(new JSONObject()), c0n2vLIZ);
                this.n = c0n2j;
                LJFF(c0n2j);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.po.ecp21", "apoppla13holta", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e.getMessage());
        }
    }

    @Override // X.InterfaceC582490MmC
    public final void LJIIIZ() {
        C0N2J c0n2j = this.n;
        if (c0n2j != null) {
            if (ECHybridSettings.LIZ()) {
                c0n2j.LJIIJ();
            }
            Iterator<C0N2H> it = this.g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C0N2H next = it.next();
                if (Intrinsics.areEqual(next.getName(), c0n2j.getGroup().getName())) {
                    if (next != null) {
                        this.g.remove(next);
                    }
                }
            }
            this.h.remove(c0n2j.h);
        }
        this.n = null;
    }

    @Override // X.InterfaceC589480MxT
    public final void LJI(boolean z) {
        this.o = !z;
    }

    @Override // X.InterfaceC582490MmC
    public final void LJIIIIZZ(final boolean z) {
        if (!this.e) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECPopupManager_handlePageVisibilityChange");
        transmitHandler.post(new Runnable() { // from class: X.0N2F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String schema;
                FrameLayout frameLayoutLIZIZ;
                C0N2O c0n2o;
                String schema2;
                FrameLayout frameLayoutLIZIZ2;
                C0N2O c0n2o2;
                ECPopupManager eCPopupManager = this.a;
                if (!eCPopupManager.o && !z) {
                    try {
                        Iterator it = ((ArrayList) eCPopupManager.p).iterator();
                        while (it.hasNext()) {
                            C0N2I c0n2i = (C0N2I) it.next();
                            String btm = c0n2i.getBtm();
                            if (btm == null) {
                                btm = "";
                            }
                            if (!(c0n2i instanceof C0N2O) || (c0n2o2 = (C0N2O) c0n2i) == null || (schema2 = c0n2o2.getSchema()) == null) {
                                schema2 = "";
                            }
                            C0N2H c0n2hLJIIJ = eCPopupManager.LJIIJ(c0n2i);
                            if (c0n2hLJIIJ != null && (frameLayoutLIZIZ2 = c0n2hLJIIJ.LIZIZ()) != null) {
                                frameLayoutLIZIZ2.setVisibility(4);
                            }
                            ((EventInterceptorDialog) eCPopupManager.i.getValue()).dismiss();
                            eCPopupManager.f.invoke(btm, schema2, "hide_by_drift");
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.hy.po.ECPopupManager$handlePageVisibilityChange$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                if (z) {
                    ECPopupManager eCPopupManager2 = this.a;
                    Iterator it2 = ((ArrayList) eCPopupManager2.p).iterator();
                    while (it2.hasNext()) {
                        C0N2I c0n2i2 = (C0N2I) it2.next();
                        String btm2 = c0n2i2.getBtm();
                        if (btm2 == null) {
                            btm2 = "";
                        }
                        if (!(c0n2i2 instanceof C0N2O) || (c0n2o = (C0N2O) c0n2i2) == null || (schema = c0n2o.getSchema()) == null) {
                            schema = "";
                        }
                        C0N2H c0n2hLJIIJ2 = eCPopupManager2.LJIIJ(c0n2i2);
                        if (c0n2hLJIIJ2 != null && (frameLayoutLIZIZ = c0n2hLJIIJ2.LIZIZ()) != null) {
                            frameLayoutLIZIZ.setVisibility(0);
                        }
                        eCPopupManager2.f.invoke(btm2, schema, "re_show");
                    }
                }
            }
        });
    }

    @Override // X.C0N15
    public final void LLL(String taskID) {
        Intrinsics.checkNotNullParameter(taskID, "taskID");
        C0N2I c0n2i = (C0N2I) ((LinkedHashMap) this.h).get(taskID);
        if (c0n2i != null) {
            LIZLLL(c0n2i);
        }
    }

    @Override // X.InterfaceC582490MmC
    public final boolean LIZ(ECLynxCard eCLynxCard) {
        View viewKitRealView;
        LynxView lynxView;
        UIGroup<UIBody.UIBodyView> lynxUIRoot = null;
        if (eCLynxCard != null) {
            viewKitRealView = eCLynxCard.kitRealView();
        } else {
            viewKitRealView = null;
        }
        if ((viewKitRealView instanceof LynxView) && (lynxView = (LynxView) viewKitRealView) != null) {
            lynxUIRoot = lynxView.getLynxUIRoot();
        }
        C0N2H c0n2h = (C0N2H) CollectionsKt___CollectionsKt.firstOrNull((List) this.g);
        if ((c0n2h != null && c0n2h.isActive()) || LJIIJJI(lynxUIRoot)) {
            return true;
        }
        return false;
    }

    public final C0N2H LJIIJ(C0N2I c0n2i) {
        C0N2H next;
        Iterator<C0N2H> it = this.g.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getName(), c0n2i.getGroup().getName())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0N2H c0n2h = next;
        if (c0n2h == null) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C589400MxL c589400MxL = C589400MxL.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ec_popup :manager execute task cannot find active group-");
            sb.append(c0n2i.getGroup().getName());
            ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb));
            return null;
        }
        return c0n2h;
    }

    public static boolean LJIIJJI(UIGroup uIGroup) {
        String name;
        LynxBaseUI nextDrawUI;
        String name2;
        String name3;
        if (uIGroup == null || "mall_pop_node_".length() == 0) {
            return false;
        }
        int childCount = uIGroup.getChildCount();
        boolean zLJIIJJI = false;
        for (int i = 0; i < childCount; i++) {
            LynxBaseUI childAt = uIGroup.getChildAt(i);
            Lazy lazy = ECMallLogUtil.LIZ;
            C589400MxL c589400MxL = C589400MxL.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ec_popup :popupLayerCardActive, name:");
            String name4 = null;
            if (childAt != null) {
                name = childAt.getName();
            } else {
                name = null;
            }
            sb.append(name);
            ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb));
            if (childAt != null && (name3 = childAt.getName()) != null && StringsKt__StringsJVMKt.startsWith$default(name3, "mall_pop_node_", false, 2, null) && childAt.getHeight() * childAt.getWidth() != 0 && childAt.getVisibility()) {
                return true;
            }
            if ((childAt instanceof LynxFlattenUI) && (nextDrawUI = childAt.getNextDrawUI()) != null && (name2 = nextDrawUI.getName()) != null && StringsKt__StringsJVMKt.startsWith$default(name2, "mall_pop_node_", false, 2, null) && childAt.getNextDrawUI().getHeight() * childAt.getNextDrawUI().getWidth() != 0 && childAt.getNextDrawUI().getVisibility()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ec_popup :popupLayerCardActive, nextDrawUI_name:");
                LynxBaseUI nextDrawUI2 = childAt.getNextDrawUI();
                if (nextDrawUI2 != null) {
                    name4 = nextDrawUI2.getName();
                }
                sb2.append(name4);
                ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb2));
                return true;
            }
            if (childAt instanceof UIGroup) {
                zLJIIJJI = LJIIJJI((UIGroup) childAt);
            }
        }
        return zLJIIJJI;
    }

    @Override // X.C0N15
    public final void LIZLLL(C0N2I task) {
        Pair pair;
        C0N2H next;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isGlobal()) {
            pair = TuplesKt.to(this.l, this.j);
        } else {
            pair = TuplesKt.to(this.f5317m, this.k);
        }
        List list = (List) pair.getFirst();
        if (((ArrayList) this.p).contains(task)) {
            ((ArrayList) this.p).remove(task);
        }
        list.remove(task);
        long jStop = task.stop();
        Iterator<C0N2H> it = this.g.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getName(), task.getGroup().getName())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        final C0N2H c0n2h = next;
        if (c0n2h == null) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C589400MxL c589400MxL = C589400MxL.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ec_popup: manager finish task-");
            sb.append(task.getId());
            sb.append(", cannot find group-");
            sb.append(task.getGroup().getName());
            ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb));
            return;
        }
        Runnable runnable = new Runnable(c0n2h, this) { // from class: X.0N2G
            public CallbackRunnable _d_p;
            public final WeakReference<C0N2H> a;
            public final WeakReference<ECPopupManager> b;

            @Override // java.lang.Runnable
            public final void run() {
                ECPopupManager eCPopupManager;
                C0N2H c0n2h2 = this.a.get();
                if (c0n2h2 == null) {
                    ECPopupManager eCPopupManager2 = this.b.get();
                    if (eCPopupManager2 != null) {
                        eCPopupManager2.clear(true);
                        return;
                    }
                    return;
                }
                if (!c0n2h2.next() && (eCPopupManager = this.b.get()) != null) {
                    eCPopupManager.clear(true);
                }
            }

            {
                Intrinsics.checkNotNullParameter(c0n2h, "group");
                Intrinsics.checkNotNullParameter(this, "manager");
                this.a = new WeakReference<>(c0n2h);
                this.b = new WeakReference<>(this);
            }
        };
        if (jStop > 0) {
            TimonTransmit.android_view_View_postDelayed(this.b, runnable, jStop);
        } else {
            runnable.run();
        }
        this.h.remove(task.getId());
    }

    @Override // X.C0N15
    public final Pair LJFF(C0N2N task) {
        C0N2H next;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isGlobal() && this.e) {
            ((ArrayList) this.p).add(task);
        }
        final InterfaceC589560Mxb config = task.getGroup();
        Iterator<C0N2H> it = this.g.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getName(), config.getName())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0N2H c0n2h = next;
        if (c0n2h != null) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C589400MxL c589400MxL = C589400MxL.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ec_popup : submit ");
            sb.append(task);
            sb.append(", find active ");
            sb.append(c0n2h);
            ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb));
        } else {
            C591600N2d c591600N2d = C591600N2d.LIZ;
            final Context context = this.b.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c591600N2d.getClass();
            Intrinsics.checkNotNullParameter(config, "config");
            c0n2h = new AbstractC589550Mxa(config, context, this) { // from class: X.0N2E
                public final ECPopupManager LIZJ;
                public final LinkedList<C0N2I> LIZLLL;
                public final LinkedList<C0N2I> LJ;

                @Override // X.C0N2H
                public final boolean LIZJ() {
                    return !this.LJ.isEmpty();
                }

                @Override // X.C0N2H
                public final boolean isActive() {
                    if ((!this.LIZLLL.isEmpty()) || LIZJ()) {
                        return true;
                    }
                    return false;
                }

                @Override // X.C0N2H
                public final List<C0N2I> clear() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.LJ);
                    arrayList.addAll(this.LIZLLL);
                    this.LIZLLL.clear();
                    Iterator<C0N2I> it2 = this.LJ.iterator();
                    while (it2.hasNext()) {
                        it2.next().stop();
                    }
                    this.LJ.clear();
                    return arrayList;
                }

                @Override // X.C0N2H
                public final boolean next() {
                    boolean z;
                    C0N2H next2;
                    Pair pair;
                    int size;
                    boolean zAreEqual;
                    boolean zLIZJ;
                    ViewGroup viewGroup;
                    ViewGroup viewGroup2;
                    C0N2N c0n2n;
                    C0N2V c0n2v;
                    C0N2N c0n2n2;
                    C0N2V c0n2v2;
                    JSONObject jSONObject;
                    LinkedList<C0N2I> linkedList = this.LJ;
                    ArrayList arrayList = new ArrayList();
                    Iterator<C0N2I> it2 = linkedList.iterator();
                    while (true) {
                        z = true;
                        if (!it2.hasNext()) {
                            break;
                        }
                        C0N2I next3 = it2.next();
                        C0N2I c0n2i = next3;
                        if (!c0n2i.isActive()) {
                            Lazy lazy2 = ECMallLogUtil.LIZ;
                            C589400MxL c589400MxL2 = C589400MxL.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(this);
                            sb2.append(" detach ");
                            sb2.append(c0n2i);
                            ECMallLogUtil.LIZ(c589400MxL2, StringBuilderCache.release(sb2));
                            c0n2i.LIZIZ(this);
                        }
                        if (true ^ c0n2i.isActive()) {
                            arrayList.add(next3);
                        }
                    }
                    linkedList.removeAll(arrayList);
                    boolean zStart = false;
                    if (this.LIZLLL.isEmpty()) {
                        if (this.LJ.isEmpty()) {
                            this.LIZJ.clear(true);
                        }
                        return false;
                    }
                    C0N2I task2 = this.LIZLLL.pop();
                    ECPopupManager eCPopupManager = this.LIZJ;
                    Intrinsics.checkNotNull(task2);
                    eCPopupManager.getClass();
                    Intrinsics.checkNotNullParameter(task2, "task");
                    Iterator<C0N2H> it3 = eCPopupManager.g.iterator();
                    do {
                        next2 = null;
                        if (!it3.hasNext()) {
                            break;
                        }
                        next2 = it3.next();
                    } while (!Intrinsics.areEqual(next2.getName(), task2.getGroup().getName()));
                    C0N2H c0n2h2 = next2;
                    if (c0n2h2 == null) {
                        Lazy lazy3 = ECMallLogUtil.LIZ;
                        C589400MxL c589400MxL3 = C589400MxL.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ec_popup :manager execute task cannot find active group-");
                        sb3.append(task2.getGroup().getName());
                        ECMallLogUtil.LIZLLL(c589400MxL3, StringBuilderCache.release(sb3));
                    } else {
                        Boolean boolValueOf = Boolean.valueOf(c0n2h2.LIZJ());
                        if (!boolValueOf.booleanValue()) {
                            boolValueOf.booleanValue();
                            if (task2.isGlobal()) {
                                pair = TuplesKt.to(eCPopupManager.l, eCPopupManager.j);
                            } else {
                                pair = TuplesKt.to(eCPopupManager.f5317m, eCPopupManager.k);
                            }
                            List list = (List) pair.getFirst();
                            ViewGroup viewGroup3 = (ViewGroup) pair.getSecond();
                            Iterator it4 = list.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    break;
                                }
                                Object next4 = it4.next();
                                if (task2.getZIndex() < ((C0N2M) next4).getZIndex()) {
                                    if (next4 != null) {
                                        size = list.indexOf(next4);
                                    }
                                }
                            }
                            size = list.size();
                            list.add(size, task2);
                            if ((task2 instanceof C0N2J) && (c0n2n2 = (C0N2N) task2) != null && (c0n2v2 = c0n2n2.c) != null && (jSONObject = ECHybridGsonUtilKt.toJSONObject(c0n2v2)) != null) {
                                zAreEqual = Intrinsics.areEqual(jSONObject.optString("schema"), "emptyHolder");
                            } else {
                                zAreEqual = true;
                            }
                            if ((task2 instanceof C0N2N) && (c0n2n = (C0N2N) task2) != null && (c0n2v = c0n2n.c) != null) {
                                zLIZJ = c0n2v.LIZJ();
                            } else {
                                zLIZJ = false;
                            }
                            if ((!((ArrayList) eCPopupManager.l).isEmpty()) && !Intrinsics.areEqual(eCPopupManager.j.getParent(), eCPopupManager.a)) {
                                ViewParent parent = eCPopupManager.j.getParent();
                                if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, eCPopupManager.j);
                                }
                                eCPopupManager.a.addView(eCPopupManager.j);
                                if (zAreEqual) {
                                    EventInterceptorDialog eventInterceptorDialog = (EventInterceptorDialog) eCPopupManager.i.getValue();
                                    if (!eCPopupManager.q && !zLIZJ) {
                                        z = false;
                                    }
                                    eventInterceptorDialog.setEnableEventDispatchToActivity(z);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((Dialog) eCPopupManager.i.getValue());
                                }
                            }
                            ViewParent parent2 = c0n2h2.LIZIZ().getParent();
                            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c0n2h2.LIZIZ());
                            }
                            viewGroup3.addView(c0n2h2.LIZIZ());
                            if (task2.LJIIIZ()) {
                                BGFilterUtil.INSTANCE.setupOneKeyGrey(viewGroup3);
                            } else {
                                BGFilterUtil.INSTANCE.getClass();
                                BGFilterUtil.LIZ(viewGroup3);
                            }
                            Iterator<C0N2K> it5 = eCPopupManager.d.LIZ.iterator();
                            while (it5.hasNext()) {
                                it5.next().Yi();
                            }
                            zStart = task2.start();
                            if (zStart) {
                                Lazy lazy4 = ECMallLogUtil.LIZ;
                                C589400MxL c589400MxL4 = C589400MxL.LIZIZ;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(this);
                                sb4.append(" active new ");
                                sb4.append(task2);
                                ECMallLogUtil.LIZLLL(c589400MxL4, StringBuilderCache.release(sb4));
                                this.LJ.offer(task2);
                                return zStart;
                            }
                        } else {
                            Lazy lazy5 = ECMallLogUtil.LIZ;
                            C589400MxL c589400MxL5 = C589400MxL.LIZIZ;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("ec_popup :manager execute task when a active task running in group-");
                            sb5.append(task2.getGroup().getName());
                            ECMallLogUtil.LIZLLL(c589400MxL5, StringBuilderCache.release(sb5));
                            return false;
                        }
                    }
                    return zStart;
                }

                @Override // X.C0N2H
                public final boolean LIZ(C0N2N task2) {
                    Intrinsics.checkNotNullParameter(task2, "task");
                    Lazy lazy2 = ECMallLogUtil.LIZ;
                    C589400MxL c589400MxL2 = C589400MxL.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this);
                    sb2.append(" offer ");
                    sb2.append(task2);
                    ECMallLogUtil.LIZ(c589400MxL2, StringBuilderCache.release(sb2));
                    boolean zOffer = this.LIZLLL.offer(task2);
                    if (zOffer) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this);
                        sb3.append(" attach ");
                        sb3.append(task2);
                        ECMallLogUtil.LIZ(c589400MxL2, StringBuilderCache.release(sb3));
                        task2.g = this;
                    }
                    LinkedList<C0N2I> linkedList = this.LIZLLL;
                    if (linkedList.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(linkedList, new AComparatorS68S0000000_14(9));
                    }
                    if (this.LJ.isEmpty()) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(this);
                        sb4.append(" offer ");
                        sb4.append(task2);
                        sb4.append(" try start task");
                        ECMallLogUtil.LIZ(c589400MxL2, StringBuilderCache.release(sb4));
                        next();
                    }
                    return zOffer;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(config, context);
                    Intrinsics.checkNotNullParameter(config, "groupConfig");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(this, "manager");
                    this.LIZJ = this;
                    this.LIZLLL = new LinkedList<>();
                    this.LJ = new LinkedList<>();
                }
            };
            this.g.add(c0n2h);
            Lazy lazy2 = ECMallLogUtil.LIZ;
            C589400MxL c589400MxL2 = C589400MxL.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ec_popup : submit ");
            sb2.append(task);
            sb2.append(", create ");
            sb2.append(c0n2h);
            ECMallLogUtil.LIZLLL(c589400MxL2, StringBuilderCache.release(sb2));
        }
        C0N2J c0n2j = this.n;
        if (c0n2j != null && !Intrinsics.areEqual(task, c0n2j)) {
            C582530MmG c582530MmG = this.d;
            c582530MmG.getClass();
            Iterator<C0N2K> it2 = c582530MmG.LIZ.iterator();
            while (it2.hasNext()) {
                it2.next().kT(task);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(c0n2h.LIZ(task));
        if (boolValueOf.booleanValue()) {
            this.h.put(task.h, task);
        }
        return TuplesKt.to(boolValueOf, task.h);
    }

    @Override // X.C0N15
    public final void clear(boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Lazy lazy = ECMallLogUtil.LIZ;
        C589400MxL c589400MxL = C589400MxL.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_popup :manager clear task-groups, idle? ");
        sb.append(z);
        ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb));
        LinkedList<C0N2H> linkedList = this.g;
        ArrayList arrayList = new ArrayList();
        Iterator<C0N2H> it = linkedList.iterator();
        while (it.hasNext()) {
            C0N2H next = it.next();
            C0N2H c0n2h = next;
            if (!z || !c0n2h.isActive()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C0N2H c0n2h2 = (C0N2H) it2.next();
            arrayList2.addAll(c0n2h2.clear());
            ViewParent parent = c0n2h2.LIZIZ().getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, c0n2h2.LIZIZ());
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            ((ArrayList) this.l).remove(next2);
            ((ArrayList) this.f5317m).remove(next2);
        }
        this.g.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList));
        C582530MmG c582530MmG = this.d;
        c582530MmG.getClass();
        Iterator<C0N2K> it4 = c582530MmG.LIZ.iterator();
        while (it4.hasNext()) {
            it4.next().mR(arrayList2);
        }
        if (this.g.isEmpty()) {
            Lazy lazy2 = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C589400MxL.LIZIZ, "ec_popup :manager clear task-groups, try remove global-manager-layout");
            if (((ArrayList) this.l).isEmpty()) {
                ViewParent parent2 = this.j.getParent();
                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.j);
                }
                ((Dialog) this.i.getValue()).dismiss();
            }
        }
    }

    @Override // X.InterfaceC589480MxT
    public final void LIZIZ(int i, int i2) {
        ECLynxCard eCLynxCard;
        ECLynxCard eCLynxCard2;
        Iterator it = ((ArrayList) this.f5317m).iterator();
        while (it.hasNext()) {
            C0N2I c0n2i = (C0N2I) it.next();
            if (c0n2i instanceof C0N2O) {
                IECLynxCard iECLynxCard = ((C0N2O) c0n2i).k;
                if ((iECLynxCard instanceof ECLynxCard) && (eCLynxCard2 = (ECLynxCard) iECLynxCard) != null) {
                    eCLynxCard2.LIZIZ(i, i2);
                }
            }
        }
        Iterator it2 = ((ArrayList) this.l).iterator();
        while (it2.hasNext()) {
            C0N2I c0n2i2 = (C0N2I) it2.next();
            if (c0n2i2 instanceof C0N2O) {
                IECLynxCard iECLynxCard2 = ((C0N2O) c0n2i2).k;
                if ((iECLynxCard2 instanceof ECLynxCard) && (eCLynxCard = (ECLynxCard) iECLynxCard2) != null) {
                    eCLynxCard.LIZIZ(i, i2);
                }
            }
        }
    }

    @Override // X.C0N15
    public final Pair LIZJ(C0N2L taskConfig, C0N2V popupConfig, C0N17 c0n17) {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(popupConfig, "popupConfig");
        if (popupConfig instanceof InterfaceC591590N2c) {
            C0N1J c0n1j = this.r.get();
            if (c0n1j == null) {
                return TuplesKt.to(Boolean.FALSE, "");
            }
            return LJFF(new C0N2O(this, taskConfig, (InterfaceC591590N2c) popupConfig, c0n1j, c0n17));
        }
        return TuplesKt.to(Boolean.FALSE, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ECPopupManager(C0N1J lynxCardLoader, FrameLayout globalLayout, FrameLayout localLayout, ECAppStateManager appStateManager, C582530MmG popupStateManager, String sceneId, boolean z, Function3<? super String, ? super String, ? super String, Unit> reportPopupHideByDrift) {
        IHybridHostABService hostAB;
        Object value;
        Intrinsics.checkNotNullParameter(lynxCardLoader, "lynxCardLoader");
        Intrinsics.checkNotNullParameter(globalLayout, "globalLayout");
        Intrinsics.checkNotNullParameter(localLayout, "localLayout");
        Intrinsics.checkNotNullParameter(appStateManager, "appStateManager");
        Intrinsics.checkNotNullParameter(popupStateManager, "popupStateManager");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(reportPopupHideByDrift, "reportPopupHideByDrift");
        this.a = globalLayout;
        this.b = localLayout;
        this.c = appStateManager;
        this.d = popupStateManager;
        this.f = AFLambdaS476S0000000_14.get$arr$(1);
        appStateManager.LIZ(this);
        this.e = z;
        this.f = reportPopupHideByDrift;
        this.g = new LinkedList<>();
        this.h = new LinkedHashMap();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 39));
        FrameLayout frameLayout = new FrameLayout(localLayout.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        this.j = frameLayout;
        this.k = localLayout;
        this.l = new ArrayList();
        this.f5317m = new ArrayList();
        this.p = new ArrayList();
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_global_popup_refactor_enable", bool)) != 0) {
            bool = value;
        }
        this.q = bool.booleanValue();
        this.r = new WeakReference<>(lynxCardLoader);
    }
}
