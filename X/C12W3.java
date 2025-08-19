package X;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ad.applinksdk.core.activity.TTDelegateActivity;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12W3, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12W3 {
    public static void LIZ(Context context, Intent intent, C19807512Va nativeModel) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(nativeModel, "nativeModel");
        Intrinsics.checkNotNullParameter(context, "context");
        C12W1.LIZ.getClass();
        C12WP c12wp = C12W1.LIZIZ;
        if (c12wp != null) {
            c12wp.LIZ(intent, nativeModel.LIZLLL, context);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static void LIZIZ(String str, C19807512Va nativeModel, long j, int i) {
        Intrinsics.checkNotNullParameter(nativeModel, "nativeModel");
        C12W1.LIZ.getClass();
        Application application = C12W1.LJIIL;
        if (application == null) {
            return;
        }
        Intent intent = new Intent(application, (Class<?>) TTDelegateActivity.class);
        intent.setFlags(i);
        intent.putExtra("type", 11);
        intent.putExtra("model_id", j);
        intent.putExtra(Constants.PACKAGE_NAME, str);
        LIZ(application, intent, nativeModel);
    }
}
