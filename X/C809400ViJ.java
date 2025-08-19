package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.deeplink.annotations.Owner;
import com.ss.android.ugc.aweme.deeplink.annotations.TestUrl;
import com.ss.android.ugc.aweme.deeplink.annotations.Title;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Owner("yujingbo.luke")
@TestUrl("todo")
@Title("lynx页面")
/* renamed from: X.0ViJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809400ViJ extends AbstractC1270940j4L {
    public final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("lynxview");
    public final String LIZIZ = "LynxPageCommand";

    @Override // X.AbstractC1270940j4L
    public final String name() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1270940j4L
    public final boolean match(Uri uri, String scheme, String host, String path) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        return this.LIZ.contains(host);
    }

    @Override // X.AbstractC1270940j4L
    public final Intent buildIntent(Activity activity, Uri uri, String host, String path, String fromTokenType, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent((AbstractC1270940j4L) this, (Context) activity, uri, host, path, fromTokenType, z);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1270940j4L
    public final Intent buildIntent(Context context, Uri uri, String host, String path, String fromTokenType, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        if (AppContextManager.INSTANCE.isDouyinLite()) {
            GoldBoosterDowngradeImpl.LIZ();
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
            if (iLiveService != null) {
                iLiveService.pauseLivePlayController();
            }
            Activity mainActivity = ActivityStack.getMainActivity();
            ActivityUtil.INSTANCE.getClass();
            if (mainActivity != null && !mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                iGoldBoosterServiceLIZ.openLynxSchema(context, string, null);
                return null;
            }
            Intent mainActivityIntent = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(context);
            mainActivityIntent.putExtra("extra_intent_polaris_uri", uri.toString());
            mainActivityIntent.putExtra("extra_intent_polaris_is_lynx", true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, mainActivityIntent);
            return null;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return SmartRouter.buildRoute(context, String.valueOf(uri.buildUpon().scheme("aweme").build())).buildIntent();
    }
}
