package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.jingxuan.preview.JingxuanPreviewActivity;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RtF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714260RtF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context from, InfiniCoverEditData coverEditData, ReeditData reeditData, Boolean bool) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(coverEditData, "coverEditData");
        Intent intent = new Intent(from, (Class<?>) JingxuanPreviewActivity.class);
        intent.putExtra("jignxuan_reedit_param_data", reeditData);
        intent.putExtra("jignxuan_cover_data", (Serializable) coverEditData);
        if (bool != null) {
            intent.putExtra("jignxuan_cover_is_vertical", bool.booleanValue());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(from, intent);
    }
}
