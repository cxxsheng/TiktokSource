package com.bytedance.android.livesdk.interactivity.publicscreen.panel.item;

import X.AbstractC1588010rJk;
import X.C1414430mnm;
import X.C1578090r3k;
import X.C2582509xU;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1587000rI7;
import X.InterfaceC1588040rJn;
import X.InterfaceC1588060rJp;
import Y.AConsumerS119S0100000_32;
import android.view.View;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.MiddlewareChatChannelUtilsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AudiencePanelItemSymbol;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.api.ChatLikeApi;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.model.ChatOptionResponse;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DislikeItem extends AbstractC1588010rJk {
    public final MiddlewareRoomContext LJFF;
    public boolean LJI;
    public long LJII;
    public final int LJIIIIZZ;

    @Override // X.AbstractC1588010rJk
    public final int LIZJ() {
        if (!C1414430mnm.LIZ.getValue().booleanValue() || this.LIZ.getShowOutside()) {
            return R.layout.__res_0x7f0d37d8;
        }
        return R.layout.__res_0x7f0d37d9;
    }

    @Override // X.InterfaceC304160BpL
    public final boolean canShow() {
        InterfaceC1588040rJn interfaceC1588040rJn;
        if (LIZLLL()) {
            return false;
        }
        IBaseLiveMessage iBaseLiveMessage = this.LIZLLL;
        if (iBaseLiveMessage instanceof InterfaceC1588040rJn) {
            interfaceC1588040rJn = (InterfaceC1588040rJn) iBaseLiveMessage;
        } else {
            interfaceC1588040rJn = null;
        }
        if (interfaceC1588040rJn != null && interfaceC1588040rJn.isSecretChat()) {
            return false;
        }
        return true;
    }

    public DislikeItem(MiddlewareRoomContext middlewareRoomContext) {
        super(AudiencePanelItemSymbol.DISLIKE);
        this.LJFF = middlewareRoomContext;
        this.LJIIIIZZ = 600;
    }

    @Override // X.AbstractC1588010rJk, X.InterfaceC304160BpL
    public final void onClick(View view) {
        long roomId;
        int i;
        String str;
        Observable<C941030aUE<ChatOptionResponse>> observableChatOption;
        Observable<C941030aUE<ChatOptionResponse>> observableSubscribeOn;
        Observable<C941030aUE<ChatOptionResponse>> observableObserveOn;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Room> room;
        Room value;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.LJII <= this.LJIIIIZZ) {
            ToastUtil.centerToast(R.string.__res_0x7f11902b);
            return;
        }
        this.LJII = jCurrentTimeMillis;
        MiddlewareRoomContext middlewareRoomContext = this.LJFF;
        long messageId = 0;
        if (middlewareRoomContext != null && (room = middlewareRoomContext.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        IBaseLiveMessage iBaseLiveMessage = this.LIZLLL;
        if (iBaseLiveMessage != null) {
            messageId = iBaseLiveMessage.getMessageId();
        }
        if (this.LJI) {
            i = 4;
        } else {
            i = 3;
        }
        ChatLikeApi.LIZ.getClass();
        ChatLikeApi chatLikeApi = (ChatLikeApi) LiveClient.get().getService(ChatLikeApi.class);
        if (chatLikeApi != null && (observableChatOption = chatLikeApi.ChatOption(roomId, messageId, i)) != null && (observableSubscribeOn = observableChatOption.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 822), 368), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 823), 368))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZJ);
        }
        boolean z = !this.LJI;
        this.LJI = z;
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        LJ(str, "main", "default");
    }

    @Override // X.AbstractC1588010rJk, X.InterfaceC304160BpL
    public final void LIZIZ(IBaseLiveMessage message, InterfaceC1588060rJp bridge) {
        PropertyOwner<C2582509xU> propertyOwnerLIZIZ;
        Disposable disposableLIZ;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        super.LIZIZ(message, bridge);
        InterfaceC1587000rI7 interfaceC1587000rI7LIZ = C1578090r3k.LIZ();
        if (interfaceC1587000rI7LIZ != null && (propertyOwnerLIZIZ = interfaceC1587000rI7LIZ.LIZIZ()) != null && (disposableLIZ = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerLIZIZ, new ALambdaS916S0100000_32(this, 824))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.LIZJ);
        }
    }
}
