package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0prM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531970prM {
    public static final /* synthetic */ int LIZ = 0;

    static {
        ToolUtils.isMiui();
    }

    public static String LIZIZ() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null) {
            numValueOf = Integer.valueOf(iHostContextDepend.getAppId());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZLLL(String str) {
        if (!StringUtils.isEmpty(str)) {
            if (str == null) {
                Intrinsics.throwNpe();
            }
            if (StringsKt__StringsJVMKt.startsWith(str, "http://", true) || StringsKt__StringsJVMKt.startsWith(str, "https://", true)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJ(String str) {
        if (!Intrinsics.areEqual("sslocal", str) && !Intrinsics.areEqual("localsdk", str)) {
            return false;
        }
        return true;
    }

    public static String LJI(String str) {
        String strReplace$default = str;
        if (StringUtils.isEmpty(strReplace$default)) {
            return strReplace$default;
        }
        try {
            Uri uri = Uri.parse(strReplace$default);
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            String scheme = uri.getScheme();
            String strLIZIZ = LIZIZ();
            if (LJ(scheme)) {
                if (scheme == null) {
                    scheme = "";
                }
                strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, scheme, strLIZIZ, false, 4, (Object) null);
                return strReplace$default;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ut.RifleWebViewUtils", "trcon1sch", "java/lang/Exception", ProfileManager.VERSION);
        }
        return strReplace$default;
    }

    public static boolean LIZJ(String str, String str2, List list) {
        boolean zStartsWith$default;
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            if (str2 == null) {
                Uri uri = Uri.parse(str);
                Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(uri)");
                str2 = uri.getScheme();
            }
            if (TextUtils.equals(str2, "sslocal")) {
                return true;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (str != null && str2 != null && str3 != null) {
                    if (!StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
                        zStartsWith$default = TextUtils.equals(str2, str3);
                    } else {
                        zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(str, str3, false, 2, null);
                    }
                    if (zStartsWith$default) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean LJFF(Context context, String str, boolean z) {
        PackageManager packageManager;
        ResolveInfo resolveInfoResolveActivity;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (z && LIZLLL(str)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            intent.addCategory("android.intent.category.BROWSABLE");
            if (context != null && (packageManager = context.getPackageManager()) != null && (resolveInfoResolveActivity = packageManager.resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)) != null) {
                ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                intent.setClassName(activityInfo.packageName, activityInfo.name);
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                return true;
            }
        }
        try {
            Intent intent2 = new Intent();
            intent2.setData(Uri.parse(str));
            intent2.setAction("android.intent.action.VIEW");
            if (!(context instanceof Activity)) {
                intent2.addFlags(268435456);
            }
            if (context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ut.RifleWebViewUtils", "stwebro2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static JSONObject LIZ(long j, String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("label", "browser");
            jSONObject2.put("pageUrl", str2);
            if (!TextUtils.isEmpty(str3)) {
                jSONObject2.put("referer_url", str3);
            }
            if (!TextUtils.isEmpty(str3) && (!Intrinsics.areEqual(str3, str4))) {
                jSONObject2.put("init_url", str4);
            }
            jSONObject2.put("ad_id", j);
            if (!TextUtils.isEmpty(str)) {
                jSONObject2.put("log_extra", str);
            }
            if (j <= 0) {
                jSONObject2.put("in_white_list", 1);
            }
            jSONObject.put("ext_json", jSONObject2);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ut.RifleWebViewUtils", "gewevdowed", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
