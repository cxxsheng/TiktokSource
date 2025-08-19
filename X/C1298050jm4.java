package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.lynx.SelectPoiActivity;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jm4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298050jm4 {
    public static void LIZ(Context context, HashMap globalProps, boolean z, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        Intent intent = new Intent();
        intent.setClass(context, SelectPoiActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("arg_global_props", globalProps);
        bundle.putBoolean("arg_show_spu_tab", z);
        bundle.putString("arg_spu_tab_schema", str);
        bundle.putString("arg_header_title_raw_data", str2);
        bundle.putString("arg_query_extra_map", str3);
        intent.putExtra("arg_select_poi_bundle", bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
