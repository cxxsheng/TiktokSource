package com.bytedance.android.livesdk.interactivity.publicscreen.panel.item;

import X.AbstractC1588010rJk;
import X.C1578090r3k;
import X.C1587860rJV;
import X.C2582509xU;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1585630rFu;
import X.InterfaceC1587000rI7;
import X.InterfaceC1588040rJn;
import X.InterfaceC1588060rJp;
import X.InterfaceC1588610rKi;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.RunnableC1588190rK2;
import Y.AConsumerS119S0100000_32;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenContext;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.MiddlewareChatChannelUtilsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AudiencePanelItemSymbol;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.ChatLikeLinkedHashMap;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.api.ChatLikeApi;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.model.ChatOptionResponse;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.view.PSGradientTextView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LikeItem extends AbstractC1588010rJk {
    public final MiddlewareRoomContext LJFF;
    public final long LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public final int LJIIJJI;
    public final long LJIIL;
    public LinearLayout LJIILIIL;
    public LinearLayout LJIILJJIL;
    public PSGradientTextView LJIILL;
    public TextView LJIILLIIL;
    public final ChatLikeLinkedHashMap LJIIZILJ;
    public final RunnableC1588190rK2 LJIJ;

    @Override // X.AbstractC1588010rJk
    public final int LIZJ() {
        return R.layout.__res_0x7f0d37da;
    }

    @Override // X.AbstractC1588010rJk, X.InterfaceC304160BpL
    public final void onDestroyView() {
        super.onDestroyView();
        MainThreadPostUtils.LIZLLL(this.LJIJ);
    }

    @Override // X.InterfaceC304160BpL
    public final boolean canShow() {
        InterfaceC1588040rJn interfaceC1588040rJn;
        IBaseLiveMessage iBaseLiveMessage = this.LIZLLL;
        if (iBaseLiveMessage instanceof InterfaceC1588040rJn) {
            interfaceC1588040rJn = (InterfaceC1588040rJn) iBaseLiveMessage;
        } else {
            interfaceC1588040rJn = null;
        }
        boolean z = false;
        if (interfaceC1588040rJn != null && interfaceC1588040rJn.isSecretChat()) {
            z = true;
        }
        return !z;
    }

    @Override // X.AbstractC1588010rJk
    public final void LJFF(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        PSGradientTextView pSGradientTextView = this.LJIILL;
        if (pSGradientTextView != null) {
            pSGradientTextView.setText(name);
        }
        TextView textView = this.LJIILLIIL;
        if (textView != null) {
            textView.setText(name);
        }
    }

    public final void LJI(boolean z) {
        if (z) {
            LinearLayout linearLayout = this.LJIILIIL;
            if (linearLayout != null) {
                UtilityKotlinExtentionsKt.LJIL(linearLayout);
            }
            LinearLayout linearLayout2 = this.LJIILJJIL;
            if (linearLayout2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(linearLayout2);
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = this.LJIILJJIL;
        if (linearLayout3 != null) {
            UtilityKotlinExtentionsKt.LJIL(linearLayout3);
        }
        LinearLayout linearLayout4 = this.LJIILIIL;
        if (linearLayout4 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(linearLayout4);
    }

    public final void LJIIIIZZ(Long l) {
        PublicScreenContext publicScreenContext;
        InterfaceC1702406ep<InterfaceC1588610rKi> interfaceC1702406epPz0;
        InterfaceC1588610rKi value;
        InterfaceC1585630rFu interfaceC1585630rFuLJI = C1578090r3k.LJI();
        if ((interfaceC1585630rFuLJI instanceof PublicScreenContext) && (publicScreenContext = (PublicScreenContext) interfaceC1585630rFuLJI) != null && (interfaceC1702406epPz0 = publicScreenContext.Pz0()) != null && (value = interfaceC1702406epPz0.getValue()) != null) {
            value.LJII(new ALambdaS505S0200000_32(l, this, 219), new ALambdaS916S0100000_32(this, 827));
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0rK2] */
    public LikeItem(MiddlewareRoomContext middlewareRoomContext) {
        InterfaceC1585630rFu value;
        PublicScreenContext publicScreenContext;
        InterfaceC1702306eo<ChatLikeLinkedHashMap> interfaceC1702306eoBl1;
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epQf;
        super(AudiencePanelItemSymbol.LIKE);
        this.LJFF = middlewareRoomContext;
        C1587860rJV c1587860rJV = C1587860rJV.LIZ;
        this.LJI = c1587860rJV.getValue().LJ();
        this.LJIIIIZZ = true;
        this.LJIIJJI = 600;
        this.LJIIL = c1587860rJV.getValue().LIZIZ();
        InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
        ChatLikeLinkedHashMap value2 = null;
        if (interfaceC1583400rCJLJ != null && (interfaceC1702406epQf = interfaceC1583400rCJLJ.Qf()) != null) {
            value = interfaceC1702406epQf.getValue();
        } else {
            value = null;
        }
        if ((value instanceof PublicScreenContext) && (publicScreenContext = (PublicScreenContext) value) != null && (interfaceC1702306eoBl1 = publicScreenContext.bl1()) != null) {
            value2 = interfaceC1702306eoBl1.getValue();
        }
        this.LJIIZILJ = value2;
        this.LJIJ = new Runnable() { // from class: X.0rK2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1588060rJp interfaceC1588060rJp = this.a.LJ;
                if (interfaceC1588060rJp != null) {
                    interfaceC1588060rJp.dismissDialog(false);
                }
            }
        };
    }

    public final void LJII(long j) {
        this.LJIIIZ = j;
        if (j > 0 && (LIZLLL() || this.LJIIIZ >= this.LJI)) {
            LJFF(String.valueOf(this.LJIIIZ));
            return;
        }
        if (this.LJII) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 24050);
            sb.append(this.LIZ.getOutsideName().get(0));
            LJFF(StringBuilderCache.release(sb));
            return;
        }
        LJFF(this.LIZ.getOutsideName().get(0));
    }

    @Override // X.AbstractC1588010rJk, X.InterfaceC304160BpL
    public final void onClick(View view) {
        long roomId;
        int i;
        long j;
        String str;
        Observable<C941030aUE<ChatOptionResponse>> observableChatOption;
        Observable<C941030aUE<ChatOptionResponse>> observableSubscribeOn;
        Observable<C941030aUE<ChatOptionResponse>> observableObserveOn;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (!this.LJIIIIZZ) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.LJIIJ <= this.LJIIJJI) {
            ToastUtil.centerToast(R.string.__res_0x7f11902b);
            return;
        }
        this.LJIIJ = jCurrentTimeMillis;
        MainThreadPostUtils.LIZLLL(this.LJIJ);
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
        if (this.LJII) {
            i = 2;
        } else {
            i = 1;
        }
        ChatLikeApi.LIZ.getClass();
        ChatLikeApi chatLikeApi = (ChatLikeApi) LiveClient.get().getService(ChatLikeApi.class);
        if (chatLikeApi != null && (observableChatOption = chatLikeApi.ChatOption(roomId, messageId, i)) != null && (observableSubscribeOn = observableChatOption.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(this, messageId, 34), 369), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 825), 369))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZJ);
        }
        boolean z = this.LJII;
        long j2 = this.LJIIIZ;
        if (z) {
            j = j2 - 1;
        } else {
            j = j2 + 1;
        }
        this.LJIIIZ = j;
        boolean z2 = !z;
        this.LJII = z2;
        if (z2) {
            str = "on";
        } else {
            str = "off";
        }
        LJ(str, "main", String.valueOf(j));
        LJII(this.LJIIIZ);
        LJI(this.LJII);
        this.LJIIIIZZ = false;
        MainThreadPostUtils.LIZJ(this.LJIJ, this.LJIIL);
    }

    @Override // X.AbstractC1588010rJk, X.InterfaceC304160BpL
    public final void LIZIZ(IBaseLiveMessage message, InterfaceC1588060rJp bridge) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        PSGradientTextView pSGradientTextView;
        PropertyOwner<C2582509xU> propertyOwnerLIZIZ;
        Disposable disposableLIZ;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        super.LIZIZ(message, bridge);
        View view = this.LIZIZ;
        TextView textView = null;
        if (view != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.or4);
        } else {
            linearLayout = null;
        }
        this.LJIILIIL = linearLayout;
        View view2 = this.LIZIZ;
        if (view2 != null) {
            linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._3tt_res_0x7f0ac17d);
        } else {
            linearLayout2 = null;
        }
        this.LJIILJJIL = linearLayout2;
        View view3 = this.LIZIZ;
        if (view3 != null) {
            pSGradientTextView = (PSGradientTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.l_d);
        } else {
            pSGradientTextView = null;
        }
        this.LJIILL = pSGradientTextView;
        View view4 = this.LIZIZ;
        if (view4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.l_f);
        }
        this.LJIILLIIL = textView;
        LJI(this.LJII);
        LJII(this.LJIIIZ);
        InterfaceC1587000rI7 interfaceC1587000rI7LIZ = C1578090r3k.LIZ();
        if (interfaceC1587000rI7LIZ != null && (propertyOwnerLIZIZ = interfaceC1587000rI7LIZ.LIZIZ()) != null && (disposableLIZ = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerLIZIZ, new ALambdaS916S0100000_32(this, 826))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.LIZJ);
        }
    }
}
