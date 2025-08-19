package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.dialog.ab.PopViewDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewComponentData;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorHelper;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorDataManager;
import com.ss.android.ugc.aweme.pizza.PizzaPopViewTriggerSourceKt;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xbn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856320Xbn implements IPizzaPopViewExtendService {
    public static final C856320Xbn LIZ = new C856320Xbn();

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final void LIZJ(String taskId) {
        InterfaceC1791130wbM interfaceC1791130wbMLIZJ;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        PizzaPopViewManager.LIZ.getClass();
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) PizzaPopViewManager.LIZIZ().get(taskId);
        if (interfaceC1790950wb4 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("consumeDialog taskId: ");
            sb.append(taskId);
            sb.append(" componentId: ");
            sb.append(interfaceC1790950wb4.id());
            sb.append(" lastState ");
            sb.append(interfaceC1790950wb4.state());
            C856410Xbw.LIZJ(StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(interfaceC1790950wb4.state(), "none") && !Intrinsics.areEqual(interfaceC1790950wb4.state(), "added") && !Intrinsics.areEqual(interfaceC1790950wb4.state(), "consume") && (interfaceC1791130wbMLIZJ = PizzaPopViewManager.LIZJ()) != null) {
                interfaceC1791130wbMLIZJ.M7(interfaceC1790950wb4);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final Pair<Boolean, String> LJ(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        PizzaPopViewManager.LIZ.getClass();
        try {
            InterfaceC1791130wbM interfaceC1791130wbMLIZJ = PizzaPopViewManager.LIZJ();
            if (interfaceC1791130wbMLIZJ == null) {
                C856410Xbw.LIZJ("verifyPopViewTaskStrategy failed. componentId: " + componentId);
                return new Pair<>(Boolean.FALSE, "pzEngine null");
            }
            C1791160wbP c1791160wbP = new C1791160wbP();
            c1791160wbP.LIZ = componentId;
            c1791160wbP.LIZJ = false;
            List<String> showLocs = CollectionsKt__CollectionsKt.emptyList();
            Intrinsics.checkNotNullParameter(showLocs, "showLocs");
            c1791160wbP.LIZIZ = showLocs;
            c1791160wbP.LJFF = false;
            c1791160wbP.LIZLLL = true;
            C1791600wc7 c1791600wc7LJI = interfaceC1791130wbMLIZJ.LJI(interfaceC1791130wbMLIZJ.hd(c1791160wbP.LIZ()));
            boolean zLJ = c1791600wc7LJI.LJ();
            C856410Xbw.LIZJ("dialog verify isSuccess:" + zLJ + " code:" + c1791600wc7LJI.LIZ + " msg:" + c1791600wc7LJI.LIZIZ + ". componentId: " + componentId + ". ");
            return new Pair<>(Boolean.valueOf(zLJ), c1791600wc7LJI.LIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.di.man.piz10", "verifyPopViewTaskWithoutLocs", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C856410Xbw.LIZJ("dialog pre verify error:" + thM1869exceptionOrNullimpl.getMessage() + ". componentId: " + componentId);
            }
            return new Pair<>(Boolean.FALSE, "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final Map<String, Integer> LJFF(String componentId) {
        List<String> listLIZJ;
        boolean z;
        Integer numLIZ;
        Object obj;
        String jSONString;
        AnonymousClass0378 anonymousClass0378;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        PizzaPopViewManager.LIZ.getClass();
        C1790490waK pzComponentModel = PizzaPopViewManager.LIZ(componentId);
        AnonymousClass0378 anonymousClass03782 = null;
        if (pzComponentModel != null) {
            listLIZJ = pzComponentModel.LIZJ();
        } else {
            listLIZJ = null;
        }
        if (listLIZJ != null && !listLIZJ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C856410Xbw.LIZJ("getPopViewTriggerMsg error: empty locs.");
            return MapsKt__MapsKt.emptyMap();
        }
        AnonymousClass0378.LIZIZ.getClass();
        Intrinsics.checkNotNullParameter(pzComponentModel, "pzComponentModel");
        Map<Object, Object> mapLIZ = pzComponentModel.LIZ();
        if (mapLIZ != null && (obj = mapLIZ.get("priority")) != null && (jSONString = FormatExtensionKtKt.toJSONString(obj)) != null) {
            try {
                AnonymousClass0378 anonymousClass03783 = (AnonymousClass0378) GsonUtil.fromJson(jSONString, AnonymousClass0378.class);
                Result.m1866constructorimpl(anonymousClass03783);
                anonymousClass0378 = anonymousClass03783;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.di.dat.piz5", "f", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                anonymousClass0378 = objCreateFailure;
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(anonymousClass0378);
            if (thM1869exceptionOrNullimpl != null) {
                C856410Xbw.LIZJ("analyze PizzaPopViewPriorityModel failed. error: " + thM1869exceptionOrNullimpl.getMessage());
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
            if (!Result.m1872isFailureimpl(anonymousClass0378)) {
                anonymousClass03782 = anonymousClass0378;
            }
            anonymousClass03782 = anonymousClass03782;
        } else {
            C856410Xbw.LIZJ("analyze PizzaPopViewPriorityModel failed. " + pzComponentModel.LIZ());
        }
        if (anonymousClass03782 == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : listLIZJ) {
            if (((Set) PizzaPopViewTriggerSourceKt.LIZ.getValue()).contains(str) && (numLIZ = anonymousClass03782.LIZ(str)) != null) {
                linkedHashMap.put(str, Integer.valueOf(numLIZ.intValue()));
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final void LIZLLL(final String taskId, final String triggerId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        C856330Xbo.LIZ.getClass();
        DialogMonitorSDK.INSTANCE.getClass();
        final String strLIZLLL = DialogMonitorSDK.LIZLLL();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobPrivacyDialogAgree taskId:");
        sb.append(taskId);
        sb.append(", enterFrom:");
        sb.append(strLIZLLL);
        ALog.i("PizzaDialogMobHelper", StringBuilderCache.release(sb));
        Task.callInBackground(new Callable() { // from class: X.0Xbm
            @Override // java.util.concurrent.Callable
            public final Object call() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                new PizzaPopViewComponentData(triggerId, "dialog_privacy", strLIZLLL, jCurrentTimeMillis, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap()).LIZ(linkedHashMap);
                linkedHashMap.put("id", taskId);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_show", linkedHashMap, "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper", "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper$mobPrivacyDialogAgree$1", "call", "()V", "0");
                linkedHashMap.put("click_type", PopViewClickType.ACCEPT.getType());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_click", linkedHashMap, "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper", "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper$mobPrivacyDialogAgree$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final boolean LIZ(String taskId, PopViewCloseType closeType) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        if (PopViewDialogMonitorOpt.LIZ()) {
            C856340Xbp.LIZ.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (C856340Xbp.LIZ(taskId, linkedHashMap)) {
                linkedHashMap.put("id", taskId);
                linkedHashMap.put("close_type", closeType.getType());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_close", linkedHashMap, "com.ss.android.ugc.aweme.homepage.dialog.monitor.PizzaDialogMobHelperNew", "com.ss.android.ugc.aweme.homepage.dialog.monitor.PizzaDialogMobHelperNew", "mobPopViewClose", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/popview/pizza/PopViewCloseType;)Z", "0");
                return true;
            }
            return false;
        }
        C856330Xbo.LIZ.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (C856330Xbo.LIZ(taskId, linkedHashMap2)) {
            linkedHashMap2.put("id", taskId);
            linkedHashMap2.put("close_type", closeType.getType());
            if (DialogMonitorHelper.INSTANCE.enableMonitor()) {
                String closeType2 = closeType.getType();
                Intrinsics.checkNotNullParameter(closeType2, "closeType");
                C855930XbA c855930XbALIZLLL = DialogMonitorDataManager.LIZLLL(taskId);
                if (c855930XbALIZLLL != null) {
                    C855950XbC.LIZJ(taskId, c855930XbALIZLLL.LIZJ, c855930XbALIZLLL.LJ, c855930XbALIZLLL.LIZLLL, c855930XbALIZLLL.LJFF, c855930XbALIZLLL.LJIIJJI, c855930XbALIZLLL.LJIIIZ, null, closeType2, c855930XbALIZLLL.LJIIZILJ, c855930XbALIZLLL.LIZ(), null);
                    DialogMonitorDataManager.LJIIIIZZ(c855930XbALIZLLL);
                    return true;
                }
                return false;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_close", linkedHashMap2, "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper", "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper", "mobPopViewClose", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/popview/pizza/PopViewCloseType;)Z", "0");
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final void LIZIZ(String taskId, PopViewClickType clickType) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (PopViewDialogMonitorOpt.LIZ()) {
            C856340Xbp.LIZ.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (C856340Xbp.LIZ(taskId, linkedHashMap)) {
                linkedHashMap.put("id", taskId);
                linkedHashMap.put("click_type", clickType.getType());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_click", linkedHashMap, "com.ss.android.ugc.aweme.homepage.dialog.monitor.PizzaDialogMobHelperNew", "com.ss.android.ugc.aweme.homepage.dialog.monitor.PizzaDialogMobHelperNew", "mobPopViewClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/popview/pizza/PopViewClickType;)V", "0");
                return;
            }
            return;
        }
        C856330Xbo.LIZ.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (!C856330Xbo.LIZ(taskId, linkedHashMap2)) {
            return;
        }
        linkedHashMap2.put("id", taskId);
        linkedHashMap2.put("click_type", clickType.getType());
        if (DialogMonitorHelper.INSTANCE.enableMonitor()) {
            String clickType2 = clickType.getType();
            Intrinsics.checkNotNullParameter(clickType2, "clickType");
            C855930XbA c855930XbALIZLLL = DialogMonitorDataManager.LIZLLL(taskId);
            if (c855930XbALIZLLL == null) {
                return;
            }
            C855950XbC.LIZIZ(taskId, c855930XbALIZLLL.LIZJ, c855930XbALIZLLL.LJ, c855930XbALIZLLL.LIZLLL, c855930XbALIZLLL.LJFF, c855930XbALIZLLL.LJIIJJI, c855930XbALIZLLL.LJIIIZ, null, clickType2, c855930XbALIZLLL.LJIIZILJ, c855930XbALIZLLL.LIZ(), null);
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_click", linkedHashMap2, "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper", "com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogMobHelper", "mobPopViewClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/popview/pizza/PopViewClickType;)V", "0");
    }
}
