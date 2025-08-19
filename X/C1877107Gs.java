package X;

import Y.AConsumerS91S0100000_3;
import Y.ATListenerS614S0100000_3;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.AutoFallbackHybridComponentContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1877107Gs extends C04YA {
    public static final /* synthetic */ int g = 0;
    public String c;
    public AutoFallbackHybridComponentContainer d;
    public View e;
    public Disposable f;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/vs/video/FullHybridViewFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FullHybridViewFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        HybridCard hybridCard;
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.d;
        if (autoFallbackHybridComponentContainer != null && (hybridCard = autoFallbackHybridComponentContainer.c) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hybridCard, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(autoFallbackHybridComponentContainer, autoFallbackHybridComponentContainer.c);
            autoFallbackHybridComponentContainer.c.release();
            autoFallbackHybridComponentContainer.c = null;
        }
        super.onDestroy();
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        final AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bf6, viewGroup, false);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            autoFallbackHybridComponentContainer = (AutoFallbackHybridComponentContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jn4);
        } else {
            autoFallbackHybridComponentContainer = null;
        }
        this.d = autoFallbackHybridComponentContainer;
        String string = this.c;
        if (string != null && autoFallbackHybridComponentContainer != null) {
            if (!TextUtils.isEmpty(string) && (map = autoFallbackHybridComponentContainer.b) != null && !map.isEmpty()) {
                Uri uri = Uri.parse(string);
                Uri.Builder builderBuildUpon = uri.buildUpon();
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                for (String str : autoFallbackHybridComponentContainer.b.keySet()) {
                    if (!queryParameterNames.contains(str)) {
                        builderBuildUpon.appendQueryParameter(str, autoFallbackHybridComponentContainer.b.get(str));
                    }
                }
                string = builderBuildUpon.build().toString();
            }
            autoFallbackHybridComponentContainer.a = string;
            autoFallbackHybridComponentContainer.d = new ATListenerS614S0100000_3(autoFallbackHybridComponentContainer, 11);
            Uri uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(string);
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
            if (iBaseBrowserService == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx view create error. browser service is null, url is ");
                sb.append(autoFallbackHybridComponentContainer.a);
                ALogger.i("AutoFallbackHybridComponentContainer", StringBuilderCache.release(sb));
            } else if (TextUtils.isEmpty(autoFallbackHybridComponentContainer.a)) {
                ALogger.i("AutoFallbackHybridComponentContainer", "view create error. url is null");
            } else {
                HybridCard hybridCard = autoFallbackHybridComponentContainer.c;
                if (hybridCard != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hybridCard, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(autoFallbackHybridComponentContainer, autoFallbackHybridComponentContainer.c);
                    autoFallbackHybridComponentContainer.c.release();
                    autoFallbackHybridComponentContainer.c = null;
                }
                HybridCard hybridCard2 = iBaseBrowserService.getHybridCard(autoFallbackHybridComponentContainer.getContext(), uriCreateLynxSchemeByUrl, new CommonLifecycle() { // from class: X.07Gr
                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onInnerFallback(int i, String str2) {
                        super.onInnerFallback(i, str2);
                        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer2 = autoFallbackHybridComponentContainer;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("lynx view load error. url is ");
                        sb2.append(autoFallbackHybridComponentContainer.a);
                        String strRelease = StringBuilderCache.release(sb2);
                        autoFallbackHybridComponentContainer2.getClass();
                        ALogger.i("AutoFallbackHybridComponentContainer", strRelease);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadFail(View view, String str2, String str3) {
                        super.onLoadFail(view, str2, str3);
                        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer2 = autoFallbackHybridComponentContainer;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("h5 view load error. url is ");
                        sb2.append(str2);
                        sb2.append(", msg is ");
                        sb2.append(str3);
                        String strRelease = StringBuilderCache.release(sb2);
                        autoFallbackHybridComponentContainer2.getClass();
                        ALogger.i("AutoFallbackHybridComponentContainer", strRelease);
                    }
                });
                autoFallbackHybridComponentContainer.c = hybridCard2;
                if (hybridCard2 == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("view create error. component is null, url is ");
                    sb2.append(autoFallbackHybridComponentContainer.a);
                    ALogger.i("AutoFallbackHybridComponentContainer", StringBuilderCache.release(sb2));
                } else {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hybridCard2, autoFallbackHybridComponentContainer.d);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoFallbackHybridComponentContainer.c, new FrameLayout.LayoutParams(-1, -1));
                    autoFallbackHybridComponentContainer.addView(autoFallbackHybridComponentContainer.c, 0);
                    autoFallbackHybridComponentContainer.c.load(null, null);
                }
            }
        }
        this.f = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber("poster_detail_close").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 658), 441));
        return this.e;
    }
}
