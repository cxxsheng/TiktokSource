package com.bytedance.android.ec.hybrid.xelement.ecomlive;

import X.C0O5G;
import X.C0O5H;
import X.C0O5I;
import android.content.Context;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.IECLynxHostService;
import com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECLynxLiveView extends UISimpleView<IECLiveBoxView> implements ByteXGenericLifecycleObserver {
    public static final C0O5H Companion = new Object() { // from class: X.0O5H
    };
    public Context context;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onHostPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onHostDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onHostDestroy() {
        removeObserver();
    }

    @LynxUIMethod
    public final void stop() {
        pause();
    }

    private final void addObserver() {
        runOnMainThread(new ALambdaS845S0100000_14(this, 41));
    }

    private final void removeObserver() {
        runOnMainThread(new ALambdaS845S0100000_14(this, 44));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onHostPause() {
        IECLiveBoxView iECLiveBoxView = (IECLiveBoxView) getView();
        if (iECLiveBoxView != null) {
            iECLiveBoxView.releasePlayerClient("onHostPause");
        }
    }

    @LynxUIMethod
    public final void pause() {
        runOnMainThread(new ALambdaS845S0100000_14(this, 42));
    }

    @LynxUIMethod
    public final void play() {
        runOnMainThread(new ALambdaS845S0100000_14(this, 43));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        IECLiveBoxView iECLiveBoxView = (IECLiveBoxView) getView();
        if (iECLiveBoxView != null) {
            iECLiveBoxView.destroy();
        }
        removeObserver();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECLynxLiveView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @LynxProp(name = "mute")
    public final void setMute(Boolean bool) {
        runOnMainThread(new ALambdaS539S0200000_14(this, bool, 14));
    }

    @LynxProp(name = "objectfit")
    public final void setObjectfit(String str) {
        if (str != null) {
            runOnMainThread(new ALambdaS190S1100000_14(this, str, 4));
        }
    }

    @LynxProp(name = "poster")
    public final void setPoster(String str) {
        if (str != null) {
            runOnMainThread(new ALambdaS190S1100000_14(this, str, 5));
        }
    }

    @LynxProp(name = "qualities")
    public final void setQualities(String str) {
        if (str != null) {
            runOnMainThread(new ALambdaS190S1100000_14(this, str, 6));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "room-id")
    public final void setRoomID(String str) {
        IECLiveBoxView iECLiveBoxView;
        if (str != null && (iECLiveBoxView = (IECLiveBoxView) getView()) != null) {
            iECLiveBoxView.setRoomID(str);
        }
    }

    @LynxProp(name = "streamdata")
    public final void setStreamData(String str) {
        if (str != null) {
            runOnMainThread(new ALambdaS190S1100000_14(this, str, 7));
        }
    }

    @LynxProp(defaultDouble = 0.0d, name = "volume")
    public final void setVolume(final float f) {
        runOnMainThread(new Function0<Unit>() { // from class: com.bytedance.android.ec.hybrid.xelement.ecomlive.ECLynxLiveView.setVolume.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                IECLiveBoxView iECLiveBoxView = (IECLiveBoxView) ECLynxLiveView.this.getView();
                if (iECLiveBoxView != null) {
                    iECLiveBoxView.setVolume(f);
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View] */
    private final void runOnMainThread(final Function0<Unit> function0) {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            ?? view = getView();
            if (view != 0) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0JZa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
                return;
            }
            return;
        }
        function0.invoke();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public IECLiveBoxView createView(Context context) {
        IECLiveBoxView eCLiveBoxView;
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        IECLynxHostService iECLynxHostService = C0O5I.LIZ;
        if (iECLynxHostService != null) {
            eCLiveBoxView = iECLynxHostService.getECLiveBoxView(context);
        } else {
            eCLiveBoxView = null;
        }
        addObserver();
        return eCLiveBoxView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void enterDetail(ReadableMap readableMap) {
        HashMap<String, Object> hashMap;
        if (readableMap != null && (hashMap = readableMap.toHashMap()) != null && hashMap.containsKey("schema")) {
            ((IECLiveBoxView) getView()).enterDetail(hashMap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "livedata")
    public final void setLiveData(Dynamic dynamic) {
        ReadableType type;
        ReadableType type2;
        String strName = null;
        if (dynamic != null && (type2 = dynamic.getType()) != null && C0O5G.LIZ[type2.ordinal()] == 1) {
            String strAsString = dynamic.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
            if (strAsString.length() > 0) {
                IECLiveBoxView iECLiveBoxView = (IECLiveBoxView) getView();
                String strAsString2 = dynamic.asString();
                Intrinsics.checkNotNullExpressionValue(strAsString2, "asString(...)");
                iECLiveBoxView.setLiveData(strAsString2);
                play();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLiveData: Not supported LiveData type: ");
        if (dynamic != null && (type = dynamic.getType()) != null) {
            strName = type.name();
        }
        sb.append(strName);
        Logger.e("ECLynxLiveView", StringBuilderCache.release(sb));
    }

    public final void sendCustomEvents(String str, Map<String, ? extends Object> map) {
        EventEmitter eventEmitter;
        int sign = getSign();
        if (map == null) {
            map = new LinkedHashMap<>();
        }
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(sign, str, map);
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }
}
