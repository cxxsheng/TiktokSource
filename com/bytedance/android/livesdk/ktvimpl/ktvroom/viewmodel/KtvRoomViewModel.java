package com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0AYT;
import X.C0C3I;
import X.C0C7H;
import X.C0PQD;
import X.C0PRG;
import X.C0PT3;
import X.C0PUY;
import X.C0PV5;
import X.C0PV8;
import X.C0PVW;
import X.C0PVZ;
import X.C0PWA;
import X.C0PWB;
import X.C0PWE;
import X.C0PX7;
import X.C0PX9;
import X.C0PXO;
import X.C0PXP;
import X.C0PXU;
import X.C0PY2;
import X.C0PYA;
import X.C0PYB;
import X.C0Q6W;
import X.C12M5;
import X.C1472005il;
import X.C1579260r5d;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C268850AYu;
import X.C269190Aa2;
import X.C269880Ab9;
import X.C269920AbD;
import X.C269950AbG;
import X.C274780Aj3;
import X.C307640Bux;
import X.C313670CBe;
import X.C442650HHg;
import X.C648950PQs;
import X.C649690PTo;
import X.C650040PUx;
import X.C650050PUy;
import X.C650070PVa;
import X.C650160PVj;
import X.C650310PVy;
import X.C650320PVz;
import X.C668970Q5s;
import X.C909610ZfY;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC271070Ad4;
import X.InterfaceC649360PSh;
import X.InterfaceC649820PUb;
import X.InterfaceC649980PUr;
import X.InterfaceC650010PUu;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import Y.AConsumerS93S0100000_5;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.GetUserFollowRelationResponse;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.config.KtvSingHotConfig;
import com.bytedance.android.livesdk.config.KtvSingRankConfig;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.KtvModeOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.KtvSingerViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel$notifyKtvStageLabelShow$1;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMicLabelAnimData;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.KtvUserSingingHotMessage;
import com.bytedance.android.livesdk.message.model.KtvWeeklySingingHotRankPosMessage;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.depend.message.Action;
import com.bytedance.android.livesdkapi.depend.message.KtvDressSyncData;
import com.bytedance.android.livesdkapi.depend.message.KtvStreamSingSyncData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS238S0300000_15;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.ALambdaS530S0200000_5;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS66S1000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS93S0400000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class KtvRoomViewModel extends AbsKWidgetViewModel implements InterfaceC649980PUr, OnMessageListener {
    public static final /* synthetic */ int H = 0;
    public final boolean A;
    public final BusinessDegradeStrategy B;
    public final MutableLiveData<C0PX9> C;
    public KtvDressSyncData D;
    public long E;
    public final C650310PVy F;
    public Disposable G;
    public final KtvContext d;
    public final C0PV5 e;
    public final C650050PUy f;
    public final MutableLiveData<KtvMicLabelAnimData> g;
    public boolean h;
    public final NextLiveData<Integer> i;
    public final NextLiveData<C0AYT> j;
    public final NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> k;
    public final NextLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<Pair<Boolean, C0PUY>> f6758m;
    public Disposable n;
    public final NextLiveData<C0PV8> o;
    public BaseCoreViewModel p;
    public IMessageManager q;
    public final C0PY2 r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C0PXO f6759t;
    public C0PX7 u;
    public C0PX7 v;
    public final CompositeDisposable w;
    public CompositeDisposable x;
    public final C650320PVz y;
    public final C268850AYu z;

    public void Ir(List<MusicPanel> list) {
    }

    @Override // X.InterfaceC649980PUr
    public final void O10() {
    }

    public void Q70() {
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel
    public final void Yk1() {
    }

    public void gp0() {
    }

    public final InterfaceC650010PUu gl1() {
        return this.e.getRoomEntity();
    }

    public final C0PVZ getCurState() {
        BaseCoreViewModel baseCoreViewModel = this.p;
        if (baseCoreViewModel != null) {
            return baseCoreViewModel.getCurState();
        }
        return null;
    }

    private final KtvSingerViewModel il1() {
        InterfaceC649820PUb value;
        InterfaceC1162704Zy<InterfaceC649820PUb> interfaceC1162704ZyVl1 = this.d.vl1();
        if (interfaceC1162704ZyVl1 != null) {
            value = interfaceC1162704ZyVl1.getValue();
        } else {
            value = null;
        }
        return (KtvSingerViewModel) value;
    }

    public void Oe0() {
        CompositeDisposable compositeDisposable = this.x;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.x = new CompositeDisposable();
        ll1();
        ml1();
        this.d.Cl1().getValue().LJI(this.z);
        cl1();
        RxUtilKt.LIZIZ(this.d.Jl1(C0PT3.a), this.x);
    }

    public final InteractiveSongUserInfo bl1() {
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        OrderInfo orderInfoLJJ;
        BaseCoreViewModel baseCoreViewModel = this.p;
        if (baseCoreViewModel != null && (curState = baseCoreViewModel.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null && (music = musicPanelLIZIZ.getMusic()) != null && (orderInfoLJJ = music.LJJ()) != null) {
            return orderInfoLJJ.topUser;
        }
        return null;
    }

    public final void cl1() {
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null) {
            if (((Boolean) ((InterfaceC1162304Zu) c650040PUxLIZ.n.LIZ(c650040PUxLIZ, C650040PUx.p[12])).getValue()).booleanValue()) {
                wl1();
            }
            RxUtilKt.LIZIZ(c650040PUxLIZ.il1(new AConsumerS102S0100000_15(this, 274)), this.w);
        }
    }

    public final String fl1() {
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        OrderInfo orderInfoLJJ;
        InteractiveSongUserInfo interactiveSongUserInfo;
        String idString;
        BaseCoreViewModel baseCoreViewModel = this.p;
        if (baseCoreViewModel == null || (curState = baseCoreViewModel.getCurState()) == null || (musicPanelLIZIZ = curState.LIZIZ()) == null || (music = musicPanelLIZIZ.getMusic()) == null || (orderInfoLJJ = music.LJJ()) == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
            return "";
        }
        return idString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String jl1() {
        if (gl1().isAnchor()) {
            return "anchor";
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 0) {
            return "user";
        }
        return "guest";
    }

    public void ll1() {
        DataCenter dataCenter = this.e.getDataCenter();
        IMessageManager iMessageManager = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        }
        this.q = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.KTV_USER_SINGING_HOT_MESSAGE.getIntType(), this);
        }
        IMessageManager iMessageManager2 = this.q;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.KTV_WEEKLY_SINGING_HOT_RANK_POS_MESSAGE.getIntType(), this);
        }
    }

    public void sU0() {
        DataCenter dataCenter = this.e.getDataCenter();
        IMessageManager iMessageManager = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        }
        this.q = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        CompositeDisposable compositeDisposable = this.x;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.d.Cl1().getValue().LIZJ(this.z, 5.0f);
    }

    public final void zl1() {
        String strEl1 = el1(this);
        String str = null;
        if (!TextUtils.isEmpty(strEl1)) {
            C0PX9 value = this.C.getValue();
            if (value != null) {
                str = value.LIZ;
            }
            if (!Intrinsics.areEqual(strEl1, str) && strEl1 != null) {
                Al1(new ALambdaS66S1000000_15(strEl1, 8));
            }
        }
    }

    public final void ml1() {
        WRDSManager value;
        C0PXU c0pxu;
        WRDSSettingItem wRDSSettingItem;
        Observable<T> observable;
        Disposable disposableSubscribe;
        InterfaceC1702406ep<WRDSManager> interfaceC1702406epGa = C313670CBe.LJ().Ga();
        if (interfaceC1702406epGa != null && (value = interfaceC1702406epGa.getValue()) != null && (c0pxu = (C0PXU) C1579260r5d.LIZ(value, AFLambdaS312S0000000_15.get$arr$(183))) != null && (wRDSSettingItem = (WRDSSettingItem) c0pxu.c.LIZ(c0pxu, C0PXU.d[0])) != null && (observable = wRDSSettingItem.LJ) != 0 && (disposableSubscribe = observable.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 193), 43))) != null) {
            this.x.add(disposableSubscribe);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        IMessageManager iMessageManager = this.q;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.w.clear();
        this.x.clear();
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.G;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.d.G.clear();
        this.v = null;
        this.u = null;
        this.d.Cl1().getValue().LJI(this.y);
        if (this.z != null) {
            this.d.Cl1().getValue().LJI(this.z);
        }
        this.d.h.LIZJ(this);
    }

    public void ql1() {
        Al1(new ALambdaS899S0100000_15(this, 613));
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIdle ui state ");
        sb.append(this.C.getValue());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvRoomViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        this.r.LJII = -1L;
    }

    public final void wl1() {
        C0PVZ curState;
        KtvMusic music;
        MusicPanel musicPanelLIZ = C269950AbG.LIZ(this.d);
        InterfaceC649360PSh value = this.d.ol1().getValue();
        String strLJIJJ = null;
        if (value != null) {
            curState = value.getCurState();
        } else {
            curState = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvRoomViewModel: KtvRoomEnterGetOrderSongSuccess, cur sing music name=");
        if (musicPanelLIZ != null && (music = musicPanelLIZ.getMusic()) != null) {
            strLJIJJ = music.LJIJJ();
        }
        sb.append(strLJIJJ);
        sb.append(", curState=");
        sb.append(curState);
        ALogger.w("KtvRoomViewModel", StringBuilderCache.release(sb));
        if (musicPanelLIZ != null && (curState instanceof C650160PVj)) {
            Al1(AFLambdaS369S0000000_15.get$arr$(229));
            OrderInfo orderInfo = musicPanelLIZ.getOrderInfo();
            if (orderInfo != null) {
                yl1(this, orderInfo);
            }
            zl1();
        }
    }

    public final void Al1(Function1<? super C0PX9, C0PX9> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        C307640Bux.LIZIZ(this.C, reducer);
    }

    public void ol1(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        BaseCoreViewModel baseCoreViewModel = this.p;
        if (baseCoreViewModel != null) {
            baseCoreViewModel.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state", "core_data_model", "sing_progress"), this.F, false);
        }
    }

    public final void ul1(InteractiveSongUserInfo interactiveSongUserInfo) {
        this.f6759t.LIZ = interactiveSongUserInfo.getIdString();
        C0PXO c0pxo = this.f6759t;
        IImageModel avatarThumbFlex = interactiveSongUserInfo.getAvatarThumbFlex();
        if (!(avatarThumbFlex instanceof IImageModel)) {
            avatarThumbFlex = null;
        }
        c0pxo.LIZIZ = avatarThumbFlex;
    }

    public final boolean nl1(KtvMusic music) {
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        Intrinsics.checkNotNullParameter(music, "music");
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        OrderInfo orderInfoLJJ = music.LJJ();
        if (orderInfoLJJ == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
            idString = "";
        }
        return Intrinsics.areEqual(currentUserIdStr, idString);
    }

    public static String el1(KtvRoomViewModel ktvRoomViewModel) {
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfoBl1;
        String nickNameFlex;
        String idString2;
        String nickName;
        InteractiveSongUserInfo interactiveSongUserInfoBl12 = ktvRoomViewModel.bl1();
        if (interactiveSongUserInfoBl12 != null) {
            idString = interactiveSongUserInfoBl12.getIdString();
        } else {
            idString = null;
        }
        List<LinkPlayerInfo> onlineUserList = ktvRoomViewModel.e.getLinkEntity().getOnlineUserList();
        if (onlineUserList != null) {
            for (LinkPlayerInfo linkPlayerInfo : onlineUserList) {
                IBaseUser user = linkPlayerInfo.getUser();
                if (user != null) {
                    idString2 = user.getIdString();
                } else {
                    idString2 = null;
                }
                if (Intrinsics.areEqual(idString2, idString)) {
                    IBaseUser user2 = linkPlayerInfo.getUser();
                    if (user2 != null && (nickName = user2.getNickName()) != null) {
                        return nickName;
                    }
                }
            }
            interactiveSongUserInfoBl1 = ktvRoomViewModel.bl1();
            if (interactiveSongUserInfoBl1 == null && (nickNameFlex = interactiveSongUserInfoBl1.getNickNameFlex()) != null) {
                return nickNameFlex;
            }
        } else {
            interactiveSongUserInfoBl1 = ktvRoomViewModel.bl1();
            if (interactiveSongUserInfoBl1 == null) {
            }
        }
        return "";
    }

    public final void dl1(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        FollowParams.BuilderForKt builderForKt = new FollowParams.BuilderForKt();
        builderForKt.setUserId(userId);
        builderForKt.setSecUserId("");
        FollowParams.BuilderForKt builderForKt2 = builderForKt;
        builderForKt2.setFromLabel("");
        builderForKt2.setRoomId(0L);
        builderForKt2.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.KTV_HOT_PAGE));
        RxUtilKt.LIZIZ(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().follow(builderForKt2.build()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS899S0100000_15(this, 611), 43), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 192), 43)), this.w);
    }

    public final void hl1(String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        if (Intrinsics.areEqual(toUserId, currentUserIdStr) || toUserId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<C12M5<GetUserFollowRelationResponse>> userFollowRelation = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getUserFollowRelation(gl1().getRoomId(), KtExtFunsKt.parseLong(toUserId), toUserId);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(userFollowRelation.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(this, jCurrentTimeMillis, 92), 43), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(this, jCurrentTimeMillis, 93), 43)), this.w);
    }

    public final void kl1(LifecycleOwner lifecycleOwner) {
        Disposable disposableKl1;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ol1(lifecycleOwner);
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        new ALambdaS540S0200000_15(this, lifecycleOwner, 55);
        ((InterfaceC918970Zue) this.d.bl1().onEvent().as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS93S0100000_5((Function1) new ALambdaS899S0100000_15(this, 612), 43));
        int i = C648950PQs.g;
        C648950PQs c648950PQsLIZ = C269920AbD.LIZ();
        if (c648950PQsLIZ != null && (disposableKl1 = c648950PQsLIZ.kl1(null, true, new AConsumerS102S0100000_15(this, 275))) != null) {
            RxUtilKt.LIZIZ(disposableKl1, this.w);
        }
        new ALambdaS846S0100000_15(this, 479);
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).addBusinessDegradeStrategy(this.B);
    }

    public final void vl1(MusicPanel musicPanel) throws JSONException {
        C0PY2 c0py2 = this.r;
        c0py2.getClass();
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        C0PYB.LIZ.getClass();
        C0PYA c0pyaLIZIZ = C0PYB.LIZIZ(musicPanel);
        c0py2.LJIIJ.put(c0pyaLIZIZ.LIZ, c0pyaLIZIZ);
        musicPanel.getMusic().LIZ(c0pyaLIZIZ.LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lyrics line count = ");
        sb.append(c0pyaLIZIZ.LIZJ.size());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C0PYA.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        C0PQD.LJIILLIIL(Long.valueOf(musicPanel.getMusicId()), musicPanel.getTitle());
        BaseCoreViewModel baseCoreViewModel = this.p;
        if (baseCoreViewModel != null) {
            baseCoreViewModel.aQ(new C0PVW(c0pyaLIZIZ.LIZJ), "KtvRoomViewModel");
        }
    }

    public final void xl1(String userId) {
        C0C3I audioTalkService;
        InterfaceC1591810rPs interfaceC1591810rPsLJ;
        InterfaceC1162204Zt<Integer> cleanMode;
        Intrinsics.checkNotNullParameter(userId, "userId");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (audioTalkService = iInteractService.getAudioTalkService()) != null && !audioTalkService.isEngineOn() && (interfaceC1591810rPsLJ = C313670CBe.LJ()) != null && (cleanMode = interfaceC1591810rPsLJ.getCleanMode()) != null && cleanMode.getValue().intValue() == 2 && C0Q6W.LJJLIIIJLLLLLLLZ()) {
            ALogger.e("KtvRoomViewModel", "rejected ktv_room_avatar click for pure clear mode");
            return;
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(userId);
        userProfileEvent.setSkipPrivacyCheck(true);
        DataCenter dataCenter = this.e.getDataCenter();
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_show_user_profile", userProfileEvent);
        }
    }

    public final void Zk1(final MusicPanel currentMusic) throws JSONException {
        Intrinsics.checkNotNullParameter(currentMusic, "currentMusic");
        if (nl1(currentMusic.getMusic())) {
            C0PRG.LIZIZ.LJJJJJL(currentMusic);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start parse lyric,lyrics file path = ");
            sb.append(currentMusic.getLrcLocalPath());
            String strRelease = StringBuilderCache.release(sb);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(KtvRoomViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            KtvSingerViewModel ktvSingerViewModelIl1 = il1();
            if (ktvSingerViewModelIl1 != null && ktvSingerViewModelIl1.Id1(currentMusic)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onPreparingSinging but find no music res download so try download now. ");
                sb3.append(currentMusic.getMusic().LJIJJ());
                ALogger.w("KtvRoomViewModel", StringBuilderCache.release(sb3));
                KtvMusicManager.LJ(KtvMusicManager.LIZ, currentMusic, new InterfaceC271070Ad4() { // from class: X.0PWi
                    @Override // X.InterfaceC271070Ad4
                    public final void LIZJ(int i, MusicPanel musicPanel) {
                    }

                    @Override // X.InterfaceC271070Ad4
                    public final void LIZ(MusicPanel musicPanel, int i, String str) throws JSONException {
                        ALogger.d("KtvRoomViewModel", "onPreparingSinging download onFailed.");
                        this.LIZ.vl1(currentMusic);
                    }

                    @Override // X.InterfaceC271070Ad4
                    public final void LIZIZ(MusicPanel musicPanel, String str, String str2) throws JSONException {
                        ALogger.d("KtvRoomViewModel", "onPreparingSinging download onSuccessed.");
                        this.LIZ.vl1(currentMusic);
                    }
                }, false, null, false, 28);
                return;
            }
            vl1(currentMusic);
        }
    }

    public void onMessage(IMessage iMessage) {
        KtvRoomSingerController ktvRoomSingerController;
        BaseCoreViewModel baseCoreViewModel;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        C0PVZ curState2;
        if (iMessage instanceof KtvWeeklySingingHotRankPosMessage) {
            if (gl1().LIZJ()) {
                BaseCoreViewModel baseCoreViewModel2 = this.p;
                if (baseCoreViewModel2 != null) {
                    curState2 = baseCoreViewModel2.getCurState();
                } else {
                    curState2 = null;
                }
                if (!(curState2 instanceof C0PWA)) {
                    this.i.postValue(Integer.valueOf((int) ((KtvWeeklySingingHotRankPosMessage) iMessage).c));
                    C307640Bux.LIZIZ(this.g, new ALambdaS889S0100000_5(iMessage, 195));
                    return;
                }
                return;
            }
            return;
        }
        if (!(iMessage instanceof KtvUserSingingHotMessage) || !gl1().LIZJ()) {
            return;
        }
        KtvUserSingingHotMessage ktvUserSingingHotMessage = (KtvUserSingingHotMessage) iMessage;
        if (Intrinsics.areEqual(fl1(), ktvUserSingingHotMessage.getUserIdString()) || ((baseCoreViewModel = this.p) != null && (curState = baseCoreViewModel.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null && (music = musicPanelLIZIZ.getMusic()) != null && music.LJIILIIL() == ktvUserSingingHotMessage.songId)) {
            this.j.postValue(new C0AYT(ktvUserSingingHotMessage.hotStatus, ktvUserSingingHotMessage.hotLevel, ktvUserSingingHotMessage.hot));
        }
        KtvSingerViewModel ktvSingerViewModelIl1 = il1();
        if (ktvSingerViewModelIl1 == null || (ktvRoomSingerController = ktvSingerViewModelIl1.d) == null) {
            return;
        }
        long j = ktvUserSingingHotMessage.songId;
        long j2 = ktvUserSingingHotMessage.hot;
        int i = ktvUserSingingHotMessage.hotLevel;
        String userIdString = ktvUserSingingHotMessage.getUserIdString();
        Intrinsics.checkNotNullExpressionValue(userIdString, "getUserIdString(...)");
        int i2 = ktvUserSingingHotMessage.hotStatus;
        JSONObject jSONObjectPut = new JSONObject().put("song_id", j).put("hot", j2).put("hot_level", i).put("user_id", KtExtFunsKt.parseLong(userIdString)).put("hot_status", i2).put("level2_threshold", ktvUserSingingHotMessage.level2_thresHold).put("level3_threshold", ktvUserSingingHotMessage.level3_thresHold);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        C650070PVa c650070PVa = ktvRoomSingerController.LJ;
        if (c650070PVa == null) {
            return;
        }
        c650070PVa.LIZ("ktv_hot_sei", jSONObjectPut);
    }

    public void pl1(C0PVZ from, C0PWE to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        this.f.LIZIZ(new ALambdaS530S0200000_5(this, to, 5));
        if (from.LIZIZ() != null) {
            zl1();
        }
    }

    public void rl1(C0PVZ from, C0PWB to) {
        C0PX9 c0px9LIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        if (from instanceof C0PWB) {
            return;
        }
        C0PX9 value = this.C.getValue();
        if (value != null) {
            c0px9LIZ = C0PX9.LIZ(value, null, null, null, false, null, 23);
        } else {
            c0px9LIZ = null;
        }
        this.C.setValue(c0px9LIZ);
    }

    public void al1(String syncKey, Object obj) {
        KtvStreamSingSyncData ktvStreamSingSyncData;
        KtvDressSyncData ktvDressSyncData;
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
        if (Intrinsics.areEqual(syncKey, "KtvDressSyncData")) {
            if ((obj instanceof KtvDressSyncData) && (ktvDressSyncData = (KtvDressSyncData) obj) != null) {
                this.D = ktvDressSyncData;
            } else {
                return;
            }
        }
        if (Intrinsics.areEqual(syncKey, "KtvStreamSingSyncData") && (obj instanceof KtvStreamSingSyncData) && (ktvStreamSingSyncData = (KtvStreamSingSyncData) obj) != null && !this.h) {
            Integer num = ktvStreamSingSyncData.action;
            int value = Action.ACTION_FINISH.getValue();
            if (num == null || num.intValue() != value) {
                C0PX7 c0px7 = this.v;
                if (c0px7 != null) {
                    c0px7.mJ(ktvStreamSingSyncData);
                }
                KtvMusic ktvMusic = ktvStreamSingSyncData.songInfo;
                if (ktvMusic == null) {
                    return;
                }
                Al1(new ALambdaS899S0100000_15(ktvMusic, 610));
                this.h = true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0PVy] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0AYu, X.0PXP] */
    public KtvRoomViewModel(final KtvContext ktvContext, C0PV5 dataEntity) {
        InterfaceC649360PSh value;
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        this.d = ktvContext;
        this.e = dataEntity;
        this.f = ktvContext.h;
        MutableLiveData<KtvMicLabelAnimData> mutableLiveData = new MutableLiveData<>();
        int i = 0;
        mutableLiveData.setValue(new KtvMicLabelAnimData(false, null, null, null, null, null, false, null, null));
        this.g = mutableLiveData;
        this.i = new NextLiveData<>();
        final NextLiveData<C0AYT> nextLiveData = new NextLiveData<>();
        this.j = nextLiveData;
        this.k = new NextLiveData<>();
        this.l = new NextLiveData<>();
        this.f6758m = new NextLiveData<>();
        this.o = new NextLiveData<>();
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1 = ktvContext.ol1();
        BusinessDegradeStrategy businessDegradeStrategy = null;
        if (interfaceC1162704ZyOl1 != null) {
            value = interfaceC1162704ZyOl1.getValue();
        } else {
            value = null;
        }
        this.p = (BaseCoreViewModel) value;
        this.r = ktvContext.f;
        this.f6759t = new C0PXO();
        this.w = new CompositeDisposable();
        this.x = new CompositeDisposable();
        C650320PVz c650320PVz = new C650320PVz(ktvContext);
        this.y = c650320PVz;
        ?? r4 = new C0PXP(ktvContext, nextLiveData) { // from class: X.0AYu
            public final NextLiveData<C0AYT> a;

            @Override // X.C0PXP
            public final boolean je1(C650240PVr result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return result.LIZIZ instanceof C0AEG;
            }

            @Override // X.C0PXP
            public final void ad(C650240PVr result) {
                C0AEG c0aeg;
                Intrinsics.checkNotNullParameter(result, "result");
                AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
                if ((abstractC650230PVq instanceof C0AEG) && (c0aeg = (C0AEG) abstractC650230PVq) != null) {
                    this.a.setValue(new C0AYT(c0aeg.LIZLLL(), c0aeg.LIZJ(), c0aeg.LIZIZ()));
                }
            }

            {
                Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
                Intrinsics.checkNotNullParameter(nextLiveData, "singhotInfo");
                this.a = nextLiveData;
            }
        };
        this.z = r4;
        this.A = C668970Q5s.LJIILL();
        BusinessDegradeStrategy degradeStrategy = BusinessDegradeStrategy.Companion.getDegradeStrategy("ktv_singing_warning");
        if (degradeStrategy != null) {
            degradeStrategy.addDegradeCb(new ALambdaS952S0100000_15(this, 80));
            businessDegradeStrategy = degradeStrategy;
        }
        this.B = businessDegradeStrategy;
        MutableLiveData<C0PX9> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(new C0PX9(i));
        this.C = mutableLiveData2;
        this.F = new C649690PTo() { // from class: X.0PVy
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LJ(long j) {
                KtvMusic ktvMusicLIZIZ;
                BaseCoreViewModel baseCoreViewModel = this.LIZ.p;
                if ((baseCoreViewModel == null || (ktvMusicLIZIZ = baseCoreViewModel.Yk1()) == null) && (ktvMusicLIZIZ = this.LIZ.d.ql1().getValue().LIZIZ()) == null) {
                    return;
                }
                C0PW2 value2 = this.LIZ.d.ql1().getValue();
                KtvRoomViewModel ktvRoomViewModel = this.LIZ;
                C0PW2 c0pw2 = value2;
                if (c0pw2 instanceof C650150PVi) {
                    C650150PVi c650150PVi = (C650150PVi) c0pw2;
                    c650150PVi.getClass();
                    c650150PVi.LIZ = ktvMusicLIZIZ;
                    KtvMusic.Companion companion = KtvMusic.I;
                    companion.getClass();
                    c650150PVi.LIZIZ = (KtvMusic.Companion.LIZIZ(ktvMusicLIZIZ) * 1000) - companion.getRealProgress(ktvMusicLIZIZ, j);
                    return;
                }
                InterfaceC1162204Zt<C0PW2> interfaceC1162204ZtQl1 = ktvRoomViewModel.d.ql1();
                KtvMusic.Companion companion2 = KtvMusic.I;
                companion2.getClass();
                interfaceC1162204ZtQl1.setValue(new C650150PVi(ktvMusicLIZIZ, (KtvMusic.Companion.LIZIZ(ktvMusicLIZIZ) * 1000) - companion2.getRealProgress(ktvMusicLIZIZ, j)));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:61:0x0240  */
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C909610ZfY<? extends X.C0PVZ, ? extends X.AbstractC650090PVc, ? extends X.AbstractC650250PVs> r24) {
                /*
                    Method dump skipped, instructions count: 695
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C650310PVy.LIZ(X.0ZfY):void");
            }

            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZLLL(C0PVZ curstate, C0PVV ktvCoreDataModel) throws JSONException {
                MusicPanel musicPanel;
                OrderInfo orderInfo;
                OrderInfo orderInfo2;
                OrderInfo orderInfo3;
                InteractiveSongUserInfo interactiveSongUserInfo;
                Intrinsics.checkNotNullParameter(curstate, "curstate");
                Intrinsics.checkNotNullParameter(ktvCoreDataModel, "ktvCoreDataModel");
                if (curstate instanceof C0PWE) {
                    KtvRoomViewModel ktvRoomViewModel = this.LIZ;
                    ktvRoomViewModel.getClass();
                    MusicPanel musicPanel2 = ktvCoreDataModel.LIZ;
                    if (musicPanel2 != null) {
                        Intrinsics.checkNotNull(musicPanel2);
                        ktvRoomViewModel.zl1();
                        ktvRoomViewModel.r.LJII = -1L;
                        OrderInfo orderInfoLJJ = ktvCoreDataModel.LIZ.getMusic().LJJ();
                        if (orderInfoLJJ != null) {
                            interactiveSongUserInfo = orderInfoLJJ.topUser;
                        } else {
                            interactiveSongUserInfo = null;
                        }
                        ktvRoomViewModel.f.LIZIZ(new KtvRoomViewModel$notifyKtvStageLabelShow$1(true, ktvRoomViewModel, interactiveSongUserInfo));
                        ktvRoomViewModel.Al1(AFLambdaS369S0000000_15.get$arr$(227));
                        if (ktvRoomViewModel.nl1(ktvCoreDataModel.LIZ.getMusic())) {
                            MusicPanel musicPanel3 = ktvCoreDataModel.LIZ;
                            AFLambdaS365S0000000_12 aFLambdaS365S0000000_12 = AFLambdaS365S0000000_12.get$arr$(56);
                            Long lValueOf = Long.valueOf(musicPanel3.getMusicId());
                            String title = musicPanel3.getTitle();
                            JSONObject jSONObject = new JSONObject();
                            if (lValueOf != null) {
                                lValueOf.longValue();
                                jSONObject.put("songId", lValueOf.longValue());
                            }
                            if (title != null && title.length() != 0) {
                                jSONObject.put("musicName", title);
                            }
                            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "startCountDown", 0, null, jSONObject, 88);
                            Disposable disposable = ktvRoomViewModel.n;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            Ref.IntRef intRef = new Ref.IntRef();
                            intRef.element = 5;
                            Observable<Long> observableLIZLLL = C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS);
                            Intrinsics.checkNotNullExpressionValue(observableLIZLLL, "interval(...)");
                            ktvRoomViewModel.n = RxUtilKt.LJ(observableLIZLLL).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS93S0400000_15(intRef, (Ref.IntRef) ktvRoomViewModel, (KtvRoomViewModel) musicPanel3, (MusicPanel) aFLambdaS365S0000000_12, (Function1<? super Integer, Unit>) 4), 43));
                            KtvModeOrderSongDataContext.f.getClass();
                            InterfaceC659110PmU interfaceC659110PmULJ = KtvModeOrderSongDataContext.Companion.LJ();
                            if (interfaceC659110PmULJ != null) {
                                interfaceC659110PmULJ.Mj();
                            }
                        }
                        InterfaceC1162204Zt<C0PW2> interfaceC1162204ZtQl1 = ktvRoomViewModel.d.ql1();
                        if (interfaceC1162204ZtQl1 != null) {
                            interfaceC1162204ZtQl1.setValue(new C0PW2(ktvCoreDataModel.LIZ.getMusic()) { // from class: X.0PW1
                                public final KtvMusic LIZ;

                                @Override // X.C0PW2
                                public final KtvMusic LIZIZ() {
                                    return this.LIZ;
                                }

                                @Override // X.C0PW2
                                public final Long LIZ() {
                                    return Long.valueOf(KtvMusic.I.getCurrentMusicDuration(this.LIZ) * 1000);
                                }

                                public final int hashCode() {
                                    return Objects.hash(this.LIZ);
                                }

                                public final String toString() {
                                    return CheckNpe.toStringFormat("KtvRoomInfo$CountDown:%s", this.LIZ);
                                }

                                {
                                    Intrinsics.checkNotNullParameter(music, "music");
                                    this.LIZ = music;
                                }

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (!(obj instanceof C0PW1)) {
                                        return false;
                                    }
                                    return CheckNpe.checkEqual(new Object[]{((C0PW1) obj).LIZ}, new Object[]{this.LIZ});
                                }
                            });
                        }
                        KtvContext ktvContext2 = ktvRoomViewModel.d;
                        InterfaceC1616790s4A interfaceC1616790s4A = (InterfaceC1616790s4A) ktvContext2.A.LIZ(ktvContext2, KtvContext.P1[16]);
                        if (interfaceC1616790s4A != null) {
                            interfaceC1616790s4A.LIZ(new Object());
                        }
                        InterfaceC1616790s4A<Object> interfaceC1616790s4ARl1 = ktvRoomViewModel.d.rl1();
                        if (interfaceC1616790s4ARl1 != null) {
                            interfaceC1616790s4ARl1.LIZ(new Object());
                        }
                    }
                    MusicPanel musicPanel4 = ktvCoreDataModel.LIZ;
                    if (musicPanel4 != null && (orderInfo3 = musicPanel4.getOrderInfo()) != null) {
                        KtvRoomViewModel.yl1(this.LIZ, orderInfo3);
                        return;
                    }
                    return;
                }
                if (curstate instanceof C0PWA) {
                    KtvRoomViewModel ktvRoomViewModel2 = this.LIZ;
                    if (!ktvRoomViewModel2.d.Fl1() && ktvCoreDataModel.LIZ != null) {
                        ktvRoomViewModel2.zl1();
                    }
                    MusicPanel musicPanel5 = ktvCoreDataModel.LIZ;
                    if (musicPanel5 == null || (orderInfo2 = musicPanel5.getOrderInfo()) == null) {
                        return;
                    }
                    KtvRoomViewModel.yl1(this.LIZ, orderInfo2);
                    return;
                }
                if (!(curstate instanceof C0PWB) || (musicPanel = ktvCoreDataModel.LIZ) == null || (orderInfo = musicPanel.getOrderInfo()) == null) {
                    return;
                }
                KtvRoomViewModel.yl1(this.LIZ, orderInfo);
            }
        };
        ktvContext.h.LIZ(this);
        ktvContext.Cl1().getValue().LIZJ(c650320PVz, 5.0f);
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        ktvContext.Cl1().getValue().LIZJ(r4, 5.0f);
    }

    public static void yl1(KtvRoomViewModel ktvRoomViewModel, OrderInfo orderInfo) {
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        IBaseUser user;
        IImageModel avatarThumb;
        IImageModel iImageModelLJIIJ;
        String idString2;
        IImageModel iImageModelLJIIJ2;
        String str = ktvRoomViewModel.f6759t.LIZ;
        InteractiveSongUserInfo interactiveSongUserInfo2 = orderInfo.topUser;
        Object obj = null;
        if (interactiveSongUserInfo2 != null) {
            idString = interactiveSongUserInfo2.getIdString();
        } else {
            idString = null;
        }
        if ((Intrinsics.areEqual(str, idString) && ktvRoomViewModel.f6759t.LIZIZ != null) || (interactiveSongUserInfo = orderInfo.topUser) == null) {
            return;
        }
        IImageModel avatarThumbFlex = interactiveSongUserInfo.getAvatarThumbFlex();
        if ((avatarThumbFlex instanceof IImageModel) && avatarThumbFlex != null && (iImageModelLJIIJ2 = KtvUtilsKt.LJIIJ(avatarThumbFlex)) != null) {
            ktvRoomViewModel.Al1(new ALambdaS238S0300000_15(ktvRoomViewModel, interactiveSongUserInfo, iImageModelLJIIJ2, 12));
            return;
        }
        List<LinkPlayerInfo> onlineUserList = ktvRoomViewModel.e.getLinkEntity().getOnlineUserList();
        if (onlineUserList == null || !(!Lists.isEmpty(onlineUserList))) {
            return;
        }
        Iterator<T> it = onlineUserList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            IBaseUser user2 = ((LinkPlayerInfo) next).getUser();
            if (user2 != null) {
                idString2 = user2.getIdString();
            } else {
                idString2 = null;
            }
            if (Intrinsics.areEqual(idString2, interactiveSongUserInfo.getIdString())) {
                obj = next;
                break;
            }
        }
        LinkPlayerInfo linkPlayerInfo = (LinkPlayerInfo) obj;
        if (linkPlayerInfo == null || (user = linkPlayerInfo.getUser()) == null || (avatarThumb = user.getAvatarThumb()) == null || (iImageModelLJIIJ = KtvUtilsKt.LJIIJ(avatarThumb)) == null) {
            return;
        }
        ktvRoomViewModel.Al1(new ALambdaS238S0300000_15(ktvRoomViewModel, interactiveSongUserInfo, iImageModelLJIIJ, 13));
    }

    public void tl1(C0PVZ from, C0PWA to) {
        InteractiveSongUserInfo interactiveSongUserInfo;
        IImageModel iImageModel;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        AFLambdaS312S0000000_15 cb = AFLambdaS312S0000000_15.get$arr$(184);
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.f.LIZIZ(cb);
        OrderInfo orderInfoLJJ = to.LIZIZ.getMusic().LJJ();
        String strLJI = null;
        if (orderInfoLJJ != null) {
            interactiveSongUserInfo = orderInfoLJJ.topUser;
        } else {
            interactiveSongUserInfo = null;
        }
        this.f.LIZIZ(new KtvRoomViewModel$notifyKtvStageLabelShow$1(false, this, interactiveSongUserInfo));
        Al1(AFLambdaS369S0000000_15.get$arr$(228));
        MusicPanel musicPanel = to.LIZIZ;
        IImageModel avatarImageModel = musicPanel.getAvatarImageModel();
        if (avatarImageModel != null) {
            C0PX9 value = this.C.getValue();
            if (value != null && (iImageModel = value.LIZJ) != null) {
                strLJI = KtvUtilsKt.LJI(iImageModel);
            }
            if (!Intrinsics.areEqual(strLJI, KtvUtilsKt.LJI(avatarImageModel)) && !TextUtils.isEmpty(KtvUtilsKt.LJI(avatarImageModel))) {
                Al1(new ALambdaS238S0300000_15(musicPanel, this, avatarImageModel, 14));
                if (!this.s) {
                    this.s = true;
                }
            }
        }
        zl1();
    }

    public final void sl1(int i, boolean z) {
        IRoom value;
        boolean z2;
        String ownerUserIdString;
        Long lValueOf;
        C0PVZ curState;
        String string;
        String str;
        KtvMusic music;
        String singleSchema;
        Long lValueOf2;
        C0PVZ curState2;
        MusicPanel musicPanelLIZIZ;
        InterfaceC1162204Zt<IRoom> room;
        C0PRG.LIZIZ.getClass();
        C0PRG.LJJIIZI(LinkMonitorData.BusinessClickHotRank, new JSONObject());
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        String strLJJIFFI = null;
        if (interfaceC1591810rPsLJ != null && (room = interfaceC1591810rPsLJ.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        String userType = jl1();
        Lazy lazy = KtvSettingHelper.LJJLIIIJJIZ;
        if (((KtvSingRankConfig) lazy.getValue()).getRankType() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (value != null) {
            ownerUserIdString = value.getOwnerUserIdString();
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            ownerUserIdString = null;
            lValueOf = null;
        }
        BaseCoreViewModel baseCoreViewModel = this.p;
        if (baseCoreViewModel != null) {
            curState = baseCoreViewModel.getCurState();
        } else {
            curState = null;
        }
        boolean z3 = curState instanceof C0PWA;
        Intrinsics.checkNotNullParameter(userType, "userType");
        Pair[] pairArr = new Pair[7];
        String strValueOf = "";
        if (ownerUserIdString == null) {
            ownerUserIdString = "";
        }
        pairArr[0] = TuplesKt.to("anchor_id", ownerUserIdString);
        pairArr[1] = TuplesKt.to("live_type", "voice_live");
        pairArr[2] = TuplesKt.to("function_type", "ktv");
        if (lValueOf == null || (string = lValueOf.toString()) == null) {
            string = "";
        }
        pairArr[3] = TuplesKt.to("room_id", string);
        if (z3) {
            strValueOf = String.valueOf(i);
        }
        pairArr[4] = TuplesKt.to("hotscore", strValueOf);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[5] = TuplesKt.to("if_special_effect", str);
        pairArr[6] = TuplesKt.to("user_type", userType);
        MiddlewareLiveLogger.inst().sendLog("ktv_hotscore_icon_click", MapsKt__MapsKt.hashMapOf(pairArr), IRoom.class, C274780Aj3.class);
        BaseCoreViewModel baseCoreViewModel2 = this.p;
        if (baseCoreViewModel2 != null && (curState2 = baseCoreViewModel2.getCurState()) != null && (musicPanelLIZIZ = curState2.LIZIZ()) != null) {
            music = musicPanelLIZIZ.getMusic();
        } else {
            music = null;
        }
        if (z2) {
            singleSchema = ((KtvSingRankConfig) lazy.getValue()).getRealtimeSchema();
        } else {
            singleSchema = ((KtvSingHotConfig) KtvSettingHelper.LJJJJLL.getValue()).getSingleSchema();
        }
        Pair[] pairArr2 = new Pair[3];
        if (music != null) {
            lValueOf2 = Long.valueOf(music.LJIILIIL());
        } else {
            lValueOf2 = null;
        }
        pairArr2[0] = TuplesKt.to("song_id", String.valueOf(lValueOf2));
        if (music != null) {
            strLJJIFFI = music.LJJIFFI();
        }
        pairArr2[1] = TuplesKt.to("singer_id", String.valueOf(strLJJIFFI));
        pairArr2[2] = TuplesKt.to("enter_from", "icon");
        String strLIZIZ = C1472005il.LIZIZ(singleSchema, MapsKt__MapsKt.mapOf(pairArr2));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schemaUrl:");
        sb.append(strLIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ2 = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvRoomViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb2));
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(C442650HHg.LIZ(), strLIZIZ);
    }
}
