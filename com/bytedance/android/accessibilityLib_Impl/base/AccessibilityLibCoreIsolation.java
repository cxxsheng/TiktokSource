package com.bytedance.android.accessibilityLib_Impl.base;

import O.O;
import X.AbstractC564060LxZ;
import X.C027T;
import X.C0HHV;
import X.C468210IHo;
import X.C563420LwX;
import X.C563480Lwd;
import X.C563620Lwr;
import X.C563950LxO;
import X.C563970LxQ;
import X.C563980LxR;
import X.InterfaceC563990LxS;
import android.R;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.GlobalProxyLancet;
import com.bytedance.android.accessibilityLib_Api.service.IAccessibilityService;
import com.bytedance.android.accessibilityLib_Core.processor.TraverseFromType;
import com.bytedance.android.accessibilityLib_Core.processor.ViewTraverseProcessor;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.android.accessibilityLib_Impl.base.AccessibilityLibCoreIsolation;
import com.bytedance.android.hook.window.AppWindows;
import com.bytedance.android.hook.window.HookWindowHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.ThreadPoolDispatcherKt;

/* loaded from: classes6.dex */
public final class AccessibilityLibCoreIsolation implements IAccessibilityService, InterfaceC563990LxS {
    public static volatile AccessibilityLibCoreIsolation LJIILIIL;
    public boolean LIZIZ;
    public boolean LIZLLL;
    public AccessibilityLibState LIZ = AccessibilityLibState.UNINIT;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(15));
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final CoroutineScope LJFF = CoroutineScopeKt.CoroutineScope(ThreadPoolDispatcherKt.newSingleThreadContext("AccessibilityLibCoreIsolation").plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C468210IHo(CoroutineExceptionHandler.Key)));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 12));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 6));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 7));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 8));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 9));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 11));
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 10));

    public static AccessibilityLibCoreIsolation LJ() {
        if (LJIILIIL == null) {
            synchronized (AccessibilityLibCoreIsolation.class) {
                if (LJIILIIL == null) {
                    LJIILIIL = new AccessibilityLibCoreIsolation();
                }
            }
        }
        return LJIILIIL;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AccessibilityLibState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AccessibilityLibState[] $VALUES;
        public static final AccessibilityLibState INIT;
        public static final AccessibilityLibState START_ACCESSIBILITY_ENGINE;
        public static final AccessibilityLibState START_VISIT_ROOT_VIEW;
        public static final AccessibilityLibState UNINIT;

        public static EnumEntries<AccessibilityLibState> getEntries() {
            return $ENTRIES;
        }

        public static AccessibilityLibState[] values() {
            return (AccessibilityLibState[]) $VALUES.clone();
        }

        static {
            AccessibilityLibState accessibilityLibState = new AccessibilityLibState("UNINIT", 0);
            UNINIT = accessibilityLibState;
            AccessibilityLibState accessibilityLibState2 = new AccessibilityLibState("INIT", 1);
            INIT = accessibilityLibState2;
            AccessibilityLibState accessibilityLibState3 = new AccessibilityLibState("START_ACCESSIBILITY_ENGINE", 2);
            START_ACCESSIBILITY_ENGINE = accessibilityLibState3;
            AccessibilityLibState accessibilityLibState4 = new AccessibilityLibState("START_VISIT_ROOT_VIEW", 3);
            START_VISIT_ROOT_VIEW = accessibilityLibState4;
            AccessibilityLibState[] accessibilityLibStateArr = {accessibilityLibState, accessibilityLibState2, accessibilityLibState3, accessibilityLibState4};
            $VALUES = accessibilityLibStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(accessibilityLibStateArr);
        }

        public static AccessibilityLibState valueOf(String str) {
            return (AccessibilityLibState) Enum.valueOf(AccessibilityLibState.class, str);
        }

        public AccessibilityLibState(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ReStartAccessibilityEngineCondition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ReStartAccessibilityEngineCondition[] $VALUES;
        public static final ReStartAccessibilityEngineCondition ACCESSIBILITY_STATE_CHANGE;
        public static final ReStartAccessibilityEngineCondition APP_FOREGROUND_FROM_BACKGROUND;
        public static final ReStartAccessibilityEngineCondition PRIVACY_POLICY_AGREE;

        public static EnumEntries<ReStartAccessibilityEngineCondition> getEntries() {
            return $ENTRIES;
        }

        public static ReStartAccessibilityEngineCondition[] values() {
            return (ReStartAccessibilityEngineCondition[]) $VALUES.clone();
        }

        static {
            ReStartAccessibilityEngineCondition reStartAccessibilityEngineCondition = new ReStartAccessibilityEngineCondition("APP_FOREGROUND_FROM_BACKGROUND", 0);
            APP_FOREGROUND_FROM_BACKGROUND = reStartAccessibilityEngineCondition;
            ReStartAccessibilityEngineCondition reStartAccessibilityEngineCondition2 = new ReStartAccessibilityEngineCondition("PRIVACY_POLICY_AGREE", 1);
            PRIVACY_POLICY_AGREE = reStartAccessibilityEngineCondition2;
            ReStartAccessibilityEngineCondition reStartAccessibilityEngineCondition3 = new ReStartAccessibilityEngineCondition("ACCESSIBILITY_STATE_CHANGE", 2);
            ACCESSIBILITY_STATE_CHANGE = reStartAccessibilityEngineCondition3;
            ReStartAccessibilityEngineCondition[] reStartAccessibilityEngineConditionArr = {reStartAccessibilityEngineCondition, reStartAccessibilityEngineCondition2, reStartAccessibilityEngineCondition3};
            $VALUES = reStartAccessibilityEngineConditionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(reStartAccessibilityEngineConditionArr);
        }

        public static ReStartAccessibilityEngineCondition valueOf(String str) {
            return (ReStartAccessibilityEngineCondition) Enum.valueOf(ReStartAccessibilityEngineCondition.class, str);
        }

        public ReStartAccessibilityEngineCondition(String str, int i) {
        }
    }

    public final boolean LJFF() {
        Boolean boolLJ;
        C563970LxQ c563970LxQ = C027T.LIZ;
        if (c563970LxQ == null || (boolLJ = c563970LxQ.LJ()) == null || !boolLJ.booleanValue() || !this.LIZIZ) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJJI() {
        try {
            if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                if (!ComplianceServiceProvider.businessService().isGuestMode()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc1.ba.acc2", "shoblfopri4pol", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ("Try exception occur " + e.getMessage());
            AccessibilityCommonToolExtKt.LJ("shouldCheckAgreePrivacyPolicy error = " + e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    @Override // com.bytedance.android.accessibilityLib_Api.service.IAccessibilityService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.accessibilityLib_Impl.base.AccessibilityLibCoreIsolation.LIZ():void");
    }

    public static void LJIIIZ(View view) {
        try {
            AccessibilityCommonToolExtKt.LJ("outAccessibilityLibFromActivity>>> rootView = " + view);
            ViewTraverseProcessor.LIZ(view);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc1.ba.acc2", "ouacclib1fac", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ("Try exception occur " + e.getMessage());
        }
    }

    public final void LJIIJ(ReStartAccessibilityEngineCondition reStartAccessibilityEngineCondition) {
        try {
            BuildersKt__Builders_commonKt.launch$default(this.LJFF, null, null, new AccessibilityLibCoreIsolation$reStartEngineAfterSpecialCondition$1$1(reStartAccessibilityEngineCondition, this, null), 3, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc1.ba.acc2", "restengafspecon18", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try exception occur ");
            sb.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
        }
    }

    public static View LJII(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc1.ba.acc2", "finapp15vfdec2v", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try exception occur ");
            sb.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
        }
        AccessibilityCommonToolExtKt.LJ("find app framelayout cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return view;
    }

    public static boolean LJIIIIZZ(Context context) {
        boolean z;
        boolean zLIZ;
        Object systemService;
        AccessibilityManager accessibilityManager;
        if (LJIIJJI()) {
            AccessibilityCommonToolExtKt.LJ("isAccessibilityServiceOpen but isAgreePrivacy = false");
            return false;
        }
        AccessibilityCommonToolExtKt.LJ("shouldCheckAgreePrivacyPolicy is false, so we can call isAccessibilityEnabled ");
        if (context == null) {
            return false;
        }
        try {
            systemService = context.getSystemService("accessibility");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.too1.acc8", "isaccena2", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ("Try exception occur " + e.getMessage());
            AccessibilityCommonToolExtKt.LJ("isAccessibilityEnabled exception occur: " + e.getMessage());
            z = false;
            zLIZ = false;
        }
        if (!(systemService instanceof AccessibilityManager) || (accessibilityManager = (AccessibilityManager) systemService) == null) {
            return false;
        }
        boolean zIsTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
        AccessibilityCommonToolExtKt.LJ("isTouchExplorationEnable = " + zIsTouchExplorationEnabled);
        if (accessibilityManager.isEnabled() && zIsTouchExplorationEnabled) {
            z = true;
            zLIZ = C0HHV.LIZ(accessibilityManager, context);
            if (!zLIZ) {
                AccessibilityCommonToolExtKt.LJ("am.isAccessibilityScreenReaderEnable is false, now use isScreenReaderActive() to check");
                zLIZ = C0HHV.LIZIZ(context);
            }
        } else {
            z = false;
            zLIZ = false;
        }
        AccessibilityCommonToolExtKt.LJ("isAccessibilityEnable:" + z + ",isScreenReaderable:" + zLIZ);
        if (!z || !zLIZ) {
            return false;
        }
        return true;
    }

    public final void LIZJ(boolean z) {
        if (z) {
            LJIIJ(ReStartAccessibilityEngineCondition.ACCESSIBILITY_STATE_CHANGE);
            return;
        }
        boolean zLJFF = LJFF();
        this.LIZIZ = false;
        if (!zLJFF) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccessibilityLibCoreIsolation stopAccessibilityEngine, status = ");
        sb.append(this.LIZ.name());
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
        if (this.LIZ != AccessibilityLibState.START_ACCESSIBILITY_ENGINE) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZIZ = false;
        ViewTraverseProcessor.LIZJ = false;
        this.LIZJ.getValue().getClass();
        HookWindowHelper listener = HookWindowHelper.LIZ;
        synchronized (HookWindowHelper.LIZJ()) {
            HookWindowHelper.LIZJ().LJI(false);
        }
        AppWindows appWindowsLIZJ = HookWindowHelper.LIZJ();
        appWindowsLIZJ.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        appWindowsLIZJ.LJI.remove(listener);
        HookWindowHelper.LIZJ().LJFF = null;
        HookWindowHelper.LIZLLL = null;
        Object value = this.LIZJ.getValue();
        WeakReference weakReference = new WeakReference(this.LJIIJJI.getValue());
        value.getClass();
        HookWindowHelper.LIZLLL(weakReference);
        Context contextLIZ = C563620Lwr.LIZ();
        if (contextLIZ instanceof Application) {
            ((Application) contextLIZ).unregisterActivityLifecycleCallbacks((AbstractC564060LxZ) this.LJIIL.getValue());
        }
        LIZLLL(false, true);
        this.LIZ = AccessibilityLibState.INIT;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stopAccessibilityEngine = ");
        sb2.append(jCurrentTimeMillis2);
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
    }

    public final void LIZLLL(final boolean z, boolean z2) {
        try {
            boolean z3 = this.LJ.get();
            if (z) {
                this.LJ.set(true);
            }
            if (z3 || z2) {
                AccessibilityCommonToolExtKt.LJ("addCrashUserDataOnceTime for accessibilityLib");
                Npth.addAttachUserData(new AttachUserData() { // from class: X.0LxP
                    @Override // com.bytedance.crash.AttachUserData
                    public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                        String str;
                        HashMap map = new HashMap();
                        if (z) {
                            str = "true";
                        } else {
                            str = "false";
                        }
                        map.put("accessibility_lib_enable", str);
                        return map;
                    }
                }, CrashType.ALL);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc1.ba.acc2", "acrausdoncti", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
        }
    }

    @Override // X.InterfaceC563990LxS
    public final void report(String key, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(key, "key");
        AccessibilityCommonToolExtKt.LJ("report key = " + key + ", map = " + map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(key, map, "com.bytedance.android.accessibilityLib_Impl.base.AccessibilityLibCoreIsolation", "com.bytedance.android.accessibilityLib_Impl.base.AccessibilityLibCoreIsolation", "report", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
        Intrinsics.areEqual(key, "accessibilityLib_config_download_fail");
    }

    public final void LJI(View view, final TraverseFromType traverseFromType) {
        try {
            View viewLJII = LJII(view);
            boolean zIsAttachedToWindow = viewLJII.isAttachedToWindow();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterAccessibilityLibFromActivity, start traverse >>> ");
            sb.append(viewLJII);
            sb.append(", isAttachedToWindow = ");
            sb.append(zIsAttachedToWindow);
            sb.append(", traverseType = ");
            sb.append(traverseFromType);
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
            if (C563420LwX.LIZ(traverseFromType)) {
                if (zIsAttachedToWindow) {
                    Lazy lazy = ViewTraverseProcessor.LIZ;
                    ViewTraverseProcessor.LIZIZ(viewLJII, C563480Lwd.LIZ(viewLJII), traverseFromType);
                }
                viewLJII.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Lwc
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onViewAttachedToWindow ");
                        sb2.append(v);
                        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
                        Lazy lazy2 = ViewTraverseProcessor.LIZ;
                        ViewTraverseProcessor.LIZIZ(v, C563480Lwd.LIZ(v), traverseFromType);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onViewDetachedToWindow, ");
                        sb2.append(v);
                        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
                        this.getClass();
                        AccessibilityLibCoreIsolation.LJIIIZ(v);
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc1.ba.acc2", "enacclib1fac", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Try exception occur ");
            sb2.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
        }
    }

    @Override // com.bytedance.android.accessibilityLib_Api.service.IAccessibilityService
    public final void LIZIZ(Context context, int i) {
        boolean zBooleanValue;
        Boolean boolLJ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZ != AccessibilityLibState.UNINIT) {
            return;
        }
        StringBuilder sb = new StringBuilder("AccessibilityLibCoreIsolation init, appMode = ");
        sb.append(i);
        sb.append(", accessibilityExp enable = ");
        C563970LxQ c563970LxQ = C027T.LIZ;
        if (c563970LxQ != null && (boolLJ = c563970LxQ.LJ()) != null) {
            zBooleanValue = boolLJ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        sb.append(zBooleanValue);
        AccessibilityCommonToolExtKt.LJ(sb.toString());
        C563620Lwr.LIZ = context;
        C563620Lwr.LIZIZ = i;
        this.LIZ = AccessibilityLibState.INIT;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZIZ = LJIIIIZZ(context);
        AccessibilityCommonToolExtKt.LJ("In init func, the accessibilityEnable flag = " + this.LIZIZ);
        AccessibilityCommonToolExtKt.LJ("initAccessibiltiyEnableCost = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        try {
            C563950LxO.LIZ = new WeakReference<>(this);
            ActivityStack.addAppBackGroundListener((C563980LxR) this.LJII.getValue());
            C0HHV.LIZJ(context, (AccessibilityManager.AccessibilityStateChangeListener) this.LJIIIIZZ.getValue(), (AccessibilityManager.TouchExplorationStateChangeListener) this.LJIIIZ.getValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc1.ba.acc2", "in", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ("Try exception occur " + e.getMessage());
        }
        if (LJIIJJI()) {
            AccessibilityCommonToolExtKt.LJ("init but privacy policy not agree");
            Object value = this.LJI.getValue();
            value.getClass();
            AccessibilityCommonToolExtKt.LJ("PrivacyAgreeCallbackTask registerEvent");
            EventBusWrapper.register(value);
        }
    }
}
