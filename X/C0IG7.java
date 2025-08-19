package X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.tencent.open.TDialog;
import com.tencent.open.b.c;
import java.util.HashMap;

/* renamed from: X.0IG7, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IG7 {
    public static C0IG7 LIZIZ;
    public static boolean LIZJ;
    public final C0IG4 LIZ;

    public final String LIZLLL() {
        String str = this.LIZ.LIZIZ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAppId() appid =");
        sb.append(str);
        C0IFT.LJFF("openSDK_LOG.Tencent", StringBuilderCache.release(sb));
        C0IG8.LIZ().LIZIZ("getAppId", "", str);
        return str;
    }

    public final void LJFF() {
        C0IFT.LJFF("openSDK_LOG.Tencent", "logout()");
        LIZ("logout", new Object[0]);
        C0IG9 c0ig9 = this.LIZ.LIZIZ;
        c0ig9.LIZIZ = null;
        c0ig9.LIZLLL = 0L;
        c0ig9.LIZLLL = System.currentTimeMillis() + (Long.parseLong("0") * 1000);
        this.LIZ.LIZIZ.LJIIIIZZ(null);
        String str = this.LIZ.LIZIZ.LIZ;
        SharedPreferences.Editor editorEdit = C0IG9.LIZ().edit();
        editorEdit.remove(C0IG9.LJFF(str));
        editorEdit.remove(C0IG9.LJFF(str));
        editorEdit.remove(C0IG9.LJ(str));
        editorEdit.apply();
        C0IFT.LJFF("QQToken", "removeSession sucess");
    }

    public static void LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setIsPermissionGranted, isPermissionGranted: ");
        sb.append(true);
        C0IFT.LJFF("openSDK_LOG.Tencent", StringBuilderCache.release(sb));
        C0IGI c0igi = C0IGT.LIZ;
        Context context = C0IFY.LIZ;
        Context context2 = null;
        if (context == null) {
            context = null;
        }
        c0igi.LIZ(context);
        String str = c0igi.LIZIZ;
        if (str == null || str.isEmpty()) {
            str = Build.MODEL;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setIsPermissionGranted, isPermissionGranted: ");
        sb2.append(true);
        sb2.append(", model = ");
        sb2.append(str);
        C0IFT.LJFF("openSDK_LOG.Tencent", StringBuilderCache.release(sb2));
        if (str == null || str.trim().isEmpty()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setIsPermissionGranted error! model= [");
            sb3.append(str);
            sb3.append("]");
            C0IFT.LIZJ("openSDK_LOG.Tencent", StringBuilderCache.release(sb3));
            str = "unknown";
        }
        LIZJ = true;
        Context context3 = C0IFY.LIZ;
        if (context3 != null) {
            context2 = context3;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("setBuildModel, model = ");
        sb4.append(str);
        C0IFT.LJFF("openSDK_LOG.DeviceInfoUtils", StringBuilderCache.release(sb4));
        if (str.trim().isEmpty()) {
            c0igi.LIZIZ = "";
            if (context2 != null) {
                KevaSpAopHook.getSharedPreferences(context2, "device_info_file", 4).edit().remove("build_model").commit();
                return;
            }
            return;
        }
        String str2 = c0igi.LIZIZ;
        if (str2 != null && str2.equals(str)) {
            C0IFT.LJFF("openSDK_LOG.DeviceInfoUtils", "setBuildModel, needn't update sp.");
            return;
        }
        c0igi.LIZIZ = str;
        if (context2 == null) {
            return;
        }
        KevaSpAopHook.getSharedPreferences(context2, "device_info_file", 4).edit().putString("build_model", c0igi.LIZIZ).commit();
        C0IFT.LJFF("openSDK_LOG.DeviceInfoUtils", "setBuildModel, update sp.");
    }

    public static synchronized String LJ(String str) {
        LIZ("getAuthorities", "appid", str);
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            C0IFT.LJFF("openSDK_LOG.Tencent", "TextUtils.isEmpty(appId)");
            return null;
        }
        C0IG7 c0ig7 = LIZIZ;
        if (c0ig7 == null) {
            C0IFT.LJFF("openSDK_LOG.Tencent", "sInstance == null");
            return null;
        }
        if (str.equals(c0ig7.LIZLLL())) {
            LIZIZ.getClass();
        } else {
            str2 = "";
        }
        return str2;
    }

    public static void LIZ(String str, Object... objArr) {
        String string;
        if (objArr.length == 0 || objArr.length % 2 != 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            int length = objArr.length;
            for (int i = 0; i < length; i += 2) {
                if (i > 0) {
                    sb.append('|');
                }
                sb.append(objArr[i]);
                sb.append(':');
                sb.append(objArr[i + 1]);
            }
            string = sb.toString();
        }
        C0IG8.LIZ().LIZIZ(str, string, "");
    }

    public static boolean LIZIZ(Context context, String str) {
        try {
            context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.tencent.tauth.AuthActivity"), 128);
        } catch (PackageManager.NameNotFoundException unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("没有在AndroidManifest.xml中检测到com.tencent.tauth.AuthActivity,请加上com.tencent.tauth.AuthActivity,并配置<data android:scheme=\"tencent");
            sb.append(str);
            sb.append("\" />,详细信息请查看官网文档.");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("\n配置示例如下: \n<activity\n     android:name=\"com.tencent.tauth.AuthActivity\"\n     android:noHistory=\"true\"\n     android:launchMode=\"singleTask\">\n<intent-filter>\n    <action android:name=\"android.intent.action.VIEW\" />\n    <category android:name=\"android.intent.category.DEFAULT\" />\n    <category android:name=\"android.intent.category.BROWSABLE\" />\n    <data android:scheme=\"tencent");
            sb2.append(str);
            sb2.append("\" />\n</intent-filter>\n</activity>");
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("AndroidManifest.xml 没有检测到com.tencent.tauth.AuthActivity");
            sb3.append(strRelease2);
            C0IFT.LIZJ("openSDK_LOG.Tencent", StringBuilderCache.release(sb3));
            return false;
        } catch (Throwable th) {
            C0IFT.LIZLLL("openSDK_LOG.Tencent", "checkManifestConfig exception", th);
        }
        try {
            context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.tencent.connect.common.AssistActivity"), 128);
            return true;
        } catch (PackageManager.NameNotFoundException unused2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("没有在AndroidManifest.xml中检测到com.tencent.connect.common.AssistActivity,请加上com.tencent.connect.common.AssistActivity,详细信息请查看官网文档.");
            sb4.append("\n配置示例如下: \n<activity\n     android:name=\"com.tencent.connect.common.AssistActivity\"\n     android:screenOrientation=\"behind\"\n     android:theme=\"@android:style/Theme.Translucent.NoTitleBar\"\n     android:configChanges=\"orientation|keyboardHidden\">\n</activity>");
            String strRelease3 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("AndroidManifest.xml 没有检测到com.tencent.connect.common.AssistActivity\n");
            sb5.append(strRelease3);
            C0IFT.LIZJ("openSDK_LOG.Tencent", StringBuilderCache.release(sb5));
            return false;
        } catch (Throwable th2) {
            C0IFT.LIZLLL("openSDK_LOG.Tencent", "checkManifestConfig exception", th2);
            return true;
        }
    }

    public static synchronized C0IG7 LIZJ(Context context, String str) {
        C0IFY.LIZ = context.getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createInstance()  -- start, appId = ");
        sb.append(str);
        C0IFT.LJFF("openSDK_LOG.Tencent", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            C0IFT.LIZJ("openSDK_LOG.Tencent", "appId should not be empty!");
            return null;
        }
        C0IG7 c0ig7 = LIZIZ;
        if (c0ig7 == null) {
            LIZIZ = new C0IG7(str, context);
        } else if (!str.equals(c0ig7.LIZLLL())) {
            LIZIZ.LJFF();
            LIZIZ = new C0IG7(str, context);
        }
        if (!LIZIZ(context, str)) {
            return null;
        }
        LIZ("createInstance", "appid", str);
        C0IG0 c0ig0LIZIZ = C0IG0.LIZIZ(context, str);
        C0IGC c0igcLIZ = C0IGC.LIZ();
        c0igcLIZ.LIZ = c0ig0LIZIZ;
        c0igcLIZ.LIZLLL();
        C0IFT.LJFF("openSDK_LOG.Tencent", "createInstance()  -- end");
        return LIZIZ;
    }

    public C0IG7(String str, Context context) {
        boolean z;
        String str2;
        C0IFY.LIZ = context.getApplicationContext();
        C0IFT.LJFF("openSDK_LOG.QQAuth", "QQAuth -- createInstance() --start");
        C0IG4 c0ig4 = new C0IG4(str, context);
        C0IFT.LJFF("openSDK_LOG.QQAuth", "QQAuth -- createInstance()  --end");
        this.LIZ = c0ig4;
        C0IG8 c0ig8LIZ = C0IG8.LIZ();
        c0ig8LIZ.getClass();
        C0IFT.LJFF("AttaReporter", "init");
        c0ig8LIZ.LIZ = str;
        c0ig8LIZ.LIZIZ = C467730IFs.LIZLLL(context);
        C467600IFf.LJIILIIL(context, C0IFY.LIZ());
        c0ig8LIZ.LIZLLL = C467600IFf.LIZ;
        c0ig8LIZ.LJ = C0IFY.LIZ();
        C467730IFs.LJIIIZ();
        if (C467730IFs.LJIIJ(context, "com.tencent.mobileqq") != null) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isQQInstalled ");
        sb.append(z);
        C0IFT.LJFF("openSDK_LOG.SystemUtils", StringBuilderCache.release(sb));
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c0ig8LIZ.LJFF = str2;
        C467600IFf.LJIILIIL(context, "com.tencent.mobileqq");
        c0ig8LIZ.LJI = C467600IFf.LIZIZ;
        while (!c0ig8LIZ.LJIIIIZZ.isEmpty()) {
            c cVar = (c) c0ig8LIZ.LJIIIIZZ.remove(0);
            cVar.a.put("appid", c0ig8LIZ.LIZ);
            cVar.a.put("app_name", c0ig8LIZ.LIZIZ);
            cVar.a.put("app_ver", c0ig8LIZ.LIZLLL);
            cVar.a.put("pkg_name", c0ig8LIZ.LJ);
            cVar.a.put("qq_install", c0ig8LIZ.LJFF);
            cVar.a.put("qq_ver", c0ig8LIZ.LJI);
            cVar.a.put("openid", c0ig8LIZ.LIZJ);
            HashMap<String, String> map = cVar.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(cVar.a.get("time"));
            sb2.append("_");
            sb2.append(c0ig8LIZ.LIZ);
            sb2.append("_");
            sb2.append(c0ig8LIZ.LIZJ);
            map.put("time_appid_openid", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fixDirtyData--------------------------");
            sb3.append(cVar);
            C0IFT.LJFF("AttaReporter", StringBuilderCache.release(sb3));
            c0ig8LIZ.LJII.add(cVar);
        }
        Context context2 = C0IFY.LIZ;
        if (context2 != null) {
            context2.deleteDatabase("sdk_report.db");
        }
        C0IGT.LIZ.LIZ(context);
    }

    public final int LJII(Activity activity, String str, String str2, String str3) {
        boolean z;
        C0IFT.LJFF("openSDK_LOG.Tencent", "startMiniApp()");
        LIZ("startMiniApp", "miniAppId", str, "miniAppPath", str2, "miniAppVersion", str3);
        C0IFT.LJFF("openSDK_LOG.Tencent", "getQQToken()");
        LIZ("getQQToken", new Object[0]);
        C0IGN c0ign = new C0IGN(this.LIZ.LIZIZ);
        if (C0IGJ.LIZ("openSDK_LOG.MiniApp", null)) {
            return -5;
        }
        if (activity == null) {
            C0IFT.LJFF("openSDK_LOG.MiniApp", "Result is MINIAPP_CONTEXT_NULL : -6");
            return -6;
        }
        if (TextUtils.isEmpty(str)) {
            C0IFT.LJFF("openSDK_LOG.MiniApp", "Result is MINIAPP_ID_EMPTY : -1");
            return -1;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                C0IFT.LJFF("openSDK_LOG.MiniApp", "Result is MINIAPP_ID_NOT_DIGIT : -4");
                return -4;
            }
        }
        if (str2 == null) {
            str2 = "";
        }
        if (!C0IGN.LJFF.contains(str3)) {
            C0IFT.LJFF("openSDK_LOG.MiniApp", "Result is MINIAPP_VERSION_WRONG : -7");
            return -7;
        }
        if (C467730IFs.LJIIIIZZ(activity, "8.1.8") >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setPackage("com.tencent.mobileqq");
            intent.setData(Uri.parse(String.format("mqqapi://connect_miniapp/launch?app_type=%1$s&mini_app_id=%2$s&version=1&src_type=app&app_name=%3$s&app_id=%4$s&src_id=%5$s&mini_app_path=%6$s&mini_app_type=%7$s&open_id=%8$s", "mini_program_or_game", str, C467600IFf.LJJIIJ(C467730IFs.LIZLLL(activity)), C467600IFf.LJJIIJ(c0ign.LIZ.LIZ), "21", C467600IFf.LJJIIJ(str2), C467600IFf.LJJIIJ(str3), C467600IFf.LJJIIJ(c0ign.LIZ.LIZJ))));
            intent.putExtra("pkg_name", activity.getPackageName());
            try {
                try {
                    AppJumpProxy.startActivity(activity, intent, (Cert) TokenCert.with("bpea-auto_create_com_tencent_open_miniapp_MiniApp_startMiniApp_android_app_Activity_startActivity"));
                    C0IFT.LJFF("openSDK_LOG.MiniApp", "Result is MINIAPP_SUCCESS : 0");
                    return 0;
                } catch (ActivityNotFoundException unused) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new TDialog(activity, "", c0ign.LJFF(), null, c0ign.LIZ));
                    C0IFT.LJFF("openSDK_LOG.MiniApp", "QQ is not installed, Result is MINIAPP_SHOULD_DOWNLOAD : -2");
                    return -2;
                }
            } catch (RuntimeException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Show download dialog exception:");
                sb.append(e.getMessage());
                C0IFT.LIZJ("openSDK_LOG.MiniApp", StringBuilderCache.release(sb));
                C0IFT.LJFF("openSDK_LOG.MiniApp", "QQ is not installed, Result is MINIAPP_SHOULD_DOWNLOAD : -2");
                return -2;
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new TDialog(activity, "", c0ign.LJFF(), null, c0ign.LIZ));
        } catch (RuntimeException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Show download dialog exception:");
            sb2.append(e2.getMessage());
            C0IFT.LIZJ("openSDK_LOG.MiniApp", StringBuilderCache.release(sb2));
        }
        C0IFT.LJFF("openSDK_LOG.MiniApp", "Result is MINIAPP_SHOULD_DOWNLOAD : -2");
        return -2;
    }
}
