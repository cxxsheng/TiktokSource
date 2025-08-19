package com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2;

import X.C18485075s;
import X.C1HOW;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.business.AnnieBusinessUtil;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.anniex.web.api.AnnieXWebApi;
import com.bytedance.android.anniex.web.api.AnnieXWebModelBuilder;
import com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.gamestickerv2.config.ComponentMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS606S0200000_30;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class GameStickerWebComponentV2 implements C1HOW {
    public final Context LIZ;
    public final String LIZIZ;
    public ComponentState LIZJ;
    public AnnieXWebKit LIZLLL;
    public GameStickerInfo LJ;
    public Disposable LJFF;
    public int LJI;

    @Override // X.C1HOW
    public final void LIZ(int i) {
    }

    @Override // X.C1HOW
    public final void LIZIZ(Function0<Unit> onVisible, Function0<Unit> onGone) {
        Intrinsics.checkNotNullParameter(onVisible, "onVisible");
        Intrinsics.checkNotNullParameter(onGone, "onGone");
    }

    @Override // X.C1HOW
    public final int LIZJ() {
        return this.LJI;
    }

    @Override // X.C1HOW
    public final GameStickerInfo LIZLLL() {
        return this.LJ;
    }

    @Override // X.C1HOW
    public final ComponentMode mode() {
        return ComponentMode.H5;
    }

    @Override // X.C1HOW
    public final ComponentState state() {
        return this.LIZJ;
    }

    @Override // X.C1HOW
    public final void unload() {
        AnnieXWebKit annieXWebKit = this.LIZLLL;
        if (annieXWebKit != null) {
            annieXWebKit.destroy();
        }
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = ComponentState.NONE;
        this.LJI = -1;
    }

    public GameStickerWebComponentV2(Context context, String roomId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = context;
        this.LIZIZ = roomId;
        this.LIZJ = ComponentState.NONE;
        this.LJI = -1;
    }

    @Override // X.C1HOW
    public final void LJ(GameStickerInfo info, Function2<? super Integer, ? super String, Unit> onSuccess, Function2<? super Integer, ? super String, Unit> onFailure) throws JSONException {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        this.LJ = info;
        try {
            AnnieXWebKit annieXWebKit = this.LIZLLL;
            if (annieXWebKit != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data", info.LJ);
                annieXWebKit.sendEvent("H5_WebcastInteractionPlayRoomStickerOprMessage", jSONObject);
            }
            onSuccess.invoke(0, "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerWebComponentV2", "ref", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C1HOW
    public final void LJFF(GameStickerInfo info, Function3<? super View, ? super Integer, ? super String, Unit> onSuccess, Function2<? super Integer, ? super String, Unit> onFailure) {
        String string;
        Observable<C18485075s> observableRegisterJsEventSubscriber;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        this.LJ = info;
        this.LIZJ = ComponentState.LOADING;
        if (info.LJI.length() == 0) {
            this.LJI = -2000;
            onFailure.invoke(-2000, "url is empty");
            return;
        }
        AnnieXWebKit annieXWebKitCreateWebView = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) info.LJI, (CharSequence) "room_id", false, 2, (Object) null)) {
            string = info.LJI;
        } else {
            StringBuilder sb = new StringBuilder(info.LJI);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("?room_id=");
            sb2.append(this.LIZIZ);
            sb.append(StringBuilderCache.release(sb2));
            string = sb.toString();
            Intrinsics.checkNotNull(string);
        }
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        info.LJI = string;
        Uri uriBuild = Uri.parse("sslocal://webcast_webview").buildUpon().appendQueryParameter("url", info.LJI).build();
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("webcastInteractionExtra", info.LJ));
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJFF = null;
        ALambdaS253S0300000_30 aLambdaS253S0300000_30 = new ALambdaS253S0300000_30(this, (GameStickerWebComponentV2) onSuccess, (Function3<? super View, ? super Integer, ? super String, Unit>) onFailure, (Function2<? super Integer, ? super String, Unit>) 42);
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null && (observableRegisterJsEventSubscriber = iBaseBrowserService.registerJsEventSubscriber("gameInteractLoadStatus")) != null && (disposableSubscribe = observableRegisterJsEventSubscriber.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(aLambdaS253S0300000_30, (Function1<? super String, Unit>) 155), 466))) != null) {
            this.LJFF = disposableSubscribe;
        }
        Context context = this.LIZ;
        final ALambdaS606S0200000_30 aLambdaS606S0200000_30 = new ALambdaS606S0200000_30(this, (GameStickerWebComponentV2) onFailure, (Function2<? super Integer, ? super String, Unit>) 12);
        final ALambdaS606S0200000_30 aLambdaS606S0200000_302 = new ALambdaS606S0200000_30(this, (GameStickerWebComponentV2) onFailure, (Function2<? super Integer, ? super String, Unit>) 13);
        if (uriBuild != null && !TextUtils.isEmpty(RouterServiceKt.getQueryParameterSafely(uriBuild, "url")) && context != null) {
            ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).initAnnie();
            AnnieBusinessUtil.INSTANCE.initBulletSDK(context, uriBuild, "card");
            AnnieX.INSTANCE.ensureLynxInitialized(context);
            AnnieXWebModelBuilder annieXWebModelBuilder = new AnnieXWebModelBuilder(null, "webcast", null, 5, null);
            String string2 = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            AnnieXWebModel annieXWebModelLIZIZ = AnnieXWebModelBuilder.LIZIZ(annieXWebModelBuilder, string2, mapHashMapOf, 112);
            annieXWebKitCreateWebView = AnnieXWebApi.INSTANCE.createWebView(context, "webcast");
            annieXWebKitCreateWebView.loadUri(context, new IAnnieXWebLifecycle() { // from class: X.0WCO
                @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                public final void onLoadStart(String str, WebView webView) {
                }

                @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                public final void onRuntimeReady(String str, WebView webView) {
                }

                @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                public final void onViewDestroy(String str, WebView webView, Throwable th) {
                }

                @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                public final void onLoadUriSuccess(String str, WebView webView) {
                    Function2<String, WebView, Unit> function2 = aLambdaS606S0200000_30;
                    if (function2 != null) {
                        function2.invoke(str, webView);
                    }
                }

                @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                public final void onLoadFail(String str, WebView webView, Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Function2<String, Throwable, Unit> function2 = aLambdaS606S0200000_302;
                    if (function2 != null) {
                        function2.invoke(str, e);
                    }
                }
            }, annieXWebModelLIZIZ, new ContextProviderFactory());
        }
        this.LIZLLL = annieXWebKitCreateWebView;
    }
}
