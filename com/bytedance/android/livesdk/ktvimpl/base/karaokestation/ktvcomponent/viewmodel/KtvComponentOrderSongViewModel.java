package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel;

import X.AbstractC1443570nYm;
import X.C04YE;
import X.C07ED;
import X.C0AT3;
import X.C0AT4;
import X.C0AT8;
import X.C0AYV;
import X.C0C7H;
import X.C0CDU;
import X.C0PCZ;
import X.C0PR6;
import X.C0PS0;
import X.C0PWP;
import X.C0PWW;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C2562509uG;
import X.C2565909uo;
import X.C268680AYd;
import X.C268710AYg;
import X.C269520AaZ;
import X.C269790Ab0;
import X.C270100AbV;
import X.C270130AbY;
import X.C270210Abg;
import X.C270390Aby;
import X.C270860Acj;
import X.C271160AdD;
import X.C271170AdE;
import X.C271180AdF;
import X.C282380AvJ;
import X.C298690BgW;
import X.C309490Bxw;
import X.C310600Bzj;
import X.C648300POf;
import X.C648350POk;
import X.C648360POl;
import X.C648850PQi;
import X.C650330PWa;
import X.C652340PbZ;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC1698806eF;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC270250Abk;
import X.InterfaceC271150AdC;
import X.InterfaceC271390Ada;
import X.InterfaceC314510CEk;
import X.InterfaceC649050PRc;
import X.InterfaceC655600Pgp;
import Y.AConsumerS102S0100000_15;
import Y.AConsumerS271S0200000_5;
import Y.AConsumerS93S0100000_5;
import Y.AObjectS145S0100000_5;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.os.Handler;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.karaokestation.model.KtvCommonModel;
import com.bytedance.android.live.ktv.common.model.api.WantSingSongListItem;
import com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.model.KtvComponentModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.api.KtvComponentApi;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvChorusActionMessage;
import com.bytedance.android.livesdk.message.model.KtvChorusPermissionMessage;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.message.model.PermissionType;
import com.bytedance.android.livesdk.message.model.RTChorusOperateType;
import com.bytedance.android.livesdk.message.model.RealTimeChorusInfo;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS10S2101000_5;
import kotlin.jvm.internal.ALambdaS228S0300000_5;
import kotlin.jvm.internal.ALambdaS36S0210000_5;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS4S0100200_5;
import kotlin.jvm.internal.ALambdaS6S2301000_43;
import kotlin.jvm.internal.ALambdaS76S0110000_5;
import kotlin.jvm.internal.ALambdaS7S0300100_5;
import kotlin.jvm.internal.ALambdaS836S0100000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes51.dex */
public final class KtvComponentOrderSongViewModel extends BaseOrderSongViewModel {
    public static final /* synthetic */ int g1 = 0;
    public final AObjectS145S0100000_5 H0;
    public final AObjectS145S0100000_5 L0;
    public MusicPanel P;
    public final AObjectS145S0100000_5 P0;
    public boolean Q;
    public final C270130AbY R;
    public final HashMap<Long, Long> S;
    public boolean T;
    public final C0AT4 U;
    public final C0AT4 V;
    public final AObjectS145S0100000_5 V0;
    public final C0AT8 W;

    /* renamed from: X, reason: collision with root package name */
    public final C0AT3 f6689X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f6690Y;
    public final Lazy Z;
    public final AObjectS145S0100000_5 b1;

