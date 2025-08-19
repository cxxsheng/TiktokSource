package X;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.uitools.AdVisibleAreaChangeMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bullet.business.AdWebStatBusiness;
import com.ss.android.ugc.aweme.bullet.business.WalletBusiness;
import com.ss.android.ugc.aweme.commercialize.views.OpenURLHintLayout;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qJH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549280qJH extends C1549760qK3 {
    public final /* synthetic */ AbstractC1549270qJG b;

    @Override // X.C1549760qK3, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1549280qJH(AbstractC1549270qJG abstractC1549270qJG) {
        this.b = abstractC1549270qJG;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onStart(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b.LJIIJ("onStart");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onStop(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b.LJIIJ("onStop");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onDestroy(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        EventBusWrapper.unregister(this.b);
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
        if (interfaceC1549190qJ8LIZ != null) {
            interfaceC1549190qJ8LIZ.LJJIIZI(this.b.k);
        }
        this.b.LJIIL(activity);
        AdVisibleAreaChangeMonitor adVisibleAreaChangeMonitor = this.b.I;
        if (adVisibleAreaChangeMonitor != null) {
            adVisibleAreaChangeMonitor.LIZ();
        }
        AbstractC1549270qJG abstractC1549270qJG = this.b;
        abstractC1549270qJG.getClass();
        abstractC1549270qJG.LJIIJ("onDestroy");
        ISchemaData iSchemaData = this.b.f3421m;
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1553490qQ4.LIZ(iSchemaData, eventMapBuilderNewBuilder);
        Task.call(new Callable() { // from class: X.02JE
            @Override // java.util.concurrent.Callable
            public final Object call() {
                eventMapBuilderNewBuilder.appendParam("exit_type", "");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_page_exit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper", "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper$mobSearchPageExit$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onResume(Activity activity) {
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b.LJIIJ("onResume");
        SSWebView sSWebView = this.b.k;
        if (sSWebView != null) {
            sSWebView.onResume();
            sSWebView.resumeTimers();
        }
        WalletBusiness walletBusiness = (WalletBusiness) this.b.b.get(WalletBusiness.class);
        if (walletBusiness != null && walletBusiness.LIZIZ) {
            InterfaceC1549070qIw interfaceC1549070qIwLIZJ = C1033090csi.LIZ.LIZJ();
            if (interfaceC1549070qIwLIZJ != null && (numLIZ = interfaceC1549070qIwLIZJ.LIZ()) != null && numLIZ.intValue() == 1) {
                WebView webView = walletBusiness.LIZ.getWebView();
                if (webView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, walletBusiness.LIZJ);
                }
                AdWebStatBusiness adWebStatBusiness = (AdWebStatBusiness) walletBusiness.LIZ.get(AdWebStatBusiness.class);
                if (adWebStatBusiness != null) {
                    adWebStatBusiness.LJIIJ();
                }
            } else {
                EventBusWrapper.post(new C1271350j50());
            }
            walletBusiness.LIZIZ = false;
        }
        this.b.C = System.currentTimeMillis();
        this.b.LJIILJJIL(activity);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onPause(Activity activity) {
        String value;
        Sequence sequenceAsSequence;
        Sequence sequenceFilterNotNull;
        String url;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b.LJIIJ("onPause");
        AbstractC1549270qJG abstractC1549270qJG = this.b;
        SSWebView sSWebView = abstractC1549270qJG.k;
        if (sSWebView != null) {
            sSWebView.onPause();
            List<String> list = abstractC1549270qJG.B;
            if (list != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(list)) != null && (sequenceFilterNotNull = SequencesKt___SequencesKt.filterNotNull(sequenceAsSequence)) != null) {
                Iterator it = sequenceFilterNotNull.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = (String) it.next();
                    SSWebView sSWebView2 = abstractC1549270qJG.k;
                    if (sSWebView2 != null && (url = sSWebView2.getUrl()) != null && StringsKt__StringsJVMKt.startsWith$default(url, str, false, 2, null)) {
                        sSWebView.pauseTimers();
                        break;
                    }
                }
            }
        }
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
        if (interfaceC1549190qJ8LIZ != null) {
            AbstractC1549270qJG abstractC1549270qJG2 = this.b;
            interfaceC1549190qJ8LIZ.LJJ(abstractC1549270qJG2.z, abstractC1549270qJG2.k);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC1549270qJG abstractC1549270qJG3 = this.b;
        final long j = jCurrentTimeMillis - abstractC1549270qJG3.C;
        abstractC1549270qJG3.C = 0L;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("h5_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.module.base.BaseCommonBizRootContainer", "com.ss.android.ugc.aweme.bullet.module.base.BaseCommonBizRootContainer$provideActivityDelegate$1", "onPause", "(Landroid/app/Activity;)V", "0");
        ISchemaData iSchemaData = this.b.f3421m;
        final EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
        C1553490qQ4.LIZ(iSchemaData, eventMapBuilderNewBuilder2);
        if (iSchemaData != null && (value = new StringParam(iSchemaData, "track_duration_custom_params", "").getValue()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventMapBuilderNewBuilder2.appendParam(next, jSONObject.opt(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.h.sea168", "buildTrackDurationCustomParams", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Task.call(new Callable() { // from class: X.02JB
            @Override // java.util.concurrent.Callable
            public final Object call() {
                eventMapBuilderNewBuilder2.appendParam("duration", j);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_page", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper", "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper$mobSearchPageStay$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
        this.b.LJIILIIL(activity);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onConfigurationChanged(Activity activity, Configuration configuration) {
        OpenURLHintLayout openURLHintLayout;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!SettingsManager.getInstance().getBooleanValue("ad_remove_rootcontainer_layout", false) && configuration != null && (openURLHintLayout = this.b.j) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(openURLHintLayout, new FrameLayout.LayoutParams((int) UIUtils.dip2Px(activity, configuration.screenWidthDp), (int) UIUtils.dip2Px(activity, configuration.screenHeightDp)));
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onCreate(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b.b.attachActivity(activity);
        EventBusWrapper.register(this.b);
        this.b.LJIIJJI(activity);
        final AbstractC1549270qJG abstractC1549270qJG = this.b;
        abstractC1549270qJG.getClass();
        AdVisibleAreaChangeMonitor adVisibleAreaChangeMonitor = new AdVisibleAreaChangeMonitor(activity);
        adVisibleAreaChangeMonitor.LJFF = new InterfaceC1556570qV2() { // from class: X.0qJO
            @Override // X.InterfaceC1556570qV2
            public final void LIZ(int i, int i2, int i3) throws JSONException {
                boolean z;
                String str;
                AbstractC1549270qJG abstractC1549270qJG2 = abstractC1549270qJG;
                if (i2 < i) {
                    z = true;
                } else {
                    z = false;
                }
                abstractC1549270qJG2.getClass();
                if (z) {
                    str = "keyboardDidShow";
                } else {
                    str = "keyboardDidHide";
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("eventName", str);
                jSONObject.put("height", UnitUtils.px2dp(i3 - i2));
                IKitViewService iKitViewService = abstractC1549270qJG.l;
                if (iKitViewService != null) {
                    iKitViewService.sendEvent("notification", jSONObject);
                }
            }
        };
        abstractC1549270qJG.I = adVisibleAreaChangeMonitor;
        adVisibleAreaChangeMonitor.LIZIZ();
        this.b.LJIIJ("onCreate");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onRequestPermissionsResult(Activity activity, int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        AwemePermissionUtils.onRequestPermissionsResult(activity, i, permissions, grantResults);
    }
}
