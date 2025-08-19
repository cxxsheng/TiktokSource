package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.open.tt.impl.TTWebAuthorizeActivity;
import com.bytedance.services.apm.api.EnsureManager;
import java.lang.ref.SoftReference;

/* renamed from: X.0Vkk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810910Vkk {
    public static SoftReference<InterfaceC810960Vkp> LIZ;

    public static void LIZ(C810990Vks c810990Vks) {
        if (c810990Vks == null) {
            LIZIZ(-10001, null, "", false);
            return;
        }
        int i = c810990Vks.LIZ;
        String str = c810990Vks.LIZLLL;
        if (i == 0) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    LIZIZ(i, str, c810990Vks.LIZIZ, true);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tto.tou2", "aut5calbac", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            }
            LIZIZ(i, str, c810990Vks.LIZIZ, false);
            return;
        }
        LIZIZ(i, str, c810990Vks.LIZIZ, false);
    }

    public static void LIZJ(Context context, C0VKN c0vkn) {
        Bundle bundle = new Bundle();
        c0vkn.LIZIZ(bundle);
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        bundle.putString("_bytedance_params_client_key", "fc169c8d3a2eec4a");
        bundle.putString("_bytedance_params_type_caller_package", context.getPackageName());
        bundle.putString("__bytedance_base_caller_version", ProfileManager.VERSION);
        Intent intent = new Intent(context, (Class<?>) TTWebAuthorizeActivity.class);
        intent.putExtras(bundle);
        intent.addFlags(67108864);
        intent.addFlags(536870912);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    public static void LIZIZ(int i, String str, String str2, boolean z) {
        SoftReference<InterfaceC810960Vkp> softReference = LIZ;
        if (softReference != null && softReference.get() != null) {
            LIZ.get().LIZIZ(i, str, str2, z);
        }
        LIZ = null;
    }
}