    @Override // X.InterfaceC655010Pfs
    public final ModeType n41() {
        if (C310600Bzj.LIZJ()) {
            return ModeType.VIDEO_CHORUS;
        }
        return ModeType.KTV_COMPONENT;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void onDialogDismiss() {
        Handler handlerLIZIZ = GlobalHandler.LIZIZ();
        if (handlerLIZIZ != null) {
            handlerLIZIZ.postDelayed(new Runnable() { // from class: X.0Aba
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iIntValue;
                    InterfaceC1162204Zt<Integer> interfaceC1162204ZtHl1;
                    InterfaceC1162204Zt<Integer> interfaceC1162204ZtHl12;
                    C650330PWa.n.getClass();
                    C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
                    if (c650330PWaLIZ != null && (interfaceC1162204ZtHl12 = c650330PWaLIZ.hl1()) != null) {
                        iIntValue = interfaceC1162204ZtHl12.getValue().intValue();
                    } else {
                        iIntValue = 0;
                    }
                    int iLIZIZ = C270180Abd.LIZIZ(iIntValue, 2);
                    C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
                    if (c650330PWaLIZ2 != null && (interfaceC1162204ZtHl1 = c650330PWaLIZ2.hl1()) != null) {
                        interfaceC1162204ZtHl1.setValue(Integer.valueOf(iLIZIZ));
                    }
                }
            }, 200L);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel
    public final int al1() {
        if (C310600Bzj.LIZJ()) {
            if (isAnchor()) {
                Integer value = new SSettingKey<Integer>() { // from class: X.04Ui
                }.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value.intValue();
            }
            Integer value2 = new SSettingKey<Integer>() { // from class: X.04Uq
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            return value2.intValue();
        }
        return super.al1();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean kn() {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            int r1 = r0.getCurrentScene()
            r0 = 5
            if (r1 == r0) goto L59
            r0 = 12
            if (r1 == r0) goto L50
            r0 = 16
            if (r1 == r0) goto L29
            r0 = 8
            if (r1 == r0) goto L50
            r0 = 9
            if (r1 == r0) goto L59
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.booleanValue()
            return r0
        L29:
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            if (r0 == 0) goto L4d
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L4d
            boolean r1 = r0.isLiveTypeAudio()
            r0 = 1
            if (r1 != r0) goto L4d
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = X.C0C07.LLFII
        L46:
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L21
        L4d:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = X.C0C07.LLJJ
            goto L46
        L50:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = X.C0C07.LLJJ
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L21
        L59:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = X.C0C07.LLFII
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel.kn():boolean");
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        NextLiveData<Long> nextLiveData;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl12;
        C0PWW value2;
        NextLiveData<Long> nextLiveData2;
        super.onCleared();
        this.U.LIZLLL.removeObserver(this.L0);
        this.V.LIZLLL.removeObserver(this.P0);
        this.f6689X.LIZJ.removeObserver(this.V0);
        this.W.LJFF.removeObserver(this.b1);
        this.r.removeObserver((Observer) this.f6690Y.getValue());
        C0C7H.LJIIJ().LJIIIZ((InterfaceC1698806eF) this.Z.getValue());
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl12 = c650330PWaLIZ.el1()) != null && (value2 = interfaceC1162704ZyEl12.getValue()) != null && (nextLiveData2 = value2.b) != null) {
            nextLiveData2.removeObserver(this.H0);
        }
        C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
        if (c650330PWaLIZ2 != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ2.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (nextLiveData = value.c) != null) {
            nextLiveData.removeObserver(this.H0);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void initData() {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        NextLiveData<Long> nextLiveData;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl12;
        C0PWW value2;
        NextLiveData<Long> nextLiveData2;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        Observable<AbstractC1443570nYm<Boolean>> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl13;
        C0PWW value3;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe2;
        IWRDSMessageManager iWRDSMessageManager;
        IWRDSMessageManager iWRDSMessageManager2;
        super.initData();
        if (C310600Bzj.LIZJ()) {
            IMessageManager iMessageManagerFl1 = fl1();
            if (iMessageManagerFl1 != null) {
                iMessageManagerFl1.addMessageListener(MessageType.KTV_CHORUS_ACTION_MESSAGE.getIntType(), this);
            }
            IMessageManager iMessageManagerFl12 = fl1();
            if ((iMessageManagerFl12 instanceof IWRDSMessageManager) && (iWRDSMessageManager2 = (IWRDSMessageManager) iMessageManagerFl12) != null) {
                iWRDSMessageManager2.addWRDSMessageListener(MessageType.KTV_CHORUS_ACTION_MESSAGE.getIntType(), this);
            }
            IMessageManager iMessageManagerFl13 = fl1();
            if (iMessageManagerFl13 != null) {
                iMessageManagerFl13.addMessageListener(MessageType.KTV_CHORUS_PERMISSION_MESSAGE.getIntType(), this);
            }
            IMessageManager iMessageManagerFl14 = fl1();
            if ((iMessageManagerFl14 instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManagerFl14) != null) {
                iWRDSMessageManager.addWRDSMessageListener(MessageType.KTV_CHORUS_PERMISSION_MESSAGE.getIntType(), this);
            }
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl13 = c650330PWaLIZ.el1()) != null && (value3 = interfaceC1162704ZyEl13.getValue()) != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) value3.r.LIZ(value3, C0PWW.f1950t[1])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 135), 29))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.B);
        }
        C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
        if (c650330PWaLIZ2 != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ2.jl1()) != null && (observableOnValueChanged = interfaceC1162704ZyJl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 136), 29))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.B);
        }
        C0C7H.LJIIJ().LJI((InterfaceC1698806eF) this.Z.getValue());
        this.U.LIZLLL.observeForever(this.L0);
        this.V.LIZLLL.observeForever(this.P0);
        this.f6689X.LIZJ.observeForever(this.V0);
        this.W.LJFF.observeForever(this.b1);
        this.r.observeForever((Observer) this.f6690Y.getValue());
        C650330PWa c650330PWaLIZ3 = C268680AYd.LIZ();
        if (c650330PWaLIZ3 != null && (interfaceC1162704ZyEl12 = c650330PWaLIZ3.el1()) != null && (value2 = interfaceC1162704ZyEl12.getValue()) != null && (nextLiveData2 = value2.b) != null) {
            nextLiveData2.observeForever(this.H0);
        }
        C650330PWa c650330PWaLIZ4 = C268680AYd.LIZ();
        if (c650330PWaLIZ4 != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ4.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (nextLiveData = value.c) != null) {
            nextLiveData.observeForever(this.H0);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel
    public final boolean kl1(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        if (C310600Bzj.LIZJ()) {
            return true;
        }
        return super.kl1(musicPanel);
    }

    public static void sl1(boolean z) {
        KtvContext.L1.getClass();
        InterfaceC649050PRc value = C0PWP.LJI().tl1().getValue();
        if (value instanceof C0PR6) {
            if (z) {
                ((C0PR6) value).LIZLLL = "re_open";
            } else {
                ((C0PR6) value).LIZLLL = "new_open";
            }
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void Px0(boolean z) {
        C0AT3 c0at3 = this.f6689X;
        if (c0at3.LIZ) {
            return;
        }
        c0at3.LIZ = true;
        if (!z) {
            c0at3.LIZIZ = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long id = C309490Bxw.LIZJ().getId();
        KtvComponentModel ktvComponentModel = C0AYV.LIZ;
        C0AT3 c0at32 = this.f6689X;
        Disposable disposableLJFF = ktvComponentModel.LJFF(jCurrentTimeMillis, id, c0at32.LIZLLL, c0at32.LIZIZ, new ALambdaS76S0110000_5(this, z, 1), new ALambdaS889S0100000_5(this, 137));
        if (disposableLJFF != null) {
            RxUtilKt.LIZIZ(disposableLJFF, this.B);
        }
    }

    public static void rl1(String str) {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onJoinChorusAgain, result: ");
        sb.append(str);
        ALogger.i("BaseOrderSongViewModel", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("sub_type", "chorus");
            jsonObject.addProperty("chorus_id", str);
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
                interfaceC314510CEkDynamicService.X3("realtime_chorus", jsonObject, "onJoinChorusAgain", false);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void eu(int[] tmpArray) {
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtHl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtHl12;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(tmpArray, "tmpArray");
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c650330PWaLIZ.l.LIZ(c650330PWaLIZ, C650330PWa.o[10])) != null) {
            interfaceC1162304Zu.setValue(Integer.valueOf(tmpArray[1]));
        }
        C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
        if (c650330PWaLIZ2 != null && (interfaceC1162204ZtHl12 = c650330PWaLIZ2.hl1()) != null) {
            iIntValue = interfaceC1162204ZtHl12.getValue().intValue();
        } else {
            iIntValue = 0;
        }
        int i = iIntValue | 2;
        C650330PWa c650330PWaLIZ3 = C268680AYd.LIZ();
        if (c650330PWaLIZ3 != null && (interfaceC1162204ZtHl1 = c650330PWaLIZ3.hl1()) != null) {
            interfaceC1162204ZtHl1.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void Gc0(KtvMusic ktvMusic) {
        String currentUserIdStr;
        InteractiveSongUserInfo interactiveSongUserInfo;
        String idString;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        if (ktvMusic == null) {
            return;
        }
        long jLJIILIIL = ktvMusic.LJIILIIL();
        MusicPanel musicPanel = new MusicPanel(ktvMusic, 0, null, false, null, null, null, 536870910);
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        String str = "";
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        if (ktvMusic.LJJIJ(currentUserIdStr)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long roomId = C309490Bxw.LIZJ().getRoomId();
            KtvCommonModel ktvCommonModel = C268710AYg.LIZ;
            OrderInfo orderInfoLJJ = musicPanel.getMusic().LJJ();
            if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null && (idString = interactiveSongUserInfo.getIdString()) != null) {
                str = idString;
            }
            ktvCommonModel.LJIIIZ(jCurrentTimeMillis, roomId, roomId, jLJIILIIL, str, false, musicPanel.getMusic().LJJIIJZLJL(), KtvUtilsKt.LJIIIIZZ(musicPanel), new ALambdaS478S0200000_5(this, ktvMusic, 24), AFLambdaS357S0000000_5.get$arr$(75));
            return;
        }
        C271160AdD c271160AdD = C298690BgW.f;
        ALambdaS228S0300000_5 aLambdaS228S0300000_5 = new ALambdaS228S0300000_5(this, ktvMusic, musicPanel, 3);
        AFLambdaS357S0000000_5 aFLambdaS357S0000000_5 = AFLambdaS357S0000000_5.get$arr$(76);
        c271160AdD.getClass();
        C271160AdD.LJI(musicPanel, aLambdaS228S0300000_5, aFLambdaS357S0000000_5);
        C271170AdE.LJ(musicPanel, "my_order", "leave_chorus");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ul1(KtvMusic ktvMusic) {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Long> mutableLiveData;
        Integer num;
        List<WantSingSongListItem> value2 = this.f6689X.LIZJ.getValue();
        if (value2 == null) {
            value2 = new ArrayList<>();
        }
        Iterator<WantSingSongListItem> it = value2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            KtvMusic song = it.next().getSong();
            if (song != null && song.LJJIJIIJIL(ktvMusic)) {
                it.remove();
                break;
            }
        }
        if (value2.isEmpty() && (((num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && num.intValue() == 1) || C282380AvJ.LIZ() == 0)) {
            this.j = false;
            InterfaceC270250Abk interfaceC270250AbkEl1 = BaseOrderSongViewModel.el1();
            if (interfaceC270250AbkEl1 != null) {
                interfaceC270250AbkEl1.pb(null);
            }
        }
        this.f6689X.LIZJ.setValue(value2);
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.g) != null) {
            mutableLiveData.setValue(Long.valueOf(value2.size()));
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        KtvChorusActionMessage ktvChorusActionMessage;
        Integer msgType;
        boolean zAreEqual;
        MusicPanel musicPanel;
        Context context;
        super.onMessage(iMessage);
        if ((iMessage instanceof KtvChorusActionMessage) && (msgType = (ktvChorusActionMessage = (KtvChorusActionMessage) iMessage).getMsgType()) != null && msgType.intValue() == 1) {
            C2565909uo giftSentContent = ktvChorusActionMessage.getGiftSentContent();
            if (giftSentContent != null) {
                zAreEqual = Intrinsics.areEqual(giftSentContent.b, Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            String str = null;
            if (zAreEqual) {
                WeakReference<Context> weakReference = this.x;
                if (weakReference != null) {
                    context = weakReference.get();
                } else {
                    context = null;
                }
                MusicPanel musicPanel2 = this.P;
                if (context != null && musicPanel2 != null) {
                    Oa0(context, musicPanel2, null, null);
                }
                this.P = null;
            }
            C2565909uo giftSentContent2 = ktvChorusActionMessage.getGiftSentContent();
            if (giftSentContent2 != null && Intrinsics.areEqual(giftSentContent2.c, Boolean.TRUE) && (musicPanel = this.P) != null) {
                RealTimeChorusInfo realTimeChorusInfo = musicPanel.getRealTimeChorusInfo();
                if (realTimeChorusInfo != null) {
                    str = realTimeChorusInfo.c;
                }
                rl1(str);
            }
        }
        if (iMessage instanceof KtvChorusPermissionMessage) {
            if (!this.Q) {
                this.Q = true;
            } else if (isAnchor() || KtvUtilsKt.LJIIIZ()) {
                int i = this.R.LIZ;
                PermissionType permissionType = PermissionType.SendAssignGift;
                if (i == permissionType.getValue()) {
                    KtvChorusPermissionMessage ktvChorusPermissionMessage = (KtvChorusPermissionMessage) iMessage;
                    if (this.R.LIZ != ktvChorusPermissionMessage.getOrderPermissionType()) {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6c));
                    } else {
                        C2562509uG c2562509uG = this.R.LIZJ;
                        if (c2562509uG != null && !Intrinsics.areEqual(c2562509uG, ktvChorusPermissionMessage.getOrderSongGift())) {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6c));
                        }
                    }
                }
                if (this.R.LIZIZ == permissionType.getValue()) {
                    KtvChorusPermissionMessage ktvChorusPermissionMessage2 = (KtvChorusPermissionMessage) iMessage;
                    if (this.R.LIZIZ != ktvChorusPermissionMessage2.getJoinPermissionType()) {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6b));
                    } else {
                        C2562509uG c2562509uG2 = this.R.LIZLLL;
                        if (c2562509uG2 != null && !Intrinsics.areEqual(c2562509uG2, ktvChorusPermissionMessage2.getJoinChorusGift())) {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6b));
                        }
                    }
                }
            }
            C270130AbY c270130AbY = this.R;
            KtvChorusPermissionMessage ktvChorusPermissionMessage3 = (KtvChorusPermissionMessage) iMessage;
            c270130AbY.LIZ = ktvChorusPermissionMessage3.getOrderPermissionType();
            c270130AbY.LIZIZ = ktvChorusPermissionMessage3.getJoinPermissionType();
            c270130AbY.LIZJ = ktvChorusPermissionMessage3.getOrderSongGift();
            c270130AbY.LIZLLL = ktvChorusPermissionMessage3.getJoinChorusGift();
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void RR(LifecycleOwner lifecycleOwner, AConsumerS102S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        AConsumerS271S0200000_5 aConsumerS271S0200000_5 = new AConsumerS271S0200000_5(new Ref.ObjectRef(), observer, 0);
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null) {
            c648360POlLIZ.kl1(lifecycleOwner, true, aConsumerS271S0200000_5);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void V5(LifecycleOwner owner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C648350POk.f.getClass();
        C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
        if (c0pczLIZIZ != null) {
            c0pczLIZIZ.V5(owner, observer);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void kU(Function1 function1, boolean z) {
        C0AT4 c0at4 = this.V;
        if (c0at4.LIZ) {
            return;
        }
        c0at4.LIZ = true;
        if (!z) {
            c0at4.LIZJ = "";
        }
        Disposable disposableLJ = C0AYV.LIZ.LJ(System.currentTimeMillis(), C309490Bxw.LIZJ().getId(), this.V.LIZJ, new ALambdaS36S0210000_5(this, (KtvComponentOrderSongViewModel) function1, (Function1<? super Boolean, Unit>) z, true), new ALambdaS478S0200000_5(this, (KtvComponentOrderSongViewModel) function1, (Function1<? super Boolean, Unit>) 26));
        if (disposableLJ != null) {
            RxUtilKt.LIZIZ(disposableLJ, this.B);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void q20(Function1 function1, boolean z) {
        C0AT4 c0at4 = this.U;
        if (c0at4.LIZ) {
            return;
        }
        c0at4.LIZ = true;
        if (!z) {
            c0at4.LIZJ = "";
        }
        Disposable disposableLIZLLL = C0AYV.LIZ.LIZLLL(System.currentTimeMillis(), C309490Bxw.LIZJ().getId(), this.U.LIZJ, new ALambdaS36S0210000_5(this, (KtvComponentOrderSongViewModel) function1, (Function1<? super Boolean, Unit>) z, true), new ALambdaS478S0200000_5(this, (KtvComponentOrderSongViewModel) function1, (Function1<? super Boolean, Unit>) 25));
        if (disposableLIZLLL != null) {
            RxUtilKt.LIZIZ(disposableLIZLLL, this.B);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void kv(final KtvSongWaitingUser waitingUser, C270860Acj secondLevelTabData) {
        C270390Aby c270390Aby;
        InterfaceC1702406ep<InterfaceC271150AdC> interfaceC1702406epZk1;
        InterfaceC271150AdC value;
        Intrinsics.checkNotNullParameter(waitingUser, "waitingUser");
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        if (Intrinsics.areEqual(secondLevelTabData.LIZ, "multi_chorus")) {
            C271160AdD c271160AdD = C298690BgW.f;
            C270100AbV c270100AbV = new C270100AbV(this, waitingUser);
            c271160AdD.getClass();
            C298690BgW c298690BgWLIZ = C271160AdD.LIZ();
            if (c298690BgWLIZ != null && (interfaceC1702406epZk1 = c298690BgWLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
                value.pb(c270100AbV);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(secondLevelTabData.LIZ, "single_sing")) {
            return;
        }
        KtvContext.L1.getClass();
        InterfaceC270250Abk value2 = C0PWP.LJI().ul1().getValue();
        if (!(value2 instanceof C270390Aby) || (c270390Aby = (C270390Aby) value2) == null) {
            return;
        }
        c270390Aby.pb(new C04YE() { // from class: X.0AbU
            @Override // X.C04YE, io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                String idString;
                if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                    KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel = this.a;
                    IBaseUser user = waitingUser.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    ktvComponentOrderSongViewModel.tl1(idString, this.a.V);
                    ToastUtil.centerToast(R.string.__res_0x7f119ddd);
                }
            }
        });
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void lg1(Function1 function1, boolean z) {
        C0AT8 c0at8 = this.W;
        if (c0at8.LIZ) {
            return;
        }
        c0at8.LIZ = true;
        if (!z) {
            c0at8.LIZIZ = "";
            c0at8.LIZLLL = "";
            c0at8.LIZJ = 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long id = C309490Bxw.LIZJ().getId();
        KtvComponentModel ktvComponentModel = C0AYV.LIZ;
        C0AT8 c0at82 = this.W;
        Disposable disposableLIZJ = ktvComponentModel.LIZJ(jCurrentTimeMillis, id, c0at82.LIZLLL, c0at82.LIZJ, c0at82.LIZIZ, !z, new ALambdaS36S0210000_5(this, (KtvComponentOrderSongViewModel) function1, (Function1<? super Boolean, Unit>) z, true), new ALambdaS478S0200000_5(this, (KtvComponentOrderSongViewModel) function1, (Function1<? super Boolean, Unit>) 27));
        if (disposableLIZJ != null) {
            RxUtilKt.LIZIZ(disposableLIZJ, this.B);
        }
    }

    public final void tl1(String str, C0AT4 c0at4) {
        String idString;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        NextLiveData<Long> nextLiveData;
        Long value2;
        C650330PWa c650330PWaLIZ;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl12;
        C0PWW value3;
        NextLiveData<Long> nextLiveData2;
        List<KtvSongWaitingUser> value4 = c0at4.LIZLLL.getValue();
        if (value4 == null) {
            value4 = new ArrayList<>();
        }
        Iterator<KtvSongWaitingUser> it = value4.iterator();
        while (it.hasNext()) {
            IBaseUser user = it.next().getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, String.valueOf(str))) {
                it.remove();
                if (Intrinsics.areEqual(this.U, c0at4)) {
                    C650330PWa.n.getClass();
                    C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
                    if (c650330PWaLIZ2 != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ2.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (nextLiveData = value.b) != null && (value2 = nextLiveData.getValue()) != null) {
                        long jLongValue = value2.longValue() - 1;
                        if (jLongValue >= 0 && (c650330PWaLIZ = C268680AYd.LIZ()) != null && (interfaceC1162704ZyEl12 = c650330PWaLIZ.el1()) != null && (value3 = interfaceC1162704ZyEl12.getValue()) != null && (nextLiveData2 = value3.b) != null) {
                            nextLiveData2.setValue(Long.valueOf(jLongValue));
                        }
                    }
                }
                c0at4.LIZLLL.setValue(value4);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0137  */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0AbT] */
    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zX0(final com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser r17, X.C270860Acj r18) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel.zX0(com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser, X.0Acj):void");
    }

    public KtvComponentOrderSongViewModel(InterfaceC271390Ada interfaceC271390Ada, InterfaceC655600Pgp interfaceC655600Pgp, C0PS0 c0ps0) {
        super(interfaceC271390Ada, interfaceC655600Pgp, c0ps0);
        this.R = new C270130AbY(0);
        this.S = new HashMap<>();
        this.U = new C0AT4();
        this.V = new C0AT4();
        this.W = new C0AT8();
        this.f6689X = new C0AT3();
        this.f6690Y = LazyKt__LazyJVMKt.lazy(new ALambdaS836S0100000_5(this, 5));
        this.Z = LazyKt__LazyJVMKt.lazy(new ALambdaS836S0100000_5(this, 4));
        this.H0 = new AObjectS145S0100000_5(this, 3);
        this.L0 = new AObjectS145S0100000_5(this, 4);
        this.P0 = new AObjectS145S0100000_5(this, 5);
        this.V0 = new AObjectS145S0100000_5(this, 8);
        this.b1 = new AObjectS145S0100000_5(this, 7);
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void hl0(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder) {
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyGl1;
        Integer value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C0AT8 c0at8 = this.W;
        if (c0at8.LIZ) {
            return;
        }
        c0at8.LIZ = true;
        long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
        String fromRequestType = KSongOrderSongUtilKt.LIZLLL(musicPanel);
        String strLJIJJ = musicPanel.getMusic().LJIJJ();
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C271180AdF.LJIIIZ(linkedHashMap);
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyGl1 = c650330PWaLIZ.gl1()) != null && (value = interfaceC1162704ZyGl1.getValue()) != null && value.intValue() == 3) {
            linkedHashMap.put("ksong_element_source", "pk_chorus");
        }
        C271180AdF.LJIIL(linkedHashMap);
        C271180AdF.LJIIJJI(linkedHashMap);
        C271180AdF.LJIIJ(linkedHashMap);
        C271180AdF.LJIILL(linkedHashMap);
        linkedHashMap.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionTypeForLog());
        linkedHashMap.put("from_request_type", fromRequestType);
        linkedHashMap.put("song_name", strLJIJJ);
        C270210Abg.LIZ(musicPanel, linkedHashMap, false);
        linkedHashMap.put("song_id", String.valueOf(jLJIILIIL));
        C269520AaZ.LIZIZ(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_ksong_want_listen_button_click", linkedHashMap, new Object[0]);
        Disposable disposableLIZ = C0AYV.LIZ.LIZ(System.currentTimeMillis(), C309490Bxw.LIZJ().getId(), jLJIILIIL, new ALambdaS7S0300100_5(this, jLJIILIIL, viewHolder, musicPanel, 3), new ALambdaS889S0100000_5(this, 134));
        if (disposableLIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.B);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void Oa0(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder, C652340PbZ c652340PbZ) {
        Observable<C12M5<Object>> observableChorusPreAddSong;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        if (C310600Bzj.LIZJ()) {
            long musicId = musicPanel.getMusicId();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.S.put(Long.valueOf(musicId), Long.valueOf(jCurrentTimeMillis));
            KtvComponentApi ktvComponentApi = (KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class);
            if (ktvComponentApi != null && (observableChorusPreAddSong = ktvComponentApi.chorusPreAddSong(getRoom().getId(), musicPanel.getMusicId())) != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observableChorusPreAddSong.compose(new C945080aal());
                if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS4S0100200_5(this, musicId, jCurrentTimeMillis, 0), 29), new AConsumerS93S0100000_5((Function1) new ALambdaS4S0100200_5(this, musicId, jCurrentTimeMillis, 1), 29))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.B);
                }
            }
        }
        super.Oa0(context, musicPanel, viewHolder, c652340PbZ);
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void Qz(Throwable th, int i, RTChorusOperateType type, MusicPanel musicPanel, String str, String str2) {
        int i2;
        C2562509uG c2562509uG;
        String str3;
        String str4;
        InterfaceC1702506eq interfaceC1702506eq;
        C0CDU c0cdu;
        List<MusicPanel> listFl1;
        Object next;
        MusicPanel musicPanel2 = musicPanel;
        Intrinsics.checkNotNullParameter(type, "type");
        if (C310600Bzj.LIZJ() && i == 4004521) {
            final boolean z = false;
            if (musicPanel2 == null) {
                int i3 = C648360POl.g;
                C648360POl c648360POlLIZ = C269790Ab0.LIZ();
                if (c648360POlLIZ != null && (listFl1 = c648360POlLIZ.fl1()) != null) {
                    Iterator<T> it = listFl1.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            MusicPanel musicPanel3 = (MusicPanel) next;
                            if (Intrinsics.areEqual(musicPanel3.getMusic().LJIILJJIL(), str) && Intrinsics.areEqual(musicPanel3.getTopUserIdString(), str2)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    musicPanel2 = (MusicPanel) next;
                } else {
                    musicPanel2 = null;
                }
            }
            this.P = musicPanel2;
            RTChorusOperateType rTChorusOperateType = RTChorusOperateType.ORDER_SONG;
            if (type == rTChorusOperateType) {
                i2 = this.R.LIZ;
            } else {
                i2 = this.R.LIZIZ;
            }
            if (type == rTChorusOperateType) {
                c2562509uG = this.R.LIZJ;
            } else {
                c2562509uG = this.R.LIZLLL;
            }
            PermissionType permissionType = PermissionType.FansClub;
            if (i2 != permissionType.getValue() && i2 != PermissionType.Subscribe.getValue() && i2 != PermissionType.SendAssignGift.getValue()) {
                if (i2 == PermissionType.Fans.getValue()) {
                    if (type == RTChorusOperateType.JOIN_CHORUS) {
                        z = true;
                    }
                    C648350POk.f.getClass();
                    C648350POk c648350POkLIZ = C648300POf.LIZ();
                    if (c648350POkLIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) c648350POkLIZ.c.LIZ(c648350POkLIZ, C648350POk.g[1])) != null && (c0cdu = (C0CDU) interfaceC1702506eq.getValue()) != null) {
                        c0cdu.LLFZ(z, !z, new C07ED(this) { // from class: X.0AbZ
                            public final /* synthetic */ KtvComponentOrderSongViewModel LIZIZ;

                            @Override // X.C07ED
                            public final void onFollowFail() {
                            }

                            @Override // X.C07ED
                            public final void LIZ() {
                                Context context;
                                String str5 = null;
                                if (z) {
                                    ToastUtil.centerToast(R.string.__res_0x7f119ec9);
                                    MusicPanel musicPanel4 = this.LIZIZ.P;
                                    if (musicPanel4 != null) {
                                        RealTimeChorusInfo realTimeChorusInfo = musicPanel4.getRealTimeChorusInfo();
                                        if (realTimeChorusInfo != null) {
                                            str5 = realTimeChorusInfo.c;
                                        }
                                        KtvComponentOrderSongViewModel.rl1(str5);
                                        return;
                                    }
                                    return;
                                }
                                ToastUtil.centerToast(R.string.__res_0x7f119ec8);
                                WeakReference<Context> weakReference = this.LIZIZ.x;
                                if (weakReference != null) {
                                    context = weakReference.get();
                                } else {
                                    context = null;
                                }
                                KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel = this.LIZIZ;
                                MusicPanel musicPanel5 = ktvComponentOrderSongViewModel.P;
                                if (context != null && musicPanel5 != null) {
                                    ktvComponentOrderSongViewModel.Oa0(context, musicPanel5, null, null);
                                }
                                this.LIZIZ.P = null;
                            }

                            {
                                this.LIZIZ = this;
                            }
                        });
                        return;
                    }
                    return;
                }
                ExceptionUtils.handleException(C1621630sBy.LJI(), th);
                return;
            }
            if (i2 == permissionType.getValue()) {
                str3 = "fans_club";
            } else if (i2 == PermissionType.Subscribe.getValue()) {
                str3 = "vip";
            } else if (i2 == PermissionType.SendAssignGift.getValue()) {
                str3 = "gift";
            } else {
                str3 = "";
            }
            if (type == rTChorusOperateType) {
                str4 = "order_limit";
            } else {
                str4 = "join_limit";
            }
            C648850PQi.LJIIL(MapsKt__MapsKt.mapOf(TuplesKt.to("limit_type", str4), TuplesKt.to("popup_type", str3)));
            com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt.LJIIJJI(type, Integer.valueOf(i2), c2562509uG, new ALambdaS10S2101000_5(str4, str3, type, i2, 0), new ALambdaS6S2301000_43(i2, this, type, c2562509uG, str4, str3, 0));
            return;
        }
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
    }
}
