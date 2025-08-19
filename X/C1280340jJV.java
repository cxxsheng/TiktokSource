package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.deeplink.ZlinkApi;
import com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback;
import com.ss.android.downloadlib.utils.OpenAppUtils;
import com.ss.android.ugc.aweme.feed.detail_page_panel.utils.ZlinkUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jJV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280340jJV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String bpea, final String schema, final String channel) {
        Intrinsics.checkNotNullParameter(bpea, "bpea");
        Intrinsics.checkNotNullParameter(schema, "schema");
        final String str = "https://z1.nextvid.net/dMyp2";
        Intrinsics.checkNotNullParameter(channel, "channel");
        AppJumpEntry.checkStartActivityAuth(TokenCert.Companion.with(bpea), null, new Function1<CheckResult, Unit>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.utils.CrossAppUtil$crossAppOpen$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CheckResult checkResult) {
                Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = "douyin";
                }
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("cross_diversion", (String) callScope.getCallResult().value).appendQueryParameter("cross_diversion_show_type", "2");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("返回");
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                sb.append(appContextManager.getStringAppName());
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("cross_diversion_title", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("snssdk");
                sb2.append(appContextManager.getAppId());
                sb2.append("://");
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("cross_diversion_back_schema", StringBuilderCache.release(sb2)).appendQueryParameter("zlink", str).appendQueryParameter("zlink_click_time", String.valueOf(System.currentTimeMillis()));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("click_schema_lhft_");
                sb3.append(channel);
                OpenAppUtils.tryOpenByUrl(builderAppendQueryParameter3.appendQueryParameter("gd_label", StringBuilderCache.release(sb3)).build().toString());
                return Unit.INSTANCE;
            }
        });
        ZlinkUtils.Companion companion = ZlinkUtils.LIZ;
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click_schema_left_");
        sb.append(channel);
        String string = builderBuildUpon.appendQueryParameter("gd_label", StringBuilderCache.release(sb)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        companion.getClass();
        ZlinkUtils.Companion.LIZ("https://z1.nextvid.net/dMyp2", string, "568863").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe();
    }

    public static void LIZIZ(String bpea, String schema, String channel) {
        Intrinsics.checkNotNullParameter(bpea, "bpea");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(channel, "channel");
        final TokenCert tokenCertWith = TokenCert.Companion.with(bpea);
        ZlinkApi.INSTANCE.tryOpenMarket(AppContextManager.INSTANCE.getApplicationContext(), "com.ss.android.yumme.video", new OpenMarketCallback() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.utils.CrossAppUtil$goMarket$1
            @Override // com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback
            public final void openMarketFail(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
            }

            @Override // com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback
            public final void startActivity(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                AppJumpEntry.checkStartActivityAuth(tokenCertWith, null, new ALambdaS493S0200000_20(context, intent, 47));
            }
        });
        ZlinkUtils.Companion companion = ZlinkUtils.LIZ;
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click_schema_lhft_");
        sb.append(channel);
        String string = builderBuildUpon.appendQueryParameter("gd_label", StringBuilderCache.release(sb)).appendQueryParameter("zlink", "https://z1.nextvid.net/dMyp2").appendQueryParameter("zlink_click_time", String.valueOf(System.currentTimeMillis())).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        companion.getClass();
        ZlinkUtils.Companion.LIZ("https://z1.nextvid.net/dMyp2", string, "568863").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe();
    }
}
