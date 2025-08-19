package com.bytedance.android.live.browser;

import X.AbstractC1419370mvk;
import X.C1430980nET;
import X.C1486500og1;
import X.C18485075s;
import X.InterfaceC1302630jtS;
import X.InterfaceC1476370oPg;
import X.InterfaceC1482300oZF;
import X.InterfaceC945780abt;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder;
import com.bytedance.android.live.lynx.api.AbsJsb2MethodFinder;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import io.reactivex.Observable;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Unit;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.browser.BrowserServiceImpl")
/* loaded from: classes25.dex */
public interface IBaseBrowserService extends IService {
    public static final C1430980nET Companion = new Object() { // from class: X.0nET
    };

    /* loaded from: classes34.dex */
    public interface PageErrorListener {
        void onReceiveError(WebView webView, String str, String str2);
    }

    public interface PageFinishedListener {
        void onPageFinished(WebView webView, String str);
    }

    void addHybridDebugTool(Context context, ViewGroup viewGroup, String str, boolean z);

    void addXBridgeList(ArrayList<Class<? extends Object>> arrayList);

    String appendCommonParams(String str);

    String appendFeedCommonParams(String str, IRoom iRoom);

    IFullScreenWebPageBuilder buildFullScreenWebPage(Context context, String str);

    InterfaceC945780abt createJsBridgeManager(Activity activity, AbstractBridge abstractBridge);

    InterfaceC1476370oPg createOpenLynxComponent(Context context, int i, LynxThreadStrategy lynxThreadStrategy, C1486500og1 c1486500og1, String str);

    InterfaceC1302630jtS createRedirectProcessor();

    void dismissAllWebDialogs(Activity activity);

    @Deprecated(message = "新增代码勿用此方法")
    String filterRequestUrl(String str);

    HybridCard getHybridCard(Context context, Uri uri, int i, CommonLifecycle commonLifecycle);

    HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle);

    HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle);

    HybridFragment getHybridFragment(Context context, Uri uri, CommonLifecycle commonLifecycle);

    HybridFragment getHybridFragment(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle);

    String getRenderUrlByH5Service(String str);

    void idleInit();

    void initAnnie();

    void initPrefetch();

    void initRedirectProcessor();

    BaseStatefulMethod<?, ?> provideGetLiveNtpTimeMethod(DataCenter dataCenter);

    AbsJsb2MethodFinder provideJsb2MethodFinder();

    BaseStatefulMethod<?, ?> provideRegisterMessageLatchMethod(DataCenter dataCenter);

    BaseStatefulMethod<?, ?> provideRegisterWRDSMethod(DataCenter dataCenter);

    Observable<Unit> registerExternalMethodFactory(AbstractC1419370mvk abstractC1419370mvk);

    Observable<C18485075s> registerJsEventSubscriber(String str);

    void reportCustomV2(View view, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i);

    <T> void sendEventToAllJsBridges(String str, T t2);

    HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle);

    HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle, DialogInterface.OnDismissListener onDismissListener);

    HybridDialog showHybridDialogWithListener(Context context, Uri uri, CommonLifecycle commonLifecycle, DialogInterface.OnDismissListener onDismissListener);

    boolean showLitePage(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle);

    void tryInitEnvIfNeeded(Context context);

    void useOldContainerSchemaMonitor(String str, String str2);

    InterfaceC1482300oZF webViewMonitorHelper();
}
