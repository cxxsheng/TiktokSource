package X;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0g0B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153040g0B {
    public static boolean LIZIZ(Uri uri) {
        if (uri == null) {
            return false;
        }
        if (!"https".equals(uri.getScheme()) && !"http".equals(uri.getScheme())) {
            return false;
        }
        return true;
    }

    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Uri uri = Uri.parse(str);
        if (LIZIZ(uri)) {
            return str;
        }
        String queryParameter = uri.getQueryParameter("url");
        if (TextUtils.isEmpty(queryParameter)) {
            return "";
        }
        return Uri.decode(queryParameter);
    }

    public static boolean LIZJ(ArrayList<String> arrayList) {
        Activity topActivity;
        String currentLuckyCatUrl;
        if (arrayList == null || arrayList.isEmpty() || (topActivity = LifecycleSDK.getTopActivity()) == null) {
            return false;
        }
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (luckyDogApiConfigManager.isMainActivity(topActivity)) {
            return luckyDogApiConfigManager.isTaskTabSelected();
        }
        LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
        luckyDogSDKConfigManager.getClass();
        Activity topActivity2 = LifecycleSDK.getTopActivity();
        ILuckyDogAdapterCatConfig iLuckyDogAdapterCatConfig = luckyDogSDKConfigManager.LIZLLL;
        if (iLuckyDogAdapterCatConfig != null) {
            currentLuckyCatUrl = iLuckyDogAdapterCatConfig.getCurrentLuckyCatUrl(topActivity2);
        } else {
            currentLuckyCatUrl = "";
        }
        if (!TextUtils.isEmpty(currentLuckyCatUrl)) {
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!TextUtils.isEmpty(currentLuckyCatUrl)) {
                    String strLIZ = LIZ(currentLuckyCatUrl);
                    if (TextUtils.isEmpty(strLIZ)) {
                        continue;
                    } else {
                        String strLIZ2 = LIZ(next);
                        if (TextUtils.isEmpty(strLIZ2)) {
                            continue;
                        } else {
                            String path = Uri.parse(strLIZ2).getPath();
                            if (!TextUtils.isEmpty(path) && path.equals(Uri.parse(strLIZ).getPath())) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean LIZLLL(ArrayList<String> arrayList) {
        String currentLuckyCatUrl;
        if (arrayList != null && !arrayList.isEmpty()) {
            Activity topActivity = LifecycleSDK.getTopActivity();
            if (topActivity == null) {
                LuckyDogLogger.i("SchemaUtil", "activity is null");
                return false;
            }
            LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
            if (luckyDogApiConfigManager.isMainActivity(topActivity)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isTaskTabSelected = ");
                sb.append(luckyDogApiConfigManager.isTaskTabSelected());
                LuckyDogLogger.i("SchemaUtil", StringBuilderCache.release(sb));
                return luckyDogApiConfigManager.isTaskTabSelected();
            }
            LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
            luckyDogSDKConfigManager.getClass();
            Activity topActivity2 = LifecycleSDK.getTopActivity();
            ILuckyDogAdapterCatConfig iLuckyDogAdapterCatConfig = luckyDogSDKConfigManager.LIZLLL;
            if (iLuckyDogAdapterCatConfig != null) {
                currentLuckyCatUrl = iLuckyDogAdapterCatConfig.getCurrentLuckyCatUrl(topActivity2);
            } else {
                currentLuckyCatUrl = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("curl = ");
            sb2.append(currentLuckyCatUrl);
            LuckyDogLogger.i("SchemaUtil", StringBuilderCache.release(sb2));
            if (!TextUtils.isEmpty(currentLuckyCatUrl)) {
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("mainUrl = ");
                    sb3.append(next);
                    LuckyDogLogger.i("SchemaUtil", StringBuilderCache.release(sb3));
                    if (!TextUtils.isEmpty(currentLuckyCatUrl) && !TextUtils.isEmpty(next)) {
                        try {
                            String path = Uri.parse(currentLuckyCatUrl).getPath();
                            String path2 = Uri.parse(next).getPath();
                            LuckyDogLogger.i("SchemaUtil", "curPath = " + path + ", mainPath = " + path2);
                            if (!TextUtils.isEmpty(path) && !TextUtils.isEmpty(path2) && path.equalsIgnoreCase(path2)) {
                                return true;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.ut.sch25", "isMainPath", "java/lang/Exception", ProfileManager.VERSION);
                            LuckyDogLogger.i("SchemaUtil", "error = " + e.getMessage());
                        }
                    }
                }
            }
            return false;
        }
        LuckyDogLogger.i("SchemaUtil", "mainPageUrlList is null or size = 0");
        return false;
    }
}
