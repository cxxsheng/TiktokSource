package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I9P, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I9P {
    public final C466050I9g LIZ;

    public static long LIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-799281190);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public C0I9P(C466050I9g c466050I9g) {
        this.LIZ = c466050I9g;
    }

    public final void LIZIZ(JSONObject jSONObject, C0IBU c0ibu) {
        Object obj;
        int i;
        if (c0ibu.a) {
            jSONObject.put(Scene.SCENE_SERVICE, 2);
        }
        jSONObject.put("device_platform", "android");
        boolean zBooleanValue = C442370HGe.LIZ.LIZIZ(new Object[0]).booleanValue();
        if (zBooleanValue) {
            obj = "Harmony";
        } else {
            obj = "Android";
        }
        try {
            jSONObject.put("os", obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.loa.HarmonyLoader", "dolo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (zBooleanValue) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("os_api", C0H94.LIZ("hw_sc.build.os.apiversion"));
                jSONObject2.put("os_version", C0H94.LIZ("hw_sc.build.platform.version"));
                jSONObject2.put("release_type", C0H94.LIZ("hw_sc.build.os.releasetype"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdinstall.loa.HarmonyLoader", "dolo", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            try {
                jSONObject.put("harmony", jSONObject2);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bdinstall.loa.HarmonyLoader", "dolo", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        jSONObject.put("git_hash", "b416399");
        jSONObject.put("sdk_version_code", C0I9Q.LIZ);
        jSONObject.put("sdk_target_version", 30);
        jSONObject.put("req_id", C0IB9.LIZ());
        jSONObject.put("sdk_version", "4.3.2-rc.13");
        jSONObject.put("guest_mode", this.LIZ.LJIJJ ? 1 : 0);
        jSONObject.put("sdk_flavor", "cnInner");
        C466050I9g c466050I9g = this.LIZ;
        if (C466460IAv.LIZ(c466050I9g.LIZJ, c466050I9g).getBoolean("is_migrate", false)) {
            C466050I9g c466050I9g2 = this.LIZ;
            String string = C466460IAv.LIZ(c466050I9g2.LIZJ, c466050I9g2).getString("old_did", null);
            if (TextUtils.isEmpty(string)) {
                string = "";
            }
            try {
                jSONObject.put("old_did", string);
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.bdinstall.loa.DRSpecialLoader", "dolo", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        C466050I9g c466050I9g3 = this.LIZ;
        Context context = c466050I9g3.LIZJ;
        C0I9U c0i9u = c466050I9g3.LJJIJ;
        if (c0i9u != null) {
            jSONObject.put("pre_installed_channel", ((C0I9T) c0i9u).LIZ.getChannel());
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                jSONObject.put("apk_first_install_time", LIZ(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo));
                if ((packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.flags & 1) == 1) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("is_system_app", i);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bdinstall.loa.DRSpecialLoader", "addPreInstallInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
        C0I9S c0i9s = (C0I9S) C465940I8v.LIZ(C0I9S.class, String.valueOf(this.LIZ.LIZ));
        if (c0i9s != null) {
            c0i9s.LIZJ();
        }
        C466050I9g c466050I9g4 = this.LIZ;
        C466130I9o c466130I9oLIZLLL = C466080I9j.LIZIZ().LIZLLL(c466050I9g4.LIZ);
        C466140I9p c466140I9pLIZ = C466080I9j.LIZIZ().LIZ(c466050I9g4.LIZ);
        if (c0ibu.a) {
            c466130I9oLIZLLL.LJI = 2;
            c466140I9pLIZ.LJFF = 2;
        } else if (c466050I9g4.LJIJJ) {
            c466130I9oLIZLLL.LJI = 1;
            c466140I9pLIZ.LJFF = 1;
        } else {
            c466130I9oLIZLLL.LJI = 0;
            c466140I9pLIZ.LJFF = 0;
        }
        if (c0i9s != null) {
            c466130I9oLIZLLL.LJFF = c0i9s.LIZLLL() ? 1 : 0;
            c466140I9pLIZ.LJ = c0i9s.LIZLLL() ? 1 : 0;
        }
    }
}
