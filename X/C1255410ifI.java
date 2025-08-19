package X;

import Y.ARunnableS160S0200000_27;
import android.app.Activity;
import android.net.Uri;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.platform.IOpenMainService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.deeplink.back.BackSplashDisableExp;
import com.ss.android.ugc.aweme.flavorservice.DefaultDeeplinkFlavorService;
import com.ss.android.ugc.aweme.flavorservice.IDeepLinkFlavorService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.push.BackStrategyHandlerListAB;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.routemonitorapi.LaunchMode;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0ifI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255410ifI extends AbstractC1254960ieZ {
    public static boolean LJFF;
    public final IRouteMonitorApi LIZ = RouteMonitor.LJJJJLL();
    public final boolean LIZIZ;
    public final SparseArray<Boolean> LIZJ;
    public final List<InterfaceC1255480ifP> LIZLLL;
    public String LJ;

    @Override // X.AbstractC1254960ieZ
    public final String LIZ() {
        return "finishActivity";
    }

    public C1255410ifI() {
        this.LIZIZ = C385001Uv.LJ("ab_repo_cold_boot").LIZ("deeplink_back_list_enable", "com/ss/android/ugc/aweme/deeplink/back/BackSettingsKey", "ExpGroup1", true);
        this.LIZJ = new SparseArray<>();
        this.LIZLLL = new ArrayList();
        this.LJ = "";
        ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new C1255180iev() { // from class: X.0ifK
            @Override // X.C1255180iev, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                this.a.LIZJ.remove(activity.hashCode());
            }
        });
    }

    public final void LJIIIIZZ(Activity activity) {
        boolean z;
        boolean zLJ = LJ(activity);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryExecBackActionOld, undertakeEnvPassed = ");
        sb.append(zLJ);
        CrashlyticsWrapper.log(4, "BackUndertakeStrategy", StringBuilderCache.release(sb));
        if (!zLJ) {
            return;
        }
        if (!LJFF && !LJFF(activity)) {
            z = false;
        } else {
            z = true;
            if (LJIIIZ(activity)) {
                this.LIZ.LJJIL(this);
                LJFF = false;
            }
        }
        LJII(activity, z);
    }

    public static boolean LIZLLL(Activity activity) {
        boolean z;
        IDeepLinkFlavorService iDeepLinkFlavorServiceLIZ;
        String name = activity.getClass().getName();
        if (!TextUtils.equals(name, "com.ss.android.ugc.aweme.main.MainActivity") && !TextUtils.equals(name, "com.ss.android.ugc.aweme.splash.SplashActivity") && !TextUtils.equals(name, "com.ss.android.ugc.aweme.search.widget.configure.SearchWidgetToolsStyleV2LaunchActivity") && !TextUtils.equals(name, "com.xiaomi.mipush.sdk.NotificationClickedActivity") && !TextUtils.equals(name, "com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.BdpTransferActivity")) {
            z = true;
        } else {
            z = false;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDeepLinkFlavorService.class, false);
        if (serviceFromMap != null) {
            iDeepLinkFlavorServiceLIZ = (IDeepLinkFlavorService) serviceFromMap;
        } else {
            iDeepLinkFlavorServiceLIZ = DefaultDeeplinkFlavorService.LIZ();
        }
        return iDeepLinkFlavorServiceLIZ.activityPassed(z, name);
    }

    public final boolean LJIIIZ(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryExecBackUndertake() called with: activity = [");
        sb.append(activity);
        sb.append("]");
        CrashlyticsWrapper.log(4, "BackUndertakeStrategy", StringBuilderCache.release(sb));
        if (this.LIZIZ) {
            ContextCompat.startActivity(ApplicationHolder.getApplication(), HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(ApplicationHolder.getApplication()), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("使用新的兜底策略back承接到 feed，当前 finish 的 Activity：");
            sb2.append(activity.getClass().getName());
            CrashlyticsWrapper.log(4, "BackUndertakeStrategy", StringBuilderCache.release(sb2));
            return true;
        }
        CrashlyticsWrapper.log(4, "BackUndertakeStrategy", "兜底 back 承接实验关闭，未进行承接");
        this.LJ = "backSettingsEnable false";
        return false;
    }

    public final boolean LJFF(Activity activity) {
        boolean z;
        C1251120iYN c1251120iYNLJJIJIL;
        C1251120iYN c1251120iYNLJJIJIL2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkWhiteListOld() called with: activity = [");
        sb.append(activity);
        sb.append("]");
        CrashlyticsWrapper.log(4, "BackUndertakeStrategy", StringBuilderCache.release(sb));
        if (this.LIZ.getLaunchMode() == LaunchMode.PUSH || (this.LIZ.getLaunchMode() != LaunchMode.EXTERNAL || (c1251120iYNLJJIJIL2 = this.LIZ.LJJIJIL()) == null ? !(!AppContextManager.INSTANCE.isLegou() || this.LIZ.getLaunchMode() != LaunchMode.UNKNOWN || !this.LIZ.LJJJI().equals("os_3dtouch") || (c1251120iYNLJJIJIL = this.LIZ.LJJIJIL()) == null || c1251120iYNLJJIJIL.LIZJ("traversal_deeplink_handler_activity") == null) : c1251120iYNLJJIJIL2.LIZJ("traversal_deeplink_handler_activity") != null)) {
            z = true;
        } else {
            z = false;
        }
        boolean zIsColdBoot = this.LIZ.isColdBoot();
        if (z && zIsColdBoot) {
            C348101Gq c348101GqLIZ = C01G9.LIZ(activity.getClass().getName());
            if (c348101GqLIZ != null && c348101GqLIZ.LIZJ()) {
                this.LJ = "checkWhiteListOld success";
                return true;
            }
            CrashlyticsWrapper.log(4, "BackUndertakeStrategy", "onMethodInvokeInternal, model#getRefactorEnable = false");
            this.LJ = "checkWhiteListOld model null";
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkWhiteListOld() called with: activity = [");
        sb2.append(activity);
        sb2.append("], isExternalCall = [");
        sb2.append(z);
        sb2.append("], isColdBoot = [");
        sb2.append(zIsColdBoot);
        sb2.append("]");
        CrashlyticsWrapper.log(4, "BackUndertakeStrategy", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkWhiteListOld isExternalCall = [");
        sb3.append(z);
        sb3.append("], isColdBoot = [");
        sb3.append(zIsColdBoot);
        sb3.append("]");
        this.LJ = StringBuilderCache.release(sb3);
        return false;
    }

    public final boolean LJ(Activity activity) {
        Uri data;
        if (!LIZLLL(activity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canBackUndertake(): activity = [");
            sb.append(activity);
            sb.append("], !activityPassed");
            CrashlyticsWrapper.log(4, "BackUndertakeStrategy", StringBuilderCache.release(sb));
            return false;
        }
        Activity[] activityStack = ActivityStack.getActivityStack();
        if (activityStack != null && activityStack.length > 0 && (activityStack.length != 1 || !activityStack[0].equals(activity))) {
            for (Activity activity2 : activityStack) {
                if (!activity2.equals(activity) && !RouteMonitor.LJJJJLL().LJJIJIIJI(activity2)) {
                    try {
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.bac4.BackUndertakeStrategy", "isins1of", "java/lang/Throwable", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(th);
                    }
                    if (!GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(C1255410ifI.class.getClassLoader(), "com.bytedance.alliance.base.component.BaseActivity").isInstance(activity2)) {
                        if (!LIZLLL(activity2) || !this.LIZJ.get(activity2.hashCode(), Boolean.FALSE).booleanValue()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("isTaskRoot() called with: valid activity = [");
                            sb2.append(activity);
                            sb2.append("]");
                            CrashlyticsWrapper.log(4, "BackUndertakeStrategy", StringBuilderCache.release(sb2));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("canBackUndertake(): activity = [");
                            sb3.append(activity);
                            sb3.append("], !isTaskRoot");
                            CrashlyticsWrapper.log(4, "BackUndertakeStrategy", StringBuilderCache.release(sb3));
                            return false;
                        }
                    }
                }
            }
        }
        if (this.LIZ.LJIIJJI()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("canBackUndertake(): activity = [");
            sb4.append(activity);
            sb4.append("], hasPendingStartActivity");
            CrashlyticsWrapper.log(4, "BackUndertakeStrategy", StringBuilderCache.release(sb4));
            return false;
        }
        if (((IOpenMainService) BdpManager.getInst().getService(IOpenMainService.class)).bypassMain() && DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(activity.getClass().getName()) && activity.getIntent() != null && (data = activity.getIntent().getData()) != null) {
            String host = data.getHost();
            if (host == null) {
                ArrayList<String> arrayList = C746180T8r.LIZ;
            } else if (C746180T8r.LIZ.contains(host)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("canBackUndertake(): activity = [");
                sb5.append(activity);
                sb5.append("], isSpecialScheme");
                CrashlyticsWrapper.log(4, "BackUndertakeStrategy", StringBuilderCache.release(sb5));
                return false;
            }
        }
        if (!C709802j7.LIZJ(activity)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("canBackUndertake(): activity = [");
            sb6.append(activity);
            sb6.append("], isSubProcess");
            CrashlyticsWrapper.log(4, "BackUndertakeStrategy", StringBuilderCache.release(sb6));
            return false;
        }
        C784080UiZ c784080UiZ = BackStrategyHandlerListAB.LIZ;
        String url = this.LIZ.getUrl();
        if (url != null && !StringsKt__StringsKt.isBlank(url)) {
            try {
                if (BackStrategyHandlerListAB.LIZ(Uri.parse(url))) {
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pus.BackStrategyHandlerListAB", "ismat", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return true;
    }

    public final boolean LJI(C1252740iaz c1252740iaz, Activity activity) {
        String str;
        boolean z;
        String strLJJJI = this.LIZ.LJJJI();
        String referrer = this.LIZ.getReferrer();
        boolean zIsColdBoot = this.LIZ.isColdBoot();
        C1148920ftX c1148920ftXLJIILLIIL = this.LIZ.LJIILLIIL();
        if (c1148920ftXLJIILLIIL != null) {
            str = c1148920ftXLJIILLIIL.LIZLLL;
        } else {
            str = "";
        }
        String name = activity.getClass().getName();
        String strLIZLLL = c1252740iaz.LIZLLL();
        String strLJ = c1252740iaz.LJ();
        Boolean boolLIZIZ = c1252740iaz.LIZIZ();
        String strLIZ = c1252740iaz.LIZ();
        String strLIZJ = c1252740iaz.LIZJ();
        if (strLIZLLL != null && !strLIZLLL.isEmpty() && !TextUtils.equals(strLJJJI, strLIZLLL)) {
            z = false;
        } else {
            z = true;
        }
        if (strLJ != null && !strLJ.isEmpty() && !TextUtils.equals(referrer, strLJ)) {
            z = false;
        }
        if (boolLIZIZ != null && boolLIZIZ.booleanValue() != zIsColdBoot) {
            z = false;
        }
        if (strLIZ != null && !strLIZ.isEmpty() && !TextUtils.equals(str, strLIZ)) {
            z = false;
        }
        if (strLIZJ != null && !strLIZJ.isEmpty() && !TextUtils.equals(name, strLIZJ)) {
            return false;
        }
        return z;
    }

    public final void LJII(Activity activity, boolean z) {
        C1148920ftX c1148920ftXLJIILLIIL = this.LIZ.LJIILLIIL();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("finish_activity", activity.getClass().getName());
            jSONObject.put("back_result", z);
            jSONObject.put("process_name", C709802j7.LIZ());
            jSONObject.put("launch_mode", this.LIZ.LJJJI());
            jSONObject.put("cold_boot", this.LIZ.isColdBoot());
            jSONObject.put("referrer", this.LIZ.getReferrer());
            jSONObject.put("first_launch_component_name", this.LIZ.LJIILIIL());
            if (c1148920ftXLJIILLIIL != null) {
                jSONObject.put("biz_launch_mode", c1148920ftXLJIILLIIL.LIZLLL);
            }
            if (!TextUtils.isEmpty(this.LJ)) {
                jSONObject.put(MiPushCommandMessage.KEY_REASON, this.LJ);
            }
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            ArrayList arrayList = new ArrayList();
            for (StackTraceElement stackTraceElement : stackTrace) {
                arrayList.add(stackTraceElement.toString());
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                while (true) {
                    sb.append((CharSequence) it.next());
                    if (!it.hasNext()) {
                        break;
                    } else {
                        sb.append((CharSequence) "\n");
                    }
                }
            }
            jSONObject.put("stack_trace", sb.toString());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("last_nonfeed_activity_finish_info", jSONObject, "com.ss.android.ugc.aweme.deeplink.back.BackUndertakeStrategy", "com.ss.android.ugc.aweme.deeplink.back.BackUndertakeStrategy", "reportLastNonFeedActivityFinishInfo", "(Landroid/app/Activity;Z)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.bac4.BackUndertakeStrategy", "rlasnonfeacfin1i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        final C1255400ifH c1255400ifH = new C1255400ifH();
        if (!c1255400ifH.a.get()) {
            RouteMonitor.LJJJJLL().LJJJJL(c1255400ifH);
            ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(c1255400ifH);
            c1255400ifH.d = SystemClock.uptimeMillis();
            c1255400ifH.a.set(true);
        }
        MainThreadExecutor.INSTANCE.LIZ(60000L, new Runnable() { // from class: X.0iey
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1255400ifH c1255400ifH2 = c1255400ifH;
                c1255400ifH2.getClass();
                RouteMonitor.LJJJJLL().LJIIIZ(c1255400ifH2);
                ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(c1255400ifH2);
                c1255400ifH.getClass();
            }
        });
    }

    @Override // X.AbstractC1254960ieZ
    public final void LIZJ(Object obj, Method method, Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            Object obj2 = objArr[0];
            if (obj2 instanceof IBinder) {
                Activity activityLJII = this.LIZ.LJII((IBinder) obj2);
                if (activityLJII != null) {
                    if (LJ(activityLJII)) {
                        Lazy lazy = BackSplashDisableExp.LIZ;
                        try {
                            Field declaredField = Activity.class.getDeclaredField("mResultCode");
                            declaredField.setAccessible(true);
                            if (declaredField.getInt(activityLJII) == 0 && ((Boolean) BackSplashDisableExp.LIZ.getValue()).booleanValue()) {
                                C1255490ifQ c1255490ifQ = C1255490ifQ.LIZ;
                                C1255490ifQ.LIZIZ = new WeakReference<>(activityLJII);
                                IRouteMonitorApi api = this.LIZ;
                                Intrinsics.checkNotNullParameter(api, "api");
                                if (!C1255490ifQ.LIZJ) {
                                    C1255490ifQ.LIZJ = true;
                                    api.LJFF(c1255490ifQ);
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.bac4.BackSplashDisableExp", "shouldAvoid", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "BackSplashDisableExp.shouldAvoid");
                        }
                    }
                    MainThreadExecutor.INSTANCE.execute(new ARunnableS160S0200000_27(this, activityLJII, 30));
                }
            }
        }
    }

    @Override // X.AbstractC1254960ieZ
    public final void LIZIZ(Object obj, Method method, Object[] objArr, Object obj2) {
        if (objArr != null && objArr.length != 0) {
            Object obj3 = objArr[0];
            if (obj3 instanceof IBinder) {
                Activity activityLJII = this.LIZ.LJII((IBinder) obj3);
                if (activityLJII != null) {
                    this.LIZJ.put(activityLJII.hashCode(), Boolean.TRUE);
                }
            }
        }
    }
}
