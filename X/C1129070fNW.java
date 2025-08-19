package X;

import X.C1102220egD;
import X.InterfaceC1129150fNe;
import Y.AObjectS81S0200000_25;
import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.PointF;
import android.os.Handler;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.pendant.core.manager.FloatLayerExecutor$layerInfo$1$onValueChanged$2$1;
import com.ss.android.ugc.pendant.core.manager.FloatLayerScheduler;
import com.ss.android.ugc.pendant.core.model.FloatLayerState;
import com.ss.android.ugc.pendant.core.model.FloatViewDragState;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* renamed from: X.0fNW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129070fNW implements InterfaceC1102104Cq, InterfaceC1129050fNU {
    public final InterfaceC1129060fNV LIZ;
    public final Handler LIZIZ;
    public final String LIZJ;
    public final C1129130fNc LIZLLL;
    public volatile FloatLayerState LJ;
    public final InterfaceC1129150fNe LJFF;
    public final Map<Integer, C1128120fLz> LJI;
    public FloatViewDragState LJII;
    public final Function1<PointF, Unit> LJIIIIZZ;

    @Override // X.InterfaceC1129050fNU
    public final InterfaceC1129150fNe LJIIJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1129050fNU
    public final C1129130fNc LJIILL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1129050fNU
    public final InterfaceC1129060fNV getConfig() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1129050fNU
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1129050fNU
    public final FloatLayerState getStage() {
        return this.LJ;
    }

    @Override // X.InterfaceC1128170fM4
    public final C1129130fNc LJIILIIL() {
        return LJIILL();
    }

    @Override // X.InterfaceC1128170fM4
    public final List<C1128120fLz> LJIILJJIL() {
        return CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.LJI).values());
    }

    @Override // X.InterfaceC1102104Cq
    public final int LIZ() {
        InterfaceC1129220fNl interfaceC1129220fNl;
        Iterator it = ((LinkedHashMap) this.LJI).values().iterator();
        if (it.hasNext() && (interfaceC1129220fNl = ((C1128120fLz) it.next()).LIZLLL) != null) {
            interfaceC1129220fNl.LIZ();
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC1102104Cq
    public final void LJII(FloatViewLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC1102104Cq
    public final int LJIIIIZZ(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        return 0;
    }

    @Override // X.InterfaceC1102104Cq
    public final void LJIIJJI(FloatViewLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public static FrameLayout LJIJI(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), R.id.content);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
            return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.co.man.flo23", "gacroo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // X.InterfaceC1102104Cq
    public final void LJIILLIIL(FloatViewLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1102220egD.LIZJ("FloatLayerExecutor", "onRecycle");
        this.LJII = FloatViewDragState.ON_DRAG_IN_RECYCLE;
        for (C1128120fLz c1128120fLz : ((LinkedHashMap) this.LJI).values()) {
            if (Intrinsics.areEqual(c1128120fLz.LIZIZ, view)) {
                C1102220egD.LIZJ("FloatLayerExecutor", "onInterceptRecovery");
                InterfaceC1129150fNe interfaceC1129150fNe = this.LJFF;
                if (interfaceC1129150fNe != null) {
                    interfaceC1129150fNe.LLIFFJFJJ(c1128120fLz);
                    return;
                }
                return;
            }
        }
    }

    @Override // X.InterfaceC1102104Cq
    public final boolean LIZIZ(FloatViewLayout view) {
        boolean z;
        InterfaceC1129220fNl interfaceC1129220fNl;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.LJII == FloatViewDragState.ON_DRAG_IN_RECYCLE) {
            z = true;
        } else {
            z = false;
        }
        this.LJII = FloatViewDragState.IDLE;
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(view.getTag().toString());
        if (intOrNull != null) {
            C1128120fLz c1128120fLz = (C1128120fLz) ((LinkedHashMap) this.LJI).get(Integer.valueOf(intOrNull.intValue()));
            if (c1128120fLz != null && (interfaceC1129220fNl = c1128120fLz.LIZLLL) != null && interfaceC1129220fNl.LIZJ(c1128120fLz, z)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1129050fNU
    public final boolean LIZLLL(InterfaceC1128610fMm layerContext) {
        InterfaceC1129150fNe interfaceC1129150fNe;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        this.LIZLLL.LIZIZ.LJI();
        C1127740fLN c1127740fLNLIZ = layerContext.LIZ();
        if (c1127740fLNLIZ != null && Intrinsics.areEqual(c1127740fLNLIZ.LIZ("PinchMode"), Boolean.TRUE)) {
            return false;
        }
        this.LIZLLL.LIZIZ.LIZJ();
        C1127740fLN c1127740fLNLIZ2 = layerContext.LIZ();
        if ((c1127740fLNLIZ2 != null && Intrinsics.areEqual(c1127740fLNLIZ2.LIZ("TeenagerMode"), Boolean.TRUE)) || (interfaceC1129150fNe = this.LJFF) == null || !interfaceC1129150fNe.LIZLLL(layerContext)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1128170fM4
    public final C1128120fLz LIZJ(Activity activity) {
        Activity activity2;
        C1127460fKv currentScene;
        WeakReference<Activity> weakReference;
        if (activity == null) {
            Object obj = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class));
            if (obj == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getService not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class).getQualifiedName());
                C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
            }
            if (!(obj instanceof InterfaceC1128070fLu)) {
                obj = null;
            }
            InterfaceC1128070fLu interfaceC1128070fLu = (InterfaceC1128070fLu) obj;
            if (interfaceC1128070fLu != null && (currentScene = interfaceC1128070fLu.getCurrentScene()) != null && (weakReference = currentScene.LIZLLL) != null) {
                activity2 = weakReference.get();
                if (activity2 != null) {
                    return (C1128120fLz) ((LinkedHashMap) this.LJI).get(Integer.valueOf(activity2.hashCode()));
                }
            } else {
                activity2 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(activity2);
            sb2.append(", ");
            sb2.append(Log.getStackTraceString(new Throwable()));
            ALog.i("FloatLayerExecutor", StringBuilderCache.release(sb2));
            return null;
        }
        ((LinkedHashMap) this.LJI).get(Integer.valueOf(activity.hashCode()));
        return (C1128120fLz) ((LinkedHashMap) this.LJI).get(Integer.valueOf(activity.hashCode()));
    }

    @Override // X.InterfaceC1129050fNU
    public final void LJFF(Activity activity, InterfaceC1128610fMm layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityReStart ");
        sb.append(activity);
        C1102220egD.LIZJ("FloatLayerExecutor", StringBuilderCache.release(sb));
    }

    public C1129070fNW(InterfaceC1129060fNV config, TransmitHandler handler) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = config;
        this.LIZIZ = handler;
        config.getType();
        this.LIZJ = C1129030fNS.LIZ("pendant", config.getName());
        C1129130fNc c1129130fNc = new C1129130fNc(config, new InterfaceC1129240fNn<Object>() { // from class: X.0fNZ
            @Override // X.InterfaceC1129240fNn
            public final void LIZ(Object oldValue, Object newValue, String propertyName) {
                PointF pointF;
                C1130450fPk c1130450fPk;
                Intrinsics.checkNotNullParameter(propertyName, "propertyName");
                Intrinsics.checkNotNullParameter(oldValue, "oldValue");
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                if (Intrinsics.areEqual(propertyName, "draggableViewConfig")) {
                    if ((newValue instanceof C1130450fPk) && (c1130450fPk = (C1130450fPk) newValue) != null) {
                        Iterator it = ((LinkedHashMap) this.LIZ.LJI).values().iterator();
                        while (it.hasNext()) {
                            ((C1128120fLz) it.next()).LIZIZ.setFloatViewConfig(c1130450fPk);
                        }
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(propertyName, "positionChange")) {
                    if (!(oldValue instanceof PointF)) {
                        oldValue = null;
                    }
                    if (newValue instanceof PointF) {
                        pointF = (PointF) newValue;
                    } else {
                        pointF = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("positionChange：");
                    sb.append(this.LIZ.LIZ.getName());
                    sb.append(' ');
                    sb.append(oldValue);
                    sb.append(" newPosition ");
                    sb.append(pointF);
                    C1102220egD.LIZJ("FloatLayerExecutor", StringBuilderCache.release(sb));
                    if (pointF != null && !Intrinsics.areEqual(oldValue, pointF)) {
                        if (this.LIZ.LJ == FloatLayerState.ON_SHOWED) {
                            Iterator it2 = ((LinkedHashMap) this.LIZ.LJI).values().iterator();
                            while (it2.hasNext()) {
                                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new FloatLayerExecutor$layerInfo$1$onValueChanged$2$1((C1128120fLz) it2.next(), pointF, null), 2, null);
                            }
                        }
                        if (Intrinsics.areEqual(this.LIZ.LIZ.LJ(), Boolean.TRUE)) {
                            this.LIZ.LIZ.getType();
                            if (!Intrinsics.areEqual(((LinkedHashMap) C1129110fNa.LIZ).get("pendant"), pointF)) {
                                this.LIZ.LIZ.getType();
                                C1129110fNa.LIZIZ("pendant", this.LIZ.LIZ.getName(), pointF);
                            }
                        }
                    }
                }
            }
        });
        this.LIZLLL = c1129130fNc;
        this.LJ = FloatLayerState.ON_PENDING;
        this.LJFF = C1129010fNQ.LIZ(c1129130fNc);
        this.LJI = new LinkedHashMap();
        this.LJII = FloatViewDragState.IDLE;
        this.LJIIIIZZ = new ALambdaS909S0100000_25(this, 286);
    }

    @Override // X.InterfaceC1129050fNU
    public final void LJI(final InterfaceC1128610fMm layerContext, final Function0<Unit> hideCallBack) {
        Activity activity;
        WeakReference<Activity> weakReference;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(hideCallBack, "hideCallBack");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide ");
        sb.append(this.LIZ.getName());
        sb.append(' ');
        sb.append(layerContext.LIZIZ());
        sb.append(' ');
        C1127460fKv c1127460fKvLIZIZ = layerContext.LIZIZ();
        if (c1127460fKvLIZIZ != null && (weakReference = c1127460fKvLIZIZ.LIZLLL) != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        sb.append(activity);
        C1102220egD.LIZJ("FloatLayerExecutor", StringBuilderCache.release(sb));
        this.LIZIZ.post(new Runnable() { // from class: X.0fNd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C1129070fNW c1129070fNW = this.a;
                final InterfaceC1128610fMm interfaceC1128610fMm = layerContext;
                final Function0<Unit> function0 = hideCallBack;
                c1129070fNW.getClass();
                c1129070fNW.LJ = FloatLayerState.ON_HIDE;
                for (final C1128120fLz c1128120fLz : ((LinkedHashMap) c1129070fNW.LJI).values()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("hide ");
                    sb2.append(c1128120fLz.LIZIZ.getVisibility());
                    sb2.append(' ');
                    C1102220egD.LIZJ("FloatLayerExecutor", StringBuilderCache.release(sb2));
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.pendant.core.manager.FloatLayerExecutor$realHide$1$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("hide ");
                            sb3.append(c1128120fLz.LIZIZ.getVisibility());
                            sb3.append(' ');
                            sb3.append(c1129070fNW.LJ.name());
                            C1102220egD.LIZJ("FloatLayerExecutor", StringBuilderCache.release(sb3));
                            if (c1128120fLz.LIZIZ.getVisibility() == 0) {
                                InterfaceC1129150fNe interfaceC1129150fNe = c1129070fNW.LJFF;
                                if (interfaceC1129150fNe != null) {
                                    interfaceC1129150fNe.LLLLJ(interfaceC1128610fMm, c1128120fLz, new ALambdaS856S0100000_25(function0, (Function0<Unit>) 452));
                                }
                                c1128120fLz.LIZIZ.setVisibility(8);
                            }
                        }
                    });
                }
                C1129000fNP.LJFF(interfaceC1128610fMm, c1129070fNW, 1);
            }
        });
    }

    @Override // X.InterfaceC1102104Cq
    public final void LJIIL(float f, float f2) {
        if (!Intrinsics.areEqual(this.LIZLLL.LIZ(), new PointF(f, f2))) {
            C1102220egD.LIZJ("FloatLayerExecutor", "SET LAYER POSITION onAdsorptionDone");
            Iterator it = ((LinkedHashMap) this.LJI).entrySet().iterator();
            while (it.hasNext()) {
                ((C1128120fLz) ((Map.Entry) it.next()).getValue()).LIZ(this.LIZLLL.LIZ().x, this.LIZLLL.LIZ().y, false);
            }
        }
        Map mapLIZ = C1129000fNP.LIZ();
        mapLIZ.putAll(C1129000fNP.LIZJ(this.LIZ));
        C1121410fBA.LIZ("ug_pendant_drag_end", mapLIZ);
    }

    @Override // X.InterfaceC1129050fNU
    public final void LJIIZILJ(Activity activity, C1128980fNN layerContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        FloatLayerScheduler floatLayerScheduler = FloatLayerScheduler.a;
        C1128120fLz c1128120fLz = (C1128120fLz) ((LinkedHashMap) this.LJI).get(Integer.valueOf(activity.hashCode()));
        if (c1128120fLz != null) {
            InterfaceC1129150fNe interfaceC1129150fNe = this.LJFF;
            if (interfaceC1129150fNe != null) {
                interfaceC1129150fNe.LJJJZ(activity, c1128120fLz);
            }
            FrameLayout frameLayoutLJIJI = LJIJI(activity);
            if (frameLayoutLJIJI != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutLJIJI, c1128120fLz.LIZIZ);
            }
            c1128120fLz.LIZ.release();
            Map mapLIZ = C1129000fNP.LIZ();
            mapLIZ.put("activity_name", activity.getLocalClassName());
            mapLIZ.putAll(C1129000fNP.LIZJ(this.LIZ));
            C1121410fBA.LIZ("ug_pendant_view_destroy", mapLIZ);
        }
        this.LJI.remove(Integer.valueOf(activity.hashCode()));
    }

    @Override // X.InterfaceC1129050fNU
    public final void LJ(final InterfaceC1128610fMm layerContext, final boolean z, final Function0<Unit> showCallback) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        this.LIZIZ.post(new Runnable() { // from class: X.0fNX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WeakReference<Activity> weakReference;
                Activity activity;
                ViewGroup viewGroup;
                InterfaceC1128130fM0 interfaceC1128130fM0LLLLLL;
                String localClassName;
                WeakReference<Activity> weakReference2;
                final C1129070fNW c1129070fNW = this.a;
                final InterfaceC1128610fMm interfaceC1128610fMm = layerContext;
                boolean z2 = z;
                Function0<Unit> function0 = showCallback;
                c1129070fNW.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show ");
                sb.append(c1129070fNW.LIZ.getName());
                sb.append(" layerContext:");
                sb.append(interfaceC1128610fMm.LIZIZ());
                sb.append(" layer Activity");
                C1127460fKv c1127460fKvLIZIZ = interfaceC1128610fMm.LIZIZ();
                Activity activity2 = null;
                if (c1127460fKvLIZIZ != null && (weakReference2 = c1127460fKvLIZIZ.LIZLLL) != null) {
                    activity2 = weakReference2.get();
                }
                sb.append(activity2);
                C1102220egD.LIZJ("FloatLayerExecutor", StringBuilderCache.release(sb));
                C1127460fKv c1127460fKvLIZIZ2 = interfaceC1128610fMm.LIZIZ();
                if (c1127460fKvLIZIZ2 != null && (weakReference = c1127460fKvLIZIZ2.LIZLLL) != null && (activity = weakReference.get()) != null) {
                    c1129070fNW.LJ = FloatLayerState.ON_SHOWED;
                    final C1128120fLz c1128120fLz = (C1128120fLz) ((LinkedHashMap) c1129070fNW.LJI).get(Integer.valueOf(activity.hashCode()));
                    if (c1128120fLz == null) {
                        FloatViewLayout floatViewLayout = new FloatViewLayout(activity);
                        C1129130fNc c1129130fNc = c1129070fNW.LIZLLL;
                        floatViewLayout.setFloatViewConfig(c1129130fNc.LJ.getValue(c1129130fNc, C1129130fNc.LJI[0]));
                        floatViewLayout.setTag(String.valueOf(activity.hashCode()));
                        InterfaceC1129150fNe interfaceC1129150fNe = c1129070fNW.LJFF;
                        if (interfaceC1129150fNe != null && (interfaceC1128130fM0LLLLLL = interfaceC1129150fNe.LLLLLL(interfaceC1128610fMm, c1129070fNW.LIZLLL, floatViewLayout)) != null) {
                            c1128120fLz = new C1128120fLz(interfaceC1128130fM0LLLLLL, floatViewLayout, c1129070fNW.LJIIIIZZ);
                            c1129070fNW.LJI.put(Integer.valueOf(activity.hashCode()), c1128120fLz);
                            InterfaceC1129150fNe interfaceC1129150fNe2 = c1129070fNW.LJFF;
                            if (interfaceC1129150fNe2 != null) {
                                interfaceC1129150fNe2.LJJIJL(interfaceC1128610fMm, c1128120fLz);
                            }
                            C1129130fNc layerInfo = c1129070fNW.LIZLLL;
                            Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
                            Map mapLIZ = C1129000fNP.LIZ();
                            mapLIZ.putAll(C1129000fNP.LIZJ(layerInfo.LIZIZ));
                            Activity activity3 = interfaceC1128610fMm.getActivity().get();
                            if (activity3 == null || (localClassName = activity3.getLocalClassName()) == null) {
                                localClassName = "";
                            }
                            mapLIZ.put("activity_name", localClassName);
                            mapLIZ.putAll(C1129000fNP.LIZIZ(interfaceC1128610fMm));
                            mapLIZ.put("create_type", String.valueOf(2));
                            C1121410fBA.LIZ("ug_pendant_view_create", mapLIZ);
                        } else {
                            C1102220egD.LIZJ("FloatLayerExecutor", "curView is null");
                            return;
                        }
                    }
                    if (c1128120fLz.LIZIZ.getChildCount() == 0) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        ViewParent parent = c1128120fLz.LIZ.getView().getParent();
                        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1128120fLz.LIZ.getView());
                        }
                        View view = c1128120fLz.LIZ.getView();
                        c1128120fLz.LJFF = view;
                        c1128120fLz.LIZIZ.addView(view, layoutParams);
                    }
                    FloatLayerScheduler floatLayerScheduler = FloatLayerScheduler.a;
                    c1129070fNW.LIZIZ.post(new Runnable() { // from class: X.0fNY
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            WeakReference<Activity> weakReference3;
                            Activity activity4;
                            C1129070fNW c1129070fNW2 = c1129070fNW;
                            InterfaceC1128610fMm interfaceC1128610fMm2 = interfaceC1128610fMm;
                            final C1128120fLz c1128120fLz2 = c1128120fLz;
                            FloatLayerState floatLayerState = c1129070fNW2.LJ;
                            FloatLayerState floatLayerState2 = FloatLayerState.ON_SHOWED;
                            if (floatLayerState != floatLayerState2) {
                                C1102220egD.LIZJ("FloatLayerExecutor", "attachViewToContainer stage is hide");
                                return;
                            }
                            C1127460fKv c1127460fKvLIZIZ3 = interfaceC1128610fMm2.LIZIZ();
                            if (c1127460fKvLIZIZ3 == null || (weakReference3 = c1127460fKvLIZIZ3.LIZLLL) == null || (activity4 = weakReference3.get()) == 0 || !(activity4 instanceof FragmentActivity)) {
                                return;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("attachViewToContainer ");
                            sb2.append(activity4);
                            C1102220egD.LIZJ("FloatLayerExecutor", StringBuilderCache.release(sb2));
                            c1128120fLz2.LJ.observe((LifecycleOwner) activity4, new AObjectS81S0200000_25(c1129070fNW2, c1128120fLz2, 5));
                            FrameLayout frameLayoutLJIJI = C1129070fNW.LJIJI(activity4);
                            InterfaceC1129150fNe interfaceC1129150fNe3 = c1129070fNW2.LJFF;
                            if (interfaceC1129150fNe3 != null) {
                                interfaceC1129150fNe3.LJJLIIJ(interfaceC1128610fMm2, c1128120fLz2);
                            }
                            if (frameLayoutLJIJI == null || frameLayoutLJIJI.indexOfChild(c1128120fLz2.LIZIZ) == -1) {
                                c1128120fLz2.LIZIZ.setVisibility(4);
                                if (frameLayoutLJIJI != null) {
                                    FloatViewLayout floatViewLayout2 = c1128120fLz2.LIZIZ;
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                                    layoutParams2.gravity = 8388659;
                                    PointF pointFLIZ = C1129110fNa.LIZ(c1129070fNW2.LIZLLL);
                                    layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin, layoutParams2.bottomMargin);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(c1129070fNW2.LIZJ);
                                    sb3.append(" getParams ");
                                    sb3.append(pointFLIZ);
                                    C1102220egD.LIZJ("FloatLayerExecutor", StringBuilderCache.release(sb3));
                                    frameLayoutLJIJI.addView(floatViewLayout2, layoutParams2);
                                }
                            }
                            PointF pointFLIZ2 = C1129110fNa.LIZ(c1129070fNW2.LIZLLL);
                            Pair<Float, Float> pairLJIJ = c1128120fLz2.LIZIZ.LJIJ(new Pair<>(Float.valueOf(pointFLIZ2.x), Float.valueOf(pointFLIZ2.y)));
                            if (Intrinsics.areEqual(pairLJIJ, new Pair(Float.valueOf(0.0f), Float.valueOf(0.0f))) || (pointFLIZ2.x == pairLJIJ.getFirst().floatValue() && pointFLIZ2.y == pairLJIJ.getSecond().floatValue())) {
                                c1128120fLz2.LIZIZ.setX(pointFLIZ2.x);
                                c1128120fLz2.LIZIZ.setY(pointFLIZ2.y);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(c1129070fNW2.LIZJ);
                                sb4.append(" finalPos: ");
                                sb4.append(pointFLIZ2);
                                sb4.append(' ');
                                C1102220egD.LIZJ("FloatLayerExecutor", StringBuilderCache.release(sb4));
                            } else {
                                c1128120fLz2.LIZIZ.setX(pairLJIJ.getFirst().floatValue());
                                c1128120fLz2.LIZIZ.setY(pairLJIJ.getSecond().floatValue());
                                c1129070fNW2.LIZLLL.LIZIZ(new PointF(pairLJIJ.getFirst().floatValue(), pairLJIJ.getSecond().floatValue()));
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(c1129070fNW2.LIZJ);
                                sb5.append(" finalPos: ");
                                sb5.append(pairLJIJ);
                                sb5.append(' ');
                                C1102220egD.LIZJ("FloatLayerExecutor", StringBuilderCache.release(sb5));
                            }
                            c1128120fLz2.LIZIZ.setListener(c1129070fNW2);
                            TimonTransmit.android_view_View_post(c1128120fLz2.LIZIZ, new Runnable() { // from class: X.0fM1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c1128120fLz2.LIZIZ.invalidate();
                                    c1128120fLz2.LIZIZ(0);
                                }
                            });
                            if (c1129070fNW2.LJ == floatLayerState2) {
                                return;
                            }
                            c1129070fNW2.LJI(interfaceC1128610fMm2, AFLambdaS323S0000000_25.get$arr$(587));
                        }
                    });
                    if (z2) {
                        InterfaceC1129150fNe interfaceC1129150fNe3 = c1129070fNW.LJFF;
                        if (interfaceC1129150fNe3 != null) {
                            interfaceC1129150fNe3.LJJLJ(interfaceC1128610fMm, c1128120fLz, function0);
                        }
                        Map mapLIZ2 = C1129000fNP.LIZ();
                        mapLIZ2.putAll(C1129000fNP.LIZJ(c1129070fNW.LIZ));
                        mapLIZ2.putAll(C1129000fNP.LIZLLL(c1128120fLz));
                        mapLIZ2.putAll(C1129000fNP.LIZIZ(interfaceC1128610fMm));
                        C1121410fBA.LIZ("ug_pendant_re_show", mapLIZ2);
                        return;
                    }
                    InterfaceC1129150fNe interfaceC1129150fNe4 = c1129070fNW.LJFF;
                    if (interfaceC1129150fNe4 != null) {
                        interfaceC1129150fNe4.LLLLLIL(interfaceC1128610fMm, c1128120fLz, function0);
                    }
                    Map mapLIZ3 = C1129000fNP.LIZ();
                    mapLIZ3.putAll(C1129000fNP.LIZJ(c1129070fNW.LIZ));
                    mapLIZ3.putAll(C1129000fNP.LIZLLL(c1128120fLz));
                    mapLIZ3.putAll(C1129000fNP.LIZIZ(interfaceC1128610fMm));
                    C1121410fBA.LIZ("ug_pendant_show", mapLIZ3);
                }
            }
        });
    }

    @Override // X.InterfaceC1102104Cq
    public final ValueAnimator LJIJ(FloatViewLayout view, Pair<Float, Float> finalPos, Function1<? super Integer, Unit> function) {
        InterfaceC1129220fNl interfaceC1129220fNl;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(finalPos, "finalPos");
        Intrinsics.checkNotNullParameter(function, "function");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SET LAYER POSITION onRelease  ");
        sb.append(finalPos);
        C1102220egD.LIZJ("FloatLayerExecutor", StringBuilderCache.release(sb));
        this.LIZLLL.LIZIZ(new PointF(finalPos.getFirst().floatValue(), finalPos.getSecond().floatValue()));
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(view.getTag().toString());
        if (intOrNull != null) {
            C1128120fLz c1128120fLz = (C1128120fLz) ((LinkedHashMap) this.LJI).get(Integer.valueOf(intOrNull.intValue()));
            if (c1128120fLz != null && (interfaceC1129220fNl = c1128120fLz.LIZLLL) != null) {
                interfaceC1129220fNl.LIZIZ(c1128120fLz, finalPos, function);
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1102104Cq
    public final void LJIIIZ(boolean z, FloatViewLayout view, MotionEvent event) {
        String str;
        InterfaceC1129150fNe interfaceC1129150fNe;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(view.getTag().toString());
        if (intOrNull != null) {
            int iIntValue = intOrNull.intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActionUp ");
            sb.append(z);
            C1102220egD.LIZJ("FloatLayerExecutor", StringBuilderCache.release(sb));
            if (z) {
                Intrinsics.checkNotNullParameter(this, "floatLayerExecutor");
                Map mapLIZ = C1129000fNP.LIZ();
                mapLIZ.putAll(C1129000fNP.LIZJ(this.LIZ));
                C1121410fBA.LIZ("ug_pendant_click", mapLIZ);
            } else {
                Intrinsics.checkNotNullParameter(this, "floatLayerExecutor");
                Map mapLIZ2 = C1129000fNP.LIZ();
                if (this.LIZ.LJIIIIZZ().LJJIII) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                mapLIZ2.put("draggable", str);
                mapLIZ2.putAll(C1129000fNP.LIZJ(this.LIZ));
                C1121410fBA.LIZ("ug_pendant_try_drag", mapLIZ2);
            }
            this.LJII = FloatViewDragState.ON_DRAG_END;
            C1128120fLz c1128120fLz = (C1128120fLz) ((LinkedHashMap) this.LJI).get(Integer.valueOf(iIntValue));
            if (c1128120fLz != null && (interfaceC1129150fNe = this.LJFF) != null) {
                interfaceC1129150fNe.LLLLL(c1128120fLz, event);
            }
        }
    }
}
