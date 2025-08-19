package X;

import O.O;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.content.res.Resources;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.appdownload.impl.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.material.VideoCutDetailUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kUP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325540kUP {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static Function0<Unit> LJ;
    public static boolean LJFF;
    public static final Map<String, Boolean> LJI = new LinkedHashMap();
    public static final C1325530kUO LJII = new C1325530kUO();
    public static HashMap<String, String> LJIIIIZZ;

    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CrashlyticsWrapper.log("VideoCutDownloadManager", "cancelDownload");
        Integer numLIZJ = C1325660kUb.LIZJ(context, "com.lemon.lv");
        if (numLIZJ != null) {
            Downloader.getInstance(context).cancel(numLIZJ.intValue());
            C1325660kUb.LIZIZ("com.lemon.lv");
            LJFF = false;
        }
    }

    public static void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CrashlyticsWrapper.log("VideoCutDownloadManager", "initVideoCutDownload");
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        if (VideoCutDetailUtils.LJIIIZ(context)) {
            LJII.onAppInstalled(context, "com.lemon.lv");
            return;
        }
        DownloadInfo downloadInfoLIZLLL = C1325660kUb.LIZLLL(context, "com.lemon.lv");
        if (downloadInfoLIZLLL == null) {
            LJII.getClass();
            CrashlyticsWrapper.log("VideoCutDownloadManager", "onIdle");
            LIZJ = false;
            EventBusWrapper.post(C1325560kUR.LIZIZ(LJIIIIZZ));
            return;
        }
        int id = downloadInfoLIZLLL.getId();
        String url = downloadInfoLIZLLL.getUrl();
        if (url == null) {
            return;
        }
        Map<String, Boolean> map = LJI;
        Object obj = ((LinkedHashMap) map).get(url);
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(obj, bool)) {
            Downloader downloader = Downloader.getInstance(context);
            C1325530kUO c1325530kUO = LJII;
            downloader.addMainThreadListener(id, c1325530kUO);
            AppDownloader.getInstance().setAppDownloadEventListener(id, c1325530kUO);
            map.put(url, bool);
        }
        if (Downloader.getInstance(context).isDownloading(id)) {
            LJII.onProgress(downloadInfoLIZLLL);
            return;
        }
        if (downloadInfoLIZLLL.getDownloadProcess() == 100) {
            LJII.onSuccessed(downloadInfoLIZLLL);
            return;
        }
        if (Downloader.getInstance(context).canResume(id)) {
            LJII.onPause(downloadInfoLIZLLL);
            return;
        }
        LJII.getClass();
        CrashlyticsWrapper.log("VideoCutDownloadManager", "onIdle");
        LIZJ = false;
        EventBusWrapper.post(C1325560kUR.LIZIZ(LJIIIIZZ));
    }

    public static void LIZ(Context context, String url, HashMap map) {
        String string;
        Object systemService;
        String string2;
        ActivityManager activityManager;
        ConfigurationInfo deviceConfigurationInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            systemService = context.getSystemService("activity");
            string2 = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.ui.vid45.vid253", "actwebus1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if ((systemService instanceof ActivityManager) && (activityManager = (ActivityManager) systemService) != null && (deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo()) != null && deviceConfigurationInfo.reqGlEsVersion - 196608 >= 0) {
            Result.m1866constructorimpl(Unit.INSTANCE);
            CrashlyticsWrapper.log("VideoCutDownloadManager", O.C("action with event bus, url: ", url));
            Lazy lazy = VideoCutDetailUtils.LIZIZ;
            if (VideoCutDetailUtils.LJIIIZ(context)) {
                return;
            }
            LJIIIIZZ = map;
            DownloadInfo downloadInfoLIZLLL = C1325660kUb.LIZLLL(context, "com.lemon.lv");
            if (downloadInfoLIZLLL == null) {
                Resources resources = context.getResources();
                if (resources == null || (string = resources.getString(R.string.__res_0x7f112ed9)) == null) {
                    string = "";
                }
                String strLIZ = C19579811cH.LIZ(context);
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getSavePath(...)");
                LIZLLL(url, string, "com.lemon.lv", strLIZ);
                return;
            }
            Integer numLIZJ = C1325660kUb.LIZJ(context, "com.lemon.lv");
            if (numLIZJ == null) {
                return;
            }
            int iIntValue = numLIZJ.intValue();
            if (Downloader.getInstance(context).isDownloading(iIntValue)) {
                Downloader.getInstance(context).pause(iIntValue);
                return;
            }
            if (Downloader.getInstance(context).canResume(iIntValue)) {
                Downloader.getInstance(context).resume(iIntValue);
                return;
            }
            String url2 = downloadInfoLIZLLL.getUrl();
            Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
            String name = downloadInfoLIZLLL.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String packageName = downloadInfoLIZLLL.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            String savePath = downloadInfoLIZLLL.getSavePath();
            Intrinsics.checkNotNullExpressionValue(savePath, "getSavePath(...)");
            LIZLLL(url2, name, packageName, savePath);
            return;
        }
        Resources resources2 = context.getResources();
        if (resources2 != null) {
            string2 = resources2.getString(R.string.__res_0x7f112cec);
        }
        DmtToast.makeNeutralToast(context, string2);
    }

    public static void LIZLLL(String str, String str2, String str3, String str4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startDownload, url: ");
        sb.append(str);
        sb.append(", name: ");
        sb.append(str2);
        sb.append(", pkgName: ");
        sb.append(str3);
        sb.append(", savePath: ");
        sb.append(str4);
        CrashlyticsWrapper.log("VideoCutDownloadManager", StringBuilderCache.release(sb));
        C1325660kUb.LJII(str, "com.lemon.lv");
        AbstractC19578111c0 abstractC19578111c0With = AppDownloadServiceDelegate.LJIIL().with(str);
        C1325530kUO c1325530kUO = LJII;
        abstractC19578111c0With.LJJJJI = c1325530kUO;
        abstractC19578111c0With.LIZJ = str2;
        abstractC19578111c0With.LJIIZILJ = str3;
        abstractC19578111c0With.LJJJJL = false;
        abstractC19578111c0With.LJIILJJIL = true;
        abstractC19578111c0With.LJFF = str4;
        abstractC19578111c0With.LJIILL = "application/vnd.android.package-archive";
        abstractC19578111c0With.autoRemoveListener(true);
        abstractC19578111c0With.retryCount(3);
        abstractC19578111c0With.mainThreadListener(c1325530kUO);
        C1325660kUb.LIZ(abstractC19578111c0With, "com.lemon.lv");
        abstractC19578111c0With.download();
        LJI.put(str, Boolean.TRUE);
        LJFF = true;
    }
}
