package com.bytedance.android.livesdk.castscreen.views.bytecast;

import X.AbstractC1648806Qx;
import X.C04OS;
import X.C04YG;
import X.C06H6;
import X.C06HF;
import X.C06HH;
import X.C06YA;
import X.C06YG;
import X.C07HT;
import X.C1481430oXq;
import X.C1564205xd;
import X.C1611150rv4;
import X.C1641006Nx;
import X.C1648706Qw;
import X.InterfaceC1162204Zt;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import Y.AObjectS143S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.res.Configuration;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveScreenMode;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIEventHelper;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.castscreen.views.bytecast.GameCastScreenEntryWidgetForByteCast;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.CastOttPermission;
import com.bytedance.android.livesdkapi.depend.model.live.CastScreenData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.ListenLiveStatus;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

@PlayerViewControl(key = PlayerViewControl.KEY.CastScreenEntry, type = PlayerViewControl.Type.TOP)
/* loaded from: classes34.dex */
public final class GameCastScreenEntryWidgetForByteCast extends AbstractC1648806Qx implements Observer<KVData>, OnMessageListener {
    public ImageView d;
    public View e;
    public IMessageManager g;
    public Disposable h;
    public ObjectAnimator i;
    public Disposable j;
    public CompositeDisposable f = new CompositeDisposable();
    public final AObjectS143S0100000_3 k = new AObjectS143S0100000_3(this, 19);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e1d;
    }

    @Override // X.AbstractC1648806Qx, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean uh() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL == null || !roomContextLIZLLL.Go1() || LivePlatformPlayerManager.INSTANCE.isVideoHorizontal()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        if (uh() && !Jg()) {
            super.onResume();
            if (C04OS.LIZ.getValue().LIZIZ() == 2) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
                vh(true);
                wh(roomContextLIZLLL);
            }
        }
    }

    @Override // X.AbstractC1648806Qx, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL;
        MutableLiveData<Boolean> mutableLiveDataLJ;
        Disposable disposable;
        super.onUnload();
        this.f.dispose();
        Disposable disposable2 = this.h;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.h) != null) {
            disposable.dispose();
        }
        IMessageManager iMessageManager = this.g;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        ObjectAnimator objectAnimator = this.i;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.i;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        this.i = null;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (iLivePlayerExtraRenderControllerExtraRenderController = currentClient.extraRenderController()) != null && (eventHubLIZLLL = iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL()) != null && (mutableLiveDataLJ = eventHubLIZLLL.LJ()) != null) {
            mutableLiveDataLJ.removeObserver(this.k);
        }
        Disposable disposable3 = this.j;
        if (disposable3 != null && (!disposable3.isDisposed())) {
            disposable3.dispose();
        }
    }

    public final boolean Lg() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn1;
        ListenLiveStatus listenLiveStatus;
        if (!LiveByteCastManager.LIZ()) {
            return false;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        IHostLiveByteCast iHostLiveByteCast = (IHostLiveByteCast) LiveByteCastUIHelper.LIZ.getValue();
        if (iHostLiveByteCast == null || !iHostLiveByteCast.canShowBtn() || LiveByteCastManager.LIZIZ()) {
            return false;
        }
        if (C1648706Qw.LIZ.getValue().booleanValue()) {
            if (!Ig() || ((listenLiveStatus = (ListenLiveStatus) this.dataCenter.get("cmd_change_listen_live_status", (String) null)) != null && listenLiveStatus.isOpen())) {
                return false;
            }
            return true;
        }
        if ((roomContextLIZLLL != null && (interfaceC1162204ZtNn1 = roomContextLIZLLL.Nn1()) != null && interfaceC1162204ZtNn1.getValue().booleanValue() && !VSMediaUIConfigHelper.LIZJ(this.dataCenter) && !roomContextLIZLLL.Go1()) || VSMediaUIConfigHelper.LIZJ(this.dataCenter) || (roomContextLIZLLL != null && roomContextLIZLLL.Go1() && LivePlatformPlayerManager.INSTANCE.isVideoHorizontal())) {
            C1641006Nx.h.getClass();
            C1641006Nx c1641006NxLIZ = C06HH.LIZ();
            if ((c1641006NxLIZ == null || (interfaceC1162204ZtZk1 = c1641006NxLIZ.Zk1()) == null || !interfaceC1162204ZtZk1.getValue().booleanValue()) && !Jg()) {
                ListenLiveStatus listenLiveStatus2 = (ListenLiveStatus) this.dataCenter.get("cmd_change_listen_live_status", (String) null);
                if (listenLiveStatus2 != null && listenLiveStatus2.isOpen()) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: com.bytedance.android.livesdk.castscreen.views.bytecast.GameCastScreenEntryWidgetForByteCast$onLoad$6, reason: invalid class name */
    public /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function1<C1564205xd, Unit> {
        public AnonymousClass6(Object obj) {
            super(1, obj, GameCastScreenEntryWidgetForByteCast.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/castscreen/utils/GameCastConnectShowEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C1564205xd c1564205xd) {
            invoke2(c1564205xd);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C1564205xd c1564205xd) {
            ((GameCastScreenEntryWidgetForByteCast) this.receiver).onEvent(c1564205xd);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        if (PadConfigUtils.LIZJ()) {
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            UtilityKotlinExtentionsKt.LJJII(contentView, Lg());
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.d = (ImageView) findViewById(R.id._1fs_res_0x7f0ab2a8);
        this.e = findViewById(R.id._1ft_res_0x7f0ab2a9);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        DataCenter dataCenter;
        if (iMessage != null && (iMessage instanceof C1481430oXq) && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("live_cast_screen_remind_notice_type", Integer.valueOf(((C1481430oXq) iMessage).b));
        }
    }

    public final void th(boolean z) {
        View view = this.contentView;
        if (view != null) {
            float f = 1.0f;
            float alpha = view.getAlpha();
            if (z) {
                if (alpha == 1.0f) {
                    return;
                }
            } else if (alpha == 0.0f) {
                return;
            } else {
                f = 0.0f;
            }
            view.setAlpha(f);
        }
    }

    public final void onEvent(C1564205xd c1564205xd) {
        if (c1564205xd != null && c1564205xd.LIZ) {
            ObjectAnimator objectAnimator = this.i;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
            }
            ObjectAnimator objectAnimator2 = this.i;
            if (objectAnimator2 != null) {
                objectAnimator2.end();
            }
            ObjectAnimator objectAnimator3 = this.i;
            if (objectAnimator3 != null) {
                objectAnimator3.cancel();
            }
            View view = this.contentView;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        ListenLiveStatus listenLiveStatus;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != 193203799) {
                if (iHashCode == 309908432 && key.equals("data_media_introduction_showing")) {
                    Boolean bool = (Boolean) kVData.getData(Boolean.FALSE);
                    if (bool != null && bool.booleanValue()) {
                        View view = this.contentView;
                        if (view != null) {
                            view.setImportantForAccessibility(4);
                            return;
                        }
                        return;
                    }
                    View view2 = this.contentView;
                    if (view2 == null) {
                        return;
                    }
                    view2.setImportantForAccessibility(0);
                    return;
                }
                return;
            }
            if (!key.equals("cmd_change_listen_live_status") || (listenLiveStatus = (ListenLiveStatus) kVData.getData(new ListenLiveStatus())) == null || !listenLiveStatus.isOpen()) {
                return;
            }
            this.contentView.setVisibility(8);
        }
    }

    public final void vh(final boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimator;
        if (VSMediaUIConfigHelper.LIZJ(this.dataCenter)) {
            return;
        }
        ObjectAnimator objectAnimator2 = this.i;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.i) != null) {
            objectAnimator.cancel();
        }
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.contentView, "alpha", 1.0f, 0.0f);
        }
        this.i = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(200L);
        }
        ObjectAnimator objectAnimator3 = this.i;
        if (objectAnimator3 != null) {
            objectAnimator3.removeAllListeners();
        }
        ObjectAnimator objectAnimator4 = this.i;
        if (objectAnimator4 != null) {
            objectAnimator4.start();
        }
        ObjectAnimator objectAnimator5 = this.i;
        if (objectAnimator5 != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimator5, new AnimatorListenerAdapter() { // from class: X.06Qu
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    if (!z) {
                        this.contentView.setVisibility(8);
                    }
                    this.th(z);
                }
            });
        }
    }

    public final void wh(RoomContext roomContext) {
        Observable map;
        Observable observableObserveOn;
        Disposable disposable;
        Disposable disposable2 = this.h;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.h) != null) {
            disposable.dispose();
        }
        C06YA.p.getClass();
        Disposable disposableSubscribe = null;
        if (C06YG.LIZ() && C06HF.LJII(this.dataCenter) != null) {
            IVisibilityControlService iVisibilityControlServiceLJII = C06HF.LJII(this.dataCenter);
            if (iVisibilityControlServiceLJII != null) {
                map = iVisibilityControlServiceLJII.startVisibilityTimer();
            }
            this.h = disposableSubscribe;
        }
        map = Observable.timer(C04OS.LIZ.getValue().LIZ(), TimeUnit.SECONDS).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(94), 10));
        if (map != null && (observableObserveOn = map.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(roomContext, this, 27), 87));
        }
        this.h = disposableSubscribe;
    }

    @Override // X.AbstractC1648806Qx, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Float fValueOf;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        IMessageManager iMessageManager;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe;
        ILivePlayerClient currentClient;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL;
        MutableLiveData<Boolean> mutableLiveDataLJ;
        Float fValueOf2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn12;
        super.onLoad(objArr);
        final RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (VSMediaUIConfigHelper.LIZJ(this.dataCenter)) {
            ImageView imageView = this.d;
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.__res_0x7f086649);
            }
        } else {
            ImageView imageView2 = this.d;
            if (imageView2 != null) {
                imageView2.setBackgroundResource(R.drawable.__res_0x7f086af0);
            }
        }
        Lazy lazy = LiveByteCastUIHelper.LIZ;
        if (LiveByteCastUIHelper.LIZ(this.dataCenter)) {
            ImageView imageView3 = this.d;
            if (imageView3 != null) {
                imageView3.setAlpha(1.0f);
            }
        } else {
            ImageView imageView4 = this.d;
            if (imageView4 != null) {
                imageView4.setAlpha(0.6f);
            }
        }
        Disposable disposableRegisterExpBizListener = null;
        if (roomContextLIZLLL != null && (interfaceC1162204ZtNn12 = roomContextLIZLLL.Nn1()) != null && (!VSMediaUIConfigHelper.LIZJ(this.dataCenter))) {
            interfaceC1162204ZtNn12.setValue(Boolean.TRUE);
        }
        th(true);
        this.f = new CompositeDisposable();
        if (Lg()) {
            this.contentView.setVisibility(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("visible. alpha:");
            View view = this.contentView;
            if (view != null) {
                fValueOf2 = Float.valueOf(view.getAlpha());
            } else {
                fValueOf2 = null;
            }
            sb.append(fValueOf2);
            ALogger.i("ldg-cast", StringBuilderCache.release(sb));
            Lazy lazy2 = LiveByteCastUIEventHelper.LIZ;
            LiveByteCastUIEventHelper.LJ("castsdk_mobile_screen_cast_show", this.dataCenter, new JSONObject());
            if (!VSMediaUIConfigHelper.LIZJ(this.dataCenter) && !ClearScreenHelper.LJI(roomContextLIZLLL, this.dataCenter)) {
                wh(roomContextLIZLLL);
            }
        } else {
            this.contentView.setVisibility(8);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("gone. alpha:");
            View view2 = this.contentView;
            if (view2 != null) {
                fValueOf = Float.valueOf(view2.getAlpha());
            } else {
                fValueOf = null;
            }
            sb2.append(fValueOf);
            ALogger.i("ldg-cast", StringBuilderCache.release(sb2));
        }
        if (roomContextLIZLLL != null && roomContextLIZLLL.Go1() && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null && (iLivePlayerExtraRenderControllerExtraRenderController = currentClient.extraRenderController()) != null && (eventHubLIZLLL = iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL()) != null && (mutableLiveDataLJ = eventHubLIZLLL.LJ()) != null) {
            mutableLiveDataLJ.observe(this, this.k);
        }
        ImageView imageView5 = this.d;
        if (imageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, new C07HT() { // from class: X.06iY
                @Override // X.C07HT
                public final void LIZ() throws JSONException {
                    String str;
                    DataCenter dataCenter;
                    RoomContext roomContext;
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn13;
                    String tips;
                    Room room;
                    CastScreenData castScreenData;
                    CastOttPermission permission;
                    Room room2;
                    Integer num;
                    InterfaceC1785106sA interfaceC1785106sA;
                    if (!C07NN.LIZLLL(this.dataCenter).hg(PaidInteractEntry.CONTROL_ENTRY_CASTSCREEN)) {
                        return;
                    }
                    WeakReference<InterfaceC1785106sA> weakReference = LiveByteCastUIManager.LJ;
                    LiveCastLiveScreenMode liveCastLiveScreenModeLIZJ = null;
                    if (weakReference != null && (interfaceC1785106sA = weakReference.get()) != null) {
                        liveCastLiveScreenModeLIZJ = interfaceC1785106sA.LIZJ();
                    }
                    if (liveCastLiveScreenModeLIZJ != LiveCastLiveScreenMode.FULL_SCREEN) {
                        str = "click_cast_portrait_control";
                    } else {
                        str = "click_cast_landscape_control";
                    }
                    LiveByteCastUIManager.LJIIIZ = str;
                    LiveByteCastUIManager.LJ(this.dataCenter);
                    Lazy lazy3 = LiveByteCastUIEventHelper.LIZ;
                    DataCenter dataCenter2 = this.dataCenter;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("is_cast", LiveByteCastUIHelper.LIZ(dataCenter2) ? 1 : 0);
                    LiveByteCastUIEventHelper.LJ("castsdk_mobile_screen_cast_click", dataCenter2, jSONObject);
                    if (C1713006gX.LIZLLL().LJ().isRecording()) {
                        ToastUtil.centerToast(R.string.__res_0x7f11acfd);
                        LiveByteCastUIEventHelper.LIZLLL(this.dataCenter, "recording");
                        return;
                    }
                    GameCastScreenEntryWidgetForByteCast gameCastScreenEntryWidgetForByteCast = this;
                    DataCenter dataCenter3 = gameCastScreenEntryWidgetForByteCast.dataCenter;
                    if ((dataCenter3 != null && (num = (Integer) dataCenter3.get("live_cast_screen_remind_notice_type", (String) 0)) != null && num.intValue() == 2) || ((dataCenter = gameCastScreenEntryWidgetForByteCast.dataCenter) != null && (room2 = DataCenterExtensionsKt.room(dataCenter)) != null && room2.getMosaicStatus() == 1)) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a034);
                        return;
                    }
                    if (!LiveByteCastUIHelper.LIZ(this.dataCenter)) {
                        DataCenter dataCenter4 = this.dataCenter;
                        if (dataCenter4 == null || (room = DataCenterExtensionsKt.room(dataCenter4)) == null || (castScreenData = room.castScreen) == null || (permission = castScreenData.getPermission()) == null || (tips = permission.getTips()) == null) {
                            tips = "当前直播暂不支持投屏";
                        }
                        ToastUtil.centerToast(tips);
                        LiveByteCastUIEventHelper.LIZLLL(this.dataCenter, "disable");
                        return;
                    }
                    GameCastScreenEntryWidgetForByteCast gameCastScreenEntryWidgetForByteCast2 = this;
                    LiveByteCastUIManager.LJIJ(gameCastScreenEntryWidgetForByteCast2.context, gameCastScreenEntryWidgetForByteCast2.dataCenter, "click_cast_portrait_control", false);
                    if (!ClearScreenHelper.LJI(roomContextLIZLLL, this.dataCenter) && (roomContext = roomContextLIZLLL) != null && (interfaceC1162204ZtNn13 = roomContext.Nn1()) != null) {
                        interfaceC1162204ZtNn13.setValue(Boolean.FALSE);
                    }
                }
            });
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if (DataCenterExtensionsKt.isPortrait(dataCenter, true) && VSMediaUIConfigHelper.LIZJ(this.dataCenter)) {
            if (VSMediaUIConfigHelper.LIZJ(this.dataCenter)) {
                C06HH c06hh = C1641006Nx.h;
                DataCenter dataCenter2 = this.dataCenter;
                c06hh.getClass();
                C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter2);
                if (c1641006NxLIZIZ != null && (interfaceC1162204ZtZk1 = c1641006NxLIZIZ.Zk1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 181), 87))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.f);
                }
            }
        } else if (roomContextLIZLLL != null && (interfaceC1162204ZtNn1 = roomContextLIZLLL.Nn1()) != null && (observableOnValueChanged = interfaceC1162204ZtNn1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 180), 87));
        }
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1564205xd.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new AnonymousClass6(this), 87)), this.f);
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("data_media_introduction_showing", this);
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.observe("cmd_change_listen_live_status", this);
        }
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null) {
            iMessageManager = (IMessageManager) dataCenter5.get("data_message_manager", (String) null);
        } else {
            iMessageManager = null;
        }
        this.g = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.REMIND.getIntType(), this);
        }
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
        if (iLiveExpMiddlewareService != null) {
            disposableRegisterExpBizListener = iLiveExpMiddlewareService.registerExpBizListener(C1611150rv4.LJ, new C06H6() { // from class: X.06Qv
                @Override // X.C06H6, X.InterfaceC1620800sAd
                public final boolean LIZJ() {
                    this.LIZ.contentView.setVisibility(8);
                    return super.LIZJ();
                }
            });
        }
        this.j = disposableRegisterExpBizListener;
    }
}
