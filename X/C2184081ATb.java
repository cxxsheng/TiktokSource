package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.fund.transfer.TransferSendActivity;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ATb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184081ATb {
    public static void LIZ(Context context, TransferSendParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intent intent = new Intent(context, (Class<?>) TransferSendActivity.class);
        intent.putExtra("params", params);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
