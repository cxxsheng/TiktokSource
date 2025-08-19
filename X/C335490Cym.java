package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv4.containers.HalfScreenAnchorV4HolderActivity;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335490Cym {
    public static void LIZ(Context fromAct, AnchorV4Param param, boolean z) {
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
        Intrinsics.checkNotNullParameter(param, "param");
        Intent intent = new Intent(fromAct, (Class<?>) HalfScreenAnchorV4HolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("half_screen_anchor_v4_params", param);
        bundle.putSerializable("key_will_show_product_list", Boolean.valueOf(z));
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fromAct, intent);
    }
}
