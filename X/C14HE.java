package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.adaptation.AdaptationOptimizeVnExperiment;
import com.ss.android.ugc.aweme.adaptation.AdaptationScreenUtils;
import com.ss.android.ugc.aweme.adaptation.MiuiGetStatusBarKeva;
import com.ss.android.ugc.aweme.adaptation.exp.BottomSpaceHeightSeparateExp;
import com.ss.android.ugc.aweme.adaptation.exp.BottomTabHeightOptimizeExp;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.PadFixJxBottomSpaceExperiment;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import java.util.Set;
import kotlin.Lazy;

/* renamed from: X.14HE, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14HE {
    public static final int LJIIL = (int) (IMCoreService.createIIMCoreServicebyMonsterPlugin(false).getScale() * 58.0f);
    public static final boolean LJIILIIL = true;
    public static final int LJIILJJIL = -1;
    public static String LJIILL;
    public static boolean LJIILLIIL;
    public static int LJIIZILJ;
    public static int LJIJ;
    public static int LJIJI;
    public static C14HC LJIJJ;
    public final Keva LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public int LJFF;
    public final C14HD LJI;
    public Set<InterfaceC1978907iK> LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;

    public static int LJIILL() {
        return C920003bv.LIZ.LJJ() ? 1 : 0;
    }

    public static boolean LJJI() {
        if (LJIJ == 0) {
            return true;
        }
        return false;
    }

    public static InterfaceC1240890iHs LIZLLL() {
        return CommonFeedService.LIZ().LJIIIIZZ();
    }

    public static int LJIIJJI() {
        if (AdaptationOptimizeVnExperiment.LIZ()) {
            LJIIZILJ = 0;
        }
        return LJIIZILJ;
    }

    static {
        UnitUtils.dp2px(8.0d);
        LJIILL = null;
        LJIILLIIL = false;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.14HD] */
    public C14HE() {
        Keva repo = Keva.getRepo("hot_spot_keva_repo");
        this.LIZ = repo;
        this.LIZIZ = 0;
        this.LIZJ = repo.getInt("__view_pager_height", 0);
        this.LIZLLL = repo.getInt("desired_top_space_height", 0);
        this.LJ = repo.getInt("desired_bottom_space_height", 0);
        this.LJFF = -1;
        this.LJI = new Object() { // from class: X.14HD
        };
    }

    public final boolean LJJ() {
        boolean z = this.LIZ.getBoolean("isFullScreen", true);
        InterfaceC1240890iHs interfaceC1240890iHsLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get is full screen  ");
        sb.append(z);
        interfaceC1240890iHsLIZLLL.i("AdaptationManager", StringBuilderCache.release(sb));
        return z;
    }

    public static int LJ(Activity activity) {
        return UnitUtils.dp2px(LJIIIZ(activity));
    }

    public static int LJFF(Context context) {
        return UnitUtils.dp2px(LJIIJ(context));
    }

    public static int LJI(Boolean bool) {
        return UnitUtils.dp2px(LJIIIIZZ(bool));
    }

    public static int LJIILIIL(Context context) {
        if (ToolUtils.isHuaweiDevice()) {
            return LJIIL(context);
        }
        return UIUtils.getStatusBarHeight(context);
    }

    public static int LJII(FragmentActivity fragmentActivity) {
        int iLJIIIIZZ;
        if (fragmentActivity == null) {
            iLJIIIIZZ = LJIIIIZZ(Boolean.FALSE);
        } else {
            iLJIIIIZZ = LJIIIIZZ(Boolean.valueOf(fragmentActivity instanceof AppMonitor.IHomeActivity));
        }
        return iLJIIIIZZ - 47;
    }

    public static int LJIIJ(Context context) {
        if (BottomSpaceHeightSeparateExp.LIZ() && context != null) {
            return LJIIIZ(ViewUtils.getActivity(context));
        }
        return LJIIIZ(null);
    }

    public static boolean LJIJ(Context context) {
        if (context == null) {
            return false;
        }
        int i = Settings.Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", 0);
        int i2 = Settings.Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", 1);
        if (i != 1 || i2 != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJIJJLI(Context context) {
        if (Settings.Global.getInt(context.getContentResolver(), "navigationbar_trigger_mode", 0) == 0 && Settings.Global.getInt(context.getContentResolver(), "nav_fixed_mode", 0) == 0) {
            return false;
        }
        return true;
    }

    public static int LJIIIIZZ(Boolean bool) {
        if (BottomSpaceHeightSeparateExp.LIZ() && BottomTabHeightOptimizeExp.LIZIZ()) {
            if (bool.booleanValue()) {
                return BottomTabHeightOptimizeExp.LIZ();
            }
            C14HG c14hg = (C14HG) BottomSpaceHeightSeparateExp.LIZIZ.getValue();
            if (c14hg != null) {
                return c14hg.LIZ();
            }
            return 49;
        }
        if (BottomTabHeightOptimizeExp.LIZIZ()) {
            return BottomTabHeightOptimizeExp.LIZ();
        }
        return LJIIL;
    }

    public static int LJIIIZ(Activity activity) {
        Boolean boolValueOf;
        if (!BottomSpaceHeightSeparateExp.LIZ()) {
            return LJIIIIZZ(Boolean.FALSE);
        }
        if (activity == null) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                boolValueOf = Boolean.FALSE;
            } else {
                boolValueOf = Boolean.valueOf(currentActivity instanceof AppMonitor.IHomeActivity);
            }
            return LJIIIIZZ(boolValueOf);
        }
        return LJIIIIZZ(Boolean.valueOf(activity instanceof AppMonitor.IHomeActivity));
    }

    public static int LJIILLIIL(Context context) {
        int i;
        int screenHeight = LJIILJJIL;
        C920003bv.LIZ.getClass();
        if (LJIILIIL) {
            i = 58;
        } else {
            i = 47;
        }
        if (screenHeight < 0) {
            screenHeight = ScreenUtils.getScreenHeight(context) - C14HH.LIZ(context);
        }
        return screenHeight - UnitUtils.dp2px(i + 28);
    }

    public final int LJIILJJIL(Context context) {
        Boolean boolValueOf;
        if (BottomSpaceHeightSeparateExp.LIZ() && context != null) {
            Activity activity = ViewUtils.getActivity(context);
            if (activity == null) {
                boolValueOf = Boolean.FALSE;
            } else {
                boolValueOf = Boolean.valueOf(activity instanceof AppMonitor.IHomeActivity);
            }
            if (boolValueOf.booleanValue()) {
                return this.LJ;
            }
            if (this.LJFF < 0) {
                this.LJFF = this.LIZ.getInt("desired_bottom_space_height_detail", 0);
            }
            return this.LJFF;
        }
        return this.LJ;
    }

    public final void LJIL(boolean z) {
        InterfaceC1240890iHs interfaceC1240890iHsLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set is full screen  ");
        sb.append(z);
        interfaceC1240890iHsLIZLLL.i("AdaptationManager", StringBuilderCache.release(sb));
        this.LIZ.storeBoolean("isFullScreen", z);
        this.LJIIIIZZ = z;
    }

    public static int LJIIL(Context context) {
        if (!ToolUtils.isHuaweiDevice()) {
            return 0;
        }
        int[] iArr = {0, 0};
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(context.getClassLoader(), "com.huawei.android.util.HwNotchSizeUtil");
            return ((int[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getMethod("getNotchSize", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, new Object[0]))[1];
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ada1.ada5", "ghuanot3he", "java/lang/Throwable", ProfileManager.VERSION);
            return iArr[1];
        }
    }

    public static boolean LJIJI(Activity activity) {
        if (activity != null) {
            try {
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
                if (2 == activity.getResources().getConfiguration().orientation) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content);
                    if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                        if (point.y == viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight()) {
                            return false;
                        }
                    } else if (point.x == viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth()) {
                        return false;
                    }
                } else {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
                    if (rect.bottom == point.y) {
                        return false;
                    }
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ada1.ada5", "isnavbars", "java/lang/Exception", ProfileManager.VERSION);
                LIZLLL().e("AdaptationManager", "isNavigationBarShow", e);
            }
        }
        return false;
    }

    public static int LJIIZILJ(Activity activity) {
        WindowMetrics currentWindowMetrics;
        int height;
        WindowManager windowManager = (WindowManager) AppContextManager.INSTANCE.getApplicationContext().getSystemService("window");
        int i = 0;
        if (windowManager == null) {
            return 0;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class), defaultDisplay, new Object[]{displayMetrics});
            int i2 = displayMetrics.heightPixels;
            if (activity != null && TextUtils.equals("OnePlus", Build.BRAND)) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), R.id.content);
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
                height = iArr[1] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
            } else {
                if (Build.VERSION.SDK_INT >= 30 && (currentWindowMetrics = windowManager.getCurrentWindowMetrics()) != null) {
                    height = currentWindowMetrics.getBounds().bottom - currentWindowMetrics.getBounds().top;
                }
                height = defaultDisplay.getHeight();
                i = i2 - height;
                return i;
            }
            if (height < 0) {
                height = defaultDisplay.getHeight();
            }
            i = i2 - height;
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ada1.ada5", "gvirbarhe", "java/lang/Exception", ProfileManager.VERSION);
            LIZLLL().e("AdaptationManager", "getVirtualBarHeight", e);
            return i;
        }
    }

    public static boolean LJIJJ(Context context, MotionEvent motionEvent) {
        int i;
        int screenHeight = LJIILJJIL;
        C920003bv.LIZ.getClass();
        if (LJIILIIL) {
            i = 58;
        } else {
            i = 47;
        }
        if (screenHeight < 0) {
            screenHeight = ScreenUtils.getScreenHeight(context) - C14HH.LIZ(context);
        }
        if (screenHeight - UnitUtils.dp2px(i + 28) < motionEvent.getRawY()) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(final View view, final View view2, final View view3) {
        if (LJIILIIL && view != null && view2 != null) {
            Worker.postMain(new Runnable() { // from class: X.07tZ
                public final /* synthetic */ int a = 2;

                @Override // java.lang.Runnable
                public final void run() {
                    int i = this.a;
                    View view4 = view2;
                    View view5 = view;
                    View view6 = view3;
                    boolean z = true;
                    if (i != 1) {
                        z = false;
                    }
                    int iDp2px = UnitUtils.dp2px(C14HE.LJIIIIZZ(Boolean.valueOf(z)));
                    ViewUtils.LJIILIIL(view4, 8);
                    ViewGroup.LayoutParams layoutParams = view5.getLayoutParams();
                    if (layoutParams.height != iDp2px) {
                        layoutParams.height = iDp2px;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams);
                    }
                    if (view6 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view6.getLayoutParams();
                        if (marginLayoutParams.height != iDp2px) {
                            marginLayoutParams.height = iDp2px;
                            marginLayoutParams.topMargin = -iDp2px;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, marginLayoutParams);
                        }
                    }
                }
            });
        }
    }

    public static void LIZ(ViewGroup viewGroup, View view, View view2, Activity activity, InterfaceC1978907iK interfaceC1978907iK) {
        Boolean boolValueOf;
        if (activity == null) {
            boolValueOf = Boolean.FALSE;
        } else {
            boolValueOf = Boolean.valueOf(activity instanceof AppMonitor.IHomeActivity);
        }
        LIZJ(LJIIIIZZ(boolValueOf), activity, view, view2, viewGroup, interfaceC1978907iK, "", "");
    }

    public static void LIZJ(final int i, final Activity activity, final View view, final View view2, final ViewGroup viewGroup, final InterfaceC1978907iK interfaceC1978907iK, final String str, final String str2) {
        if (TTLiveService.getLiveService() != null) {
            LJIILLIIL = ((Boolean) TTLiveService.getLiveService().getLiveSettingValue("live_detail_surfaceview", Boolean.FALSE)).booleanValue();
        }
        if (!TextUtils.isEmpty(LJIILL) && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() && activity != null && !activity.isFinishing() && viewGroup != null && view2 != null && view != null) {
            int i2 = LJIIZILJ;
            int i3 = LJIJ;
            if (Boolean.valueOf(activity instanceof AppMonitor.IHomeActivity).booleanValue()) {
                C14HE c14he = C920003bv.LIZ;
                if (c14he.LJ != 0 && ((Boolean) PadFixJxBottomSpaceExperiment.LIZ.getValue()).booleanValue()) {
                    i3 = c14he.LJ;
                }
            }
            if (view.getVisibility() == 8) {
                i2 = 0;
            }
            if (view2.getVisibility() == 8) {
                i3 = 0;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams.height != i2) {
                layoutParams.height = i2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            if ((layoutParams2.height != i3 && (!LJIILLIIL || (!TextUtils.equals(activity.getLocalClassName(), "detail.ui.DetailActivity") && !TextUtils.equals(activity.getLocalClassName(), "detail.ui.LiveDetailActivity")))) || (layoutParams2.height != i3 && (viewGroup.getTag() instanceof String) && TextUtils.equals("transfer_cover", (String) viewGroup.getTag()))) {
                layoutParams2.height = i3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                InterfaceC1240890iHs interfaceC1240890iHsLIZLLL = LIZLLL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preAdaptation, setBottomHeight: ");
                sb.append(i3);
                interfaceC1240890iHsLIZLLL.i("MainPage_BottomSpace", StringBuilderCache.release(sb));
            }
        }
        Worker.postWorker(new Runnable() { // from class: X.14HF
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                boolean z;
                boolean z2;
                int iLIZ;
                boolean z3;
                boolean z4;
                Activity activity2 = activity;
                int i4 = i;
                ViewGroup viewGroup2 = viewGroup;
                View view3 = view2;
                View view4 = view;
                String str3 = str;
                String str4 = str2;
                InterfaceC1978907iK interfaceC1978907iK2 = interfaceC1978907iK;
                if (activity2 != null) {
                    Display defaultDisplay = activity2.getWindowManager().getDefaultDisplay();
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    try {
                        defaultDisplay.getRealMetrics(displayMetrics);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ada1.ada5", "lam10ada4v2$", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (ToolUtils.isMiui() && C14HE.LJIJ(activity2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ToolUtils.isMiui() && Build.VERSION.SDK_INT >= 28 && !C14HE.LJIJ(activity2)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z) {
                        iLIZ = 0;
                    } else {
                        iLIZ = AdaptationScreenUtils.LIZ(activity2);
                    }
                    if (RomUtils.isSmartisan() && Build.VERSION.SDK_INT >= 28 && C14HE.LJIJJLI(activity2)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (ToolUtils.isHuaweiDevice() && Settings.Secure.getInt(activity2.getContentResolver(), "display_notch_status", 0) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    int iLJIIL = C14HE.LJIIL(activity2);
                    int statusBarHeight = ScreenUtils.getStatusBarHeight();
                    int statusBarHeight2 = StatusBarUtils.getStatusBarHeight(activity2);
                    if (statusBarHeight != statusBarHeight2) {
                        Lazy lazy = MiuiGetStatusBarKeva.LIZ;
                        if (!((Keva) lazy.getValue()).getBoolean("has_reported", false)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("statusBar1: ");
                            sb2.append(statusBarHeight);
                            sb2.append(", statusBar2: ");
                            sb2.append(statusBarHeight2);
                            sb2.append(", model: ");
                            sb2.append(Build.MODEL);
                            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
                            ((Keva) lazy.getValue()).storeBoolean("has_reported", true);
                        }
                    }
                    if ((z4 && iLJIIL > 0) || z2 || z3) {
                        iLIZ -= statusBarHeight2;
                    }
                    Worker.postMain(new Runnable(activity2, viewGroup2, view3, view4, displayMetrics, z4, iLIZ, statusBarHeight2, UnitUtils.dp2px(i4), iLJIIL, str3, str4, interfaceC1978907iK2) { // from class: X.14HA
                        public final /* synthetic */ Activity a;
                        public final /* synthetic */ ViewGroup b;
                        public final /* synthetic */ View c;
                        public final /* synthetic */ View d;
                        public final /* synthetic */ DisplayMetrics e;
                        public final /* synthetic */ int f;
                        public final /* synthetic */ int g;
                        public final /* synthetic */ int h;
                        public final /* synthetic */ InterfaceC1978907iK i;

                        {
                            this.f = iLIZ;
                            this.g = statusBarHeight2;
                            this.h = i;
                            this.i = interfaceC1978907iK2;
                        }

                        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                        java.lang.NullPointerException
                         */
                        /* JADX WARN: Removed duplicated region for block: B:40:0x00dd  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() throws android.content.res.Resources.NotFoundException {
                            /*
                                Method dump skipped, instructions count: 1076
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C14HA.run():void");
                        }
                    });
                }
            }
        });
    }
}
