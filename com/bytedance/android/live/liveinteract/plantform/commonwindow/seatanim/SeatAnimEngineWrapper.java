package com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim;

import X.C0C2Z;
import X.C0CJ2;
import X.C309360Bxj;
import X.InterfaceC1616790s4A;
import X.InterfaceC311380C2j;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimManager;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.liveinteract.voicechat.emoji.sound.EmojiSoundManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.bl.IMessageConstructHelper;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvSingerChangedEvent;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.message.model.IOrderInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SeatAnimEngineWrapper implements OnMessageListener {
    public final DataCenter a;
    public final Context b;
    public final InterfaceC639450Ovs c;
    public SeatAnimManager d;
    public EmojiSoundManager e;
    public IMessageManager f;
    public final CompositeDisposable g;

    public final void LIZIZ() {
        this.g.clear();
        SeatAnimManager seatAnimManager = this.d;
        if (seatAnimManager != null) {
            ((LinkedHashMap) seatAnimManager.LIZIZ).clear();
        }
        IMessageManager iMessageManager = this.f;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        EmojiSoundManager emojiSoundManager = this.e;
        if (emojiSoundManager != null) {
            emojiSoundManager.LIZJ();
        }
    }

    public final void LIZ() {
        boolean zBooleanValue;
        IOrderInfo iOrderInfoKtvCurrentSingerOrderInfo;
        SeatAnimManager seatAnimManager;
        InterfaceC1616790s4A<KtvSingerChangedEvent> interfaceC1616790s4AKtvComponentSingerChangedEvent;
        Disposable disposableSubscribe;
        Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
        if (boolIsAnchor != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.d = new SeatAnimManager(AFLambdaS312S0000000_15.get$arr$(80));
        this.e = new EmojiSoundManager(this.b, zBooleanValue, this.c);
        IMessageManager iMessageManager = (IMessageManager) this.a.get("data_message_manager");
        this.f = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE.getKey(), this);
        }
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null && (interfaceC1616790s4AKtvComponentSingerChangedEvent = iKtvService.ktvComponentSingerChangedEvent()) != null && (disposableSubscribe = interfaceC1616790s4AKtvComponentSingerChangedEvent.onEvent().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS890S0100000_6(this, 259), 94))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.g);
        }
        IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService2 != null && (iOrderInfoKtvCurrentSingerOrderInfo = iKtvService2.ktvCurrentSingerOrderInfo()) != null && (seatAnimManager = this.d) != null) {
            seatAnimManager.LIZLLL(iOrderInfoKtvCurrentSingerOrderInfo);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        EmojiSoundManager emojiSoundManager;
        if (iMessage instanceof ILinkMicDynamicEmojiMessage) {
            ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage = (ILinkMicDynamicEmojiMessage) iMessage;
            if (iLinkMicDynamicEmojiMessage.isThanksInteractEmoji()) {
                InterfaceC311380C2j.LJJJJJL.getClass();
                if (!C0C2Z.LIZIZ()) {
                    return;
                }
            }
            if (iLinkMicDynamicEmojiMessage.isFriendTreeInteractEmoji()) {
                return;
            }
            if (iLinkMicDynamicEmojiMessage.isInteractEmoji()) {
                this.a.lambda$put$1("cmd_show_dynamic_emoji_in_comment", iLinkMicDynamicEmojiMessage);
                return;
            }
            if (iLinkMicDynamicEmojiMessage.isSoundEmoji() && (emojiSoundManager = this.e) != null) {
                emojiSoundManager.LJ(iLinkMicDynamicEmojiMessage);
            }
            InterfaceC311380C2j.LJJJJJL.getClass();
            if (C0C2Z.LIZIZ() && iLinkMicDynamicEmojiMessage.isThanksInteractEmoji()) {
                this.a.lambda$put$1("cmd_show_dynamic_emoji_in_comment", iLinkMicDynamicEmojiMessage);
            }
            SeatAnimManager seatAnimManager = this.d;
            if (seatAnimManager == null) {
                return;
            }
            DynamicEmojiCoreInfo dynamicEmojiCoreMsg = IMessageConstructHelper.getDynamicEmojiCoreMsg(iLinkMicDynamicEmojiMessage);
            Intrinsics.checkNotNullExpressionValue(dynamicEmojiCoreMsg, "getDynamicEmojiCoreMsg(...)");
            seatAnimManager.LIZIZ(C0CJ2.LIZ(dynamicEmojiCoreMsg));
        }
    }

    public SeatAnimEngineWrapper(int i, DataCenter dataCenter, Context context, InterfaceC639450Ovs interfaceC639450Ovs) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = dataCenter;
        this.b = context;
        this.c = interfaceC639450Ovs;
        this.g = new CompositeDisposable();
    }
}
