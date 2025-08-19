package X;

import android.app.Activity;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.praisedialoglib.googleplay.IGooglePlayDepend;
import com.bytedance.praisedialoglib.googleplay.IGooglePlayPraiseCallback;
import com.bytedance.praisedialoglib.manager.DependManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Hy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462490Hy8 {
    public static C462490Hy8 LJIIIIZZ;
    public final TransmitHandler LIZ;
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public String LJ = "";
    public ArrayList<String> LJFF;
    public ArrayList<String> LJI;
    public ArrayList<String> LJII;

    public static List LIZIZ(PackageManager packageManager, Intent intent) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        Object[] objArr = {intent, Integer.valueOf(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(719483897);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
    }

    public static void LJFF() {
        C462510HyA c462510HyA = C462600HyJ.LIZ;
        Application application = C462610HyK.LIZ.LIZ;
        InterfaceC462550HyE interfaceC462550HyE = c462510HyA.LIZ;
        if (interfaceC462550HyE != null) {
            interfaceC462550HyE.LIZ(application);
        }
    }

    public static Uri LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("market://details?id=");
        sb.append(C462600HyJ.LIZ.LIZJ());
        return Uri.parse(StringBuilderCache.release(sb));
    }

    public static C462490Hy8 LIZLLL() {
        C462490Hy8 c462490Hy8 = LJIIIIZZ;
        if (c462490Hy8 != null) {
            return c462490Hy8;
        }
        synchronized (C462490Hy8.class) {
            if (LJIIIIZZ == null) {
                LJIIIIZZ = new C462490Hy8();
            }
        }
        return LJIIIIZZ;
    }

    public C462490Hy8() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PraiseDialogManager_<init>_mHandler");
        this.LIZ = transmitHandler;
        ArrayList<String> arrayList = new ArrayList<>();
        this.LJFF = arrayList;
        arrayList.add("com.oppo.market");
        this.LJFF.add("com.meizu.mstore");
        this.LJFF.add("com.tencent.android.qqdownloader");
        this.LJFF.add("com.qihoo.appstore");
        this.LJFF.add("com.baidu.appsearch");
        this.LJFF.add("com.sogou.androidtool");
        ArrayList<String> arrayList2 = new ArrayList<>();
        this.LJI = arrayList2;
        arrayList2.add("com.huawei.appmarket");
        ArrayList<String> arrayList3 = new ArrayList<>();
        this.LJII = arrayList3;
        arrayList3.add("com.wandoujia.phoenix2");
    }

    public static void LJII(Activity activity) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(LIZJ());
        intent.setPackage("com.android.vending");
        intent.addFlags(268435456);
        C462600HyJ.LIZ.LJ(activity, intent);
        C462540HyD.onMarketEvent("com.android.vending");
    }

    public final void LJI(boolean z) {
        CharSequence charSequence;
        Intent intent;
        boolean zLJIIIIZZ;
        long longVersionCode;
        InterfaceC462550HyE interfaceC462550HyE;
        if (RunnableC462530HyC.b) {
            return;
        }
        Application application = C462610HyK.LIZ.LIZ;
        if (TextUtils.isEmpty(this.LIZJ) && (interfaceC462550HyE = C462600HyJ.LIZ.LIZ) != null) {
            interfaceC462550HyE.LIZLLL();
        }
        if (!TextUtils.isEmpty(this.LIZJ) && this.LIZJ.equalsIgnoreCase("com.sec.android.app.samsungapps")) {
            StringBuilder sb = new StringBuilder("samsungapps://ProductDetail/");
            C462510HyA c462510HyA = C462600HyJ.LIZ;
            sb.append(c462510HyA.LIZJ());
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
            intent2.setPackage("com.sec.android.app.samsungapps");
            intent2.addFlags(268435456);
            try {
                c462510HyA.LJ(application, intent2);
                C462540HyD.onMarketEvent(this.LIZJ);
                return;
            } catch (ActivityNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.praisedialoglib.man.PraiseDialogManager", "checkIfNeedJumpSamsungAppMarket", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (!TextUtils.isEmpty(this.LIZJ) && this.LIZJ.equalsIgnoreCase("com.bbk.appstore")) {
            Uri uriLIZJ = LIZJ();
            if (application != null) {
                try {
                    PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(application.getPackageManager(), "com.bbk.appstore", 0);
                    int i = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
                    if (Build.VERSION.SDK_INT >= 28) {
                        longVersionCode = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode();
                    } else {
                        longVersionCode = 0;
                    }
                    if (i >= 5020 || ((int) longVersionCode) >= 5020) {
                        uriLIZJ = Uri.parse("market://details?id=" + C462600HyJ.LIZ.LIZJ() + "&th_name=need_comment");
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.praisedialoglib.ut.PraiseDialogSdkUtils", "isvivomar3vemat", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            Intent intent3 = new Intent("android.intent.action.VIEW", uriLIZJ);
            intent3.setFlags(268435456);
            intent3.setPackage("com.bbk.appstore");
            try {
                C462600HyJ.LIZ.LJ(application, intent3);
                C462540HyD.onMarketEvent(this.LIZJ);
                return;
            } catch (ActivityNotFoundException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.praisedialoglib.man.PraiseDialogManager", "checkIfNeedJumpVivoAppMarket", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        if (!TextUtils.isEmpty(this.LIZJ) && this.LIZJ.equalsIgnoreCase("com.hihonor.appmarket")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("honormarket://details?id=");
            C462510HyA c462510HyA2 = C462600HyJ.LIZ;
            sb2.append(c462510HyA2.LIZJ());
            Intent intent4 = new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb2)));
            intent4.setFlags(268435456);
            intent4.setPackage("com.hihonor.appmarket");
            try {
                c462510HyA2.LJ(application, intent4);
                C462540HyD.onMarketEvent(this.LIZJ);
                return;
            } catch (ActivityNotFoundException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.praisedialoglib.man.PraiseDialogManager", "checkIfNeedJumpNewHonorAppMarket", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
        }
        if (!z && !TextUtils.isEmpty(this.LIZJ) && this.LIZJ.equalsIgnoreCase("com.xiaomi.market")) {
            RunnableC462530HyC.b = true;
            C462510HyA c462510HyA3 = C462600HyJ.LIZ;
            RunnableC462530HyC runnableC462530HyC = new RunnableC462530HyC(new C462560HyF(this, application));
            c462510HyA3.getClass();
            C436180Gwn.LIZ.submit(runnableC462530HyC);
            return;
        }
        C462510HyA c462510HyA4 = C462600HyJ.LIZ;
        Activity activityLIZLLL = c462510HyA4.LIZLLL();
        if (!TextUtils.isEmpty(this.LIZJ) && (this.LIZJ.equalsIgnoreCase("com.oppo.market") || this.LIZJ.equalsIgnoreCase("com.heytap.market"))) {
            Activity activityLIZLLL2 = c462510HyA4.LIZLLL();
            try {
                if (activityLIZLLL2 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("oaps://mk/developer/comment?pkg=");
                    sb3.append(c462510HyA4.LIZJ());
                    String strRelease = StringBuilderCache.release(sb3);
                    if (LJ(activityLIZLLL2, "com.heytap.market") > 84000) {
                        zLJIIIIZZ = LJIIIIZZ(activityLIZLLL2, Uri.parse(strRelease), "com.heytap.market");
                    } else if (LJ(activityLIZLLL2, "com.oppo.market") > 84000) {
                        zLJIIIIZZ = LJIIIIZZ(activityLIZLLL2, Uri.parse(strRelease), "com.oppo.market");
                    }
                    if (!zLJIIIIZZ) {
                    }
                    C462540HyD.onMarketEvent(this.LIZJ);
                    return;
                }
                c462510HyA4.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activityLIZLLL, intent, 100);
                C462540HyD.onMarketEvent(this.LIZJ);
                return;
            } catch (ActivityNotFoundException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.praisedialoglib.man.PraiseDialogManager", "checkIfNeedJumpOppoAppMarket", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            }
            intent = new Intent("android.intent.action.VIEW", LIZJ());
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setPackage(this.LIZJ);
        }
        C462510HyA c462510HyA5 = C462600HyJ.LIZ;
        final Activity activityLIZLLL3 = c462510HyA5.LIZLLL();
        if (!TextUtils.isEmpty(this.LIZJ) && this.LIZJ.equalsIgnoreCase("com.android.vending") && C0H7D.LIZ(activityLIZLLL3, "com.android.vending") && C0H7D.LIZ(activityLIZLLL3, "com.google.android.gms")) {
            IGooglePlayDepend googlePlayDepend = DependManager.getGooglePlayDepend();
            if (googlePlayDepend != null) {
                googlePlayDepend.showInAppPraiseDialogForGp(activityLIZLLL3, new IGooglePlayPraiseCallback() { // from class: X.0HyH
                    @Override // com.bytedance.praisedialoglib.googleplay.IGooglePlayPraiseCallback
                    public final void statusCallback(boolean z2) {
                        if (!z2) {
                            C462490Hy8 c462490Hy8 = this.LIZIZ;
                            Activity activity = activityLIZLLL3;
                            c462490Hy8.getClass();
                            C462490Hy8.LJII(activity);
                        }
                    }
                });
            } else {
                LJII(activityLIZLLL3);
            }
            C462540HyD.onMarketEvent(this.LIZJ);
            return;
        }
        Activity activityLIZLLL4 = c462510HyA5.LIZLLL();
        if (!TextUtils.isEmpty(this.LIZJ) && this.LIZJ.equalsIgnoreCase("com.huawei.appmarket")) {
            InterfaceC462550HyE interfaceC462550HyE2 = c462510HyA5.LIZ;
            String str = "C101026329";
            if (interfaceC462550HyE2 != null) {
                interfaceC462550HyE2.LIZIZ();
                charSequence = "C101026329";
            } else {
                charSequence = null;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                StringBuilder sb4 = new StringBuilder("hiapplink://com.huawei.appmarket?appId=");
                InterfaceC462550HyE interfaceC462550HyE3 = c462510HyA5.LIZ;
                if (interfaceC462550HyE3 != null) {
                    interfaceC462550HyE3.LIZIZ();
                } else {
                    str = null;
                }
                sb4.append(str);
                sb4.append("&channelId=share&callType=SHARE");
                Intent intent5 = new Intent("android.intent.action.VIEW", Uri.parse(sb4.toString()));
                intent5.setFlags(268435456);
                intent5.addCategory("android.intent.category.BROWSABLE");
                intent5.setPackage("com.huawei.appmarket");
                try {
                    c462510HyA5.LJ(activityLIZLLL4, intent5);
                    if (this.LIZLLL == 1 && !TextUtils.isEmpty(this.LJ)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(application, this.LJ, 1));
                    }
                    C462540HyD.onMarketEvent(this.LIZJ);
                    return;
                } catch (ActivityNotFoundException e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.praisedialoglib.man.PraiseDialogManager", "checkIfNeedJumpHuaweiAppMarket", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                    e6.getLocalizedMessage();
                }
            }
        }
        Intent intent6 = new Intent("android.intent.action.VIEW");
        intent6.setData(LIZJ());
        if (!TextUtils.isEmpty(this.LIZJ)) {
            intent6.setPackage(this.LIZJ);
        }
        if (!LIZ(application, intent6)) {
            if (TextUtils.isEmpty(this.LIZJ)) {
                LJFF();
                return;
            }
            intent6.setPackage(null);
            if (!LIZ(application, intent6)) {
                LJFF();
                return;
            }
        }
        if (this.LIZLLL == 1 && !TextUtils.isEmpty(this.LJ)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(application, this.LJ, 1));
        }
        intent6.addFlags(268435456);
        C462600HyJ.LIZ.LJ(application, intent6);
        C462540HyD.onMarketEvent(this.LIZJ);
    }

    public static boolean LIZ(Context context, Intent intent) {
        try {
            List listLIZIZ = LIZIZ(context.getPackageManager(), intent);
            if (listLIZIZ == null) {
                return false;
            }
            if (listLIZIZ.size() <= 0) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.praisedialoglib.man.PraiseDialogManager", "canResolveIntent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static long LJ(Activity activity, String str) {
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(activity.getPackageManager(), str, 128);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode();
                }
                return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
            }
            return -1L;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.praisedialoglib.man.PraiseDialogManager", "gvecod", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return -1L;
        }
    }

    public static boolean LJIIIIZZ(Activity activity, Uri uri, String str) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setPackage(str);
            intent.setData(uri);
            C462600HyJ.LIZ.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 100);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.praisedialoglib.man.PraiseDialogManager", "showOppoPraiseDialog", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
