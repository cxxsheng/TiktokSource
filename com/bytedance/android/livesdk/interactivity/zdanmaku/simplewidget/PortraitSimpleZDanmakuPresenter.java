package com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget;

import X.C1408690meW;
import X.C1577360r2Z;
import X.C1577500r2n;
import X.C1577510r2o;
import X.C1586540rHN;
import X.C1586890rHw;
import X.C1589500rM9;
import X.C1621630sBy;
import X.C19786112Mu;
import X.C637200OsF;
import X.InterfaceC1589520rMB;
import X.InterfaceC1594020rTR;
import X.InterfaceC1598220raD;
import X.InterfaceC1599000rbT;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.text.SpannableString;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.barrage.utils.shoot.SimpleCommonTextDanmakuShooter;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.api.HistoryMsgApi;
import com.bytedance.android.livesdk.message.model.ChatMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PortraitSimpleZDanmakuPresenter extends WidgetPresenter<InterfaceC1598220raD> implements OnMessageListener {
    public final SimpleCommonTextDanmakuShooter c = new SimpleCommonTextDanmakuShooter(new InterfaceC1599000rbT<InterfaceC1594020rTR>() { // from class: X.0raE
        @Override // X.InterfaceC1599000rbT
        public final boolean LIZ() {
            return true;
        }

        @Override // X.InterfaceC1599000rbT
        public final void LIZIZ(InterfaceC1594020rTR danmaku) {
            Intrinsics.checkNotNullParameter(danmaku, "danmaku");
            InterfaceC1598220raD interfaceC1598220raD = (InterfaceC1598220raD) this.LIZ.getViewInterface();
            if (interfaceC1598220raD != null) {
                interfaceC1598220raD.LJLI(danmaku, false);
            }
        }
    });
    public Disposable d;
    public int e;
    public Disposable f;

    public final void LJJJJLI() {
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = null;
    }

    public final boolean LJJJJZ() {
        int i = this.e;
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        return false;
    }

    public final void LJJJLZIJ() {
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener("WebcastChatMessage", this);
        }
        this.c.LIZLLL();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
        LJJJJLI();
        LJJJJLL(0);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        this.c.LIZLLL();
        this.c.getClass();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
        LJJJJLI();
        LJJJJLL(0);
        super.detachView();
    }

    public final void LJJJLL() {
        InterfaceC1598220raD interfaceC1598220raD;
        LJJJJLL(0);
        Boolean value = C1408690meW.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue() && (interfaceC1598220raD = (InterfaceC1598220raD) getViewInterface()) != null && interfaceC1598220raD.isEnablePreviewDanmaku()) {
            LJJJLIIL();
        }
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener("WebcastChatMessage", this);
        }
    }

    public final void LJJJLIIL() {
        HistoryMsgApi historyMsgApi;
        long id;
        Room room;
        LJJJJLL(1);
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        if (new SSettingKey<Boolean>() { // from class: X.0Ops
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            C637200OsF.LIZJ("request use bytelink");
            historyMsgApi = (HistoryMsgApi) C19786112Mu.LIZIZ().LIZ(HistoryMsgApi.class);
        } else {
            C637200OsF.LIZJ("request use http");
            historyMsgApi = (HistoryMsgApi) LiveClient.get().getService(HistoryMsgApi.class);
        }
        InterfaceC1598220raD interfaceC1598220raD = (InterfaceC1598220raD) getViewInterface();
        if (interfaceC1598220raD != null && (room = interfaceC1598220raD.getRoom()) != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        this.d = historyMsgApi.getHistoryMsg(1L, id, "preview").subscribeOn(Schedulers.io()).observeOn(Schedulers.computation()).map(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(this, 911), 44)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 912), 409), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 913), 409));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1598220raD interfaceC1598220raD) {
        super.attachView((PortraitSimpleZDanmakuPresenter) interfaceC1598220raD);
        this.c.getClass();
    }

    public final void LJJJJLL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("change history danmaku state, oldState: ");
        sb.append(this.e);
        sb.append(", newState: ");
        sb.append(i);
        C637200OsF.LIZJ(StringBuilderCache.release(sb));
        this.e = i;
    }

    public final void LJJJJZI(InterfaceC1594020rTR interfaceC1594020rTR) {
        int scalingRate;
        if (interfaceC1594020rTR == null) {
            return;
        }
        if (interfaceC1594020rTR instanceof C1577360r2Z) {
            final IDanmakuRichTextMessage iDanmakuRichTextMessage = (IDanmakuRichTextMessage) interfaceC1594020rTR;
            InterfaceC1598220raD interfaceC1598220raD = (InterfaceC1598220raD) getViewInterface();
            if (interfaceC1598220raD != null) {
                int i = (int) interfaceC1598220raD.dz0().LJIIIIZZ;
                C1586890rHw c1586890rHwLIZ = C1586540rHN.LIZ(iDanmakuRichTextMessage, i);
                int i2 = (int) interfaceC1598220raD.dz0().LIZLLL;
                for (RenderPiece renderPiece : c1586890rHwLIZ.LIZ) {
                    ITextPieceImage imageValue = renderPiece.getImageValue();
                    if (imageValue != null && imageValue.getScalingRate() != 0.0f) {
                        float f = i;
                        if (((int) (imageValue.getScalingRate() * f)) > i2 - C1621630sBy.LIZJ(4.0f)) {
                            scalingRate = i2 - C1621630sBy.LIZJ(4.0f);
                        } else {
                            scalingRate = (int) (f * imageValue.getScalingRate());
                        }
                        if (imageValue.getWidth() != 0 && imageValue.getHeight() != 0) {
                            imageValue.setWidth((int) ((imageValue.getWidth() / imageValue.getHeight()) * scalingRate));
                            imageValue.setHeight(scalingRate);
                        } else {
                            imageValue.setScaleType(ITextPieceImage.ScaleType.FIT_Y);
                            imageValue.setHeight(scalingRate);
                        }
                        if (iDanmakuRichTextMessage instanceof C1577510r2o) {
                            C1577510r2o c1577510r2o = (C1577510r2o) iDanmakuRichTextMessage;
                            if (c1577510r2o.getDefaultContent().length() > 0) {
                                imageValue.setEnableTextWhenFailed(true);
                                renderPiece.setText(c1577510r2o.getDefaultContent());
                            }
                        }
                    }
                }
                C1589500rM9.LIZJ(c1586890rHwLIZ, new InterfaceC1589520rMB() { // from class: X.0raA
                    @Override // X.InterfaceC1589520rMB
                    public final void LIZ(IImageModel model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                    }

                    @Override // X.InterfaceC1589520rMB
                    public final void LIZIZ(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    }

                    @Override // X.InterfaceC1589520rMB
                    public final void LIZLLL(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        iDanmakuRichTextMessage.setRenderSpan(rendResult.LIZ);
                        IDanmakuRichTextMessage iDanmakuRichTextMessage2 = iDanmakuRichTextMessage;
                        if (iDanmakuRichTextMessage2 instanceof InterfaceC1594020rTR) {
                            this.c.LIZ(iDanmakuRichTextMessage2);
                        }
                    }

                    @Override // X.InterfaceC1589520rMB
                    public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                        Intrinsics.checkNotNullParameter(spannable, "spannable");
                        Intrinsics.checkNotNullParameter(info, "info");
                        iDanmakuRichTextMessage.setRenderSpan(spannable);
                        IDanmakuRichTextMessage iDanmakuRichTextMessage2 = iDanmakuRichTextMessage;
                        if (iDanmakuRichTextMessage2 instanceof InterfaceC1594020rTR) {
                            this.c.LIZ(iDanmakuRichTextMessage2);
                        }
                    }
                }, null, true, 16);
                return;
            }
            return;
        }
        this.c.LIZ(interfaceC1594020rTR);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IBaseLiveMessage iBaseLiveMessage;
        ChatMessage chatMessage;
        PublicAreaCommon orInitPublicAreaCommon;
        ICommonChatMessage iCommonChatMessage;
        if ((iMessage instanceof IBaseLiveMessage) && (iBaseLiveMessage = (IBaseLiveMessage) iMessage) != null && Intrinsics.areEqual(iBaseLiveMessage.getMessageMethod(), "WebcastChatMessage")) {
            C637200OsF.LIZJ("receive chat message");
            InterfaceC1598220raD interfaceC1598220raD = (InterfaceC1598220raD) getViewInterface();
            if (interfaceC1598220raD != null && interfaceC1598220raD.isEnablePreviewDanmaku()) {
                if ((iBaseLiveMessage instanceof ChatMessage) && (chatMessage = (ChatMessage) iBaseLiveMessage) != null && (orInitPublicAreaCommon = chatMessage.getOrInitPublicAreaCommon()) != null && orInitPublicAreaCommon.showInDanmaku) {
                    if (LJJJJZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("history danmaku is running, current history is ");
                        sb.append(this.e);
                        C637200OsF.LIZJ(StringBuilderCache.release(sb));
                        return;
                    }
                    InterfaceC1598220raD interfaceC1598220raD2 = (InterfaceC1598220raD) getViewInterface();
                    if (interfaceC1598220raD2 != null) {
                        interfaceC1598220raD2.r31();
                    }
                    if ((iBaseLiveMessage instanceof ICommonChatMessage) && (iCommonChatMessage = (ICommonChatMessage) iBaseLiveMessage) != null) {
                        iCommonChatMessage.setDanmakuReceiveTime(System.currentTimeMillis());
                    }
                    InterfaceC1594020rTR.LLLII.getClass();
                    LJJJJZI(C1577500r2n.LIZ((IBaseLiveMessage) iMessage));
                    return;
                }
                C637200OsF.LIZJ("message isn't danmaku");
                return;
            }
            C637200OsF.LIZJ("room auth is false or danmaku is off");
        }
    }
}
