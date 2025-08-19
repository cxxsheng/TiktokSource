package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerActivity;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYY, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FYY {
    public static void LIZ(FragmentActivity activity, C0FEJ params, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intent intent = new Intent(activity, (Class<?>) ContactPickerActivity.class);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ContactPickerActivity.g.put(string, params);
        intent.putExtra("params_key", string);
        intent.putExtra("need_bottom_in_anima", z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}
