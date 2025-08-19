package X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextSearchEnterParams;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190070gxu {
    public static void LIZ(Context context, VisualTextSearchEnterParams enterParams, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        WeakReference<Bitmap> weakReference = VisualIntermediateActivity.u;
        VisualIntermediateActivity.u = new WeakReference<>(bitmap);
        Intent intent = new Intent(context, (Class<?>) VisualIntermediateActivity.class);
        intent.putExtra("pic_enter_params", enterParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
