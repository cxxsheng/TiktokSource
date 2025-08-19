package com.bytedance.android.annie.card;

import X.C0IQH;
import X.C0XNL;
import X.C1254720ieB;
import X.C1422730n1A;
import X.C1458620nx3;
import X.C1482800oa3;
import X.C1484260ocP;
import X.C1486200ofX;
import X.C1538310q1a;
import X.C1538380q1h;
import X.C1538420q1l;
import X.C1538880q2V;
import X.C1538970q2e;
import X.C1539540q3Z;
import X.C18D7;
import X.ComponentCallbacks2C1483200oah;
import X.InterfaceC1418980mv7;
import X.InterfaceC1423080n1j;
import X.InterfaceC1482660oZp;
import X.InterfaceC1483720obX;
import X.InterfaceC1538090q1E;
import X.InterfaceC1538470q1q;
import X.InterfaceC1538840q2R;
import X.InterfaceC1539270q38;
import X.InterfaceC646602Xl;
import X.InterfaceC937980aPJ;
import X.ViewOnTouchListenerC825390WJi;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.card.CardCustomMonitorKey;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.android.annie.card.web.WebComponent;
import com.bytedance.android.annie.card.web.secLink.LiveSecLinkManager;
import com.bytedance.android.annie.container.fragment.flavor.fail.FailSubFragmentProxy;
import com.bytedance.android.annie.monitor.SlardarMonitorUtils;
import com.bytedance.android.annie.param.JsGsonMap;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.HybridKitType;
import com.bytedance.android.annie.scheme.vo.refactor.PageType;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class AnnieCard extends HybridCard implements InterfaceC1423080n1j {
    public CardParamVoNew a;
    public final C1538380q1h b;
    public InterfaceC1538840q2R c;
    public final Map<String, Map<String, String>> d;
    public long e;
    public String f;
    public InterfaceC1538090q1E g;
    public final List<InterfaceC1418980mv7> h;
    public Map<String, ? extends Object> i;
    public String j;
    public final boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5260m;
    public boolean n;
    public boolean o;
    public Uri p;
    public FailSubFragmentProxy q;
    public ViewGroup r;
    public final C1458620nx3 s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5261t;
    public volatile boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public View.OnClickListener y;
    public View.OnTouchListener z;

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ Map getExtraPerfInfo() {
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final boolean isAnnieXCard() {
        return false;
    }

    @Override // X.InterfaceC1423080n1j
    public final void onInjectShareInfo(ShareInfo shareInfo) {
    }

    public final C1538380q1h getMAnnieContext() {
        return this.b;
    }

    public final CardParamVoNew getMHybridParamVoNew() {
        return this.a;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public String getBizKey() {
        return this.b.getBizKey();
    }

    private final IJSBridgeManager getJSBridgeManger() {
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if (mCurrentHybridComponent != null) {
            return ((BaseHybridComponent) mCurrentHybridComponent).getJSBridgeManger();
        }
        return null;
    }

    private final String getUrl() {
        CardParamVoNew cardParamVoNew = this.a;
        if (cardParamVoNew != null) {
            return cardParamVoNew.getUrl();
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final boolean canGoBack() {
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if (mCurrentHybridComponent != null) {
            return mCurrentHybridComponent.canGoBack();
        }
        return false;
    }

    public final PageType getPageType() {
        CardParamVoNew cardParamVoNew = this.a;
        if (cardParamVoNew != null) {
            return cardParamVoNew.LJJJJJ();
        }
        return null;
    }

    public final InterfaceC1539270q38 getPerfEvent() {
        return (InterfaceC1539270q38) this.f5261t.getValue();
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void goBack() {
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if (mCurrentHybridComponent != null) {
            mCurrentHybridComponent.goBack();
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void hide() {
        super.hide();
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if (mCurrentHybridComponent != null) {
            mCurrentHybridComponent.hide();
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final boolean isPopup() {
        if (getPageType() == PageType.POPUP) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void onPause() {
        BaseHybridComponent baseHybridComponent;
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if ((mCurrentHybridComponent instanceof BaseHybridComponent) && (baseHybridComponent = (BaseHybridComponent) mCurrentHybridComponent) != null) {
            baseHybridComponent.onPause();
        }
    }

    @Override // X.InterfaceC1423080n1j
    public final void onRefresh() {
        this.b.LIZLLL.LJ("AnnieCard", "===onRefresh:===");
        load(null, null);
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void show() {
        super.show();
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if (mCurrentHybridComponent != null) {
            mCurrentHybridComponent.show();
        }
    }

    public final void LIZJ() {
        if (getPageType() != PageType.CARD) {
            FailSubFragmentProxy failSubFragmentProxy = this.q;
            if (failSubFragmentProxy != null) {
                failSubFragmentProxy.LIZJ();
                return;
            }
            return;
        }
        ThreadUtils.LIZJ(new Runnable() { // from class: X.0q31
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                FailSubFragmentProxy failSubFragmentProxy2 = this.a.q;
                if (failSubFragmentProxy2 != null && (view = failSubFragmentProxy2.LIZJ) != null) {
                    view.setVisibility(8);
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC1538840q2R interfaceC1538840q2R = this.c;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onAttachedToWindow(this.b.getUrl());
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void unRegisterCrashMonitor() {
        String url;
        super.unRegisterCrashMonitor();
        CardParamVoNew cardParamVoNew = this.a;
        if (cardParamVoNew != null && (url = cardParamVoNew.getUrl()) != null) {
            SlardarMonitorUtils.LIZJ(url);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void registerCrashMonitor() {
        String url;
        HybridKitType hybridKitType;
        String str;
        super.registerCrashMonitor();
        CardParamVoNew cardParamVoNew = this.a;
        if (cardParamVoNew != null && (url = cardParamVoNew.getUrl()) != null) {
            Set<String> set = SlardarMonitorUtils.LIZ;
            CardParamVoNew cardParamVoNew2 = this.a;
            if (cardParamVoNew2 != null) {
                hybridKitType = cardParamVoNew2.a;
            } else {
                hybridKitType = null;
            }
            if (hybridKitType == HybridKitType.LYNX) {
                str = "lynx";
            } else {
                str = "H5";
            }
            SlardarMonitorUtils.LIZIZ(url, "view", str);
        }
    }

    public final void LIZLLL() {
        IHybridComponent.HybridType hybridType;
        IHybridComponent.HybridType hybridType2;
        BaseHybridComponent baseHybridComponent;
        CardParamVoNew cardParamVoNew = this.a;
        if (cardParamVoNew != null) {
            if (cardParamVoNew.a == HybridKitType.LYNX) {
                hybridType = IHybridComponent.HybridType.LYNX;
            } else {
                hybridType = IHybridComponent.HybridType.H5;
            }
            IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
            if (mCurrentHybridComponent != null) {
                hybridType2 = mCurrentHybridComponent.hybridType();
            } else {
                hybridType2 = null;
            }
            if (hybridType2 == hybridType) {
                CardParamVoNew cardParamVoNew2 = this.a;
                if (cardParamVoNew2 != null) {
                    IHybridComponent mCurrentHybridComponent2 = getMCurrentHybridComponent();
                    if ((mCurrentHybridComponent2 instanceof BaseHybridComponent) && (baseHybridComponent = (BaseHybridComponent) mCurrentHybridComponent2) != null) {
                        baseHybridComponent.updateHybridParamsNew(cardParamVoNew2);
                        return;
                    }
                    return;
                }
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            IHybridComponent mCurrentHybridComponent3 = getMCurrentHybridComponent();
            if (mCurrentHybridComponent3 != null) {
                mCurrentHybridComponent3.release();
            }
            setMCurrentHybridComponent(null);
            LIZ(hybridType);
        }
        C1538420q1l c1538420q1l = this.b.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===initView end: ");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJFF("AnnieCard", "init_view_end", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void onResume() {
        long j;
        int i;
        BaseHybridComponent baseHybridComponent;
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if ((mCurrentHybridComponent instanceof BaseHybridComponent) && (baseHybridComponent = (BaseHybridComponent) mCurrentHybridComponent) != null) {
            baseHybridComponent.onResume();
        }
        if (this.x) {
            CardCustomMonitorKey cardCustomMonitorKey = CardCustomMonitorKey.UserOpenTime;
            Bundle bundle = this.b.getBundle();
            if (bundle != null) {
                j = bundle.getLong("open_time");
            } else {
                j = 0;
            }
            setCustomMonitorKey(cardCustomMonitorKey, Long.valueOf(j));
            CardCustomMonitorKey cardCustomMonitorKey2 = CardCustomMonitorKey.LoadScene;
            if (isPreRender()) {
                i = 2;
            } else {
                i = 0;
            }
            setCustomMonitorKey(cardCustomMonitorKey2, Integer.valueOf(i));
            this.x = false;
        }
        setCustomMonitorKey(CardCustomMonitorKey.DidAppear, Long.valueOf(System.currentTimeMillis()));
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void release() {
        boolean z;
        CardParamVoNew cardParamVoNew;
        String str;
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        if (this.u) {
            return;
        }
        this.u = true;
        ExternalAddJsEventHelper.LIZ();
        String str2 = this.j;
        if (str2 != null) {
            Lazy lazy = ContainerInitialPropsManager.LIZ;
            ((HashMap) ContainerInitialPropsManager.LIZ.getValue()).remove(str2);
        }
        super.release();
        String url = this.b.getUrl();
        if (url != null && url.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC1539270q38 perfEvent = getPerfEvent();
            String url2 = this.b.getUrl();
            Intrinsics.checkNotNull(url2);
            perfEvent.LJJLIIIJILLIZJL(url2);
        } else {
            this.b.LIZLLL.LJ("AnnieCard", "annie card released but url is null");
        }
        InterfaceC1538840q2R interfaceC1538840q2R = this.c;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onRelease();
        }
        if (!this.d.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (Map.Entry entry : ((LinkedHashMap) this.d).entrySet()) {
                String str3 = (String) entry.getKey();
                Map<String, String> map = (Map) entry.getValue();
                if (!map.containsKey("duration")) {
                    map.put("duration", String.valueOf(jCurrentTimeMillis - this.e));
                }
                ((InterfaceC937980aPJ) getService(InterfaceC937980aPJ.class)).logV3(str3, map);
            }
            ((LinkedHashMap) this.d).clear();
        }
        InterfaceC1483720obX interfaceC1483720obX = this.b.LIZ;
        if (interfaceC1483720obX != null) {
            interfaceC1483720obX.dispose();
        }
        this.b.setCommonLifecycle(null);
        this.c = null;
        this.l = -1;
        setMReleasedFlag(true);
        this.b.LIZLLL.LJ("AnnieCard", "AnnieCard release");
        this.g = null;
        ((ArrayList) this.h).clear();
        C1458620nx3 c1458620nx3 = this.s;
        if (c1458620nx3 != null) {
            Context context = getContext();
            if ((context instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                lifecycle.removeObserver(c1458620nx3);
            }
        }
        CardParamVoNew cardParamVoNew2 = this.a;
        if (cardParamVoNew2 != null && cardParamVoNew2.LIZLLL() && (cardParamVoNew = this.a) != null && (str = (String) cardParamVoNew.x1.getValue()) != null) {
            WeakReference<AnnieCard> weakReferenceRemove = C0IQH.LIZ.remove(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove(url=");
            sb.append(str);
            sb.append(") = ");
            sb.append(weakReferenceRemove);
            C1484260ocP.LIZLLL("Annie_ComponentRecord", StringBuilderCache.release(sb), false);
        }
        ComponentCallbacks2C1483200oah componentCallbacks2C1483200oah = ComponentCallbacks2C1483200oah.a;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        componentCallbacks2C1483200oah.LIZ(context2);
    }

    public final void setDialogWidth(int i) {
        this.v = i;
    }

    public final void setErrorPageRoot(ViewGroup viewGroup) {
        this.r = viewGroup;
    }

    public final void setMHybridParamVoNew(CardParamVoNew cardParamVoNew) {
        this.a = cardParamVoNew;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final <T extends InterfaceC646602Xl> T getService(Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) Annie.LJIIIZ(clazz, getBizKey());
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void onRedirectSuccess(final String longScheme) {
        Intrinsics.checkNotNullParameter(longScheme, "longScheme");
        ThreadUtils.LIZJ(new Runnable() { // from class: X.0q2Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnnieCard annieCard = this.a;
                if (annieCard.f5260m) {
                    C1538420q1l c1538420q1l = annieCard.getMAnnieContext().LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadScheme() has been invoked during the redirection of ");
                    sb.append(longScheme);
                    sb.append(", resulting in onRedirectSuccess() directly return!");
                    c1538420q1l.LJ("AnnieCard", StringBuilderCache.release(sb));
                    return;
                }
                annieCard.p = Uri.parse(longScheme);
                AnnieCard annieCard2 = this.a;
                if (!annieCard2.n) {
                    C1538420q1l c1538420q1l2 = annieCard2.getMAnnieContext().LIZLLL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load() has not been invoked during the redirection of ");
                    sb2.append(longScheme);
                    sb2.append(". Only parameters and views will be initialized!");
                    c1538420q1l2.LJ("AnnieCard", StringBuilderCache.release(sb2));
                    AnnieCard annieCard3 = this.a;
                    Uri uri = Uri.parse(longScheme);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(longScheme)");
                    annieCard3.setMHybridParamVoNew(C1538310q1a.LIZ(uri, null));
                    this.a.LIZLLL();
                    return;
                }
                Uri uri2 = Uri.parse(longScheme);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(longScheme)");
                HybridCard.loadSchema$default(annieCard2, uri2, null, 2, null);
            }
        });
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.y = onClickListener;
        View hybridView = getHybridView();
        if (hybridView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hybridView, onClickListener);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if (mCurrentHybridComponent != null) {
            mCurrentHybridComponent.setOnScrollChangeListener(l);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void updateActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IJSBridgeManager jSBridgeManger = getJSBridgeManger();
        if (jSBridgeManger != null) {
            jSBridgeManger.updateActivity(activity);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if (mCurrentHybridComponent != null) {
            mCurrentHybridComponent.updateData(data);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void updateGlobalProps(Map<String, ? extends Object> map) {
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if (mCurrentHybridComponent != null) {
            mCurrentHybridComponent.updateGlobalProps(map);
        }
    }

    public final void setErrorPageCloseHandler(Function0<Unit> closeHandler) {
        Intrinsics.checkNotNullParameter(closeHandler, "closeHandler");
        FailSubFragmentProxy failSubFragmentProxy = this.q;
        if ((failSubFragmentProxy instanceof FailSubFragmentProxy) && failSubFragmentProxy != null && failSubFragmentProxy.LJFF == null) {
            failSubFragmentProxy.LJFF = closeHandler;
        }
    }

    public final void setErrorPageRetryHandler(Function0<Unit> retryHandler) {
        Intrinsics.checkNotNullParameter(retryHandler, "retryHandler");
        FailSubFragmentProxy failSubFragmentProxy = this.q;
        if ((failSubFragmentProxy instanceof FailSubFragmentProxy) && failSubFragmentProxy != null && failSubFragmentProxy.LJ == null) {
            failSubFragmentProxy.LJ = retryHandler;
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public void setJSBridgeListener(InterfaceC1418980mv7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.h).add(listener);
        IJSBridgeManager jSBridgeManger = getJSBridgeManger();
        if (jSBridgeManger != null) {
            listener.onJSBridgeCreated(jSBridgeManger);
        }
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        View.OnTouchListener viewOnTouchListenerC825390WJi;
        if (onTouchListener != null && C1254720ieB.LIZIZ) {
            viewOnTouchListenerC825390WJi = new ViewOnTouchListenerC825390WJi(onTouchListener);
        } else {
            viewOnTouchListenerC825390WJi = onTouchListener;
        }
        super.setOnTouchListener(viewOnTouchListenerC825390WJi);
        this.z = onTouchListener;
        View hybridView = getHybridView();
        if (hybridView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hybridView, onTouchListener);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, X.AnonymousClass0489, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.car.ann64", "com_bytedance_android_annie_card_AnnieCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void registerLynxLifecycleCallback(InterfaceC1538090q1E lynxCallback) {
        BaseHybridComponent baseHybridComponent;
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        IHybridComponent.HybridType hybridType = null;
        if (mCurrentHybridComponent != null) {
            hybridType = mCurrentHybridComponent.hybridType();
        }
        if (hybridType == IHybridComponent.HybridType.LYNX) {
            IHybridComponent mCurrentHybridComponent2 = getMCurrentHybridComponent();
            if ((mCurrentHybridComponent2 instanceof BaseHybridComponent) && (baseHybridComponent = (BaseHybridComponent) mCurrentHybridComponent2) != null) {
                baseHybridComponent.registerLifecycleCallback(lynxCallback);
            }
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void registerWebLifecycleCallback(InterfaceC1538090q1E webCallback) {
        BaseHybridComponent baseHybridComponent;
        Intrinsics.checkNotNullParameter(webCallback, "webCallback");
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        IHybridComponent.HybridType hybridType = null;
        if (mCurrentHybridComponent != null) {
            hybridType = mCurrentHybridComponent.hybridType();
        }
        if (hybridType == IHybridComponent.HybridType.H5) {
            IHybridComponent mCurrentHybridComponent2 = getMCurrentHybridComponent();
            if ((mCurrentHybridComponent2 instanceof BaseHybridComponent) && (baseHybridComponent = (BaseHybridComponent) mCurrentHybridComponent2) != null) {
                baseHybridComponent.registerLifecycleCallback(webCallback);
                return;
            }
            return;
        }
        this.g = webCallback;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, X.AnonymousClass0489, X.InterfaceC1486820ogX
    public void setRadius(float f) {
        Boolean boolLIZ = AnnieConfigSettingKeys.ANNIE_CARD_USE_CLIP_PATH.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIE_CARD_USE_CLIP_PATH.value");
        if (boolLIZ.booleanValue()) {
            super.setRadius(f);
            return;
        }
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if (mCurrentHybridComponent == null) {
            return;
        }
        mCurrentHybridComponent.setRadius(f);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Object objValueOf;
        super.onConfigurationChanged(configuration);
        if (getPageType() != PageType.POPUP) {
            C1538420q1l c1538420q1l = this.b.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConfigurationChanged, widthDp:");
            Object objValueOf2 = GeckoXAdapter.INVALID_BUCKET_ID;
            if (configuration != null) {
                objValueOf = Integer.valueOf(configuration.screenWidthDp);
            } else {
                objValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            sb.append(objValueOf);
            sb.append(", heightDp: ");
            if (configuration != null) {
                objValueOf2 = Integer.valueOf(configuration.screenHeightDp);
            }
            sb.append(objValueOf2);
            c1538420q1l.LJ("AnnieCard", StringBuilderCache.release(sb));
            this.b.LJ.LIZJ(configuration, this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        if (this.k) {
            Paint paint = new Paint();
            paint.setStrokeWidth(6.0f);
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF0000"));
            canvas2.drawLine(0.0f, 0.0f, getWidth(), 0.0f, paint);
            canvas2 = canvas2;
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), paint);
            canvas2.drawLine(getWidth(), 0.0f, getWidth(), getHeight(), paint);
            canvas2.drawLine(0.0f, getHeight(), getWidth(), getHeight(), paint);
        }
        super.onDraw(canvas2);
    }

    public final void LIZIZ(String theme) {
        PageType pageTypeLJJJJJ;
        boolean z;
        String strLJIIJ;
        Intrinsics.checkNotNullParameter(theme, "theme");
        if (this.q != null) {
            return;
        }
        ViewGroup viewGroup = this.r;
        if (viewGroup == null || getPageType() == null || getPageType() == PageType.CARD) {
            viewGroup = this;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Pair[] pairArr = new Pair[4];
        boolean z2 = false;
        pairArr[0] = TuplesKt.to("theme", theme);
        CardParamVoNew cardParamVoNew = this.a;
        if (cardParamVoNew != null) {
            pageTypeLJJJJJ = cardParamVoNew.LJJJJJ();
        } else {
            pageTypeLJJJJJ = null;
        }
        if (pageTypeLJJJJJ == PageType.POPUP) {
            z = true;
        } else {
            z = false;
        }
        pairArr[1] = TuplesKt.to("is_popup", String.valueOf(z));
        CardParamVoNew cardParamVoNew2 = this.a;
        if (cardParamVoNew2 != null && (strLJIIJ = cardParamVoNew2.LJIIJ()) != null && StringsKt__StringsKt.contains$default((CharSequence) strLJIIJ, (CharSequence) "gravity=bottom", false, 2, (Object) null)) {
            z2 = true;
        }
        pairArr[2] = TuplesKt.to("is_bottom_popup", String.valueOf(z2));
        pairArr[3] = TuplesKt.to("popup_width", String.valueOf(this.v));
        final FailSubFragmentProxy failSubFragmentProxyLIZ = C1538880q2V.LIZ(viewGroup, context, MapsKt__MapsKt.hashMapOf(pairArr), getBizKey());
        ThreadUtils.LIZJ(new Runnable() { // from class: X.0q35
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                failSubFragmentProxyLIZ.LIZ();
            }
        });
        this.q = failSubFragmentProxyLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0275  */
    /* JADX WARN: Type inference failed for: r12v3, types: [T, java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v13, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v16, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [com.bytedance.android.annie.card.AnnieCard$getBaseLifecycle$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final com.bytedance.android.annie.api.card.IHybridComponent.HybridType r22) {
        /*
            Method dump skipped, instructions count: 958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.card.AnnieCard.LIZ(com.bytedance.android.annie.api.card.IHybridComponent$HybridType):void");
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void updateScreenMetrics(int i, int i2) {
        BaseHybridComponent baseHybridComponent;
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if ((mCurrentHybridComponent instanceof BaseHybridComponent) && (baseHybridComponent = (BaseHybridComponent) mCurrentHybridComponent) != null) {
            baseHybridComponent.updateScreenMetrics(i, i2);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final <T extends InterfaceC646602Xl> void registerService(Class<? extends InterfaceC646602Xl> clazz, T obj) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Annie.LJIIL(clazz, obj, getBizKey());
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void visibleChange(boolean z, String visibleChangeReason) throws JSONException {
        Intrinsics.checkNotNullParameter(visibleChangeReason, "visibleChangeReason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("visible", z);
        jSONObject.put("source", visibleChangeReason);
        sendJsEvent("pageVisibilityChange", jSONObject);
        if (z) {
            sendJsEvent("viewAppeared", new JSONObject());
        } else {
            sendJsEvent("viewDisappeared", new JSONObject());
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void load(String str, Map<String, ? extends Object> map) {
        String str2;
        String str3;
        setCustomMonitorKey(CardCustomMonitorKey.HasReload, Integer.valueOf(isLoaded() ? 1 : 0));
        this.n = true;
        if (map != null) {
            this.i = map;
        }
        if (this.i == null && (str3 = this.j) != null) {
            Lazy lazy = ContainerInitialPropsManager.LIZ;
            JsonObject jsonObject = (JsonObject) ((HashMap) ContainerInitialPropsManager.LIZ.getValue()).get(str3);
            if (jsonObject != null) {
                Lazy lazy2 = UtilsKt.LIZ;
                this.i = new JsGsonMap(jsonObject);
            }
        }
        C1538420q1l c1538420q1l = this.b.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===load: ");
        if (str == null) {
            str2 = "empty";
        } else {
            str2 = str;
        }
        sb.append(str2);
        sb.append("===");
        c1538420q1l.LJ("AnnieCard", StringBuilderCache.release(sb));
        if (map == null) {
            map = this.i;
        }
        super.load(str, map);
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void showErrorPage(Function0<Unit> retryHandler, String theme) {
        Function0<Unit> function0;
        View view;
        Intrinsics.checkNotNullParameter(retryHandler, "retryHandler");
        Intrinsics.checkNotNullParameter(theme, "theme");
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sjb", "light", "dark"}).contains(theme)) {
            return;
        }
        LIZIZ(theme);
        FailSubFragmentProxy failSubFragmentProxy = this.q;
        if (failSubFragmentProxy != null && (view = failSubFragmentProxy.LIZJ) != null) {
            view.setVisibility(0);
        }
        FailSubFragmentProxy failSubFragmentProxy2 = this.q;
        if (failSubFragmentProxy2 != null) {
            failSubFragmentProxy2.LIZLLL();
        }
        FailSubFragmentProxy failSubFragmentProxy3 = this.q;
        if (!(failSubFragmentProxy3 instanceof FailSubFragmentProxy)) {
            failSubFragmentProxy3 = null;
        }
        if (failSubFragmentProxy3 != null && failSubFragmentProxy3.LJ == null) {
            failSubFragmentProxy3.LJ = retryHandler;
        }
        FailSubFragmentProxy failSubFragmentProxy4 = this.q;
        if ((failSubFragmentProxy4 instanceof FailSubFragmentProxy) && failSubFragmentProxy4 != null && (function0 = this.b.LIZIZ) != null && failSubFragmentProxy4.LJFF == null) {
            failSubFragmentProxy4.LJFF = function0;
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void loadSchema(Uri schema, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1538420q1l c1538420q1l = this.b.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===loadSchema:");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("====");
        c1538420q1l.LJ("AnnieCard", StringBuilderCache.release(sb));
        String host = schema.getHost();
        if (host != null && StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "webcast_redirect", false, 2, (Object) null)) {
            if (C1482800oa3.LIZIZ().LIZ.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(schema);
                sb2.append("需要重定向，不支持直接加载！");
                C1422730n1A.LIZ(StringBuilderCache.release(sb2));
            }
            C1538420q1l c1538420q1l2 = this.b.LIZLLL;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(schema);
            sb3.append(" needs to be redirected and should not be loaded directly!");
            c1538420q1l2.LIZ("AnnieCard", StringBuilderCache.release(sb3));
            return;
        }
        this.f5260m = true;
        super.loadSchema(schema, map);
        this.a = C1538310q1a.LIZ(schema, null);
        this.p = schema;
        LIZLLL();
        load(null, map);
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final boolean updateParam(String key, Object value) {
        Uri uri;
        Uri uriBuild;
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.p == null || key.length() == 0 || (uri = this.p) == null) {
            return false;
        }
        String strValueOf = String.valueOf(uri);
        if (strValueOf.length() == 0) {
            return false;
        }
        if (C18D7.LIZ(this.p, key)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(key);
            sb.append("=[^&]*)");
            Regex regex = new Regex(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(key);
            sb2.append('=');
            sb2.append(value);
            Uri uri2 = Uri.parse(regex.replace(strValueOf, StringBuilderCache.release(sb2)));
            this.p = uri2;
            if (uri2 != null) {
                Intrinsics.checkNotNull(uri2);
                HybridCard.loadSchema$default(this, uri2, null, 2, null);
            }
        } else {
            Uri uri3 = this.p;
            if (uri3 != null && (builderBuildUpon = uri3.buildUpon()) != null && (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter(key, value.toString())) != null) {
                uriBuild = builderAppendQueryParameter.build();
            } else {
                uriBuild = null;
            }
            this.p = uriBuild;
            if (uriBuild != null) {
                Intrinsics.checkNotNull(uriBuild);
                HybridCard.loadSchema$default(this, uriBuild, null, 2, null);
                return true;
            }
        }
        return true;
    }

    public final void LJ(int i, String str) {
        String str2;
        BaseHybridComponent baseHybridComponent;
        String url;
        String strLJIIJ;
        C1538420q1l c1538420q1l;
        CardParamVoNew cardParamVoNewLIZ;
        CardParamVoNew cardParamVoNew = this.a;
        if (cardParamVoNew != null && cardParamVoNew.a == HybridKitType.LYNX) {
            String str3 = cardParamVoNew.c;
            if ((!StringsKt__StringsKt.isBlank(str3)) && str3 != null) {
                InterfaceC1538840q2R interfaceC1538840q2R = this.c;
                if (interfaceC1538840q2R != null) {
                    interfaceC1538840q2R.onInnerFallback(i, str);
                }
                InterfaceC1538840q2R interfaceC1538840q2R2 = this.c;
                if (interfaceC1538840q2R2 != null) {
                    interfaceC1538840q2R2.onInit(this.b);
                }
                InterfaceC1538840q2R interfaceC1538840q2R3 = this.c;
                if (interfaceC1538840q2R3 != null) {
                    interfaceC1538840q2R3.onBeforeOpenContainer();
                }
                InterfaceC1538840q2R interfaceC1538840q2R4 = this.c;
                if (interfaceC1538840q2R4 != null) {
                    interfaceC1538840q2R4.onPrepareInitDataStart(str3, "", true);
                }
            }
        }
        CardParamVoNew cardParamVoNew2 = this.a;
        if (cardParamVoNew2 != null) {
            str2 = cardParamVoNew2.c;
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
            if (mCurrentHybridComponent != null) {
                mCurrentHybridComponent.release();
            }
            setMCurrentHybridComponent(null);
            if (str2 != null) {
                if (C1486200ofX.LJFF(str2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sslocal://webcast_webview?type=card&hybrid_type=h5&url=");
                    sb.append(Uri.encode(str2));
                    Uri uri = Uri.parse(StringBuilderCache.release(sb));
                    Intrinsics.checkNotNullExpressionValue(uri, "uri");
                    cardParamVoNewLIZ = C1538310q1a.LIZ(uri, null);
                } else {
                    Uri uri2 = Uri.parse(str2);
                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(it)");
                    cardParamVoNewLIZ = C1538310q1a.LIZ(uri2, null);
                }
                this.a = cardParamVoNewLIZ;
            }
            CardParamVoNew cardParamVoNew3 = this.a;
            if (cardParamVoNew3 != null && (url = cardParamVoNew3.getUrl()) != null) {
                CardParamVoNew cardParamVoNew4 = this.a;
                if (cardParamVoNew4 != null) {
                    strLJIIJ = cardParamVoNew4.LJIIJ();
                } else {
                    strLJIIJ = null;
                }
                if (LiveSecLinkManager.LIZIZ(url, strLJIIJ, getBizKey())) {
                    C1538380q1h c1538380q1h = this.b;
                    if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("invalid scheme ");
                        sb2.append(strLJIIJ);
                        c1538420q1l.LIZ("AnnieCard", StringBuilderCache.release(sb2));
                    }
                    InterfaceC1538840q2R interfaceC1538840q2R5 = this.c;
                    if (interfaceC1538840q2R5 != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("invalid scheme ");
                        sb3.append(strLJIIJ);
                        interfaceC1538840q2R5.onContainerError(null, LivePhotoEditExperiments.DEFAULT, StringBuilderCache.release(sb3));
                    }
                }
            }
            LIZ(IHybridComponent.HybridType.H5);
            InterfaceC1538090q1E interfaceC1538090q1E = this.g;
            if (interfaceC1538090q1E != null) {
                IHybridComponent mCurrentHybridComponent2 = getMCurrentHybridComponent();
                if ((mCurrentHybridComponent2 instanceof WebComponent) && (baseHybridComponent = (BaseHybridComponent) mCurrentHybridComponent2) != null) {
                    baseHybridComponent.registerLifecycleCallback(interfaceC1538090q1E);
                }
            }
            IHybridComponent mCurrentHybridComponent3 = getMCurrentHybridComponent();
            if (mCurrentHybridComponent3 != null) {
                mCurrentHybridComponent3.load(null, this.i);
                return;
            }
            return;
        }
        FailSubFragmentProxy failSubFragmentProxy = this.q;
        if (failSubFragmentProxy != null) {
            failSubFragmentProxy.LIZLLL();
        }
        InterfaceC1538840q2R interfaceC1538840q2R6 = this.c;
        if (interfaceC1538840q2R6 == null) {
            return;
        }
        interfaceC1538840q2R6.onFallback(i, str);
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void setCustomMonitorKey(CardCustomMonitorKey key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.b.getMonitorID() == null) {
        }
        String monitorID = this.b.getMonitorID();
        Intrinsics.checkNotNull(monitorID);
        InterfaceC1538470q1q interfaceC1538470q1qLJJJLIIL = ((InterfaceC1482660oZp) getService(InterfaceC1482660oZp.class)).LJJJLIIL();
        C1538420q1l c1538420q1l = this.b.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCustomMonitorKey ");
        sb.append(key);
        sb.append(", value: ");
        sb.append(value);
        sb.append(", monitorId: ");
        sb.append(monitorID);
        c1538420q1l.LJ("AnnieCard", StringBuilderCache.release(sb));
        switch (C1538970q2e.LIZ[key.ordinal()]) {
            case 1:
                if (!this.o) {
                    this.o = true;
                    if (value instanceof Long) {
                        Number number = (Number) value;
                        interfaceC1538470q1qLJJJLIIL.LIZ(monitorID, "open_time", number.longValue());
                        Bundle bundle = this.b.getBundle();
                        if (bundle != null) {
                            bundle.putString("has_reload", value.toString());
                        }
                        Bundle bundle2 = this.b.getBundle();
                        if (bundle2 != null) {
                            bundle2.putLong("real_open_time", number.longValue());
                            break;
                        }
                    } else {
                        C1538420q1l c1538420q1l2 = this.b.LIZLLL;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setCustomMonitorKey ");
                        sb2.append(key);
                        sb2.append(", typeof value is not Long, do nothing");
                        c1538420q1l2.LJ("AnnieCard", StringBuilderCache.release(sb2));
                        break;
                    }
                }
                break;
            case 2:
                if (value instanceof Long) {
                    interfaceC1538470q1qLJJJLIIL.LIZ(monitorID, "user_open_time", ((Number) value).longValue());
                    Bundle bundle3 = this.b.getBundle();
                    if (bundle3 != null) {
                        bundle3.putString("user_open_time", value.toString());
                        break;
                    }
                } else {
                    C1538420q1l c1538420q1l3 = this.b.LIZLLL;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("setCustomMonitorKey ");
                    sb3.append(key);
                    sb3.append(", typeof value is not Long, do nothing");
                    c1538420q1l3.LJ("AnnieCard", StringBuilderCache.release(sb3));
                    break;
                }
                break;
            case 3:
                if (value instanceof Integer) {
                    interfaceC1538470q1qLJJJLIIL.LIZLLL(monitorID, ((Number) value).intValue());
                    break;
                } else {
                    C1538420q1l c1538420q1l4 = this.b.LIZLLL;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("setCustomMonitorKey ");
                    sb4.append(key);
                    sb4.append(", typeof value is not Int, do nothing");
                    c1538420q1l4.LJ("AnnieCard", StringBuilderCache.release(sb4));
                    break;
                }
            case 4:
                interfaceC1538470q1qLJJJLIIL.LIZIZ(monitorID, "is_container_preload", value.toString());
                Bundle bundle4 = this.b.getBundle();
                if (bundle4 != null) {
                    bundle4.putString("is_container_preload", value.toString());
                    break;
                }
                break;
            case 5:
                interfaceC1538470q1qLJJJLIIL.LIZIZ(monitorID, "is_user_open", value.toString());
                Bundle bundle5 = this.b.getBundle();
                if (bundle5 != null) {
                    bundle5.putString("is_user_open", value.toString());
                    break;
                }
                break;
            case 6:
                if (value instanceof Integer) {
                    interfaceC1538470q1qLJJJLIIL.LIZJ(monitorID, "is_prerender", ((Number) value).intValue());
                    Bundle bundle6 = this.b.getBundle();
                    if (bundle6 != null) {
                        bundle6.putString("is_prerender", value.toString());
                        break;
                    }
                } else {
                    C1538420q1l c1538420q1l5 = this.b.LIZLLL;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("setCustomMonitorKey ");
                    sb5.append(key);
                    sb5.append(", typeof value is not Int, do nothing");
                    c1538420q1l5.LJ("AnnieCard", StringBuilderCache.release(sb5));
                    break;
                }
                break;
            case 7:
                interfaceC1538470q1qLJJJLIIL.LIZIZ(monitorID, "has_reload", value.toString());
                Bundle bundle7 = this.b.getBundle();
                if (bundle7 != null) {
                    bundle7.putString("has_reload", value.toString());
                    break;
                }
                break;
            case 8:
                interfaceC1538470q1qLJJJLIIL.LIZIZ(monitorID, "hint_seclink", value.toString());
                Bundle bundle8 = this.b.getBundle();
                if (bundle8 != null) {
                    bundle8.putString("hint_seclink", value.toString());
                    break;
                }
                break;
            case 9:
                if (value instanceof Long) {
                    interfaceC1538470q1qLJJJLIIL.LIZ(monitorID, "containerview_didappear", ((Number) value).longValue());
                    break;
                } else {
                    C1538420q1l c1538420q1l6 = this.b.LIZLLL;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("setCustomMonitorKey ");
                    sb6.append(key);
                    sb6.append(", typeof value is not Long, do nothing");
                    c1538420q1l6.LJ("AnnieCard", StringBuilderCache.release(sb6));
                    break;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0nx3, androidx.lifecycle.LifecycleObserver] */
    public AnnieCard(final Context context, CardParamVoNew cardParamVoNew, C1538380q1h mAnnieContext) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mAnnieContext, "mAnnieContext");
        this.a = cardParamVoNew;
        this.b = mAnnieContext;
        this.c = mAnnieContext.getCommonLifecycle();
        this.d = new LinkedHashMap();
        this.f = "";
        this.h = new ArrayList();
        Boolean boolLIZ = AnnieConfigSettingKeys.STROKE_SWITCH.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "STROKE_SWITCH.value");
        boolean zBooleanValue = boolLIZ.booleanValue();
        this.k = zBooleanValue;
        this.l = -1;
        this.f5261t = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 1));
        this.v = -1;
        this.x = true;
        C1538420q1l c1538420q1l = mAnnieContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===init start: ");
        String url = getUrl();
        sb.append(url == null ? "empty" : url);
        sb.append("===");
        c1538420q1l.LJFF("AnnieCard", "init_annie_card", StringBuilderCache.release(sb));
        InterfaceC1538840q2R interfaceC1538840q2R = this.c;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onContainerInitEnd();
        }
        ExternalAddJsEventHelper.LIZIZ();
        if (mAnnieContext.LIZIZ == null) {
            mAnnieContext.LIZIZ = new ALambdaS862S0100000_31(this, 12);
        }
        LIZLLL();
        if (zBooleanValue) {
            setWillNotDraw(false);
            setPadding(6, 6, 6, 6);
        }
        ComponentCallbacks2C1483200oah componentCallbacks2C1483200oah = ComponentCallbacks2C1483200oah.a;
        synchronized (ComponentCallbacks2C1483200oah.c) {
            if (ComponentCallbacks2C1483200oah.b == 0) {
                context.registerComponentCallbacks(componentCallbacks2C1483200oah);
            }
            ComponentCallbacks2C1483200oah.b++;
        }
        Boolean boolLIZ2 = AnnieConfigSettingKeys.MEMORY_LEAK_REPORTER.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ2, "MEMORY_LEAK_REPORTER.value");
        if (boolLIZ2.booleanValue()) {
            ?? r1 = new ByteXGenericLifecycleObserver() { // from class: X.0nx3
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onActivityDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onActivityDestroy() {
                    final AnnieCard annieCard = this;
                    final Context context2 = context;
                    TimonTransmit.android_view_View_postDelayed(annieCard, new Runnable() { // from class: X.0nx2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            String path;
                            String url2;
                            if (!annieCard.u) {
                                Context context3 = context2;
                                Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                                ComponentName componentName = ((Activity) context3).getComponentName();
                                CardParamVoNew mHybridParamVoNew = annieCard.getMHybridParamVoNew();
                                String url3 = null;
                                if (mHybridParamVoNew == null || (url2 = mHybridParamVoNew.getUrl()) == null || url2.length() <= 0 || (path = Uri.parse(url2).getPath()) == null) {
                                    path = "";
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("发生了内存泄露: Activity#onDestroy() 之后未释放AnnieCard, 可点击页面右上角标志A-Lynx->容器设置->关闭内存泄露检测 禁止抛出此异常; 该泄露场景严重时会造成OOM崩溃, \n Activity: ");
                                sb2.append(componentName);
                                sb2.append("\n 泄露的页面是 ");
                                sb2.append(path);
                                String strRelease = StringBuilderCache.release(sb2);
                                C1484260ocP.LIZIZ("AnnieCard", strRelease, false);
                                InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) annieCard.getService(InterfaceC1482660oZp.class)).LJZ();
                                AnnieCard annieCard2 = annieCard;
                                CardParamVoNew mHybridParamVoNew2 = annieCard2.getMHybridParamVoNew();
                                if (mHybridParamVoNew2 != null) {
                                    url3 = mHybridParamVoNew2.getUrl();
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
                                jSONObject.put("activity", componentName);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("msg", strRelease);
                                interfaceC1458630nx4LJZ.LIZ(annieCard2, "event_annie_debug_memory_leak", url3, jSONObject, jSONObject2, null, 0);
                                if (C1482800oa3.LIZIZ().LIZ.LIZ) {
                                    Context context4 = context2;
                                    if (context4 != null && !TextUtils.isEmpty(strRelease)) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context4, strRelease, 0));
                                    }
                                    Boolean boolLIZ3 = AnnieConfigSettingKeys.MEMORY_LEAK_CHECKER.LIZ();
                                    Intrinsics.checkNotNullExpressionValue(boolLIZ3, "MEMORY_LEAK_CHECKER.value");
                                    if (boolLIZ3.booleanValue()) {
                                        throw new IllegalStateException(strRelease);
                                    }
                                }
                            }
                        }
                    }, PageSessionHandleDelay.DEFAULT);
                }
            };
            this.s = r1;
            if ((context instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != 0) {
                lifecycle.addObserver(r1);
            }
        }
        mAnnieContext.LJ.LIZIZ(C1539540q3Z.LJ());
        C1538420q1l c1538420q1l2 = mAnnieContext.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("===init end: ");
        String url2 = getUrl();
        sb2.append(url2 != null ? url2 : "empty");
        sb2.append("===");
        c1538420q1l2.LJFF("AnnieCard", "init_card_end", StringBuilderCache.release(sb2));
        CardCustomMonitorKey cardCustomMonitorKey = CardCustomMonitorKey.IsPrerender;
        Bundle bundle = mAnnieContext.getBundle();
        setCustomMonitorKey(cardCustomMonitorKey, Integer.valueOf(bundle != null ? bundle.getInt("isPrerender") : 0));
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, X.AnonymousClass0489, X.InterfaceC1486820ogX
    public final void setRadius(float f, float f2, float f3, float f4) {
        Boolean boolLIZ = AnnieConfigSettingKeys.ANNIE_CARD_USE_CLIP_PATH.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIE_CARD_USE_CLIP_PATH.value");
        if (boolLIZ.booleanValue()) {
            super.setRadius(f, f2, f3, f4);
            return;
        }
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if (mCurrentHybridComponent == null) {
            return;
        }
        mCurrentHybridComponent.setRadius(f, f2, f3, f4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws JSONException {
        int i5;
        String str;
        super.onLayout(z, i, i2, i3, i4);
        Configuration configuration = C1539540q3Z.LJ().getConfiguration();
        if (configuration != null) {
            i5 = configuration.orientation;
        } else {
            i5 = -1;
        }
        int i6 = this.l;
        if (i6 == -1) {
            this.l = i5;
            return;
        }
        if (i5 == i6) {
            return;
        }
        this.l = i5;
        JSONObject jSONObject = new JSONObject();
        int i7 = this.l;
        if (i7 != 1) {
            if (i7 != 2) {
                str = "";
            } else {
                str = "landscape";
            }
        } else {
            str = "portrait";
        }
        if (Intrinsics.areEqual(str, "")) {
            return;
        }
        jSONObject.put("screenOrientation", str);
        sendJsEvent("orientationChanged", jSONObject);
    }
}
