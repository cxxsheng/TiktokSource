package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.playpage.singlepage.subpage.MusicDspSubPlayerActivity;
import com.ss.android.ugc.aweme.player.player.PageContext;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ads, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188291Ads {
    public static void LIZIZ(Context context, Bundle bundle, boolean z) {
        PageContext pageContext;
        MDPageKey mDPageKey;
        C2191221Aib c2191221AibLIZLLL;
        C2192731Al2 c2192731Al2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (bundle != null && (pageContext = (PageContext) bundle.getParcelable("EXTRA_KEY_PAGE_CONTEXT")) != null && (mDPageKey = pageContext.b) != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey)) != null && (c2192731Al2 = c2191221AibLIZLLL.LIZIZ) != null) {
            c2192731Al2.LJJIFFI();
        }
        Intent intent = new Intent(context, (Class<?>) MusicDspSubPlayerActivity.class);
        if (bundle != null) {
            bundle.putBoolean("mini_luna", z);
            intent.putExtras(bundle);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        ((Activity) context).overridePendingTransition(R.anim.__res_0x7f010022, R.anim.__res_0x7f010024);
    }

    public static String LIZ(Context context, C2189241AfP c2189241AfP, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (c2189241AfP != null) {
            str2 = c2189241AfP.LIZ;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, C2189241AfP.LIZLLL.LIZ)) {
            String string = context.getString(R.string.__res_0x7f1156ec);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str3 = String.format(string, Arrays.copyOf(new Object[]{"我"}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
        if (Intrinsics.areEqual(str2, C2189241AfP.LJ.LIZ)) {
            return context.getString(R.string.__res_0x7f11575a);
        }
        if (Intrinsics.areEqual(str2, C2189241AfP.LJFF.LIZ)) {
            String string2 = context.getString(R.string.__res_0x7f1156ec);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str4 = String.format(string2, Arrays.copyOf(new Object[]{"Ta"}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            return str4;
        }
        if (Intrinsics.areEqual(str2, C2189241AfP.LIZJ.LIZ)) {
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                return context.getString(R.string.__res_0x7f11575b);
            }
            return context.getString(R.string.__res_0x7f115731);
        }
        if (!Intrinsics.areEqual(str2, C2189241AfP.LJIIJ.LIZ)) {
            return str;
        }
        return C1900440zRf.LJFF(R.string.__res_0x7f115c04);
    }
}
