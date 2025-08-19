package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.secondary.ECWindowSecondaryPageActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Non, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609580Non {
    public static void LIZ(Context context, ECWindowParam shopParam, Uri uri, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shopParam, "shopParam");
        ECSdk eCSdk = ECSdk.INSTANCE;
        if (!eCSdk.isInitialized() && eCSdk.getService(IECHostService.class) == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ECWindowSecondaryPageActivity.class);
        C608470Nn0.LJFF(intent, str, null);
        Bundle bundle = new Bundle();
        bundle.putSerializable("shop_param", shopParam);
        intent.putExtras(bundle);
        intent.putExtras(bundle);
        if (uri != null) {
            intent.setData(uri);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
