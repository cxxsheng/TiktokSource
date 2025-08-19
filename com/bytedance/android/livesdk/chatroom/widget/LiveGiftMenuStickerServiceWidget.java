package com.bytedance.android.livesdk.chatroom.widget;

import X.C04YG;
import X.C1423300n25;
import X.C1435400nLb;
import X.C1436050nMe;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerEventV2;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerListener;
import com.bytedance.android.livesdk.chatroom.widget.LiveGiftMenuStickerServiceWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveGiftMenuStickerServiceWidget extends RoomRecyclableWidget {
    public Disposable d;
    public long e;
    public Disposable g;
    public boolean h;
    public final CompositeDisposable a = new CompositeDisposable();
    public final List<C1423300n25> b = new ArrayList();
    public final Map<String, Sticker> c = new LinkedHashMap();
    public JSONArray f = new JSONArray();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Jg() {
        this.e = System.currentTimeMillis();
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", new JSONArray(this.f.toString()));
            iBaseBrowserService.sendEventToAllJsBridges("live.notifyGiftMessage", jSONObject);
        }
        this.f = new JSONArray();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.e = 0L;
        this.h = false;
        this.f = new JSONArray();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a.clear();
        ((ArrayList) this.b).clear();
        ((LinkedHashMap) this.c).clear();
        Disposable disposable2 = this.d;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public LiveGiftMenuStickerServiceWidget() {
        boolean zBooleanValue;
        InterfaceC1162304Zu interfaceC1162304Zu;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.J9.LIZ(roomContextLIZLLL, RoomContext.S9[57])) != null) {
            zBooleanValue = ((Boolean) interfaceC1162304Zu.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.h = zBooleanValue;
    }

    public final void Kg() {
        final C1423300n25 c1423300n25 = (C1423300n25) CollectionsKt___CollectionsKt.firstOrNull((List) this.b);
        if (c1423300n25 == null || c1423300n25.LIZIZ) {
            return;
        }
        c1423300n25.LIZIZ = true;
        if (c1423300n25.LIZ.getUse()) {
            Sticker sticker = (Sticker) ((LinkedHashMap) this.c).get(c1423300n25.LIZ.getEffectID());
            if (sticker != null) {
                Ig(sticker);
                C1436050nMe.LJIIIIZZ(c1423300n25.LIZ.getEffectID(), "", true, true);
                ChangeStickerListener listener = c1423300n25.LIZ.getListener();
                if (listener != null) {
                    listener.onResult(true, "");
                }
                onEventTaskEnd(c1423300n25);
                return;
            }
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL().fetchEffect(c1423300n25.LIZ.getEffectID(), new IFetchEffectListener() { // from class: X.0n24
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    if (effect2 == null) {
                        C1436050nMe.LJIIIIZZ(c1423300n25.LIZ.getEffectID(), "response null", true, false);
                        ChangeStickerListener listener2 = c1423300n25.LIZ.getListener();
                        if (listener2 != null) {
                            listener2.onResult(false, "");
                        }
                    } else {
                        Sticker stickerLIZIZ = C1434660nKP.LIZIZ(effect2);
                        this.c.put(c1423300n25.LIZ.getEffectID(), stickerLIZIZ);
                        LiveGiftMenuStickerServiceWidget liveGiftMenuStickerServiceWidget = this;
                        Intrinsics.checkNotNull(stickerLIZIZ);
                        liveGiftMenuStickerServiceWidget.Ig(stickerLIZIZ);
                        C1436050nMe.LJIIIIZZ(c1423300n25.LIZ.getEffectID(), "", true, true);
                        ChangeStickerListener listener3 = c1423300n25.LIZ.getListener();
                        if (listener3 != null) {
                            listener3.onResult(true, "");
                        }
                    }
                    this.onEventTaskEnd(c1423300n25);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    C1436050nMe.LJIIIIZZ(c1423300n25.LIZ.getEffectID(), "download failed", true, false);
                    ChangeStickerListener listener2 = c1423300n25.LIZ.getListener();
                    if (listener2 != null) {
                        listener2.onResult(false, "");
                    }
                    this.onEventTaskEnd(c1423300n25);
                }
            });
            return;
        }
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().removeCurrentPanelSticker("zongyiyouxi", "LiveGiftMenuStickerServiceWidgetdoConsumeEvent");
        C1436050nMe.LJIIIIZZ("", "", false, true);
        onEventTaskEnd(c1423300n25);
    }

    public final void onEventTaskEnd(C1423300n25 c1423300n25) {
        ((ArrayList) this.b).remove(c1423300n25);
        Kg();
    }

    public final void Ig(Sticker sticker) {
        List<String> list = LiveEffectContext.LJII;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().removeCurrentPanelSticker("zongyiyouxi", "LiveGiftMenuStickerServiceWidget");
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().addCurrentSticker("zongyiyouxi", sticker, "LiveGiftMenuStickerServiceWidget");
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        Long value = LiveEffectSettings.LIVE_EFFECT_GIFT_MENU_STICKER_MAX_DURATION.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-clearStickerGapTime>(...)");
        this.d = Observable.timer(value.longValue(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1107), 498));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Observable<JSONObject> observableObserveGiftMsgContent;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe2;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) roomContextLIZLLL.J9.LIZ(roomContextLIZLLL, RoomContext.S9[57])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1111), 498))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.a);
        }
        IGiftServiceExternal iGiftServiceExternal = (IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class);
        if (iGiftServiceExternal != null && (observableObserveGiftMsgContent = iGiftServiceExternal.observeGiftMsgContent()) != null && (disposableSubscribe = observableObserveGiftMsgContent.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1110), 498))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(ChangeStickerEventV2.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1108), 498)), this.a);
    }
}
