package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.model.QuickAppModel;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11UW, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11UW {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, Uri uri, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, JSONObject jSONObject) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        if (uri == null) {
            return false;
        }
        if (j <= 0) {
            C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
            if (c1542440q8F != null) {
                boolValueOf = Boolean.valueOf(c1542440q8F.LJIIZILJ());
            } else {
                boolValueOf = null;
            }
            if (!C0KXG.LIZ(boolValueOf)) {
                try {
                    C1557850qX6 c1557850qX6 = C1557850qX6.LIZ;
                    String string = uri.toString();
                    c1557850qX6.getClass();
                    C1557850qX6.LJ(0L, "bdasif_start_activity_third_runtime", string, "jumpMarket", null);
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(uri);
                    intent.addFlags(268435456);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                    z = true;
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sif.ut.MarketJumpUtils", "openByIntent", "java/lang/Exception", ProfileManager.VERSION);
                    return z;
                }
            }
        }
        AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
        builder.setId(j);
        builder.setLogExtra(str);
        builder.setDownloadUrl(str2);
        builder.setPackageName(str3);
        builder.setAppName(str4);
        builder.setDeepLink(new DeepLink(str5, str7, ""));
        QuickAppModel.Builder builder2 = new QuickAppModel.Builder();
        builder2.setOpenUrl(str6);
        builder.setQuickAppModel(builder2.build());
        builder.setExtra(jSONObject);
        AdDownloadModel adDownloadModelBuild = builder.build();
        AdDownloadEventConfig adDownloadEventConfigLIZ = C11WX.LIZ(1, "rifle_landing_page", null);
        Intrinsics.checkNotNullExpressionValue(adDownloadEventConfigLIZ, "createDetailDownloadEven…nts.DownloadScene.DETAIL)");
        return TTDownloader.inst(context).getAdWebViewDownloadManager().tryOpenMarket(context, uri, adDownloadModelBuild, adDownloadEventConfigLIZ, null);
    }
}
