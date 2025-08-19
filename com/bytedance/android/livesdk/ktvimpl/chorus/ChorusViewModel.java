package com.bytedance.android.livesdk.ktvimpl.chorus;

import X.AbstractC19783912Ly;
import X.C0AY2;
import X.C0C07;
import X.C0C62;
import X.C0PVL;
import X.C0PVZ;
import X.C0PWA;
import X.C0PWE;
import X.C0PWP;
import X.C0PWW;
import X.C12M5;
import X.C1486650ogG;
import X.C1637570sbg;
import X.C268680AYd;
import X.C268710AYg;
import X.C269310AaE;
import X.C269520AaZ;
import X.C269530Aaa;
import X.C269780Aaz;
import X.C289910BHu;
import X.C307620Buv;
import X.C309360Bxj;
import X.C310440BzT;
import X.C650330PWa;
import X.C945080aal;
import X.HandlerC269560Aad;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC649360PSh;
import Y.AConsumerS93S0100000_5;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.karaokestation.model.KtvCommonModel;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.model.ChorusInfo;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.ktvimpl.chorus.api.ChorusApi;
import com.bytedance.android.livesdk.ktvimpl.chorus.api.GetChorusOrderedSongListResponse;
import com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge;
import com.bytedance.android.livesdk.message.model.ChorusMessage;
import com.bytedance.android.livesdk.message.model.ChorusOrderedSongListChangeContent;
import com.bytedance.android.livesdk.message.model.CloseChorusContent;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage;
import com.bytedance.android.livesdk.message.model.MusicActionType;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OpenChorusContent;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChorusViewModel extends ViewModel implements OnMessageListener {
    public final DataCenter a;
    public final MutableLiveData<ChorusInfo> b;
    public final MutableLiveData<Boolean> c;
    public final CompositeDisposable d;
    public final HandlerC269560Aad e;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        super.onCleared();
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLJIIJ.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener(this);
        }
        this.d.dispose();
        QmiHandler.removeMessages2(this.e, 1);
    }

    public final void Yk1() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
            Observable<C12M5<GetChorusOrderedSongListResponse>> chorusOrderedSongList = ((ChorusApi) LiveClient.get().getService(ChorusApi.class)).getChorusOrderedSongList(value.getRoomId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(chorusOrderedSongList.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(77), 33), new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(78), 33)), this.d);
        }
    }

    public ChorusViewModel(DataCenter dataCenter) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new CompositeDisposable();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0Aad
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 1) {
                        this.r.Yk1();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ChorusViewModel_<init>_handler");
        this.e = (HandlerC269560Aad) transmitHandler;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLJIIJ.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.addMessageListener(MessageType.CHORUS_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C0PVZ curState;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl12;
        C0PWW value2;
        MutableLiveData<Boolean> mutableLiveData2;
        Integer value3;
        KtvCoreController value4;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value5;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value6;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ2;
        C310440BzT value7;
        InterfaceC649360PSh value8;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        List<MusicPanel> value9;
        MusicPanel musicPanel;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value10;
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        KtvCoreController value11;
        ChorusOrderedSongListChangeContent chorusOrderedSongListChangeContent;
        InterfaceC1162304Zu interfaceC1162304ZuAl1;
        if (iMessage instanceof ChorusMessage) {
            ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).receiveChorusMessage((IChorusMessageBridge) iMessage);
            ChorusMessage chorusMessage = (ChorusMessage) iMessage;
            int msgType = chorusMessage.getMsgType();
            Object leadSingerIdString = null;
            if (msgType != 1) {
                if (msgType != 2) {
                    if (msgType == 3 && (chorusOrderedSongListChangeContent = chorusMessage.getChorusOrderedSongListChangeContent()) != null) {
                        C307620Buv.f.getClass();
                        C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
                        if (c307620BuvLIZIZ != null && (interfaceC1162304ZuAl1 = c307620BuvLIZIZ.al1()) != null) {
                            List<LinkMicAudienceKtvMessage.ListInfo> musicInfoList = chorusOrderedSongListChangeContent.getMusicInfoList();
                            if (musicInfoList != null) {
                                leadSingerIdString = C0AY2.LIZ(musicInfoList);
                            }
                            interfaceC1162304ZuAl1.setValue(leadSingerIdString);
                            return;
                        }
                        return;
                    }
                    return;
                }
                CloseChorusContent closeChorusContent = chorusMessage.getCloseChorusContent();
                if (closeChorusContent != null) {
                    this.b.setValue(closeChorusContent.getChorusInfo());
                    String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                    currentUserIdStr.toString();
                    KtvContext.L1.getClass();
                    InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1 = C0PWP.LJI().ol1();
                    if (interfaceC1162704ZyOl1 != null) {
                        value8 = interfaceC1162704ZyOl1.getValue();
                    } else {
                        value8 = null;
                    }
                    ChorusInfo chorusInfo = closeChorusContent.getChorusInfo();
                    if (chorusInfo != null) {
                        leadSingerIdString = chorusInfo.getLeadSingerIdString();
                    }
                    if (!Intrinsics.areEqual(leadSingerIdString, currentUserIdStr) && DataCenterMiddlewareExKt.isMiddlewareAnchor(this.a, false)) {
                        InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1 = C0PWP.LJI().nl1();
                        if (interfaceC1162704ZyNl1 != null && (value11 = interfaceC1162704ZyNl1.getValue()) != null) {
                            value11.LJIL();
                        }
                        if (value8 != null) {
                            value8.aQ(C0PVL.LIZJ, "ChorusViewModel");
                        }
                    }
                    if (DataCenterMiddlewareExKt.isMiddlewareAnchor(this.a, false)) {
                        C307620Buv.f.getClass();
                        C307620Buv c307620BuvLIZIZ2 = C269530Aaa.LIZIZ();
                        if (c307620BuvLIZIZ2 != null && (interfaceC1162704ZyAl1 = c307620BuvLIZIZ2.al1()) != null && (value9 = interfaceC1162704ZyAl1.getValue()) != null && (musicPanel = (MusicPanel) CollectionsKt___CollectionsKt.getOrNull(value9, 0)) != null && Intrinsics.areEqual(musicPanel.getTopUserIdString(), currentUserIdStr) && (interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ()) != null && (room2 = interfaceC1591810rPsLJIIJ2.getRoom()) != null && (value10 = room2.getValue()) != null) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            KtvCommonModel ktvCommonModel = C268710AYg.LIZ;
                            long id = value10.getId();
                            long id2 = value10.getId();
                            long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
                            OrderInfo orderInfoLJJ = musicPanel.getMusic().LJJ();
                            if (orderInfoLJJ == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
                                idString = "";
                            }
                            Disposable disposableLJIIIZ = ktvCommonModel.LJIIIZ(jCurrentTimeMillis, id, id2, jLJIILIIL, idString, true, musicPanel.getMusic().LJJIIJZLJL(), KtvUtilsKt.LJIIIIZZ(musicPanel), new ALambdaS889S0100000_5(musicPanel, 144), new ALambdaS889S0100000_5(musicPanel, 145));
                            if (disposableLJIIIZ != null) {
                                RxUtilKt.LIZIZ(disposableLJIIIZ, this.d);
                            }
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onMessage  close chorus reason ");
                    sb.append(closeChorusContent.getCloseReason());
                    C269310AaE.LIZ("ChorusViewModel", StringBuilderCache.release(sb));
                }
                if (!DataCenterMiddlewareExKt.isMiddlewareAnchor(this.a, false)) {
                    C269520AaZ.LJ();
                }
                this.c.setValue(Boolean.FALSE);
                C0C62 c0c62LJFF = C309360Bxj.LJFF();
                if (c0c62LJFF == null || (interfaceC1702406epLJIJ2 = c0c62LJFF.LJIJ()) == null || (value7 = interfaceC1702406epLJIJ2.getValue()) == null) {
                    return;
                }
                value7.cl1(23);
                return;
            }
            OpenChorusContent openChorusContent = chorusMessage.getOpenChorusContent();
            if (openChorusContent != null) {
                this.b.setValue(openChorusContent.getChorusInfo());
                C269520AaZ.LIZ.LIZIZ = openChorusContent.getChorusInfo();
                String currentUserIdStr2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                currentUserIdStr2.toString();
                C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
                if (c0c62LJFF2 != null && (interfaceC1702406epLJIJ = c0c62LJFF2.LJIJ()) != null && (value6 = interfaceC1702406epLJIJ.getValue()) != null) {
                    value6.Zk1(23);
                }
                if (DataCenterMiddlewareExKt.isMiddlewareAnchor(this.a, false)) {
                    KtvContext.L1.getClass();
                    InterfaceC649360PSh value12 = C0PWP.LJI().ol1().getValue();
                    if (value12 != null) {
                        curState = value12.getCurState();
                    } else {
                        curState = null;
                    }
                    C650330PWa.n.getClass();
                    C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
                    if (c650330PWaLIZ != null) {
                        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1 = c650330PWaLIZ.dl1();
                        if (interfaceC1162704ZyDl1 != null && (value3 = interfaceC1162704ZyDl1.getValue()) != null && value3.intValue() == 1) {
                            if ((curState instanceof C0PWA) || (curState instanceof C0PWE)) {
                                ChorusInfo chorusInfo2 = openChorusContent.getChorusInfo();
                                if (chorusInfo2 != null) {
                                    leadSingerIdString = chorusInfo2.getLeadSingerIdString();
                                }
                                if (Intrinsics.areEqual(leadSingerIdString, currentUserIdStr2)) {
                                    MusicPanel musicPanelLIZIZ = curState.LIZIZ();
                                    if (musicPanelLIZIZ != null && (interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ()) != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value5 = room.getValue()) != null) {
                                        Observable<AbstractC19783912Ly> observablePausePlayMusic = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).pausePlayMusic(musicPanelLIZIZ.getMusic().LJIILIIL(), MusicActionType.PAUSE.ordinal(), value5.getRoomId(), musicPanelLIZIZ.getMusic().LJJIIJZLJL(), KtExtFunsKt.parseLong(musicPanelLIZIZ.getMusic().LJJIFFI()), musicPanelLIZIZ.getMusic().LJJIFFI());
                                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                                        RxUtilKt.LIZIZ(observablePausePlayMusic.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(79), 33), new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(80), 33)), this.d);
                                    }
                                } else {
                                    InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl12 = C0PWP.LJI().nl1();
                                    if (interfaceC1162704ZyNl12 != null && (value4 = interfaceC1162704ZyNl12.getValue()) != null) {
                                        value4.LJIL();
                                    }
                                }
                            }
                        } else {
                            InterfaceC1162704Zy<C269780Aaz> interfaceC1162704ZyCl1 = c650330PWaLIZ.cl1();
                            if (interfaceC1162704ZyCl1 != null) {
                                interfaceC1162704ZyCl1.setValue(new C269780Aaz(1, Boolean.FALSE, "pk_chorus", null, Boolean.TRUE, null, 3, null, 168));
                            }
                        }
                    }
                    C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
                    if (c650330PWaLIZ2 != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ2.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.n) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                        C650330PWa c650330PWaLIZ3 = C268680AYd.LIZ();
                        if (c650330PWaLIZ3 != null && (interfaceC1162704ZyEl12 = c650330PWaLIZ3.el1()) != null && (value2 = interfaceC1162704ZyEl12.getValue()) != null && (mutableLiveData2 = value2.n) != null) {
                            mutableLiveData2.setValue(Boolean.FALSE);
                        }
                        PluginProperty<Boolean> pluginProperty = C0C07.LJJIZ;
                        Boolean bool = Boolean.FALSE;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, bool);
                    }
                } else {
                    C269520AaZ.LIZLLL();
                }
                Message messageObtainMessage = obtainMessage(1);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                sendMessageDelayed(messageObtainMessage, 400L);
            }
            this.c.setValue(Boolean.TRUE);
            C269310AaE.LIZ("ChorusViewModel", "onMessage  open chorus");
        }
    }
}
