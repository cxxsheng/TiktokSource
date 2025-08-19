package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewActivity;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536190Kti {
    public static void LIZ(String str, Context context, Message message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intent intent = new Intent(context, (Class<?>) FilePreviewActivity.class);
        message.getContent();
        intent.putExtra(PushMessageHelper.KEY_MESSAGE, message);
        if (str != null) {
            intent.putExtra("enter_from", str);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
