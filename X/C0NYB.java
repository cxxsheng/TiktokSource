package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.tabkit.container.TabKitCompactActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NYB, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NYB {
    public static void LIZ(ECStoreParam storeParam, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bundle bundle = new Bundle();
        bundle.putSerializable("store_param", storeParam);
        bundle.putSerializable("schema", uri.toString());
        Intent intent = new Intent(context, (Class<?>) TabKitCompactActivity.class);
        intent.putExtra("biz_arguments", bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
