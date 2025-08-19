package com.bytedance.android.live.effect.view;

import X.C1424180n3V;
import X.C1424270n3e;
import X.C1427390n8g;
import X.C1430760nE7;
import X.C1431410nFA;
import X.C1431480nFH;
import X.C1431860nFt;
import X.C1432930nHc;
import X.C1433020nHl;
import X.C1433290nIC;
import X.C1433300nID;
import X.C1433320nIF;
import X.C1433360nIJ;
import X.C1433540nIb;
import X.C1433640nIl;
import X.C1434120nJX;
import X.C1434660nKP;
import X.C1435400nLb;
import X.C1436560nNT;
import X.C1449300ni1;
import X.C1449380ni9;
import X.C1486650ogG;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC1423430n2I;
import X.InterfaceC1425160n55;
import X.InterfaceC1427500n8r;
import X.InterfaceC1431790nFm;
import X.InterfaceC1432320nGd;
import X.InterfaceC1432940nHd;
import X.InterfaceC1433310nIE;
import X.InterfaceC1433380nIL;
import X.InterfaceC1433480nIV;
import X.InterfaceC1433500nIX;
import X.InterfaceC1433510nIY;
import X.InterfaceC1433650nIm;
import X.InterfaceC1435770nMC;
import X.InterfaceC21058917Mi;
import X.InterfaceC639450Ovs;
import X.InterfaceC701040RVb;
import Y.AConsumerS117S0100000_30;
import Y.ADListenerS714S0100000_30;
import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.LiveBeautifyDialogFragment;
import com.bytedance.android.live.effect.LiveEffectSQLHelper;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.avadjust.LiveAVAdjustFragment;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.PermeateStickerStrategyManager;
import com.bytedance.android.live.effect.sticker.api.LiveEffectApi;
import com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager;
import com.bytedance.android.live.effect.sticker.presenter.LiveInteractStickerInfoManager;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.gestureV3.LiveGestureMagicDialogFragmentVCD;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogV2;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerRenderViewModel;
import com.bytedance.android.live.effect.template.BeautifyTemplate;
import com.bytedance.android.live.effect.utils.LiveBeautyLogger;
import com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerListener;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.eventbus.StickerInfo;
import com.bytedance.android.livesdkapi.eventbus.StickerInfoList;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class EffectLiveBroadcastActivityProxy extends C1433640nIl implements MessageCenter.Listener, WeakHandler.IHandler {
    public final Lazy A;
    public InterfaceC1433500nIX B;
    public InterfaceC1427500n8r C;
    public InsertStickerInfo D;
    public final Lazy E;
    public C1432930nHc F;
    public final Lazy G;
    public final C1433290nIC H;
    public final C1433320nIF I;

    /* renamed from: J, reason: collision with root package name */
    public final InterfaceC1435770nMC f5793J;
    public final boolean b;
    public InterfaceC639450Ovs c;
    public InterfaceC1433510nIY d;
    public IAudioFilterManager e;
    public boolean f;
    public final WeakHandler g;
    public final Lazy h;
    public LiveBeautifyDialogFragment i;
    public LiveAVAdjustFragment j;
    public LiveGestureMagicDialogFragmentVCD k;
    public final C1431480nFH l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<Long> f5794m;
    public boolean n;
    public C1449300ni1 o;
    public LiveEffectSQLHelper p;
    public Sticker q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<String, String> f5795t;
    public boolean u;
    public Disposable v;
    public Disposable w;
    public final Map<Long, Long> x;
    public Function0<Unit> y;
    public Disposable z;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // X.C1433640nIl, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final LiveEffectAigcTaskManager LIZLLL() {
        Object value = this.A.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LiveEffectAigcTaskManager) value;
    }

    public final CompositeDisposable LJ() {
        return (CompositeDisposable) this.h.getValue();
    }

    @Override // X.C1433640nIl
    public final void onCreate() {
        if (!this.b) {
            super.onCreate();
            LJIIJJI();
        }
    }

    @Override // X.C1433640nIl
    public final void onPause() {
        this.l.LIZIZ(true);
        super.onPause();
    }

    public static boolean LJIILL() {
        if (InterfaceC1432320nGd.LJIIL.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).booleanValue() && !LiveEffectSettings.LIVE_ENABLE_NEW_GESTURE_DIALOG.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public final void LJIILJJIL() {
        Disposable disposable;
        if (this.k == null) {
            C1433540nIb c1433540nIb = LiveGestureMagicDialogFragmentVCD.Companion;
            LiveEffectContextFactoryDelegate$Type type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            c1433540nIb.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            LiveGestureMagicDialogFragmentVCD liveGestureMagicDialogFragmentVCD = new LiveGestureMagicDialogFragmentVCD();
            liveGestureMagicDialogFragmentVCD.type = type;
            this.k = liveGestureMagicDialogFragmentVCD;
            liveGestureMagicDialogFragmentVCD.setOnDismissListener(new ADListenerS714S0100000_30(this, 15));
        }
        LiveGestureMagicDialogFragmentVCD liveGestureMagicDialogFragmentVCD2 = this.k;
        if (liveGestureMagicDialogFragmentVCD2 != null && liveGestureMagicDialogFragmentVCD2.isShowing()) {
            return;
        }
        LiveGestureMagicDialogFragmentVCD liveGestureMagicDialogFragmentVCD3 = this.k;
        if (liveGestureMagicDialogFragmentVCD3 != null) {
            FragmentManager supportFragmentManager = this.a.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            liveGestureMagicDialogFragmentVCD3.show(supportFragmentManager, "LiveGestureMagicDialogFragmentVCD");
        }
        Disposable disposable2 = this.v;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.v) != null) {
            disposable.dispose();
        }
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LJII();
        HashMap<String, String> map = new HashMap<>();
        map.put("event_page", "live_take_detail");
        map.put("event_belong", "live_take");
        interfaceC1433380nILLJII.sendLog("anchor_more_function_click_gesture", map);
    }

    public final void LJIJ() {
        Disposable disposable;
        Disposable disposable2 = this.v;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.v) != null) {
            disposable.dispose();
        }
        this.v = Observable.timer(30L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 848), 370), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(82), 370));
    }

    @Override // X.C1433640nIl
    public final void onDestroy() {
        super.onDestroy();
        MessageCenter.removeListener(this);
        LJ().clear();
        C1436560nNT<Integer> c1436560nNT = InterfaceC1432320nGd.LJIILIIL;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        c1436560nNT.LIZJ(liveEffectContextFactoryDelegate$Type, 0);
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().LJ(Boolean.FALSE);
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZJ().LJFF(false);
        ((List) ((PermeateStickerStrategyManager) this.G.getValue()).LJIIIZ.getValue()).clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0nHc, java.lang.Object] */
    public final void LJIIJJI() {
        LJIIL(C1449380ni9.class);
        LJIIL(C1427390n8g.class);
        Context contextLJI = C1621630sBy.LJI();
        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
        this.p = new LiveEffectSQLHelper(contextLJI);
        MessageCenter.addListener(this);
        C1436560nNT<Map<String, Boolean>> c1436560nNT = InterfaceC1432320nGd.LJIIIIZZ;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        c1436560nNT.LIZJ(liveEffectContextFactoryDelegate$Type, new HashMap());
        if (LiveEffectSettings.LIVE_STICKER_FAVORITE_ENABLE.getValue().booleanValue()) {
            InterfaceC1432320nGd.LJIILIIL.LIZJ(liveEffectContextFactoryDelegate$Type, 1);
        } else {
            InterfaceC1432320nGd.LJIILIIL.LIZJ(liveEffectContextFactoryDelegate$Type, 0);
        }
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJII().LIZIZ().onStart();
        ?? r2 = new InterfaceC1432940nHd() { // from class: X.0nHc
            @Override // X.InterfaceC1432940nHd
            public final void LIZ(C1433020nHl newInteractStickerInfo) throws JSONException {
                String string;
                int iIntValue;
                int iIntValue2;
                Intrinsics.checkNotNullParameter(newInteractStickerInfo, "newInteractStickerInfo");
                List<String> list2 = LiveEffectContext.LJII;
                LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type2 = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LIZ();
                String str = C1431860nFt.LIZJ;
                Sticker sticker = (Sticker) CollectionsKt___CollectionsKt.firstOrNull((List) iLiveEffectComposerManagerLIZ.getCurrentSticker(str));
                if (sticker != null) {
                    string = Long.valueOf(sticker.getId()).toString();
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, newInteractStickerInfo.LJFF())) {
                    ILiveEffectComposerManager iLiveEffectComposerManagerLIZ2 = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LIZ();
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(newInteractStickerInfo.LIZLLL());
                    int iIntValue3 = 0;
                    if (intOrNull != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(newInteractStickerInfo.LIZ());
                    if (intOrNull2 != null) {
                        iIntValue2 = intOrNull2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(newInteractStickerInfo.LIZIZ());
                    if (intOrNull3 != null) {
                        iIntValue3 = intOrNull3.intValue();
                    }
                    iLiveEffectComposerManagerLIZ2.LLJILLL(new C638600OuV(iIntValue, iIntValue2, iIntValue3, newInteractStickerInfo.LIZJ()), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, "EffectLiveBroadcastActivityProxy_interactStickerInfoUpdateListener_onUpdate");
                    this.LIZ.LJIJI(sticker, str, null, true);
                    HashMap map = new HashMap();
                    map.put("sticker_id", newInteractStickerInfo.LJFF());
                    C1432260nGX.LIZ(newInteractStickerInfo.LJFF(), map);
                    C1432260nGX.LJI("livesdk_live_carnival_sticker_upgrade", "live_take_detail", map);
                }
            }
        };
        LiveInteractStickerInfoManager liveInteractStickerInfoManagerLJIIIIZZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().LJIIIIZZ();
        liveInteractStickerInfoManagerLJIIIIZZ.getClass();
        if (!((ArrayList) liveInteractStickerInfoManagerLJIIIIZZ.LIZLLL).contains(r2)) {
            ((ArrayList) liveInteractStickerInfoManagerLJIIIIZZ.LIZLLL).add(r2);
        }
        this.F = r2;
    }

    public final void LJII() {
        String str;
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.w;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.z;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        ((C1433300nID) this.E.getValue()).LIZLLL();
        LJIIZILJ(null, false);
        LiveBeautyLogger.LIZJ();
        List<String> list = LiveEffectContext.LJII;
        LiveEffectContextFactoryDelegate$Type type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(type).LJII();
        HashMap<String, String> map = new HashMap<>();
        map.put("event_page", "anchor_live_ending");
        map.put("event_belong", "live_take");
        map.put("event_type", "other");
        if (!this.n) {
            str = "unused";
        } else {
            str = "use";
        }
        map.put("use_status", str);
        interfaceC1433380nILLJII.sendLog("pm_live_gesture_use", map);
        this.n = false;
        InterfaceC1433380nIL interfaceC1433380nILLJII2 = C1435400nLb.LIZ(type).LJII();
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("event_page", "anchor_live_ending");
        map2.put("use_status", "unused");
        interfaceC1433380nILLJII2.sendLog("livesdk_live_beauty_use", map2);
        InterfaceC1433380nIL interfaceC1433380nILLJII3 = C1435400nLb.LIZ(type).LJII();
        HashMap<String, String> map3 = new HashMap<>();
        map3.put("event_page", "anchor_live_ending");
        map3.put("event_type", "other");
        map3.put("event_belong", "live_take");
        map3.put("use_status", "unused");
        interfaceC1433380nILLJII3.sendLog("pm_live_filter_use", map3);
        C1432930nHc c1432930nHc = this.F;
        if (c1432930nHc != null) {
            LiveInteractStickerInfoManager liveInteractStickerInfoManagerLJIIIIZZ = C1435400nLb.LIZ(type).LIZIZ().LJIIIIZZ();
            liveInteractStickerInfoManagerLJIIIIZZ.getClass();
            ((ArrayList) liveInteractStickerInfoManagerLJIIIIZZ.LIZLLL).remove(c1432930nHc);
        }
        C1435400nLb.LIZ(type).LIZIZ().LJI().LJ = null;
        C1435400nLb.LIZ(type).LIZIZ().LJ(Boolean.FALSE);
        C1435400nLb.LIZ(type).LIZ().LLLLZLL(this.H);
        C1435400nLb.LIZ(type).LIZ().LLZ(this.I);
        C1435400nLb.LIZ(type).LIZ().removeCurrentPanelSticker(C1431860nFt.LIZJ, "EffectLiveBroadcastActivityProxy_liveStreamStop");
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap<String, String> map4 = new HashMap<>();
        map4.put("is_default", String.valueOf(LiveBeautyLogger.LIZIZ ? 1 : 0));
        C1435400nLb.LIZ(type).LJII().sendLog("livesdk_beauty_is_default", map4);
        InterfaceC639450Ovs interfaceC639450Ovs = this.c;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.destroyAudioGraphStickerContext();
        }
        this.g.post(new Runnable() { // from class: X.0Ouo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<String> list2 = LiveEffectContext.LJII;
                C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().release(false);
            }
        });
        LiveGestureMagicDialogFragmentVCD liveGestureMagicDialogFragmentVCD = this.k;
        if (liveGestureMagicDialogFragmentVCD != null) {
            liveGestureMagicDialogFragmentVCD.dismissAllowingStateLoss();
        }
        this.k = null;
        C1431480nFH c1431480nFH = this.l;
        List<String> list2 = C1431480nFH.LJII;
        c1431480nFH.LIZIZ(false);
        C1431480nFH c1431480nFH2 = this.l;
        c1431480nFH2.LIZJ = null;
        c1431480nFH2.LIZLLL = null;
        c1431480nFH2.LJ = null;
        LJIILIIL(0, false);
        C1435400nLb.LIZ(type).LJII().LIZIZ().onDestroy();
    }

    public final void onEvent(C1449380ni9 c1449380ni9) {
        C1449300ni1 c1449300ni1 = this.o;
        if (c1449300ni1 != null) {
            c1449300ni1.onEvent(c1449380ni9);
        }
    }

    public final void LJIIL(Class<?> cls) {
        LJ().add(RxBus.LIZJ().LIZIZ(cls).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 847), 370)));
    }

    public final void onEvent(C1427390n8g c1427390n8g) {
        Disposable disposable;
        if (c1427390n8g.LIZ) {
            Disposable disposable2 = this.z;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.z) != null) {
                disposable.dispose();
            }
            Long value = LiveEffectSettings.LIVE_FACE_STICKER_EFFECTIVELY_USE_TIME.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            this.z = Observable.timer(value.longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(187), 370));
            return;
        }
        Disposable disposable3 = this.z;
        if (disposable3 == null) {
            return;
        }
        disposable3.dispose();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x02b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(boolean r23) {
        /*
            Method dump skipped, instructions count: 1226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy.LJFF(boolean):void");
    }

    public final void LJIIJ(int i, int i2) {
        Map<String, String> mapLIZLLL;
        if (i != i2) {
            if (i > 0) {
                if (i2 == 0 && this.q != null) {
                    LJIILIIL(i, true);
                    return;
                }
                return;
            }
            if (i != 0 || i2 <= 0 || this.q == null) {
                return;
            }
            this.s = SystemClock.elapsedRealtime();
            ((LinkedHashMap) this.f5795t).clear();
            InterfaceC21058917Mi revLinkControlService = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevLinkControlService();
            if (revLinkControlService == null || (mapLIZLLL = revLinkControlService.LIZLLL()) == null) {
                return;
            }
            this.f5795t.putAll(mapLIZLLL);
        }
    }

    public static void LIZ(String str, HashMap map) {
        long jLongValue;
        JSONObject jSONObjectOrNull;
        Map<String, Object> map2;
        List<String> list = LiveEffectContext.LJII;
        LiveInteractStickerInfoManager liveInteractStickerInfoManagerLJIIIIZZ = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIIIZZ();
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        C1433020nHl c1433020nHlLIZ = liveInteractStickerInfoManagerLJIIIIZZ.LIZ(jLongValue);
        if (c1433020nHlLIZ != null && (jSONObjectOrNull = ILiveSplitEnterRoomUtils.Utils.INSTANCE.toJSONObjectOrNull(c1433020nHlLIZ.LJI())) != null && (map2 = JsonExtKt.toMap(jSONObjectOrNull)) != null) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                map.put(entry.getKey(), entry.getValue().toString());
            }
        }
    }

    public final void LJIIIIZZ(BeautifyTemplate template, Function0<Unit> dismiss) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        this.y = dismiss;
        List<String> list = LiveEffectContext.LJII;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJII();
        HashMap<String, String> map = new HashMap<>();
        map.put("event_page", "live_take_detail");
        interfaceC1433380nILLJII.sendLog("livesdk_anchor_beauty_click", map);
        InterfaceC1433310nIE interfaceC1433310nIELIZIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ();
        FragmentActivity fragmentActivity = this.a;
        template.LIZJ = new C1434120nJX(System.currentTimeMillis(), 1);
        LiveBeautifyDialogFragment liveBeautifyDialogFragmentLJIILJJIL = interfaceC1433310nIELIZIZ.LJIILJJIL(fragmentActivity, template, "live_take_detail", null);
        this.i = liveBeautifyDialogFragmentLJIILJJIL;
        Intrinsics.checkNotNull(liveBeautifyDialogFragmentLJIILJJIL, "null cannot be cast to non-null type com.bytedance.android.livesdk.LiveDialogFragment");
        liveBeautifyDialogFragmentLJIILJJIL.setOnDismissListener(new ADListenerS714S0100000_30(this, 14));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0nIC] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0nIF] */
    public EffectLiveBroadcastActivityProxy(FragmentActivity activity, boolean z) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b = z;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "EffectLiveBroadcastActivityProxy_<init>_mHandler");
        this.g = weakHandler;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(288));
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        this.l = new C1431480nFH(liveEffectContextFactoryDelegate$Type, LiveEffectScene.Live);
        this.f5794m = new ArrayList<>();
        this.f5795t = new LinkedHashMap();
        this.x = new LinkedHashMap();
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(286));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(287));
        activity.getLifecycle().addObserver(this);
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 563));
        this.H = new InterfaceC1425160n55() { // from class: X.0nIC
            @Override // X.InterfaceC1435890nMO
            public final void beforeAdd(String str, Sticker sticker) {
                LIZJ(str, sticker, null);
            }

            @Override // X.InterfaceC1425150n54
            public final void LIZ(List<C1435700nM5> sortList, Map<String, ? extends List<Sticker>> allStickerList) {
                C0AKP c0akpLIZ;
                boolean zContains;
                boolean zContains2;
                boolean z2;
                Intrinsics.checkNotNullParameter(sortList, "sortList");
                Intrinsics.checkNotNullParameter(allStickerList, "allStickerList");
                EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = this.a;
                effectLiveBroadcastActivityProxy.getClass();
                ArrayList arrayList = new ArrayList();
                for (C1435700nM5 c1435700nM5 : sortList) {
                    List list = (List) ((HashMap) allStickerList).get(c1435700nM5.LIZ);
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (Intrinsics.areEqual(((Sticker) next).getEffectId(), c1435700nM5.LIZIZ)) {
                                    if (next != null) {
                                        arrayList.add(next);
                                    }
                                }
                            }
                        }
                    }
                }
                Iterator it2 = CollectionsKt___CollectionsKt.reversed(arrayList).iterator();
                while (it2.hasNext()) {
                    C1424500n41 c1424500n41 = (C1424500n41) GsonProtectorUtils.fromJson(GsonHelper.get(), ((Sticker) it2.next()).getSdkExtra(), C1424500n41.class);
                    if (c1424500n41 != null && (c0akpLIZ = c1424500n41.LIZ()) != null) {
                        List<String> sources = c0akpLIZ.getSources();
                        if (sources != null) {
                            zContains = sources.contains("mic");
                        } else {
                            zContains = false;
                        }
                        List<String> sources2 = c0akpLIZ.getSources();
                        if (sources2 != null) {
                            zContains2 = sources2.contains("music");
                        } else {
                            zContains2 = false;
                        }
                        boolean useOutput = c0akpLIZ.getUseOutput();
                        C1433460nIT c1433460nIT = C1433460nIT.LIZ;
                        if (c1433460nIT.getValue().LIZ) {
                            float f = c1433460nIT.getValue().LIZIZ;
                            float fPow = 0.0f;
                            if (c0akpLIZ.getDbValue() == 0.0f) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            float f2 = 1.0f;
                            if (!z2 && c0akpLIZ.getGain() != 0.0f) {
                                Float fValueOf = Float.valueOf(c0akpLIZ.getDbValue());
                                Float fValueOf2 = Float.valueOf(f);
                                Float fValueOf3 = Float.valueOf(c0akpLIZ.getGain());
                                if (fValueOf3 != null && fValueOf != null && fValueOf2 != null) {
                                    if (fValueOf3.floatValue() > 0.0f) {
                                        fPow = (float) (1.0d / Math.pow(10.0d, ((fValueOf.floatValue() + (20 * Math.log10(fValueOf3.floatValue()))) - fValueOf2.floatValue()) / 20.0d));
                                    }
                                } else {
                                    fPow = 1.0f;
                                }
                                f2 = fPow;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("dbToLinear  curr=");
                            sb.append(c0akpLIZ.getDbValue());
                            sb.append("  target=");
                            sb.append(f);
                            sb.append("  gain=");
                            sb.append(c0akpLIZ.getGain());
                            sb.append("  playVolume=");
                            sb.append(f2);
                            ALogger.i("EffectLiveBroadcastActivityProxy", StringBuilderCache.release(sb));
                            InterfaceC639450Ovs interfaceC639450Ovs = effectLiveBroadcastActivityProxy.c;
                            if (interfaceC639450Ovs != null) {
                                interfaceC639450Ovs.updateAudioGraphStickerContext(zContains, zContains2, true, useOutput, f2, f2);
                                return;
                            }
                            return;
                        }
                        InterfaceC639450Ovs interfaceC639450Ovs2 = effectLiveBroadcastActivityProxy.c;
                        if (interfaceC639450Ovs2 == null) {
                            return;
                        }
                        interfaceC639450Ovs2.updateAudioGraphStickerContext(zContains, zContains2, true, useOutput);
                        return;
                    }
                }
                if (C1433460nIT.LIZ.getValue().LIZ) {
                    InterfaceC639450Ovs interfaceC639450Ovs3 = effectLiveBroadcastActivityProxy.c;
                    if (interfaceC639450Ovs3 == null) {
                        return;
                    }
                    interfaceC639450Ovs3.updateAudioGraphStickerContext(false, false, false, false, 1.0f, 1.0f);
                    return;
                }
                InterfaceC639450Ovs interfaceC639450Ovs4 = effectLiveBroadcastActivityProxy.c;
                if (interfaceC639450Ovs4 == null) {
                    return;
                }
                interfaceC639450Ovs4.updateAudioGraphStickerContext(false, false, false, false);
            }

            @Override // X.InterfaceC1435890nMO
            public final void onChange(boolean z2, String str, Sticker sticker) throws JSONException {
                LIZIZ(sticker, str, null, z2);
            }

            @Override // X.InterfaceC1425160n55
            public final void LIZJ(String str, Sticker sticker, HashMap<String, String> map) {
                if (str != null && map != null && map.containsKey("add_sticker_use")) {
                    List<String> list = LiveEffectContext.LJII;
                    InterfaceC1434040nJP interfaceC1434040nJPLJIIJJI = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIJJI();
                    String str2 = map.get("add_sticker_event_page");
                    if (str2 == null) {
                        str2 = "";
                    }
                    interfaceC1434040nJPLJIIJJI.LJII(sticker, str, str2);
                }
                C1433300nID c1433300nID = (C1433300nID) this.a.E.getValue();
                c1433300nID.getClass();
                c1433300nID.LIZJ(str, sticker, null);
            }

            /* JADX WARN: Code restructure failed: missing block: B:77:0x0152, code lost:
            
                if (r23 != null) goto L78;
             */
            /* JADX WARN: Removed duplicated region for block: B:127:0x02f8  */
            /* JADX WARN: Removed duplicated region for block: B:145:0x033f  */
            /* JADX WARN: Removed duplicated region for block: B:147:0x0345  */
            /* JADX WARN: Removed duplicated region for block: B:151:0x0354  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x035a  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x004a A[PHI: r18
              0x004a: PHI (r18v4 boolean) = (r18v0 boolean), (r18v5 boolean) binds: [B:122:0x02d8, B:20:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:23:0x004d A[PHI: r13 r18
              0x004d: PHI (r13v1 java.lang.String) = (r13v6 java.lang.String), (r13v8 java.lang.String) binds: [B:22:0x004b, B:20:0x0048] A[DONT_GENERATE, DONT_INLINE]
              0x004d: PHI (r18v1 boolean) = (r18v4 boolean), (r18v5 boolean) binds: [B:22:0x004b, B:20:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0057 A[PHI: r13 r18
              0x0057: PHI (r13v5 java.lang.String) = (r13v1 java.lang.String), (r13v6 java.lang.String) binds: [B:24:0x0055, B:22:0x004b] A[DONT_GENERATE, DONT_INLINE]
              0x0057: PHI (r18v3 boolean) = (r18v1 boolean), (r18v4 boolean) binds: [B:24:0x0055, B:22:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC1425160n55
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(final com.bytedance.android.livesdkapi.depend.model.Sticker r23, java.lang.String r24, java.util.HashMap r25, boolean r26) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1356
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1433290nIC.LIZIZ(com.bytedance.android.livesdkapi.depend.model.Sticker, java.lang.String, java.util.HashMap, boolean):void");
            }
        };
        this.I = new InterfaceC1433650nIm() { // from class: X.0nIF
            @Override // X.InterfaceC1433670nIo
            public final void LLILLL(String str, Sticker sticker, String str2, float f) {
                C1433660nIn.LIZ(this, str, sticker, str2, f);
            }

            @Override // X.InterfaceC1433650nIm
            public final void LLIILII(String str, Sticker sticker, String str2, float f, HashMap<String, String> map) {
                if (StringUtils.isEmpty(str) || Intrinsics.areEqual("beauty", str) || Intrinsics.areEqual(C1431860nFt.LJIIIIZZ, str) || Intrinsics.areEqual(C1431860nFt.LIZJ, str) || Intrinsics.areEqual(C1431860nFt.LJIIJ, str) || Intrinsics.areEqual("livebody", str)) {
                    List<String> list = LiveEffectContext.LJII;
                    C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LJII().LIZ(false);
                }
                ((C1433300nID) this.a.E.getValue()).LLIILII(str, sticker, str2, f, map);
            }
        };
        List<String> list = LiveEffectContext.LJII;
        this.f5793J = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJII().LJ();
    }

    public final void LJIIZILJ(Sticker sticker, boolean z) {
        long jLongValue;
        if (sticker == null) {
            for (Map.Entry entry : ((LinkedHashMap) this.x).entrySet()) {
                long jCurrentTimeMillis = (System.currentTimeMillis() - ((Number) entry.getValue()).longValue()) / 1000;
                if (jCurrentTimeMillis > 0) {
                    List<String> list = LiveEffectContext.LJII;
                    InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LJII();
                    HashMap<String, String> map = new HashMap<>();
                    map.put("filter_id", String.valueOf(((Number) entry.getKey()).longValue()));
                    map.put("use_time", String.valueOf(jCurrentTimeMillis));
                    map.put("event_page", "live_take_detail");
                    interfaceC1433380nILLJII.sendLog("livesdk_gesture_use_time", map);
                }
            }
            ((LinkedHashMap) this.x).clear();
            return;
        }
        if (!z) {
            if (this.x.containsKey(Long.valueOf(sticker.getId()))) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Long l = (Long) ((LinkedHashMap) this.x).get(Long.valueOf(sticker.getId()));
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                long j = (jCurrentTimeMillis2 - jLongValue) / 1000;
                if (j > 0) {
                    List<String> list2 = LiveEffectContext.LJII;
                    InterfaceC1433380nIL interfaceC1433380nILLJII2 = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LJII();
                    HashMap<String, String> map2 = new HashMap<>();
                    map2.put("filter_id", String.valueOf(sticker.getId()));
                    map2.put("use_time", String.valueOf(j));
                    map2.put("event_page", "live_take_detail");
                    interfaceC1433380nILLJII2.sendLog("livesdk_gesture_use_time", map2);
                }
                this.x.remove(Long.valueOf(sticker.getId()));
                return;
            }
            return;
        }
        if (this.x.containsKey(Long.valueOf(sticker.getId()))) {
            return;
        }
        this.x.put(Long.valueOf(sticker.getId()), Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(int r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy.LJIILIIL(int, boolean):void");
    }

    public final void LJIILLIIL(boolean z, int i, InsertStickerInfo insertStickerInfo) {
        if (!this.l.LJ() || (insertStickerInfo != null && insertStickerInfo.getShouldForceShowDialog())) {
            LiveStickerDialog liveStickerDialog = this.l.LIZJ;
            if (liveStickerDialog != null) {
                liveStickerDialog.updateScene(i);
            }
            C1431480nFH c1431480nFH = this.l;
            FragmentManager supportFragmentManager = this.a.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            c1431480nFH.getClass();
            LiveStickerDialog liveStickerDialog2 = c1431480nFH.LIZJ;
            if (liveStickerDialog2 != null) {
                liveStickerDialog2.showStickerDialog(supportFragmentManager, "LiveStickerDialog", insertStickerInfo);
            }
            c1431480nFH.LJFF = insertStickerInfo;
            LiveStickerDialogV2 liveStickerDialogV2 = c1431480nFH.LIZLLL;
            if (liveStickerDialogV2 != null) {
                liveStickerDialogV2.showNow(supportFragmentManager, "LiveStickerDialog");
            }
            if (z) {
                List<String> list = LiveEffectContext.LJII;
                InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LJII();
                HashMap<String, String> map = new HashMap<>();
                map.put("event_page", "live_take_detail");
                map.put("event_type", "click");
                map.put("event_belong", "live_take");
                map.put("content_type", "normal_type");
                interfaceC1433380nILLJII.sendLog("pm_live_sticker_click", map);
            }
        }
    }

    @Override // com.bef.effectsdk.message.MessageCenter.Listener
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        if (i != 51 || this.p == null) {
            return;
        }
        List<String> list = LiveEffectContext.LJII;
        for (Sticker sticker : C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZJ)) {
            if (sticker.getGame()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(sticker.getUnzipPath());
                sb.append('/');
                if (StringUtils.equal(StringBuilderCache.release(sb), str)) {
                    LiveEffectSQLHelper liveEffectSQLHelper = this.p;
                    if (liveEffectSQLHelper != null) {
                        liveEffectSQLHelper.LIZIZ(sticker.getEffectId(), new ALambdaS914S0100000_30(this, 846));
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void LJIJI(Sticker sticker, String str, HashMap map, boolean z) throws JSONException {
        long roomID;
        String strLJI;
        int i = 0;
        if (!z && map != null && map.containsKey("block_update_effect_status_when_remove")) {
            return;
        }
        StickerInfoList stickerInfoList = new StickerInfoList();
        List<String> list = LiveEffectContext.LJII;
        C1433020nHl c1433020nHlLIZ = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIIIZZ().LIZ(sticker.getId());
        JSONObject jSONObject = new JSONObject();
        if (c1433020nHlLIZ != null) {
            i = 1;
        }
        jSONObject.put("carnival_interact_effect", i);
        if (c1433020nHlLIZ != null && (strLJI = c1433020nHlLIZ.LJI()) != null) {
            jSONObject.put("tea_log", strLJI);
        }
        jSONObject.put("effect_type", sticker.getStickerType().getTypeName());
        List<StickerInfo> list2 = stickerInfoList.stickerInfoList;
        StickerInfo stickerInfo = new StickerInfo();
        stickerInfo.effectID = sticker.getId();
        stickerInfo.isRendering = true;
        stickerInfo.use = z;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        stickerInfo.extra = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        list2.add(stickerInfo);
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), stickerInfoList);
        InterfaceC1433500nIX interfaceC1433500nIX = this.B;
        if (interfaceC1433500nIX != null) {
            roomID = interfaceC1433500nIX.getRoomID();
        } else {
            roomID = 0;
        }
        LiveEffectApi liveEffectApi = (LiveEffectApi) LiveClient.get().getService(LiveEffectApi.class);
        long value = LiveEffectApi.UpdateAnchorEffectStatusType.OVERRIDE.getValue();
        Intrinsics.checkNotNull(json);
        Observable<C1430760nE7<Object, Extra>> observableUpdateAnchorEffectStatus = liveEffectApi.updateAnchorEffectStatus(roomID, value, str, json);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableUpdateAnchorEffectStatus.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(188), 370), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(189), 370)), LJ());
    }

    public final void LJI(InterfaceC701040RVb listener, int i, Map<String, String> map, boolean z, InterfaceC1431790nFm commonAbility) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(commonAbility, "commonAbility");
        if (this.l.LIZJ() == null || z) {
            this.l.LIZLLL(LiveEffectContextFactoryDelegate$Type.DEFAULT, "live_take_detail", 1, LiveEffectScene.Live, i, map, z, commonAbility);
            C1431480nFH c1431480nFH = this.l;
            c1431480nFH.getClass();
            LiveStickerDialog liveStickerDialog = c1431480nFH.LIZJ;
            if (liveStickerDialog != null) {
                liveStickerDialog.addOnStickerViewListener(listener);
            }
            c1431480nFH.LJI = listener;
        }
    }

    public final void LIZIZ(final String panel, Effect effect, final boolean z, final ChangeStickerListener changeStickerListener, final InterfaceC1433480nIV interfaceC1433480nIV) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!C1424270n3e.LIZ.getValue().booleanValue() && C1424180n3V.LIZ.getValue().LIZIZ() && z && Intrinsics.areEqual(panel, C1431860nFt.LIZLLL)) {
            List<String> list = LiveEffectContext.LJII;
            if (!C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZJ).isEmpty()) {
                ToastUtil.centerToast("请先关闭普通特效");
                if (changeStickerListener != null) {
                    changeStickerListener.onResult(false, "");
                    return;
                }
                return;
            }
        }
        List<String> list2 = LiveEffectContext.LJII;
        final List<Sticker> currentSticker = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(panel);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Iterator<Sticker> it = currentSticker.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            long id = it.next().getId();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(effect.getEffect_id());
            if (longOrNull != null && id == longOrNull.longValue()) {
                booleanRef.element = true;
                break;
            }
        }
        Single<Sticker> singleLIZJ = C1434660nKP.LIZJ(effect);
        final Function2<Sticker, Throwable, Unit> function2 = new Function2<Sticker, Throwable, Unit>() { // from class: com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy$changeSelectSticker$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:56:0x0125  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.android.livesdkapi.depend.model.Sticker r11, java.lang.Throwable r12) {
                /*
                    Method dump skipped, instructions count: 302
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy$changeSelectSticker$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        RxUtilKt.LIZIZ(singleLIZJ.subscribe(new BiConsumer(function2) { // from class: X.0nIN
            public final /* synthetic */ Function2 a;

            {
                Intrinsics.checkNotNullParameter(function2, "function");
                this.a = function2;
            }

            @Override // io.reactivex.functions.BiConsumer
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                this.a.invoke(obj, obj2);
            }
        }), LJ());
    }

    public final void LJIIIZ(String newPanel, Sticker newSticker, ChangeStickerListener changeStickerListener, String str, Sticker sticker) {
        long roomID;
        Intrinsics.checkNotNullParameter(newPanel, "newPanel");
        Intrinsics.checkNotNullParameter(newSticker, "newSticker");
        if (C1424270n3e.LIZ.getValue().booleanValue()) {
            if (sticker != null && str != null) {
                List<String> list = LiveEffectContext.LJII;
                C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().removeCurrentSticker(str, sticker, "EffectLiveBroadcastActivityProxy_changeSelectSticker_select");
                if (Intrinsics.areEqual(str, C1431860nFt.LIZJ)) {
                    this.l.LIZ();
                }
            }
            List<String> list2 = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().addCurrentSticker(newPanel, newSticker, "EffectLiveBroadcastActivityProxy_changeSelectSticker_select");
        } else {
            List<String> list3 = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLLLLZL(newPanel, sticker, newSticker);
        }
        if (newSticker.isInteractSticker()) {
            if (!Intrinsics.areEqual(newPanel, C1431860nFt.LIZJ) || !LiveEffectSettings.LIVE_EFFECT_ENABLE_STICKER_DIALOG_V2_FOR_ANCHOR.getValue().booleanValue()) {
                InterfaceC1423430n2I interfaceC1423430n2ILJIILIIL = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIILIIL();
                InterfaceC1433500nIX interfaceC1433500nIX = this.B;
                if (interfaceC1433500nIX != null) {
                    roomID = interfaceC1433500nIX.getRoomID();
                } else {
                    roomID = 0;
                }
                interfaceC1423430n2ILJIILIIL.LIZ(newSticker, roomID, null, true);
            }
            if (!Intrinsics.areEqual(newPanel, C1431860nFt.LIZLLL) && this.l.LIZJ() != null) {
                C1431480nFH c1431480nFH = this.l;
                LiveStickerDialog liveStickerDialog = c1431480nFH.LIZJ;
                if (liveStickerDialog != null) {
                    liveStickerDialog.changeSelectSticker(newSticker);
                }
                StickerRenderViewModel stickerRenderViewModel = (StickerRenderViewModel) C1431410nFA.LIZ(c1431480nFH.LIZ, StickerRenderViewModel.class);
                if (stickerRenderViewModel != null) {
                    stickerRenderViewModel.g.setValue(newSticker);
                }
            }
            if (changeStickerListener != null) {
                changeStickerListener.onResult(true, "");
            }
        }
    }

    public final void LIZJ(String str, InterfaceC1433480nIV interfaceC1433480nIV, Sticker sticker, ChangeStickerListener changeStickerListener, String str2, Sticker sticker2) {
        if (sticker2 != null) {
            if (interfaceC1433480nIV != null) {
                interfaceC1433480nIV.LIZ(new C1433360nIJ(this, str, sticker, changeStickerListener, str2, sticker2));
                return;
            }
            return;
        }
        LJIIIZ(str, sticker, changeStickerListener, null, null);
    }
}
