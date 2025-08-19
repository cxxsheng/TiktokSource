package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.tabkit.container.TabKitActivity;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFirstFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFramePref;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NeV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603200NeV {
    public static void LIZ(Context context, Class tabKitFragmentClazz, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabKitFragmentClazz, "tabKitFragmentClazz");
        TabkitFirstFramePref tabkitFirstFramePrefLIZ = C603240NeZ.LIZ(bundle.getLong("tabkit_monitor"));
        if (tabkitFirstFramePrefLIZ != null) {
            TabkitFramePref.recordTime$default(tabkitFirstFramePrefLIZ, "t_route_activity_start", null, 2, null);
        }
        Intent intent = new Intent(context, (Class<?>) TabKitActivity.class);
        intent.putExtra("tabkit_fragment_clazz", tabKitFragmentClazz);
        intent.putExtra("biz_arguments", bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
