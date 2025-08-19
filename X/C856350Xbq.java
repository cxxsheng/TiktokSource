package X;

import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.dialog.ab.PopViewDialogMonitorFakeMobList;
import com.ss.android.ugc.aweme.homepage.dialog.ab.PopViewDialogMonitorFakeMobOpt;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewComponentData;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewDataManager;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xbq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856350Xbq implements Function4<String, PopViewState, PopViewState, Boolean, Unit> {
    public final String a;
    public final String b;
    public final String c;
    public final C112J d;
    public final AbstractC856610XcG e;
    public final Handler f;
    public RunnableC856390Xbu g;
    public Runnable h;

    public static void LIZ(String taskId, PizzaPopViewComponentData componentData) {
        C856340Xbp.LIZ.getClass();
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        componentData.LIZ(linkedHashMap);
        linkedHashMap.put("id", taskId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_show", linkedHashMap, "com.ss.android.ugc.aweme.homepage.dialog.monitor.PizzaDialogMobHelperNew", "com.ss.android.ugc.aweme.homepage.dialog.monitor.PizzaDialogMobHelperNew", "mobPopViewShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/homepage/dialog/manager/PizzaPopViewComponentData;)V", "0");
        if (((Boolean) PopViewDialogMonitorFakeMobOpt.LIZ.getValue()).booleanValue()) {
            Set<String> set = PopViewDialogMonitorFakeMobList.LIZ;
            if (((Set) PopViewDialogMonitorFakeMobList.LIZIZ.getValue()).contains(taskId)) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("id", taskId);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_fake_show", linkedHashMap2, "com.ss.android.ugc.aweme.homepage.dialog.monitor.PizzaDialogMobHelperNew", "com.ss.android.ugc.aweme.homepage.dialog.monitor.PizzaDialogMobHelperNew", "mobFakePopViewShow", "(Ljava/lang/String;)V", "0");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0Xbu, java.lang.Runnable] */
    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(String str, PopViewState fromState, PopViewState popViewState, Boolean bool) {
        Map<String, String> mapEmptyMap;
        Map<String, String> mapEmptyMap2;
        RunnableC856390Xbu runnableC856390Xbu;
        RunnableC856390Xbu runnableC856390Xbu2;
        PopViewState toState = popViewState;
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PizzaPopViewMobCallBack triggerId ");
        sb.append(this.a);
        sb.append(" taskId ");
        sb.append(this.b);
        sb.append(" fromState ");
        sb.append(fromState);
        sb.append(" toState ");
        sb.append(toState);
        C856410Xbw.LIZJ(StringBuilderCache.release(sb));
        int i = C856260Xbh.LIZ[toState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    PizzaPopViewManager pizzaPopViewManager = PizzaPopViewManager.LIZ;
                    String str2 = this.b;
                    pizzaPopViewManager.getClass();
                    PizzaPopViewManager.LJ(str2);
                    Lazy lazy = PizzaPopViewDataManager.LIZ;
                    PizzaPopViewDataManager.LIZLLL(this.b);
                    if (zBooleanValue && (runnableC856390Xbu2 = this.g) != null) {
                        this.g = null;
                        QmiHandler.removeCallbacks2(this.f, runnableC856390Xbu2);
                    }
                    Runnable runnable = this.h;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            } else {
                PizzaPopViewManager pizzaPopViewManager2 = PizzaPopViewManager.LIZ;
                String str3 = this.b;
                pizzaPopViewManager2.getClass();
                PizzaPopViewManager.LIZLLL(str3);
                Lazy lazy2 = PizzaPopViewDataManager.LIZ;
                PizzaPopViewDataManager.LIZLLL(this.b);
                if (zBooleanValue && (runnableC856390Xbu = this.g) != null) {
                    QmiHandler.removeCallbacks2(this.f, runnableC856390Xbu);
                    RunnableC856390Xbu runnableC856390Xbu3 = this.g;
                    if (runnableC856390Xbu3 != null) {
                        runnableC856390Xbu3.run();
                    }
                    this.g = null;
                }
                Runnable runnable2 = this.h;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        } else {
            PizzaPopViewManager pizzaPopViewManager3 = PizzaPopViewManager.LIZ;
            String str4 = this.b;
            pizzaPopViewManager3.getClass();
            PizzaPopViewManager.LJFF(str4);
            Object obj = this.e;
            if (obj instanceof InterfaceC856400Xbv) {
                mapEmptyMap = ((InterfaceC856400Xbv) obj).LLIIZ();
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            Object obj2 = this.e;
            if (obj2 instanceof InterfaceC856400Xbv) {
                mapEmptyMap2 = ((InterfaceC856400Xbv) obj2).getExtraMobParams();
            } else {
                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
            }
            String str5 = this.a;
            String str6 = this.c;
            DialogMonitorSDK.INSTANCE.getClass();
            final PizzaPopViewComponentData pizzaPopViewComponentData = new PizzaPopViewComponentData(str5, str6, DialogMonitorSDK.LIZLLL(), SystemClock.elapsedRealtime(), mapEmptyMap, mapEmptyMap2);
            Lazy lazy3 = PizzaPopViewDataManager.LIZ;
            PizzaPopViewDataManager.LIZ(this.b, this.d.LIZIZ, pizzaPopViewComponentData);
            if (zBooleanValue) {
                final String str7 = this.b;
                ?? r3 = new Runnable() { // from class: X.0Xbu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.g = null;
                        C856350Xbq.LIZ(str7, pizzaPopViewComponentData);
                    }
                };
                this.g = r3;
                this.f.postDelayed(r3, 300L);
            } else {
                LIZ(this.b, pizzaPopViewComponentData);
            }
        }
        return Unit.INSTANCE;
    }

    public C856350Xbq(String triggerId, String taskId, String componentId, C112J context, AbstractC856610XcG task) {
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(task, "task");
        this.a = triggerId;
        this.b = taskId;
        this.c = componentId;
        this.d = context;
        this.e = task;
        this.f = GoldBoosterKtxKt.getMainThreadHandler();
    }
}
