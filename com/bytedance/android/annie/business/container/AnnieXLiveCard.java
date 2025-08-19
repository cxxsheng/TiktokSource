package com.bytedance.android.annie.business.container;

import X.AbstractC1535220pwb;
import X.AbstractC1537640q0V;
import X.C02G3;
import X.C0E4J;
import X.C0W8E;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C1422730n1A;
import X.C1482800oa3;
import X.C1535160pwV;
import X.C1537630q0U;
import X.C1538770q2K;
import X.C1538940q2b;
import X.C1539320q3D;
import X.C1539460q3R;
import X.C362790E4c;
import X.C822440W7z;
import X.InterfaceC1418980mv7;
import X.InterfaceC1483710obW;
import X.InterfaceC1538090q1E;
import X.InterfaceC1538840q2R;
import X.InterfaceC646602Xl;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnTouchListenerC825390WJi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.CardCustomMonitorKey;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.business.ability.schema.model.AnnieXLiveCardModel;
import com.bytedance.android.annie.business.container.AnnieXLiveCard;
import com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent;
import com.bytedance.android.annie.business.container.view.CustomViewUtils;
import com.bytedance.android.annie.monitor.SlardarMonitorUtils;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.lynx.tasm.LynxViewClient;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXLiveCard extends HybridCard {
    public final Context a;
    public final AnnieXLiveContext b;
    public final AnnieXLiveCardModel c;
    public C1538770q2K d;
    public C1539460q3R e;
    public C0W8E f;
    public final C1537630q0U g;
    public String h;
    public final ISchemaData i;
    public boolean j;
    public int k;
    public final Paint l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f5258m;
    public View.OnClickListener n;
    public View.OnTouchListener o;

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ Map getExtraPerfInfo() {
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final boolean isAnnieXCard() {
        return true;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final boolean isPopup() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void onPause() {
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void updateActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final AnnieXLiveContext getAnnieXContext() {
        return this.b;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public String getBizKey() {
        return this.b.getBizKey();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0q2b] */
    public final C1538940q2b getContainerLifecycle() {
        return new AbstractC1535220pwb() { // from class: X.0q2b
            @Override // X.AbstractC1535220pwb
            public final void LJII(String schema, IContainer container) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJII(schema, container);
                AnnieXLiveHybridComponent annieXLiveComponent = this.LIZ.getAnnieXLiveComponent();
                if (annieXLiveComponent != null) {
                    annieXLiveComponent.i = System.currentTimeMillis();
                }
            }

            @Override // X.AbstractC1535220pwb
            public final void LJIIIIZZ(String schema, IContainer container) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJIIIIZZ(schema, container);
                this.LIZ.setLoadSuccess(true);
                this.LIZ.getAnnieXLiveComponent();
            }

            @Override // X.AbstractC1535220pwb
            public final void LJ(String schema, IContainer container) {
                View kitView;
                View kitView2;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJ(schema, container);
                AnnieXLiveHybridComponent annieXLiveComponent = this.LIZ.getAnnieXLiveComponent();
                if (annieXLiveComponent != null) {
                    annieXLiveComponent.LJFF(schema);
                }
                if (this.LIZ.n != null && (kitView2 = container.getKitView()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(kitView2, this.LIZ.n);
                }
                if (this.LIZ.o != null && (kitView = container.getKitView()) != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(kitView, this.LIZ.o);
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0q3D] */
    public final C1539320q3D getLynxViewClient() {
        return new LynxViewClient() { // from class: X.0q3D
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0W7z] */
    public final C822440W7z getWebViewClient() {
        return new WebViewClient() { // from class: X.0W7z
            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
            }
        };
    }

    private final IJSBridgeManager getJSBridgeManger() {
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null) {
            return annieXLiveComponent.g;
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final boolean canGoBack() {
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null) {
            return annieXLiveComponent.canGoBack();
        }
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final String containerId() {
        String strContainerId;
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent == null || (strContainerId = annieXLiveComponent.containerId()) == null) {
            return "";
        }
        return strContainerId;
    }

    public final AnnieXLiveHybridComponent getAnnieXLiveComponent() {
        IHybridComponent mCurrentHybridComponent = getMCurrentHybridComponent();
        if (mCurrentHybridComponent instanceof AnnieXLiveHybridComponent) {
            return (AnnieXLiveHybridComponent) mCurrentHybridComponent;
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void goBack() {
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null) {
            annieXLiveComponent.goBack();
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void hide() {
        super.hide();
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null) {
            annieXLiveComponent.hide();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g.onAttachToWindow();
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void show() {
        super.show();
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null) {
            annieXLiveComponent.show();
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void unRegisterCrashMonitor() {
        super.unRegisterCrashMonitor();
        Set<String> set = SlardarMonitorUtils.LIZ;
        SlardarMonitorUtils.LIZJ(this.c.LIZIZ());
    }

    private final IHybridComponent.HybridType getHybridTypeBySchema() {
        String value = new StringParam(this.i, "url", null).getValue();
        if (value != null && StringsKt__StringsJVMKt.startsWith(value, "http", true)) {
            return IHybridComponent.HybridType.H5;
        }
        return IHybridComponent.HybridType.LYNX;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void onResume() {
        long j;
        int i;
        getAnnieXLiveComponent();
        if (this.j) {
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
            this.j = false;
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void registerCrashMonitor() {
        String monitorString;
        IHybridComponent.HybridType hybridType;
        super.registerCrashMonitor();
        Set<String> set = SlardarMonitorUtils.LIZ;
        String strLIZIZ = this.c.LIZIZ();
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent == null || (hybridType = annieXLiveComponent.hybridType()) == null || (monitorString = hybridType.toMonitorString()) == null) {
            monitorString = "";
        }
        SlardarMonitorUtils.LIZIZ(strLIZIZ, "view", monitorString);
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void release() {
        if (this.f5258m) {
            return;
        }
        this.d = null;
        this.e = null;
        this.f = null;
        this.f5258m = true;
        super.release();
        InterfaceC1538840q2R commonLifecycle = this.b.getCommonLifecycle();
        if (commonLifecycle != null) {
            commonLifecycle.onRelease();
        }
        InterfaceC1483710obW latchProcess = this.b.getLatchProcess();
        if (latchProcess != null) {
            latchProcess.dispose();
        }
        this.k = -1;
        setMReleasedFlag(true);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnieXLiveCard release : ");
        sb.append(this.h);
        hybridLogger.i("AnnieXLiveCard", StringBuilderCache.release(sb), null, null);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public final void setPreRender$annie_mix_glue_release(boolean z) {
        setPreRender(z);
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final <T extends InterfaceC646602Xl> T getService(Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) Annie.LJIIIZ(clazz, getBizKey());
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void onRedirectSuccess(final String longScheme) {
        Intrinsics.checkNotNullParameter(longScheme, "longScheme");
        ThreadUtils.LIZJ(new Runnable() { // from class: X.0q2w
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnnieXLiveCard annieXLiveCard = this.a;
                Uri uri = Uri.parse(longScheme);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(longScheme)");
                HybridCard.loadSchema$default(annieXLiveCard, uri, null, 2, null);
            }
        });
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void registerLynxLifecycleCallback(InterfaceC1538090q1E lynxCallback) {
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null) {
            annieXLiveComponent.registerLifecycleCallback(lynxCallback);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void registerWebLifecycleCallback(InterfaceC1538090q1E webCallback) {
        Intrinsics.checkNotNullParameter(webCallback, "webCallback");
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null) {
            annieXLiveComponent.registerLifecycleCallback(webCallback);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public void setJSBridgeListener(InterfaceC1418980mv7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null) {
            annieXLiveComponent.setJSBridgeListener(listener);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        getAnnieXLiveComponent();
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null) {
            annieXLiveComponent.updateData(data);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void updateGlobalProps(Map<String, ? extends Object> map) {
        if (map != null) {
            this.g.updateGlobalProps(C02G3.LIZ(map));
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
                CatcherTrace.reportThrowable(e, "c.b.a.ann.bu.con.ann89", "com_bytedance_android_annie_business_container_AnnieXLiveCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        View.OnTouchListener viewOnTouchListenerC825390WJi;
        View hybridView;
        if (onTouchListener != null && C1254720ieB.LIZIZ) {
            viewOnTouchListenerC825390WJi = new ViewOnTouchListenerC825390WJi(onTouchListener);
        } else {
            viewOnTouchListenerC825390WJi = onTouchListener;
        }
        super.setOnTouchListener(viewOnTouchListenerC825390WJi);
        this.o = onTouchListener;
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null && (hybridView = annieXLiveComponent.getHybridView()) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hybridView, onTouchListener);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, X.AnonymousClass0489, X.InterfaceC1486820ogX
    public void setRadius(float f) {
        Boolean boolLIZ = AnnieConfigSettingKeys.ANNIE_CARD_USE_CLIP_PATH.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIE_CARD_USE_CLIP_PATH.value");
        if (boolLIZ.booleanValue()) {
            super.setRadius(f);
        } else {
            getAnnieXLiveComponent();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        Paint paint = this.l;
        if (paint != null) {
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

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener viewOnClickListenerC303160Bnj;
        AnnieXLiveHybridComponent annieXLiveComponent;
        View hybridView;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            viewOnClickListenerC303160Bnj = new C0E4J(this, onClickListener);
        } else {
            viewOnClickListenerC303160Bnj = onClickListener;
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            viewOnClickListenerC303160Bnj = new OnClickListenerDelegate(this, viewOnClickListenerC303160Bnj);
        }
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC303160Bnj = new AdViewOnClickDelegate(viewOnClickListenerC303160Bnj);
        } else {
            if (viewOnClickListenerC303160Bnj != null) {
            }
            super.setOnClickListener(viewOnClickListenerC303160Bnj);
            this.n = onClickListener;
            annieXLiveComponent = getAnnieXLiveComponent();
            if (annieXLiveComponent == null && (hybridView = annieXLiveComponent.getHybridView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hybridView, onClickListener);
                return;
            }
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC303160Bnj = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC303160Bnj);
        }
        super.setOnClickListener(viewOnClickListenerC303160Bnj);
        this.n = onClickListener;
        annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent == null) {
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void updateScreenMetrics(int i, int i2) {
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null) {
            annieXLiveComponent.updateScreenMetrics(i, i2);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void visibleChange(boolean z, String visibleChangeReason) {
        Intrinsics.checkNotNullParameter(visibleChangeReason, "visibleChangeReason");
        this.g.onVisibleChange(z, Boolean.FALSE);
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final <T extends InterfaceC646602Xl> void registerService(Class<? extends InterfaceC646602Xl> clazz, T obj) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Annie.LJIIL(clazz, obj, getBizKey());
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void setCustomMonitorKey(CardCustomMonitorKey key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null) {
            annieXLiveComponent.LJII(key, value);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void showErrorPage(Function0<Unit> retryHandler, String theme) {
        Intrinsics.checkNotNullParameter(retryHandler, "retryHandler");
        Intrinsics.checkNotNullParameter(theme, "theme");
        CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sjb", "light", "dark"}).contains(theme);
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public final void load(String str, Map<String, ? extends Object> map) {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load: ");
        sb.append(str);
        hybridLogger.i("AnnieXLiveCard", StringBuilderCache.release(sb), null, null);
        setCustomMonitorKey(CardCustomMonitorKey.HasReload, Integer.valueOf(isLoaded() ? 1 : 0));
        super.load(str, map);
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final boolean updateParam(String key, Object value) {
        ISchemaMutableData iSchemaMutableData;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (key.length() == 0) {
            return false;
        }
        ISchemaData iSchemaData = this.i;
        if (!(iSchemaData instanceof ISchemaMutableData) || (iSchemaMutableData = (ISchemaMutableData) iSchemaData) == null) {
            return false;
        }
        iSchemaMutableData.addParam(key, new StringParam(value.toString()), true);
        load(null, null);
        return true;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public final void loadSchema(Uri schema, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        super.loadSchema(schema, map);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadSchema currentSchemaString: ");
        sb.append(this.h);
        hybridLogger.i("AnnieXLiveCard", StringBuilderCache.release(sb), null, null);
        String string = schema.toString();
        Intrinsics.checkNotNullExpressionValue(string, "schema.toString()");
        String host = schema.getHost();
        if (host != null && StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "webcast_redirect", false, 2, (Object) null)) {
            if (C1482800oa3.LIZIZ().LIZ.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(string);
                sb2.append("需要重定向，不支持直接加载！");
                C1422730n1A.LIZ(StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(string);
            sb3.append(" needs to be redirected and should not be loaded directly!");
            hybridLogger.e("AnnieXLiveCard", StringBuilderCache.release(sb3), null, null);
            return;
        }
        this.h = string;
        load(null, map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0q0W] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0q0Y, java.lang.Object] */
    public AnnieXLiveCard(Context mContext, AnnieXLiveContext annieXLiveContext) throws InterruptedException {
        super(mContext, null, 0);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(annieXLiveContext, "annieXLiveContext");
        this.a = mContext;
        this.b = annieXLiveContext;
        AnnieX annieX = AnnieX.INSTANCE;
        ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(this, 10);
        annieX.getClass();
        ?? r0 = new C1535160pwV() { // from class: X.0q0Y
        };
        aLambdaS915S0100000_31.invoke(r0);
        C1537630q0U c1537630q0U = new C1537630q0U(r0);
        C1538770q2K c1538770q2K = this.d;
        if (c1538770q2K != null) {
            c1538770q2K.LIZLLL = c1537630q0U;
        }
        C1539460q3R c1539460q3R = this.e;
        if (c1539460q3R != null) {
            c1539460q3R.d = c1537630q0U;
        }
        C0W8E c0w8e = this.f;
        if (c0w8e != null) {
            c0w8e.LIZLLL = c1537630q0U;
        }
        this.g = c1537630q0U;
        annieXLiveContext.getUri();
        String string = annieXLiveContext.getUri().toString();
        Intrinsics.checkNotNullExpressionValue(string, "annieXLiveContext.uri.toString()");
        this.h = string;
        ISchemaData iSchemaDataGenerateSchemaData = c1537630q0U.generateSchemaData(string);
        this.i = iSchemaDataGenerateSchemaData;
        this.j = true;
        this.k = -1;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init start: ");
        sb.append(this.h);
        hybridLogger.i("AnnieXLiveCard", StringBuilderCache.release(sb), null, null);
        AnnieXLiveCardModel annieXLiveCardModel = (AnnieXLiveCardModel) SchemaService.Companion.getInstance().generateSchemaModel(iSchemaDataGenerateSchemaData, AnnieXLiveCardModel.class);
        this.c = annieXLiveCardModel == null ? new AnnieXLiveCardModel() : annieXLiveCardModel;
        c1537630q0U.LJIIZILJ(new AbstractC1537640q0V() { // from class: X.0q0W
            @Override // X.AbstractC1535330pwm
            public final View LIZJ() {
                AnnieXLiveCard annieXLiveCard = this.LIZ;
                Context context = annieXLiveCard.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext()");
                return CustomViewUtils.LIZIZ(context, this.LIZ.getBizKey(), null, annieXLiveCard);
            }

            @Override // X.AbstractC1535330pwm
            public final View LIZIZ() {
                String value;
                AnnieXLiveCard annieXLiveCard = this.LIZ;
                Context context = annieXLiveCard.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                AnnieXLiveCard annieXLiveCard2 = this.LIZ;
                C1537630q0U c1537630q0U2 = annieXLiveCard2.g;
                Pair[] pairArr = new Pair[3];
                StringParam stringParam = annieXLiveCard2.c.LIZIZ;
                if (stringParam == null || (value = stringParam.getValue()) == null) {
                    value = "default";
                }
                pairArr[0] = TuplesKt.to("theme", value);
                pairArr[1] = TuplesKt.to("is_popup", "false");
                pairArr[2] = TuplesKt.to("is_bottom_popup", "false");
                return CustomViewUtils.LIZ(annieXLiveCard, context, c1537630q0U2, MapsKt__MapsKt.hashMapOf(pairArr), this.LIZ.getBizKey());
            }
        });
        c1537630q0U.LJIILLIIL(this);
        InterfaceC1538840q2R commonLifecycle = annieXLiveContext.getCommonLifecycle();
        if (commonLifecycle != null) {
            commonLifecycle.onContainerInitEnd();
        }
        hybridLogger.i("AnnieXLiveCard", "container_init_end", null, annieXLiveContext.getLogContext());
        getHybridTypeBySchema();
        try {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            setMCurrentHybridComponent(new AnnieXLiveHybridComponent(context, this.g, this.c, this.b));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.con.ann89", "candav", "java/lang/Throwable", ProfileManager.VERSION);
            this.g.showError();
            C1538770q2K c1538770q2K2 = this.d;
            if (c1538770q2K2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AnnieXLiveHybridComponent error: ");
                sb2.append(th.getMessage());
                c1538770q2K2.LIZIZ(CameraPositionSearchWaitTime.DEFAULT, StringBuilderCache.release(sb2));
            }
        }
        InterfaceC1538840q2R commonLifecycle2 = this.b.getCommonLifecycle();
        if (commonLifecycle2 != null) {
            commonLifecycle2.onPrepareComponentEnd();
        }
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null) {
            annieXLiveComponent.LJ(null);
        }
        setMReleasedFlag(false);
        Boolean boolLIZ = AnnieConfigSettingKeys.STROKE_SWITCH.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "STROKE_SWITCH.value");
        if (boolLIZ.booleanValue()) {
            this.l = new Paint();
            setWillNotDraw(false);
            setPadding(6, 6, 6, 6);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, X.AnonymousClass0489, X.InterfaceC1486820ogX
    public final void setRadius(float f, float f2, float f3, float f4) {
        Boolean boolLIZ = AnnieConfigSettingKeys.ANNIE_CARD_USE_CLIP_PATH.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIE_CARD_USE_CLIP_PATH.value");
        if (boolLIZ.booleanValue()) {
            super.setRadius(f, f2, f3, f4);
        } else {
            getAnnieXLiveComponent();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws JSONException {
        int i5;
        String str;
        super.onLayout(z, i, i2, i3, i4);
        if (C362790E4c.LIZ(this.a)) {
            i5 = 2;
        } else {
            i5 = 1;
        }
        int i6 = this.k;
        if (i6 == -1) {
            this.k = i5;
            return;
        }
        if (i5 == i6) {
            return;
        }
        this.k = i5;
        JSONObject jSONObject = new JSONObject();
        int i7 = this.k;
        if (i7 != 1) {
            if (i7 != 2) {
                str = "";
            } else {
                str = "landscape";
            }
        } else {
            str = "portrait";
        }
        if (str.length() <= 0) {
            return;
        }
        jSONObject.put("screenOrientation", this.k);
        sendJsEvent("orientationChanged", jSONObject);
    }
}
