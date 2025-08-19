package com.bytedance.android.live.broadcast.floatview;

import X.C1457720nvb;
import X.C1457750nve;
import X.C1457760nvf;
import X.C1457790nvi;
import X.C1458030nw6;
import X.C183Q;
import X.C18567078w;
import X.C1887107Ko;
import X.InterfaceC1162204Zt;
import X.InterfaceC1450230njW;
import Y.AConsumerS117S0100000_30;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.IMessageType;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.floatview.BroadcastFloatWindowManager;
import com.bytedance.android.live.broadcast.floatview.datacontext.BroadcastFloatContext;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.chatroom.event.NormalGiftEndEvent;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.LinkMicMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.KVData;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BroadcastFloatWindowWidget extends LiveWidget implements InterfaceC1450230njW, RadioStateCallback, Observer<KVData> {
    public final Room a;
    public boolean b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public BroadcastFloatMessageView f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5599m;
    public final Lazy n;
    public IMessageManager o;
    public Disposable p;
    public long q;

    @Override // X.InterfaceC1450230njW
    public final RadioStateCallback getRadioStateCallback() {
        return this;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Pair<BroadcastFloatContext, Disposable> Jg() {
        return (Pair) this.c.getValue();
    }

    public final OnMessageListener Kg() {
        return (OnMessageListener) this.n.getValue();
    }

    @Override // X.InterfaceC1450230njW
    public final void A6() {
        InterfaceC1162204Zt<BroadcastFloatContext.FloatStatus> interfaceC1162204ZtCl1;
        Disposable disposable;
        Lazy<BroadcastFloatWindowManager> lazy = BroadcastFloatWindowManager.LJIIIZ;
        BroadcastFloatWindowManager broadcastFloatWindowManagerLIZ = BroadcastFloatWindowManager.Companion.LIZ();
        Disposable disposable2 = broadcastFloatWindowManagerLIZ.LJFF;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = broadcastFloatWindowManagerLIZ.LJFF) != null) {
            disposable.dispose();
        }
        BroadcastFloatContext broadcastFloatContextLIZ = C1457720nvb.LIZ();
        if (broadcastFloatContextLIZ != null && (interfaceC1162204ZtCl1 = broadcastFloatContextLIZ.cl1()) != null) {
            interfaceC1162204ZtCl1.setValue(BroadcastFloatContext.FloatStatus.DESTROY);
        }
        broadcastFloatWindowManagerLIZ.LIZ = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1162204Zt<BroadcastFloatContext.FloatStatus> interfaceC1162204ZtCl1;
        super.onCreate();
        C183Q.LIZ("BroadcastFloatContext", Jg().getFirst());
        RxUtilKt.LJII(Jg().getFirst().cl1().onValueChanged(), new ALambdaS914S0100000_30(this, 145));
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ((C18567078w) this.j.getValue());
        Lazy<BroadcastFloatWindowManager> lazy2 = BroadcastFloatWindowManager.LJIIIZ;
        BroadcastFloatWindowManager.Companion.LIZ().getClass();
        BroadcastFloatContext broadcastFloatContextLIZ = C1457720nvb.LIZ();
        if (broadcastFloatContextLIZ != null && (interfaceC1162204ZtCl1 = broadcastFloatContextLIZ.cl1()) != null) {
            interfaceC1162204ZtCl1.setValue(BroadcastFloatContext.FloatStatus.INIT);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        if (!Jg().getSecond().isDisposed()) {
            Jg().getSecond().dispose();
        }
        th();
        Lazy<BroadcastFloatWindowManager> lazy = BroadcastFloatWindowManager.LJIIIZ;
        BroadcastFloatWindowManager.Companion.LIZ().getClass();
        for (BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig : BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.values()) {
            LiveFloatWindow liveFloatWindowLJI = BroadcastFloatWindowManager.LJI(broadcastAudioFloatViewConfig);
            if (liveFloatWindowLJI != null) {
                liveFloatWindowLJI.dismiss();
            }
        }
        Lazy<HostAppMonitorService> lazy2 = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZIZ((C18567078w) this.j.getValue());
        super.onDestroy();
    }

    public final void th() {
        Disposable disposable;
        InterfaceC1162204Zt<BroadcastFloatContext.FloatStatus> interfaceC1162204ZtCl1;
        Lazy<BroadcastFloatWindowManager> lazy = BroadcastFloatWindowManager.LJIIIZ;
        BroadcastFloatWindowManager.Companion.LIZ().getClass();
        BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig = BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_VIEW;
        LiveFloatWindow liveFloatWindowLJI = BroadcastFloatWindowManager.LJI(broadcastAudioFloatViewConfig);
        if (liveFloatWindowLJI != null && liveFloatWindowLJI.isShowing()) {
            BroadcastFloatWindowManager broadcastFloatWindowManagerLIZ = BroadcastFloatWindowManager.Companion.LIZ();
            broadcastFloatWindowManagerLIZ.getClass();
            BroadcastFloatContext broadcastFloatContextLIZ = C1457720nvb.LIZ();
            if (broadcastFloatContextLIZ != null && (interfaceC1162204ZtCl1 = broadcastFloatContextLIZ.cl1()) != null) {
                interfaceC1162204ZtCl1.setValue(BroadcastFloatContext.FloatStatus.HIDDEN);
            }
            BroadcastFloatWindowManager.LJII(broadcastAudioFloatViewConfig);
            BroadcastFloatWindowManager.LJII(BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_MSG_VIEW);
            BroadcastFloatWindowManager.LJII(BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_TIP_VIEW);
            Disposable disposable2 = broadcastFloatWindowManagerLIZ.LJFF;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = broadcastFloatWindowManagerLIZ.LJFF) != null) {
                disposable.dispose();
            }
            NotificationManagerCompat notificationManagerCompat = broadcastFloatWindowManagerLIZ.LIZ;
            if (notificationManagerCompat != null) {
                notificationManagerCompat.cancel(R.id.o2l);
            }
            IMessageManager iMessageManager = this.o;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(Kg());
            }
            this.dataCenter.removeObserver(this);
        }
    }

    public static AbstractDraweeController Lg(String str) {
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(OfflineImageUtils.getWebpUri("/anchor/float_window/", str));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        return abstractDraweeControllerBuild;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback
    public final void onWaitingListChanged(List<ILinkPlayerInfoBridge> list) {
        if (C1457720nvb.LIZIZ() == BroadcastFloatContext.FloatStatus.SHOWING && list != null && list.size() > 0 && this.f != null && list != null) {
            C1457760nvf c1457760nvf = new C1457760nvf(new LinkMicMessage());
            c1457760nvf.LIZIZ = list.size();
            Ig(c1457760nvf);
        }
    }

    public final void Ig(C1457790nvi<BaseLiveMessage> data) {
        BroadcastFloatMessageView broadcastFloatMessageView = this.f;
        if (broadcastFloatMessageView != null) {
            Intrinsics.checkNotNullParameter(data, "data");
            IMessageType messageType = ((BaseLiveMessage) data.LIZ).getMessageType();
            if (messageType != MessageType.CHAT && messageType != MessageType.SCREEN) {
                if (messageType == MessageType.MEMBER) {
                    broadcastFloatMessageView.LIZIZ(MessagePriority.MESSAGE_2, data);
                } else if (messageType != MessageType.GIFT && messageType != MessageType.GIFT_GROUP && messageType != MessageType.DOODLE_GIFT && messageType != MessageType.FREE_CELL_GIFT_MESSAGE) {
                    if (messageType == MessageType.LINK_MIC) {
                        broadcastFloatMessageView.LIZIZ(MessagePriority.MESSAGE_4, data);
                    } else if (messageType == MessageType.REMIND) {
                        broadcastFloatMessageView.LIZIZ(MessagePriority.MESSAGE_6, data);
                    } else if (messageType == MessageType.CONTROL) {
                        broadcastFloatMessageView.LIZIZ(MessagePriority.MESSAGE_7, data);
                    }
                } else {
                    broadcastFloatMessageView.LIZIZ(MessagePriority.MESSAGE_3, data);
                }
            } else {
                broadcastFloatMessageView.LIZIZ(MessagePriority.MESSAGE_1, data);
            }
            broadcastFloatMessageView.LIZLLL();
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (C1457720nvb.LIZIZ() == BroadcastFloatContext.FloatStatus.SHOWING && kVData != null && !TextUtils.isEmpty(kVData.getKey()) && Intrinsics.areEqual(kVData.getKey(), "data_normal_gift_end_event")) {
            NormalGiftEndEvent normalGiftEndEvent = (NormalGiftEndEvent) kVData.getData();
            if (isViewValid() && normalGiftEndEvent != null && !normalGiftEndEvent.LJIILIIL) {
                IBaseUser iBaseUser = normalGiftEndEvent.LIZ;
                String str = normalGiftEndEvent.LIZIZ;
                long j = normalGiftEndEvent.LIZJ;
                if (str != null && iBaseUser != null) {
                    C1458030nw6 c1458030nw6 = new C1458030nw6();
                    c1458030nw6.a = (User) ModelUtilsKt.LIZ(User.class, iBaseUser);
                    c1458030nw6.b = j;
                    c1458030nw6.c = normalGiftEndEvent.getGift();
                    Object obj2 = this.dataCenter.get("data_room_id");
                    Intrinsics.checkNotNull(obj2);
                    c1458030nw6.e = ((Number) obj2).longValue();
                    c1458030nw6.baseMessage = (CommonMessageData) ModelUtilsKt.LIZ(CommonMessageData.class, normalGiftEndEvent.LJIIL);
                    Ig(new C1457750nve(normalGiftEndEvent, c1458030nw6));
                }
            }
        }
    }

    public BroadcastFloatWindowWidget(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.a = room;
        this.c = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(133));
        this.d = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 146));
        this.e = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 143));
        this.g = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 142));
        this.h = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 141));
        this.i = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 145));
        this.j = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 140));
        this.k = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 139));
        this.l = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 144));
        this.f5599m = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 148));
        this.n = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback
    public final void onSilenceStateChanged(String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (Intrinsics.areEqual(id, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr())) {
            this.b = z;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback
    public final void onTalkStateUpdated(String str, boolean z) {
        if (C1457720nvb.LIZIZ() != BroadcastFloatContext.FloatStatus.SHOWING) {
            return;
        }
        uh(this.a.getOwner(), true);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback
    public final void onGuestTalkStateUpdated(IBaseUser iBaseUser, boolean z) {
        String idString;
        if (C1457720nvb.LIZIZ() == BroadcastFloatContext.FloatStatus.SHOWING && z) {
            Intrinsics.checkNotNull(iBaseUser, "null cannot be cast to non-null type com.bytedance.android.live.base.model.user.User");
            User user = (User) iBaseUser;
            String idString2 = user.getIdString();
            User owner = this.a.getOwner();
            if (owner != null) {
                idString = owner.getIdString();
            } else {
                idString = null;
            }
            uh(user, Intrinsics.areEqual(idString2, idString));
        }
    }

    public final void uh(User user, boolean z) {
        Disposable disposable;
        DraweeController draweeController;
        ImageModel avatarThumb;
        if (System.currentTimeMillis() - this.q < PageSessionHandleDelay.DEFAULT) {
            return;
        }
        if (!z) {
            this.q = System.currentTimeMillis();
        }
        ImageView imageView = (ImageView) this.i.getValue();
        if (imageView != null) {
            if (user != null) {
                avatarThumb = user.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            ImageUtil.LJIIL(imageView, avatarThumb);
        }
        DraweeView draweeView = (DraweeView) this.h.getValue();
        if (draweeView != null) {
            if (z) {
                if (this.b) {
                    draweeController = (DraweeController) this.f5599m.getValue();
                } else {
                    draweeController = (DraweeController) this.k.getValue();
                }
            } else {
                draweeController = (DraweeController) this.l.getValue();
            }
            if (!Intrinsics.areEqual(draweeView.getController(), draweeController)) {
                draweeView.setController(draweeController);
            }
        }
        Disposable disposable2 = this.p;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.p) != null) {
            disposable.dispose();
        }
        if (z) {
            return;
        }
        this.p = Observable.timer(5000L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 146), 93), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(44), 93));
    }
}
