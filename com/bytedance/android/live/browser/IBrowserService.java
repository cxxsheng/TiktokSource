package com.bytedance.android.live.browser;

import X.AbstractC1419370mvk;
import X.AbstractC1428550nAY;
import X.AbstractC290090BIm;
import X.C1428850nB2;
import X.C1486500og1;
import X.InterfaceC1416290mqm;
import X.InterfaceC1426180n6j;
import X.InterfaceC1428410nAK;
import X.InterfaceC1429450nC0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.webview.IWebViewRecord;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.lynx.api.IOpenLynxComponent;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.browser.BrowserServiceImpl")
/* loaded from: classes25.dex */
public interface IBrowserService extends IBaseBrowserService, IService {
    public static final C1428850nB2 Companion = new Object() { // from class: X.0nB2
    };

    /* loaded from: classes34.dex */
    public interface PageErrorListener extends IBaseBrowserService.PageErrorListener {
        @Override // com.bytedance.android.live.browser.IBaseBrowserService.PageErrorListener
        void onReceiveError(WebView webView, String str, String str2);
    }

    public interface PageFinishedListener extends IBaseBrowserService.PageFinishedListener {
        @Override // com.bytedance.android.live.browser.IBaseBrowserService.PageFinishedListener
        void onPageFinished(WebView webView, String str);
    }

    void addPrefetchInfoToWeb(Intent intent, HashMap<String, String> map);

    @Deprecated(message = "请使用新容器接口")
    IWebDialogBuilder buildHostWebDialog(String str);

    @Deprecated(message = "请使用新容器接口")
    IWebDialogBuilder buildLynxDialog(String str, String str2, JSONObject jSONObject);

    @Deprecated(message = "请使用新容器接口")
    IWebDialogBuilder buildWebDialog(String str);

    InterfaceC1416290mqm createAnnieFragmentProxy(Bundle bundle);

    @Deprecated(message = "新增代码勿用此方法")
    InterfaceC1416290mqm createBrowserFragment(Bundle bundle);

    @Deprecated(message = "新增代码勿用此方法")
    InterfaceC1429450nC0 createLynxComponent(Activity activity, int i, String str, LynxThreadStrategy lynxThreadStrategy, String str2, C1486500og1 c1486500og1);

    @Deprecated(message = "新增代码勿用此方法")
    InterfaceC1429450nC0 createLynxComponent(Activity activity, int i, String str, boolean z, LynxThreadStrategy lynxThreadStrategy, C1486500og1 c1486500og1);

    @Deprecated(message = "新增代码勿用此方法")
    Fragment createLynxFragment(Context context, Bundle bundle);

    Fragment createLynxFragment(Context context, Bundle bundle, C1486500og1 c1486500og1);

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    IOpenLynxComponent createOpenLynxComponent(Context context, int i, LynxThreadStrategy lynxThreadStrategy, C1486500og1 c1486500og1, String str);

    @Deprecated(message = "新增代码勿用此方法")
    InterfaceC1416290mqm createSimpleBrowserFragment(Bundle bundle);

    @Deprecated(message = "新增代码勿用此方法")
    IWebViewRecord createWebViewRecord(Activity activity, PageFinishedListener pageFinishedListener);

    @Deprecated(message = "新增代码勿用此方法")
    IWebViewRecord createWebViewRecord(Activity activity, PageFinishedListener pageFinishedListener, PageErrorListener pageErrorListener);

    @Deprecated(message = "新增代码勿用此方法")
    IWebViewRecord createWebViewRecord(Activity activity, String str, PageFinishedListener pageFinishedListener, PageErrorListener pageErrorListener);

    boolean enableDynamicWebOffline(Context context);

    void enqueueEvent(String str, JSONObject jSONObject);

    @Deprecated(message = "请使用新容器接口")
    IWebDialogBuilder generateWebDialogBuilder(String str);

    List<Object> getBehaviorList();

    Map<String, Object> getCacheByScheme(String str);

    JSONObject getCacheJsonByScheme(String str);

    @Deprecated(message = "not recommend use")
    void getHybridCard(Context context, PageFinishedListener pageFinishedListener, PageErrorListener pageErrorListener);

    List<Object> getLiveExportedXElements();

    List<Pattern> getOfflinePatterns();

    InterfaceC1428410nAK getStateByKey(String str);

    InterfaceC1426180n6j getStorageProcessor(Context context);

    String getWebOriginSchema(Intent intent);

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    void initAnnie();

    void initAnnieGecko();

    boolean initAnnieXCardLiveEnv();

    void openHybridUserProfilePage(Context context, String str, Map<String, String> map);

    void prefetch(String str);

    void prepareRemoteDebug(String str);

    <T extends LiveRecyclableWidget> Class<T> provideBridgeSupportWidgetClass();

    List<Object> provideLynxLiveBehaviors();

    Map<String, BaseStatefulMethod.Provider> provideRegisterMessageMethodInFeed(MessageHub messageHub);

    <T extends LiveRecyclableWidget> Class<T> provideTestWidgetClass();

    JSONObject readGeckoFile(String str, String str2, String str3);

    long readGeckoFileVersion(String str, String str2, String str3);

    JSONObject readGeckoFromChannel(String str, String str2, String str3);

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    Observable<Unit> registerExternalMethodFactory(AbstractC1419370mvk abstractC1419370mvk);

    <T> void registerOrNotifyState(AbstractC290090BIm<T> abstractC290090BIm, T t2);

    <T> void registerStaticState(Function1<? super DataCenter, ? extends AbstractC1428550nAY<? extends T>> function1);

    void reportLynxFetchJsbError(View view, String str, String str2, int i, String str3);

    HybridDialog showHybridDialogByGenerate(Context context, String str, CommonLifecycle commonLifecycle);

    long startLynxCast(HybridCard hybridCard, String str, Surface surface, int i, int i2);

    void stopLynxCast(HybridCard hybridCard, String str, long j);

    void updateAnnieSetting(Context context, JsonObject jsonObject);

    void xBridge3Adapter();
}
