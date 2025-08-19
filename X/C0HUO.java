package X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.download.component_api.activity.DownloadDelegateActivity;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HUO, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HUO {
    public static final Map<String, C0HUR> LIZ = Collections.synchronizedMap(new HashMap());

    public static void LIZ(Context context, String[] strArr, C0HUR c0hur) {
        if (context != null && strArr.length > 0) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            if (!TextUtils.isEmpty(strValueOf)) {
                LIZ.put(strValueOf, c0hur);
            }
            Intent intent = new Intent(context, (Class<?>) DownloadDelegateActivity.class);
            intent.addFlags(268435456);
            intent.putExtra("type", 1);
            intent.putExtra("permission_id_key", strValueOf);
            intent.putExtra("permission_content_key", strArr);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }
}
