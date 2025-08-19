package X;

import O.O;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.tencent.connect.common.AssistActivity;
import com.tencent.open.utils.HttpUtils;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0IFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC467790IFy {
    public static String LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static boolean LJ;
    public final C0IG9 LIZ;

    public final String LJFF() {
        Bundle bundleLIZIZ = LIZIZ();
        if (!TextUtils.isEmpty("")) {
            bundleLIZIZ.putString("need_version", "");
        }
        return O.C("https://openmobile.qq.com/oauth2.0/m_jump_by_version?", HttpUtils.LIZJ(bundleLIZIZ));
    }

    public final Bundle LIZIZ() {
        Bundle bundle = new Bundle();
        bundle.putString("format", "json");
        bundle.putString("status_os", Build.VERSION.RELEASE);
        bundle.putString("status_machine", C467600IFf.LJJIIJ(C0IGT.LIZ.LIZIZ));
        bundle.putString("status_version", Build.VERSION.SDK);
        bundle.putString("sdkv", "3.5.15.lite");
        bundle.putString("sdkp", "a");
        C0IG9 c0ig9 = this.LIZ;
        if (c0ig9 != null && c0ig9.LJII()) {
            bundle.putString("access_token", this.LIZ.LIZIZ);
            bundle.putString("oauth_consumer_key", this.LIZ.LIZ);
            bundle.putString("openid", this.LIZ.LIZJ);
        }
        Context context = C0IFY.LIZ;
        if (context == null) {
            context = null;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "pfStore", 0);
        if (LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("desktop_m_qq-");
            sb.append(LIZJ);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append("android");
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(LIZIZ);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(LIZLLL);
            bundle.putString("pf", StringBuilderCache.release(sb));
            return bundle;
        }
        bundle.putString("pf", sharedPreferences.getString("pf", "openmobile_android"));
        return bundle;
    }

    public AbstractC467790IFy(C0IG9 c0ig9) {
        this.LIZ = c0ig9;
    }

    public static Intent LIZ(int i, Activity activity, Intent intent) {
        Intent intent2 = new Intent(activity.getApplicationContext(), (Class<?>) AssistActivity.class);
        intent2.putExtra("is_login", true);
        LJ(activity, intent2, intent, i);
        return intent2;
    }

    public static void LIZJ(int i, Activity activity, Intent intent) {
        intent.putExtra("key_request_code", i);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, LIZ(i, activity, intent), i);
        } catch (Exception e) {
            C0IFT.LIZLLL("openSDK_LOG.BaseApi", "startAssitActivity exception", e);
        }
    }

    public static void LIZLLL(int i, Activity activity, Intent intent, boolean z) {
        Intent intent2 = new Intent(activity.getApplicationContext(), (Class<?>) AssistActivity.class);
        if (z) {
            intent2.putExtra("is_qq_mobile_share", true);
        }
        LJ(activity, intent2, intent, i);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent2, i);
        } catch (Exception e) {
            C0IFT.LIZLLL("openSDK_LOG.BaseApi", "startAssistActivity exception", e);
        }
    }

    public static void LJ(Activity activity, Intent intent, Intent intent2, int i) {
        try {
            if (intent2.getClipData() == null) {
                intent2.setClipData(ClipData.newPlainText(null, null));
            }
            intent2.setFlags(intent2.getFlags() & (-196));
        } catch (Throwable th) {
            C0IFT.LIZLLL("openSDK_LOG.BaseApi", "setActivityIntent security catch exception", th);
        }
        intent.putExtra("key_request_orientation", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity));
        intent.putExtra("openSDK_LOG.AssistActivity.ExtraIntent", intent2);
        try {
            C0IFT.LJFF("openSDK_LOG.BaseApi", "setActivityIntent requestCode: " + i);
            intent.putExtra("key_extra_pending_intent", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(activity, i, intent2, 1140850688));
        } catch (Throwable th2) {
            C0IFT.LIZLLL("openSDK_LOG.BaseApi", "setActivityIntent create pendingIntent exception", th2);
        }
    }
}
