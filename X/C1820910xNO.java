package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;

/* renamed from: X.0xNO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820910xNO extends C19590911e4 {
    public static String LIZ;

    public static void LJIIIZ(Context context, String str, String str2, boolean z, PermissionRequestCallback permissionRequestCallback) {
        LIZ = "default";
        Intent intent = new Intent(context, (Class<?>) PermissionRequestDialogActivity.class);
        intent.putExtra("source", "");
        intent.putExtra(MiPushCommandMessage.KEY_REASON, str);
        intent.putExtra("room_id", str2);
        intent.putExtra("is_guide", z);
        PermissionRequestDialogActivity.f.getClass();
        PermissionRequestDialogActivity.g = new WeakReference<>(permissionRequestCallback);
        intent.setFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
