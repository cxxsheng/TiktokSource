package com.bytedance.android.live.liveinteract.plantform.core;

import X.AbstractC19783912Ly;
import X.C0AZA;
import X.C0AZB;
import X.C0AZI;
import X.C0BSG;
import X.C0BZ6;
import X.C0C58;
import X.C0C62;
import X.C0C7H;
import X.C0CAI;
import X.C0CAL;
import X.C0CB7;
import X.C0CBW;
import X.C0CIQ;
import X.C0CKT;
import X.C0PZH;
import X.C0Q4F;
import X.C0Q6W;
import X.C21080117Um;
import X.C21248617yr;
import X.C2530909pA;
import X.C271020Acz;
import X.C274780Aj3;
import X.C280520AsJ;
import X.C294890BaO;
import X.C297730Bey;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C307150BuA;
import X.C307660Buz;
import X.C307960BvT;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C311630C3i;
import X.C313420CAf;
import X.C313670CBe;
import X.C315470CIc;
import X.C668270Q3a;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC294910BaQ;
import X.InterfaceC309910Byc;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.live.liveinteract.plantform.model.MultiLinkFeedStoreData;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.link.model.ILinkerResumeAudienceContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.message.CrossRoomLinkmicUIInfo;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightUpdateContent;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.ugc.live.sdk.message.data.IDataSync;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS14S0000100_6;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS3S0110100_6;
import kotlin.jvm.internal.ALambdaS77S0110000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS93S0100100_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkUserInfoCenterV2 implements ILinkUserInfoCenter<ILinkPlayerInfoBridge>, OnMessageListener {
    public int A;
    public final List<String> B;
    public final Map<String, Boolean> C;
    public boolean D;
    public Disposable E;
    public ILinkerMessageBridge F;
    public final List<ILinkmicInteractEntrance> G;
    public final Map<String, List<ILinkmicInteractEntrance>> H;
    public Integer I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f5926J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final IRoom a;
    public final DataCenter b;
    public final String c;
    public final int d;
    public final CopyOnWriteArrayList<ILinkPlayerInfoBridge> e;
    public CopyOnWriteArrayList<ILinkPlayerInfoBridge> f;
    public final CopyOnWriteArrayList<LinkmicPositionItem> g;
    public final CopyOnWriteArrayList<ILinkPlayerInfoBridge> h;
    public final CopyOnWriteArrayList<ILinkPlayerInfoBridge> i;
    public final CopyOnWriteArrayList<ILinkPlayerInfoBridge> j;
    public final CopyOnWriteArrayList<ILinkPlayerInfoBridge> k;
    public final IMessageManager l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5927m;
    public boolean n;
    public boolean o;
    public final List<C0CAI<ILinkPlayerInfoBridge>> p;
    public final CompositeDisposable q;
    public final Map<String, Long> r;
    public final Boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Set<Integer> f5928t;
    public C0AZI u;
    public long v;
    public long w;
    public final C0AZA x;
    public final boolean y;
    public final C0AZB z;

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final void M(String str) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final List<ILinkPlayerInfoBridge> LIZ() {
        return this.h;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final List<ILinkPlayerInfoBridge> N() {
        return this.f;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final long P() {
        return this.v;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final List<LinkmicPositionItem> Q() {
        return this.g;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final List<ILinkPlayerInfoBridge> getOnlineUserList() {
        return this.e;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final void D() {
        Iterator it = ((ArrayList) this.p).iterator();
        while (it.hasNext()) {
            ((C0CAI) it.next()).LJIIJ(this.e);
        }
    }

    public final void LJJIIZ() {
        Iterator<LinkmicPositionItem> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().setStatus(LinkmicPositionItem.LinkmicPositionStatus.NORMAL.ordinal());
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final Boolean R() {
        int iIntValue;
        boolean z;
        Integer num = this.I;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        if (iIntValue <= this.e.size()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final List<ILinkPlayerInfoBridge> C() {
        CopyOnWriteArrayList<ILinkPlayerInfoBridge> copyOnWriteArrayList = this.h;
        ArrayList arrayList = new ArrayList();
        Iterator<ILinkPlayerInfoBridge> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ILinkPlayerInfoBridge next = it.next();
            CopyOnWriteArrayList<ILinkPlayerInfoBridge> copyOnWriteArrayList2 = this.i;
            Intrinsics.checkNotNull(next);
            if (!LJFF(copyOnWriteArrayList2, r1)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final void E() {
        this.i.clear();
        this.i.addAll(this.h);
        int i = C294890BaO.LIZ;
        if (C0BSG.LIZ()) {
            C297730Bey.h.getClass();
            InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
            if (interfaceC294910BaQLIZIZ != null) {
                interfaceC294910BaQLIZIZ.KZ0();
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final void I() {
        if (C0Q6W.LJLJJI().LJIIL()) {
            this.q.clear();
            this.e.clear();
            ((ArrayList) this.p).clear();
            ((HashMap) this.r).clear();
            this.A = 0;
            ((LinkedHashMap) this.H).clear();
            ((ArrayList) this.G).clear();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final int LIZJ() {
        int i = 0;
        if (Lists.isEmpty(this.e)) {
            return 0;
        }
        Iterator<ILinkPlayerInfoBridge> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ILinkPlayerInfoBridge next = it.next();
            if (next != null && next.getRoleType() != 1) {
                i++;
            }
        }
        return i;
    }

    public final boolean LJ() {
        Config.MixStreamType mixStreamType;
        if (this.s.booleanValue()) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                mixStreamType = interfaceC309910BycLIZ.getMixStreamType();
            } else {
                mixStreamType = null;
            }
            if (mixStreamType == Config.MixStreamType.CLIENT_MIX) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int LJI() {
        CopyOnWriteArrayList<LinkmicPositionItem> copyOnWriteArrayList = this.g;
        int i = 0;
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            Iterator<LinkmicPositionItem> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if ((!TextUtils.isEmpty(it.next().getActiveName())) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    public final int LJIIIZ() {
        LinkmicPositionItem next;
        Iterator<LinkmicPositionItem> it = this.g.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getPositionType() == LinkmicPositionItem.LinkmicPositionType.PERFORMER.ordinal()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LinkmicPositionItem linkmicPositionItem = next;
        if (linkmicPositionItem != null) {
            return (int) linkmicPositionItem.getPosition();
        }
        return -1;
    }

    public final void LJJIL() {
        CopyOnWriteArrayList<ILinkPlayerInfoBridge> copyOnWriteArrayList = this.i;
        ArrayList arrayList = new ArrayList();
        Iterator<ILinkPlayerInfoBridge> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ILinkPlayerInfoBridge next = it.next();
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = next;
            CopyOnWriteArrayList<ILinkPlayerInfoBridge> copyOnWriteArrayList2 = this.h;
            Intrinsics.checkNotNull(iLinkPlayerInfoBridge);
            if (LJFF(copyOnWriteArrayList2, iLinkPlayerInfoBridge)) {
                arrayList.add(next);
            }
        }
        this.i.clear();
        this.i.addAll(arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, X.17yo] */
    public final void LJJIFFI() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        CompositeDisposable compositeDisposable = this.q;
        final C0PZH c0pzhLIZIZ = LinkWRDSHelper.LIZIZ();
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = C21248617yr.LIZLLL(NewPlayerInfoListData.class);
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper$getWrdsObservableForListV2$2
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<NewPlayerInfoListData> singleEmitter) {
                WRDSSettingItem<IRoomLinkMicSyncData> wRDSSettingItemAl1;
                Observable<IRoomLinkMicSyncData> observableLIZLLL;
                Observable<IRoomLinkMicSyncData> observableTake;
                Intrinsics.checkNotNullParameter(singleEmitter, "singleEmitter");
                C0PZH c0pzh = c0pzhLIZIZ;
                if (c0pzh != null && (wRDSSettingItemAl1 = c0pzh.al1()) != null && (observableLIZLLL = wRDSSettingItemAl1.LIZLLL(0L, LinkWRDSHelper.LIZJ())) != null && (observableTake = observableLIZLLL.take(1L)) != null) {
                    observableTake.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis2, (long) singleEmitter, (SingleEmitter<NewPlayerInfoListData>) objectRef, (Ref.ObjectRef<NewPlayerInfoListData>) 21), 217), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis2, (long) singleEmitter, (SingleEmitter<NewPlayerInfoListData>) objectRef, (Ref.ObjectRef<NewPlayerInfoListData>) 22), 217));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        compositeDisposable.add(singleCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS77S0110000_6(this, true, 13), BuildConfig.VERSION_CODE), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 45), BuildConfig.VERSION_CODE)));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final void detach() {
        if (C0Q6W.LJLJJI().LJIIL()) {
            this.o = false;
            IMessageManager iMessageManager = this.l;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(this);
                return;
            }
            return;
        }
        this.q.clear();
        this.e.clear();
        ((ArrayList) this.p).clear();
        ((HashMap) this.r).clear();
        this.o = false;
        IMessageManager iMessageManager2 = this.l;
        if (iMessageManager2 != null) {
            iMessageManager2.removeMessageListener(this);
        }
        this.A = 0;
        ((LinkedHashMap) this.H).clear();
        ((ArrayList) this.G).clear();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final void onEnterBackground() {
        String jSONString;
        C0CIQ c0ciq = new C0CIQ();
        c0ciq.LJIIIIZZ = 100101;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        c0ciq.LJ = currentUserIdStr;
        c0ciq.LJI = C0C58.LJIIL().LJFF;
        c0ciq.LIZIZ = "0";
        c0ciq.LIZJ = "0";
        c0ciq.LIZLLL = "0";
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("shouldUpdateAllGuestActiveStatus", ProfileManager.VERSION));
        if (C309430Bxq.LJJIJIL() && Intrinsics.areEqual(currentUserIdStr, this.a.getOwnerUserIdString()) && LJ()) {
            jSONString = JsonUtil.toJSONString(mapHashMapOf);
        } else {
            jSONString = "";
        }
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSignalV1 onEnterBackground ");
        sb.append(jSONString);
        ALogger.w(str, StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJJIL(100101);
        this.q.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).sendSignalV1(this.a.getId(), GsonProtectorUtils.toJson(GsonHelper.get(), c0ciq), null, null, jSONString).subscribeOn(Schedulers.io()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, c0ciq, 42), BuildConfig.VERSION_CODE), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, c0ciq, this, 12), BuildConfig.VERSION_CODE)));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final void onEnterForeground() {
        String jSONString;
        C0CIQ c0ciq = new C0CIQ();
        c0ciq.LJIIIIZZ = 100102;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        c0ciq.LJ = currentUserIdStr;
        c0ciq.LJI = C0C58.LJIIL().LJFF;
        c0ciq.LIZIZ = "0";
        c0ciq.LIZJ = "0";
        c0ciq.LIZLLL = "0";
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("shouldUpdateAllGuestActiveStatus", ProfileManager.VERSION));
        if (C309430Bxq.LJJIJIL() && Intrinsics.areEqual(currentUserIdStr, this.a.getOwnerUserIdString()) && LJ()) {
            jSONString = JsonUtil.toJSONString(mapHashMapOf);
        } else {
            jSONString = "";
        }
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSignalV1 onEnterForeground ");
        sb.append(jSONString);
        ALogger.w(str, StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJJIL(100102);
        CompositeDisposable compositeDisposable = this.q;
        Observable<AbstractC19783912Ly> observable = ((LinkApi) LiveClient.get().getService(LinkApi.class)).sendSignalV1(this.a.getId(), GsonProtectorUtils.toJson(GsonHelper.get(), c0ciq), null, null, jSONString).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
        compositeDisposable.add(RxCompatKt.LIZJ(observable, new C21080117Um(5, PageSessionHandleDelay.DEFAULT)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, c0ciq, 43), BuildConfig.VERSION_CODE), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, c0ciq, this, 13), BuildConfig.VERSION_CODE)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final void LIZIZ() {
        C0C62 c0c62LJFF;
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIJJ;
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Observable<? extends UserAttr> observableObserveCurrentUserAttr;
        Disposable disposableSubscribe;
        C0PZH c0pzhLIZIZ;
        WRDSSettingItem<IRoomLinkMicSyncData> wRDSSettingItemAl1;
        Observable<IRoomLinkMicSyncData> observable;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIILIIL;
        Object value;
        ILiveRoomBackendUtils liveRoomBackendUtils;
        ILiveRoomBackendUtils liveRoomBackendUtils2;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils;
        InterfaceC1162704Zy<Object> interfaceC1162704ZyLJIIJ;
        MiddlewareRoomContext middlewareRoomContextLIZIZ;
        IDataSync iDataSync;
        Object data;
        Object data2;
        int i;
        Object value2;
        String str;
        InterfaceC1162304Zu interfaceC1162304Zu;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils2;
        InterfaceC1162704Zy<Object> interfaceC1162704ZyLJIIJ2;
        IRoomLinkMicSyncData iRoomLinkMicSyncData;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        if (((Boolean) C0Q6W.LLJJJJJIL.getValue(null, C0Q6W.LIZ[145])).booleanValue() && this.N) {
            ALogger.i(this.c, "repeat attach");
            return;
        }
        this.N = true;
        IMessageManager iMessageManager = this.l;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getKey(), this);
            this.l.addMessageListener(MessageType.LINKER.getKey(), this);
            this.l.addMessageListener(MessageType.LINK_MIC_SIGNAL.getKey(), this);
            this.l.addMessageListener(MessageType.LINKER_CONTRIBUTE_MESSAGE.getKey(), this);
            this.l.addMessageListener(MessageType.LINK_MIC_POSITION.getKey(), this);
        }
        this.o = true;
        String str2 = "click";
        if (C668970Q5s.LJJJJ().LJ() && ((middlewareRoomContextLIZIZ = C313670CBe.LIZIZ()) == null || (interfaceC1162304Zu2 = (InterfaceC1162304Zu) middlewareRoomContextLIZIZ.f6250Y.LIZ(middlewareRoomContextLIZIZ, MiddlewareRoomContext.z8[40])) == null || !((Boolean) interfaceC1162304Zu2.getValue()).booleanValue())) {
            long id = this.a.getId();
            String strLIZ = C280520AsJ.LIZ("RoomLinkMicSyncData", null);
            Map map = (Map) ((ConcurrentHashMap) C280520AsJ.LIZJ).get(Long.valueOf(id));
            if (map != null) {
                iDataSync = (IDataSync) map.get(strLIZ);
            } else {
                iDataSync = null;
            }
            if (C668970Q5s.LJJJJ().LJII()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("内流上下滑WRDS预拉取，dataSync=");
                sb.append(iDataSync);
                ToastUtil.centerToast(StringBuilderCache.release(sb));
            }
            String str3 = this.c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[InnerWRDSPreload] roomId=");
            sb2.append(this.a.getId());
            sb2.append(", get preload wrds data from store, dataSync=");
            sb2.append(iDataSync);
            sb2.append(", data=");
            if (iDataSync != null) {
                data = iDataSync.getData();
            } else {
                data = null;
            }
            sb2.append(data);
            C668270Q3a.LIZ(str3, StringBuilderCache.release(sb2));
            if (iDataSync != null) {
                data2 = iDataSync.getData();
            } else {
                data2 = null;
            }
            if ((data2 instanceof IRoomLinkMicSyncData) && (iRoomLinkMicSyncData = (IRoomLinkMicSyncData) data2) != null) {
                NewPlayerInfoListData newPlayerInfoListData = (NewPlayerInfoListData) C21248617yr.LIZLLL(NewPlayerInfoListData.class);
                newPlayerInfoListData.setMPlayerInfo(iRoomLinkMicSyncData.getMLinkUsers());
                newPlayerInfoListData.setLinkerContentMap(iRoomLinkMicSyncData.getLinkerContentMap());
                newPlayerInfoListData.setLockedPositions(iRoomLinkMicSyncData.getLockedPositions());
                newPlayerInfoListData.setPositions(iRoomLinkMicSyncData.getPositions());
                newPlayerInfoListData.setHasMore(false);
                newPlayerInfoListData.setTotalCount(0L);
                newPlayerInfoListData.setPreOnlineList(new ArrayList());
                LJIIJJI(newPlayerInfoListData, "wrdsPreload");
                i = 0;
            } else {
                i = -1;
            }
            C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
            if (c0c62LJFF2 != null && (interfaceC1162704ZyLJIIJ2 = c0c62LJFF2.LJIIJ()) != null) {
                value2 = interfaceC1162704ZyLJIIJ2.getValue();
            } else {
                value2 = null;
            }
            if (!(value2 instanceof MultiSceneEnterRoomStatisticsUtils) || (multiSceneEnterRoomStatisticsUtils2 = (MultiSceneEnterRoomStatisticsUtils) value2) == null) {
                str = "";
            } else if (multiSceneEnterRoomStatisticsUtils2.LIZ == 1) {
                str = "click";
            } else {
                str = "draw";
            }
            if (str.equals("draw")) {
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status_code", i);
                ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                if ((filter instanceof IMiddlewarePageFilter) && filter != null) {
                    jSONObject.put("enter_from_merge", Mob.CC.getValue("enter_from_merge", filter));
                    jSONObject.put("enter_method", Mob.CC.getValue("enter_method", filter));
                }
                C0CKT.LJIJJ(LinkMonitorData.InnerDrawWRDSPreloadMonitorData, jSONObject, i, null, false, 24);
            }
            MiddlewareRoomContext middlewareRoomContextLIZIZ2 = C313670CBe.LIZIZ();
            if (middlewareRoomContextLIZIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) middlewareRoomContextLIZIZ2.f6250Y.LIZ(middlewareRoomContextLIZIZ2, MiddlewareRoomContext.z8[40])) != null) {
                interfaceC1162304Zu.setValue(Boolean.TRUE);
            }
        }
        if (C0Q4F.LIZ()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C0Q4F.LJ("LinkUserInfoCenterV2", "call getListV2FromBackendApi");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            C0C62 c0c62LJFF3 = C309360Bxj.LJFF();
            if (c0c62LJFF3 != null && (interfaceC1162704ZyLJIIJ = c0c62LJFF3.LJIIJ()) != null) {
                value = interfaceC1162704ZyLJIIJ.getValue();
            } else {
                value = null;
            }
            if ((value instanceof MultiSceneEnterRoomStatisticsUtils) && (multiSceneEnterRoomStatisticsUtils = (MultiSceneEnterRoomStatisticsUtils) value) != null) {
                T t2 = str2;
                if (multiSceneEnterRoomStatisticsUtils.LIZ != 1) {
                    t2 = "draw";
                }
                objectRef.element = t2;
            }
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService != null && (liveRoomBackendUtils2 = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
                liveRoomBackendUtils2.runPreBackend(this.a.getId(), MultiLinkFeedStoreData.class, new ALambdaS93S0100100_6(jCurrentTimeMillis, this, 0));
            }
            IRoomModuleService iRoomModuleService2 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService2 != null && (liveRoomBackendUtils = iRoomModuleService2.getLiveRoomBackendUtils()) != null) {
                ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, this.a.getId(), null, NewPlayerInfoListData.class, new Function0<Unit>() { // from class: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2$getListV2FromBackend$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getListV2FromBackendApi with invalid data, spendTime: ");
                        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        C0Q4F.LIZLLL("LinkUserInfoCenterV2", StringBuilderCache.release(sb3));
                        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                        String str4 = objectRef.element;
                        talkRoomBusinessFullLinkMonitor.getClass();
                        TalkRoomBusinessFullLinkMonitor.LJLJI(-1, -1L, str4);
                        this.L(true);
                        return Unit.INSTANCE;
                    }
                }, null, new Function3<NewPlayerInfoListData, BackendGeneratedData, BackendItem, Unit>() { // from class: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2$getListV2FromBackend$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(NewPlayerInfoListData newPlayerInfoListData2, BackendGeneratedData backendGeneratedData, BackendItem backendItem) throws JSONException {
                        Integer numValueOf;
                        List<IAnchorLinkUserBridge> mPlayerInfo;
                        NewPlayerInfoListData newPlayerInfoListData3 = newPlayerInfoListData2;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getListV2FromBackendApi with valid data, data.size = ");
                        if (newPlayerInfoListData3 != null && (mPlayerInfo = newPlayerInfoListData3.getMPlayerInfo()) != null) {
                            numValueOf = Integer.valueOf(mPlayerInfo.size());
                        } else {
                            numValueOf = null;
                        }
                        sb3.append(numValueOf);
                        sb3.append(" spendTime: ");
                        sb3.append(jCurrentTimeMillis2);
                        C0Q4F.LIZLLL("LinkUserInfoCenterV2", StringBuilderCache.release(sb3));
                        if (newPlayerInfoListData3 != null) {
                            if (!this.M) {
                                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                                String str4 = objectRef.element;
                                talkRoomBusinessFullLinkMonitor.getClass();
                                TalkRoomBusinessFullLinkMonitor.LJLJI(0, jCurrentTimeMillis2, str4);
                                this.M = true;
                            }
                            this.LJIIJJI(newPlayerInfoListData3, "enter_backend");
                            LinkUserInfoCenterV2 linkUserInfoCenterV2 = this;
                            if (!linkUserInfoCenterV2.L) {
                                linkUserInfoCenterV2.LJJIIJ(linkUserInfoCenterV2.e);
                            }
                            this.LJIILLIIL(newPlayerInfoListData3.getVersion(), LinkWRDSHelper.LIZJ());
                        } else {
                            this.L(true);
                            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor2 = TalkRoomBusinessFullLinkMonitor.LIZ;
                            String str5 = objectRef.element;
                            talkRoomBusinessFullLinkMonitor2.getClass();
                            TalkRoomBusinessFullLinkMonitor.LJLJI(-1, -1L, str5);
                        }
                        return Unit.INSTANCE;
                    }
                }, null, null, this.q, false, true, false, 2640, null);
            }
        } else if (!C0Q6W.LJLJJI().LJFF() && C0Q6W.LJJLL()) {
            LJJIFFI();
        } else {
            L(true);
        }
        ReadOnlyProperty readOnlyProperty = C668970Q5s.i0;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[293])).booleanValue() && (((Boolean) C668970Q5s.j0.getValue(null, kPropertyArr[294])).booleanValue() || !C309430Bxq.LJIIL())) {
            LJIILLIIL(0L, PageSessionHandleDelay.DEFAULT);
        }
        C0C62 c0c62LJFF4 = C309360Bxj.LJFF();
        if ((c0c62LJFF4 != null && (interfaceC1162204ZtLJIILIIL = c0c62LJFF4.LJIILIIL()) != null && interfaceC1162204ZtLJIILIIL.getValue().booleanValue()) || ((c0c62LJFF = C309360Bxj.LJFF()) != null && (interfaceC1162204ZtLJIJJ = c0c62LJFF.LJIJJ()) != null && interfaceC1162204ZtLJIJJ.getValue().booleanValue())) {
            z = true;
        } else {
            z = false;
        }
        LJJII("interactiveModeStart", !z);
        this.A = 0;
        this.f5926J = true;
        if (!C0Q6W.LJLJJI().LJFF() && (c0pzhLIZIZ = LinkWRDSHelper.LIZIZ()) != null && (wRDSSettingItemAl1 = c0pzhLIZIZ.al1()) != null && (observable = wRDSSettingItemAl1.LJ) != null && (disposableSubscribe2 = observable.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 265), BuildConfig.VERSION_CODE))) != null) {
            this.q.add(disposableSubscribe2);
        }
        if (((Boolean) KtvSettingHelper.LLIIIILZ.getValue()).booleanValue() && (iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (observableObserveCurrentUserAttr = iMiddlewareUserCenterUser.observeCurrentUserAttr()) != null && (disposableSubscribe = observableObserveCurrentUserAttr.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 262), BuildConfig.VERSION_CODE))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.q);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final void B(C0CAI<ILinkPlayerInfoBridge> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.p).remove(callback);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final void K(C0CAI<ILinkPlayerInfoBridge> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.p).add(callback);
    }

    public final void LJIILL(Throwable th) {
        ALogger.stacktrace(6, "ttlive_link", th.getStackTrace());
    }

    public final String LJIIJ(String str) {
        IBaseUser user;
        String idString;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = z("", str);
        if (iLinkPlayerInfoBridgeZ == null || iLinkPlayerInfoBridgeZ.getUser() == null || (user = iLinkPlayerInfoBridgeZ.getUser()) == null || (idString = user.getIdString()) == null) {
            return "";
        }
        return idString;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final String y(String userId) {
        String interactId;
        Intrinsics.checkNotNullParameter(userId, "userId");
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = z(userId, "");
        if (iLinkPlayerInfoBridgeZ == null || iLinkPlayerInfoBridgeZ.getUser() == null || (interactId = iLinkPlayerInfoBridgeZ.getInteractId()) == null) {
            return "";
        }
        return interactId;
    }

    public static void LJJIII(List list) {
        String linkMicUniqueIdStr;
        String idString;
        Object obj = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                IBaseUser user = ((ILinkPlayerInfoBridge) next).getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, C307660Buz.LIZJ())) {
                    obj = next;
                    break;
                }
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) obj;
            if (iLinkPlayerInfoBridge != null && (linkMicUniqueIdStr = iLinkPlayerInfoBridge.getLinkMicUniqueIdStr()) != null) {
                C0C58.LJIIL().LJIL = linkMicUniqueIdStr;
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final boolean G(String targetUserId) {
        String idString;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Iterator<ILinkPlayerInfoBridge> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ILinkPlayerInfoBridge next = it.next();
            if (next.getUser() != null) {
                IBaseUser user = next.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, targetUserId)) {
                    if (next.getSilenceStatus() == 0) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final int J(int i) {
        LinkmicPositionItem next;
        Iterator<LinkmicPositionItem> it = this.g.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((int) next.getPosition()) == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LinkmicPositionItem linkmicPositionItem = next;
        if (linkmicPositionItem != null) {
            return linkmicPositionItem.getStatus();
        }
        return LinkmicPositionItem.LinkmicPositionStatus.NORMAL.ordinal();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final int LIZLLL(String userId) {
        Object idString;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Iterator<ILinkPlayerInfoBridge> it = this.e.iterator();
        while (true) {
            idString = null;
            if (!it.hasNext()) {
                break;
            }
            ILinkPlayerInfoBridge next = it.next();
            IBaseUser user = next.getUser();
            if (user != null) {
                idString = user.getIdString();
            }
            if (Intrinsics.areEqual(idString, userId)) {
                idString = next;
                break;
            }
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) idString;
        if (iLinkPlayerInfoBridge != null) {
            return iLinkPlayerInfoBridge.getUserPosition();
        }
        return -1;
    }

    public static void LJJ(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                LinkmicPositionItem linkmicPositionItem = (LinkmicPositionItem) it.next();
                if (linkmicPositionItem.getPositionType() == LinkmicPositionItem.LinkmicPositionType.PERFORMER.ordinal()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ThemedCompetitionStatus = ");
                    C307130Bu8.e.getClass();
                    sb.append(C307120Bu7.LJII());
                    sb.append(", performer position = ");
                    sb.append(linkmicPositionItem.getPosition());
                    C307150BuA.LIZ("performerPosition", StringBuilderCache.release(sb));
                }
            }
        }
    }

    public final void LJJIIJZLJL(ILinkerResumeAudienceContent iLinkerResumeAudienceContent) {
        List<IAnchorLinkUserBridge> mLinkUsers;
        List mutableList;
        if (iLinkerResumeAudienceContent != null && (mLinkUsers = iLinkerResumeAudienceContent.getMLinkUsers()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) mLinkUsers)) != null) {
            this.e.addAll(C309430Bxq.LJJL(mutableList, true));
            if (((Boolean) C0Q6W.x4.getValue(null, C0Q6W.LIZ[514])).booleanValue()) {
                Iterator it = ((ArrayList) this.p).iterator();
                while (it.hasNext()) {
                    ((C0CAI) it.next()).LJIIJ(this.e);
                }
                LJJIII(this.e);
            }
        }
    }

    public final void LJJIIZI(int i) {
        LinkmicPositionItem next;
        if (i < 0) {
            i = 0;
        }
        Iterator<LinkmicPositionItem> it = this.g.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((int) next.getPosition()) == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LinkmicPositionItem linkmicPositionItem = next;
        if (linkmicPositionItem == null) {
            LinkmicPositionItem linkmicPositionItem2 = (LinkmicPositionItem) C21248617yr.LIZLLL(LinkmicPositionItem.class);
            linkmicPositionItem2.setVerifyStatus(1);
            linkmicPositionItem2.setPosition(i);
            this.g.add(linkmicPositionItem2);
        } else {
            linkmicPositionItem.setVerifyStatus(1);
        }
        Iterator it2 = ((ArrayList) this.p).iterator();
        while (it2.hasNext()) {
            ((C0CAI) it2.next()).LJIILIIL(this.g);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final IBaseUser H(String userId) {
        String idString;
        IBaseUser user;
        String idString2;
        IBaseUser user2;
        String idString3;
        IBaseUser user3;
        String idString4;
        IBaseUser user4;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Iterator<ILinkPlayerInfoBridge> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ILinkPlayerInfoBridge next = it.next();
            if (next != null && (user4 = next.getUser()) != null) {
                idString4 = user4.getIdString();
            } else {
                idString4 = null;
            }
            if (Intrinsics.areEqual(idString4, userId)) {
                if (next == null) {
                    return null;
                }
                return next.getUser();
            }
        }
        Iterator<ILinkPlayerInfoBridge> it2 = this.h.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ILinkPlayerInfoBridge next2 = it2.next();
            if (next2 != null && (user3 = next2.getUser()) != null) {
                idString3 = user3.getIdString();
            } else {
                idString3 = null;
            }
            if (Intrinsics.areEqual(idString3, userId)) {
                if (next2 == null) {
                    return null;
                }
                return next2.getUser();
            }
        }
        Iterator<ILinkPlayerInfoBridge> it3 = this.j.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            ILinkPlayerInfoBridge next3 = it3.next();
            if (next3 != null && (user2 = next3.getUser()) != null) {
                idString2 = user2.getIdString();
            } else {
                idString2 = null;
            }
            if (Intrinsics.areEqual(idString2, userId)) {
                if (next3 == null) {
                    return null;
                }
                return next3.getUser();
            }
        }
        Iterator<ILinkPlayerInfoBridge> it4 = this.k.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            ILinkPlayerInfoBridge next4 = it4.next();
            if (next4 != null && (user = next4.getUser()) != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, userId)) {
                return next4.getUser();
            }
        }
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final void L(boolean z) {
        if (this.n) {
            return;
        }
        this.n = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
        C0CKT.LJJIFFI(LinkMonitorData.StartListV2, null, 0L, "", new JSONObject(), 98);
        this.q.add(((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getLinkListV2(this.a.getId(), KtExtFunsKt.parseLong(this.a.getOwnerUserIdString()), this.a.getOwnerUserIdString()).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(new ALambdaS77S0110000_6(this, z, 12), 7)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS3S0110100_6(this, jCurrentTimeMillis, z, 0), BuildConfig.VERSION_CODE), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 44), BuildConfig.VERSION_CODE)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIJ(List<ILinkPlayerInfoBridge> list) {
        if (!C0Q6W.LJIIJJI() || this.s.booleanValue() || C0C58.LJIIL().LJJIJL == LinkApplyType.PREPARE_APPLY.getValue()) {
            return;
        }
        int i = C0CBW.LIZ;
        if (C0CBW.LIZ()) {
            C315470CIc c315470CIc = LinkmicApplyFloatWindowManager.y;
            if (C271020Acz.LIZ().f) {
                return;
            }
        }
        if (C0CBW.LIZLLL() || ((Number) C0C7H.LJIIJ().LIZIZ).intValue() > 0) {
            return;
        }
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            String idString = null;
            if (it.hasNext()) {
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) it.next();
                if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null) {
                    IBaseUser user = iLinkPlayerInfoBridge.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    }
                    if (Intrinsics.areEqual(currentUserIdStr, idString)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("removeSelfOnAttach ");
                        sb.append(iLinkPlayerInfoBridge.getLinkStatus());
                        ALogger.e("ttlive_link", StringBuilderCache.release(sb));
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        InteractLinkFullLinkMonitor.LJIJJ("optimize_first_enter_in_list");
                        this.q.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).leave(this.a.getId(), "optimize_first_enter_in_list").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS14S0000100_6(jCurrentTimeMillis, 5), BuildConfig.VERSION_CODE), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 47), BuildConfig.VERSION_CODE)));
                        copyOnWriteArrayList.remove(iLinkPlayerInfoBridge);
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final IBaseUser O(String str) {
        String interactId;
        String interactId2;
        String interactId3;
        String interactId4;
        Iterator<ILinkPlayerInfoBridge> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ILinkPlayerInfoBridge next = it.next();
            if (next != null) {
                interactId4 = next.getInteractId();
            } else {
                interactId4 = null;
            }
            if (Intrinsics.areEqual(interactId4, str)) {
                if (next == null) {
                    return null;
                }
                return next.getUser();
            }
        }
        Iterator<ILinkPlayerInfoBridge> it2 = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ILinkPlayerInfoBridge next2 = it2.next();
            if (next2 != null) {
                interactId3 = next2.getInteractId();
            } else {
                interactId3 = null;
            }
            if (Intrinsics.areEqual(interactId3, str)) {
                if (next2 == null) {
                    return null;
                }
                return next2.getUser();
            }
        }
        Iterator<ILinkPlayerInfoBridge> it3 = this.h.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            ILinkPlayerInfoBridge next3 = it3.next();
            if (next3 != null) {
                interactId2 = next3.getInteractId();
            } else {
                interactId2 = null;
            }
            if (Intrinsics.areEqual(interactId2, str)) {
                if (next3 == null) {
                    return null;
                }
                return next3.getUser();
            }
        }
        Iterator<ILinkPlayerInfoBridge> it4 = this.j.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            ILinkPlayerInfoBridge next4 = it4.next();
            if (next4 != null) {
                interactId = next4.getInteractId();
            } else {
                interactId = null;
            }
            if (Intrinsics.areEqual(interactId, str)) {
                if (next4 == null) {
                    return null;
                }
                return next4.getUser();
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0101, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x010c, code lost:
    
        if (r7.j.size() < r7.d) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x010e, code lost:
    
        r7.j.remove(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0113, code lost:
    
        r7.j.add(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge r8) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.LJIIL(com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge):void");
    }

    public final void LJIL(IJoinChannelResultBridge result) {
        IBaseUser user;
        Intrinsics.checkNotNullParameter(result, "result");
        ILinkerEnterContentBridge iLinkerEnterContentBridge = (ILinkerEnterContentBridge) C21248617yr.LIZLLL(ILinkerEnterContentBridge.class);
        iLinkerEnterContentBridge.setApplyType(result.getApplyType());
        iLinkerEnterContentBridge.setCityEffect(result.getICityEffect());
        iLinkerEnterContentBridge.setMatchEffect(result.getIMatchEffect());
        iLinkerEnterContentBridge.setLinkUsers(result.getLinkedUsers());
        iLinkerEnterContentBridge.setUserIdString(C309430Bxq.LJJJJZI());
        iLinkerEnterContentBridge.setVersion(result.getVersion());
        List<IAnchorLinkUserBridge> linkedUsers = result.getLinkedUsers();
        if (linkedUsers != null && !linkedUsers.isEmpty()) {
            Object obj = null;
            if (((Boolean) C0Q6W.z4.getValue(null, C0Q6W.LIZ[516])).booleanValue()) {
                Iterator<T> it = linkedUsers.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((IAnchorLinkUserBridge) next).getInteractId(), C0C58.LJIIL().LJFF)) {
                        obj = next;
                        break;
                    }
                }
                IAnchorLinkUserBridge iAnchorLinkUserBridge = (IAnchorLinkUserBridge) obj;
                if (iAnchorLinkUserBridge != null && (user = iAnchorLinkUserBridge.getUser()) != null && user.isAnonymous()) {
                    this.b.lambda$put$1("cmd_self_join_channel_anonymous", iAnchorLinkUserBridge);
                }
            }
            LJJIJIIJI(iLinkerEnterContentBridge, linkedUsers);
            boolean zLJJIJL = LJJIJL(linkedUsers, result.getClientUIInfo(), result.getVersion(), "joinChannel");
            LJJIJ(linkedUsers, true);
            if (zLJJIJL) {
                this.u = new C0AZI(System.currentTimeMillis(), "joinChannel", "", null);
                String str = this.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshList from=joinChannel version=");
                sb.append(result.getVersion());
                sb.append(" onOnlineListChanged callback");
                ALogger.w(str, StringBuilderCache.release(sb));
                Iterator it2 = ((ArrayList) this.p).iterator();
                while (it2.hasNext()) {
                    ((C0CAI) it2.next()).LJIIJ(this.e);
                }
                LJJIII(this.e);
                C0C58.LJIIL().LJIJJLI = LIZJ();
                return;
            }
            String str2 = this.c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("list not updated, from=joinChannel version=");
            sb2.append(result.getVersion());
            sb2.append(" current=");
            sb2.append(this.v);
            ALogger.e(str2, StringBuilderCache.release(sb2));
            return;
        }
        String str3 = this.c;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onSelfJoinChannel user list is empty! ");
        sb3.append(iLinkerEnterContentBridge);
        ALogger.e(str3, StringBuilderCache.release(sb3));
    }

    public final void LJJIJLIJ(List<? extends IAnchorLinkUserBridge> list) {
        boolean z;
        String idString;
        String idString2;
        String idString3;
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            } else {
                arrayList.add(C309430Bxq.LJJJLZIJ((IAnchorLinkUserBridge) it.next(), false));
            }
        }
        CopyOnWriteArrayList<ILinkPlayerInfoBridge> copyOnWriteArrayList = this.k;
        if (copyOnWriteArrayList.size() == arrayList.size()) {
            Iterator<ILinkPlayerInfoBridge> it2 = copyOnWriteArrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            Iterator it3 = arrayList.iterator();
            while (it2.hasNext() && it3.hasNext()) {
                ILinkPlayerInfoBridge next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = next;
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) it3.next();
                if (iLinkPlayerInfoBridge.getUser() != null || iLinkPlayerInfoBridge2.getUser() != null) {
                    if (iLinkPlayerInfoBridge.getUser() != null && iLinkPlayerInfoBridge2.getUser() != null) {
                        IBaseUser user = iLinkPlayerInfoBridge.getUser();
                        if (user != null) {
                            idString2 = user.getIdString();
                        } else {
                            idString2 = null;
                        }
                        IBaseUser user2 = iLinkPlayerInfoBridge2.getUser();
                        if (user2 != null) {
                            idString3 = user2.getIdString();
                        } else {
                            idString3 = null;
                        }
                        if (!Intrinsics.areEqual(idString2, idString3)) {
                        }
                    }
                }
            }
            return;
        }
        this.k.clear();
        this.k.addAll(arrayList);
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Iterator<ILinkPlayerInfoBridge> it4 = this.k.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            IBaseUser user3 = it4.next().getUser();
            if (user3 != null) {
                idString = user3.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, currentUserIdStr)) {
                z = true;
                break;
            }
        }
        if (!Intrinsics.areEqual(C0C7H.LJIIJ().LJII.getValue(), Boolean.valueOf(z))) {
            C0C7H.LJIIJ().LJII.setValue(Boolean.valueOf(z));
        }
        if (this.k.size() > this.A) {
            this.A = this.k.size();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x05d7  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    public static boolean LJFF(List list, ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        String idString;
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (it.hasNext()) {
            IBaseUser user = ((ILinkPlayerInfoBridge) it.next()).getUser();
            String idString2 = null;
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
            if (user2 != null) {
                idString2 = user2.getIdString();
            }
            if (Intrinsics.areEqual(idString, idString2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public final ILinkPlayerInfoBridge S(String userId, String str) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Iterator<ILinkPlayerInfoBridge> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ILinkPlayerInfoBridge next = it.next();
            if (LJIILJJIL(userId, str, next)) {
                return next;
            }
        }
        return null;
    }

    public static boolean LJIILIIL(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, ILinkPlayerInfoBridge iLinkPlayerInfoBridge2) {
        String idString;
        if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null && iLinkPlayerInfoBridge2 != null && iLinkPlayerInfoBridge2.getUser() != null) {
            if (TextUtils.isEmpty(iLinkPlayerInfoBridge.getInteractId()) || !TextUtils.equals(iLinkPlayerInfoBridge.getInteractId(), iLinkPlayerInfoBridge2.getInteractId())) {
                IBaseUser user = iLinkPlayerInfoBridge.getUser();
                Intrinsics.checkNotNull(user);
                if (IsNotNullOrEmptyKt.isNotNullOrEmpty(user.getIdString())) {
                    IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
                    String idString2 = null;
                    if (user2 != null) {
                        idString = user2.getIdString();
                    } else {
                        idString = null;
                    }
                    IBaseUser user3 = iLinkPlayerInfoBridge2.getUser();
                    if (user3 != null) {
                        idString2 = user3.getIdString();
                    }
                    if (Intrinsics.areEqual(idString, idString2)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public final ILinkPlayerInfoBridge z(String userId, String str) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Iterator<ILinkPlayerInfoBridge> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ILinkPlayerInfoBridge next = it.next();
            if (LJIILJJIL(userId, str, next)) {
                return next;
            }
        }
        Iterator<ILinkPlayerInfoBridge> it2 = this.h.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ILinkPlayerInfoBridge next2 = it2.next();
            if (LJIILJJIL(userId, str, next2)) {
                return next2;
            }
        }
        Iterator<ILinkPlayerInfoBridge> it3 = this.j.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            ILinkPlayerInfoBridge next3 = it3.next();
            if (LJIILJJIL(userId, str, next3)) {
                return next3;
            }
        }
        if (C309430Bxq.LJIJJ()) {
            Iterator<ILinkPlayerInfoBridge> it4 = this.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
            while (it4.hasNext()) {
                ILinkPlayerInfoBridge next4 = it4.next();
                if (LJIILJJIL(userId, str, next4)) {
                    return next4;
                }
            }
            return null;
        }
        return null;
    }

    public final void LJIILLIIL(long j, long j2) {
        WRDSSettingItem<IRoomLinkMicSyncData> wRDSSettingItemAl1;
        Observable<IRoomLinkMicSyncData> observableLIZLLL;
        Observable<IRoomLinkMicSyncData> observableTake;
        Disposable disposableSubscribe;
        this.K = true;
        C0PZH c0pzhLIZIZ = LinkWRDSHelper.LIZIZ();
        if (c0pzhLIZIZ != null && (wRDSSettingItemAl1 = c0pzhLIZIZ.al1()) != null && (observableLIZLLL = wRDSSettingItemAl1.LIZLLL(j, j2)) != null && (observableTake = observableLIZLLL.take(1L)) != null && (disposableSubscribe = observableTake.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 263), BuildConfig.VERSION_CODE), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 264), BuildConfig.VERSION_CODE))) != null) {
            this.q.add(disposableSubscribe);
        }
    }

    public LinkUserInfoCenterV2(IRoom mRoom, DataCenter mDataCenter) {
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        this.a = mRoom;
        this.b = mDataCenter;
        this.c = "ttlive_link_list";
        this.d = 5;
        this.e = new CopyOnWriteArrayList<>();
        this.f = new CopyOnWriteArrayList<>();
        new Object() { // from class: X.0C3x
            public static final /* synthetic */ int LIZ = 0;

            static {
                new C311770C3w();
            }

            {
                new ArrayList();
                new ArrayList();
                new ArrayList();
            }
        };
        this.g = new CopyOnWriteArrayList<>();
        this.h = new CopyOnWriteArrayList<>();
        this.i = new CopyOnWriteArrayList<>();
        this.j = new CopyOnWriteArrayList<>();
        this.k = new CopyOnWriteArrayList<>();
        this.l = (IMessageManager) mDataCenter.get("data_message_manager");
        this.p = new ArrayList();
        this.q = new CompositeDisposable();
        this.r = new HashMap();
        this.s = (Boolean) mDataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        this.f5928t = SetsKt__SetsKt.setOf((Object[]) new Integer[]{4, 5, 8, 9, 10, 12, 16});
        C0AZA c0azaLJIILJJIL = C0Q6W.LJIILJJIL();
        this.x = c0azaLJIILJJIL;
        this.y = c0azaLJIILJJIL.LIZ;
        this.z = new C0AZB();
        this.B = new ArrayList();
        this.C = new LinkedHashMap();
        this.G = new ArrayList();
        this.H = new LinkedHashMap();
        this.f5926J = true;
        this.K = true;
    }

    public static void LJJIJIIJI(ILinkerEnterContentBridge iLinkerEnterContentBridge, List list) {
        List<String> showEffectUserIdList;
        int applyType;
        String userIdString;
        String idString;
        String idString2;
        String userIdString2;
        String idString3;
        IMatchEffect matchEffect;
        ICityEffect cityEffect;
        Object obj = null;
        if (iLinkerEnterContentBridge != null && (cityEffect = iLinkerEnterContentBridge.getCityEffect()) != null) {
            showEffectUserIdList = cityEffect.getShowEffectUserIdList();
        } else {
            showEffectUserIdList = null;
        }
        Iterator it = list.iterator();
        while (true) {
            applyType = 0;
            if (!it.hasNext()) {
                break;
            }
            IAnchorLinkUserBridge iAnchorLinkUserBridge = (IAnchorLinkUserBridge) it.next();
            IBaseUser user = iAnchorLinkUserBridge.getUser();
            if (user != null) {
                idString2 = user.getIdString();
            } else {
                idString2 = null;
            }
            if (iLinkerEnterContentBridge != null) {
                userIdString2 = iLinkerEnterContentBridge.getUserIdString();
            } else {
                userIdString2 = null;
            }
            if (Intrinsics.areEqual(idString2, userIdString2)) {
                if (iLinkerEnterContentBridge != null) {
                    matchEffect = iLinkerEnterContentBridge.getMatchEffect();
                } else {
                    matchEffect = null;
                }
                iAnchorLinkUserBridge.setMatchEffect(matchEffect);
                iAnchorLinkUserBridge.setJoinUser(true);
            }
            if (showEffectUserIdList != null && !showEffectUserIdList.isEmpty()) {
                IBaseUser user2 = iAnchorLinkUserBridge.getUser();
                if (user2 != null) {
                    idString3 = user2.getIdString();
                } else {
                    idString3 = null;
                }
                if (CollectionsKt___CollectionsKt.contains(showEffectUserIdList, idString3)) {
                    iAnchorLinkUserBridge.setShowCityEffect(true);
                    iAnchorLinkUserBridge.setCityEffect(iLinkerEnterContentBridge.getCityEffect());
                }
            }
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            IAnchorLinkUserBridge iAnchorLinkUserBridge2 = (IAnchorLinkUserBridge) next;
            if (iLinkerEnterContentBridge != null) {
                userIdString = iLinkerEnterContentBridge.getUserIdString();
            } else {
                userIdString = null;
            }
            IBaseUser user3 = iAnchorLinkUserBridge2.getUser();
            if (user3 != null) {
                idString = user3.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(userIdString, idString)) {
                obj = next;
                break;
            }
        }
        IAnchorLinkUserBridge iAnchorLinkUserBridge3 = (IAnchorLinkUserBridge) obj;
        if (iAnchorLinkUserBridge3 != null) {
            if (iLinkerEnterContentBridge != null) {
                applyType = iLinkerEnterContentBridge.getApplyType();
            }
            iAnchorLinkUserBridge3.setApplyType(applyType);
        }
    }

    public final void LJJI(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, ClientUIInfo clientUIInfo) {
        CrossRoomLinkmicUIInfo crossRoomLinkmic;
        String string;
        CrossRoomLinkmicUIInfo crossRoomLinkmic2;
        if (iLinkPlayerInfoBridge == null) {
            return;
        }
        int i = Integer.MIN_VALUE;
        iLinkPlayerInfoBridge.setClientUIPosition(Integer.MIN_VALUE);
        if (!C0CAL.LIZ.getValue().booleanValue()) {
            return;
        }
        String idString = null;
        if (C311630C3i.LIZJ()) {
            String str = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clientUIInfo, processPlayerInfoClientUIPosition, crossRoomLinkmic: ");
            if (clientUIInfo != null && (crossRoomLinkmic2 = clientUIInfo.getCrossRoomLinkmic()) != null) {
                string = crossRoomLinkmic2.toString();
            } else {
                string = null;
            }
            sb.append(string);
            ALogger.d(str, StringBuilderCache.release(sb));
            if (clientUIInfo == null || clientUIInfo.getCrossRoomLinkmic() == null) {
                String str2 = this.c;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("clientUIInfo, processPlayerInfoClientUIPosition, crossRoomLinkmic is null, trace: ");
                sb2.append(Log.getStackTraceString(new Throwable()));
                ALogger.e(str2, StringBuilderCache.release(sb2));
            }
        }
        if (clientUIInfo != null && (crossRoomLinkmic = clientUIInfo.getCrossRoomLinkmic()) != null) {
            Map<String, C2530909pA> userInfoString = crossRoomLinkmic.getUserInfoString();
            if (userInfoString != null) {
                IBaseUser user = iLinkPlayerInfoBridge.getUser();
                if (user != null) {
                    idString = user.getIdString();
                }
                C2530909pA c2530909pA = userInfoString.get(idString);
                if (c2530909pA != null) {
                    i = (int) c2530909pA.b;
                }
            }
            iLinkPlayerInfoBridge.setClientUIPosition(i);
        }
    }

    public final void LJJII(String str, boolean z) {
        if (this.f5927m) {
            return;
        }
        this.f5927m = true;
        if (C0Q6W.LJIIL()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.q.add(((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getLinkWaitingList(this.a.getId(), 50L, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS3S0110100_6(jCurrentTimeMillis, this, z, 1), BuildConfig.VERSION_CODE), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 46), BuildConfig.VERSION_CODE)));
        } else {
            this.q.add(((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getAllList(this.a.getId(), this.a.getOwnerUserIdString(), KtExtFunsKt.parseLong(this.a.getOwnerUserIdString()), 1, 0, false, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS77S0110000_6(this, z, 14), BuildConfig.VERSION_CODE), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 266), BuildConfig.VERSION_CODE)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        r5.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ(java.util.List<? extends com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge> r7, boolean r8) {
        /*
            r6 = this;
            if (r8 == 0) goto L41
            java.util.List<java.lang.String> r0 = r6.B
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r5 = r0.iterator()
        La:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L41
            java.lang.Object r4 = r5.next()
            java.lang.String r0 = "next(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            java.util.Iterator r3 = r7.iterator()
        L1d:
            boolean r0 = r3.hasNext()
            r2 = 0
            if (r0 == 0) goto L3d
            java.lang.Object r1 = r3.next()
            r0 = r1
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L35
            java.lang.String r2 = r0.getIdString()
        L35:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r0 == 0) goto L1d
            if (r1 != 0) goto La
        L3d:
            r5.remove()
            goto La
        L41:
            java.util.Iterator r3 = r7.iterator()
        L45:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L82
            java.lang.Object r0 = r3.next()
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L45
            java.lang.String r2 = r0.getIdString()
            if (r2 == 0) goto L45
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r6.C
            boolean r0 = r0.containsKey(r2)
            if (r0 != 0) goto L45
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            com.bytedance.android.live.liveinteract.plantform.model.UserType r1 = r0.tryGetTargetUserType(r2)
            com.bytedance.android.live.liveinteract.plantform.model.UserType r0 = com.bytedance.android.live.liveinteract.plantform.model.UserType.ANCHOR
            if (r1 != r0) goto L80
            r0 = 1
        L76:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r6.C
            r0.put(r2, r1)
            goto L45
        L80:
            r0 = 0
            goto L76
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.LJJIJ(java.util.List, boolean):void");
    }

    public final void LJIIJJI(NewPlayerInfoListData newPlayerInfoListData, String str) {
        ArrayList<ILinkPlayerInfoBridge> arrayList;
        List<? extends IAnchorLinkUserBridge> listEmptyList;
        List<IAnchorLinkUserBridge> mPlayerInfo = newPlayerInfoListData.getMPlayerInfo();
        if (mPlayerInfo != null) {
            arrayList = C309430Bxq.LJJL(mPlayerInfo, true);
        } else {
            arrayList = new ArrayList<>();
        }
        List<LinkmicPositionItem> positions = newPlayerInfoListData.getPositions();
        ILinkerBaseInfo linkerBaseInfo = newPlayerInfoListData.getLinkerBaseInfo();
        Integer numValueOf = null;
        if (linkerBaseInfo != null) {
            Integer numValueOf2 = Integer.valueOf(linkerBaseInfo.getMaxMemberCount());
            if (numValueOf2.intValue() > 0) {
                this.I = Integer.valueOf(numValueOf2.intValue());
            }
        }
        String str2 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleListV2ResponseData update currentMaxMemberCount=");
        ILinkerBaseInfo linkerBaseInfo2 = newPlayerInfoListData.getLinkerBaseInfo();
        if (linkerBaseInfo2 != null) {
            numValueOf = Integer.valueOf(linkerBaseInfo2.getMaxMemberCount());
        }
        sb.append(numValueOf);
        ALogger.i(str2, StringBuilderCache.release(sb));
        LJJIJLIJ(newPlayerInfoListData.getPreOnlineList());
        if (Lists.isEmpty(arrayList)) {
            return;
        }
        List<IAnchorLinkUserBridge> mPlayerInfo2 = newPlayerInfoListData.getMPlayerInfo();
        if (mPlayerInfo2 == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(mPlayerInfo2)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean zLJJIJL = LJJIJL(listEmptyList, newPlayerInfoListData.getClientUiInfo(), newPlayerInfoListData.getVersion(), str);
        if (LJJIJIIJIL(newPlayerInfoListData.getLinkerContentMap(), newPlayerInfoListData.getClientUiInfo(), newPlayerInfoListData.getVersion(), str, this.f) || zLJJIJL) {
            this.u = new C0AZI(System.currentTimeMillis(), str, "", null);
        }
        this.g.clear();
        if (positions != null) {
            this.g.addAll(positions);
        }
        ALogger.w(this.c, "list onOnlineListChanged callback");
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ, "list_v2_time", 0L, 2, null);
        }
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ2 = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ2 != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ2.LJFF();
        }
        Iterator it = ((ArrayList) this.p).iterator();
        while (it.hasNext()) {
            C0CAI c0cai = (C0CAI) it.next();
            c0cai.LJIILIIL(this.g);
            c0cai.LJIIJ(this.e);
            CopyOnWriteArrayList<ILinkPlayerInfoBridge> selfList = this.e;
            CopyOnWriteArrayList<ILinkPlayerInfoBridge> peerList = this.f;
            Intrinsics.checkNotNullParameter(selfList, "selfList");
            Intrinsics.checkNotNullParameter(peerList, "peerList");
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.addAll(selfList);
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) it2.next();
                Intrinsics.checkNotNull(iLinkPlayerInfoBridge);
                ILinkPlayerInfoBridge iLinkPlayerInfoBridgeCopy = ILinkPlayerInfoBridgeKt.copy(iLinkPlayerInfoBridge);
                iLinkPlayerInfoBridgeCopy.setUserPosition(iLinkPlayerInfoBridgeCopy.getUserPosition() + selfList.size());
                copyOnWriteArrayList.set(copyOnWriteArrayList.indexOf(iLinkPlayerInfoBridge), iLinkPlayerInfoBridgeCopy);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mockPeerList: ");
            sb2.append(copyOnWriteArrayList);
            ALogger.i("LinkRoomMock", StringBuilderCache.release(sb2));
            this.f = peerList;
            c0cai.LJIIL(this.e, peerList);
        }
        LJJIII(this.e);
        C0C58.LJIIL().LJIJJLI = LIZJ();
    }

    public final boolean LJIIZILJ(ILinkerMessageBridge iLinkerMessageBridge, List<? extends IAnchorLinkUserBridge> list) {
        boolean z;
        boolean zLJJIJL;
        Integer numValueOf;
        LinkRoomFightUpdateContent linkRoomFightUpdateContent;
        Iterator<Map.Entry<Long, IRoomLinkerContentBridge>> it;
        Iterator<Map.Entry<Long, IRoomLinkerContentBridge>> it2;
        Map.Entry<Long, IRoomLinkerContentBridge> next;
        IRoomLinkerContentBridge value;
        Collection<IRoomLinkerContentBridge> collectionValues;
        List<IAnchorLinkUserBridge> listEmptyList;
        ClientUIInfo clientUIInfo;
        LinkRoomFightUpdateContent linkRoomFightUpdateContent2;
        List<? extends IAnchorLinkUserBridge> linkedUsers = list;
        ILinkRoomFightUpdateContent linkerCrossRoomUpdateContentExt = iLinkerMessageBridge.getLinkerCrossRoomUpdateContentExt();
        if (linkerCrossRoomUpdateContentExt == null) {
            return false;
        }
        if (linkedUsers == null) {
            linkedUsers = linkerCrossRoomUpdateContentExt.getLinkedUsers();
        }
        if (linkedUsers != null && !linkedUsers.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        ClientUIInfo clientUIInfo2 = null;
        if (!z) {
            if ((linkerCrossRoomUpdateContentExt instanceof LinkRoomFightUpdateContent) && (linkRoomFightUpdateContent2 = (LinkRoomFightUpdateContent) linkerCrossRoomUpdateContentExt) != null) {
                clientUIInfo = linkRoomFightUpdateContent2.getClientUIInfo();
            } else {
                clientUIInfo = null;
            }
            zLJJIJL = LJJIJL(linkedUsers, clientUIInfo, linkerCrossRoomUpdateContentExt.getVersion(), "crossRoomUpdateMsg");
            LJJIJ(linkedUsers, true);
            if (zLJJIJL) {
                this.u = new C0AZI(System.currentTimeMillis(), "crossRoomUpdateMsg", String.valueOf(iLinkerMessageBridge.getMessageId()), null);
            }
        } else {
            zLJJIJL = false;
        }
        List<IAnchorLinkUserBridge> listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        Map<Long, IRoomLinkerContentBridge> linkerContentMap = linkerCrossRoomUpdateContentExt.getLinkerContentMap();
        if (linkerContentMap != null && (it = linkerContentMap.entrySet().iterator()) != null && it.hasNext()) {
            Map<Long, IRoomLinkerContentBridge> linkerContentMap2 = linkerCrossRoomUpdateContentExt.getLinkerContentMap();
            if (linkerContentMap2 != null && linkerContentMap2.size() > 1) {
                Map<Long, IRoomLinkerContentBridge> linkerContentMap3 = linkerCrossRoomUpdateContentExt.getLinkerContentMap();
                if (linkerContentMap3 != null && (collectionValues = linkerContentMap3.values()) != null) {
                    listEmptyList2 = new ArrayList<>();
                    for (IRoomLinkerContentBridge iRoomLinkerContentBridge : collectionValues) {
                        if (iRoomLinkerContentBridge == null || (listEmptyList = iRoomLinkerContentBridge.getLinkedUsers()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        CollectionsKt__MutableCollectionsKt.addAll(listEmptyList2, listEmptyList);
                    }
                } else {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
            } else {
                Map<Long, IRoomLinkerContentBridge> linkerContentMap4 = linkerCrossRoomUpdateContentExt.getLinkerContentMap();
                if (linkerContentMap4 == null || (it2 = linkerContentMap4.entrySet().iterator()) == null || (next = it2.next()) == null || (value = next.getValue()) == null || (listEmptyList2 = value.getLinkedUsers()) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
            }
        }
        Long lValueOf = Long.valueOf(iLinkerMessageBridge.getMessageId());
        String string = linkerCrossRoomUpdateContentExt.toString();
        if (listEmptyList2 != null) {
            numValueOf = Integer.valueOf(listEmptyList2.size());
        } else {
            numValueOf = null;
        }
        C0CB7.LJJJLIIL(numValueOf, lValueOf, string, "_link_room_fight", false);
        if (listEmptyList2 != null && !listEmptyList2.isEmpty()) {
            Map<Long, IRoomLinkerContentBridge> linkerContentMap5 = linkerCrossRoomUpdateContentExt.getLinkerContentMap();
            if ((linkerCrossRoomUpdateContentExt instanceof LinkRoomFightUpdateContent) && (linkRoomFightUpdateContent = (LinkRoomFightUpdateContent) linkerCrossRoomUpdateContentExt) != null) {
                clientUIInfo2 = linkRoomFightUpdateContent.getClientUIInfo();
            }
            boolean zLJJIJIIJIL = LJJIJIIJIL(linkerContentMap5, clientUIInfo2, linkerCrossRoomUpdateContentExt.getVersion(), "crossRoomUpdateMsg", this.f);
            LJJIJ(listEmptyList2, false);
            if (zLJJIJIIJIL) {
                this.u = new C0AZI(System.currentTimeMillis(), "crossRoomUpdateMsg", String.valueOf(iLinkerMessageBridge.getMessageId()), null);
            }
            return true;
        }
        this.f.clear();
        if (!zLJJIJL) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016d A[PHI: r5
      0x016d: PHI (r5v3 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>) = 
      (r5v2 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>)
      (r5v10 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>)
     binds: [B:96:0x016b, B:114:0x016d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJ(com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge r21, java.util.List<? extends com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge> r22) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.LJIJ(com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge, java.util.List):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0105 A[PHI: r3
      0x0105: PHI (r3v4 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>) = 
      (r3v3 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>)
      (r3v8 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>)
     binds: [B:71:0x0103, B:94:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJJ(com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge r23, java.util.List<? extends com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge> r24) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.LJIJJ(com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge, java.util.List):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b9 A[PHI: r7
      0x01b9: PHI (r7v3 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>) = 
      (r7v2 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>)
      (r7v9 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>)
     binds: [B:89:0x01b7, B:110:0x01b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJI(com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge r27, java.util.List<? extends com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge> r28) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.LJIJI(com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge, java.util.List):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x05e8 A[PHI: r2
      0x05e8: PHI (r2v7 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>) = 
      (r2v6 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>)
      (r2v11 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>)
     binds: [B:304:0x05e6, B:331:0x05e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0620  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJJLI(com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge r23, java.util.List<? extends com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge> r24) {
        /*
            Method dump skipped, instructions count: 1577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.LJIJJLI(com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge, java.util.List):boolean");
    }

    public final void LJJIZ(int i, String targetUserId, String str) {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Iterator<ILinkPlayerInfoBridge> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ILinkPlayerInfoBridge next = it.next();
            if (LJIILJJIL(targetUserId, str, next)) {
                next.setSilenceStatus(i);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIILJJIL(java.lang.String r3, java.lang.String r4, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r5) {
        /*
            r2 = 1
            r1 = 0
            if (r3 == 0) goto La
            int r0 = r3.length()
            if (r0 != 0) goto L11
        La:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L11
            return r1
        L11:
            if (r5 == 0) goto L42
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getUser()
            if (r0 == 0) goto L42
            boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r3)
            if (r0 == 0) goto L2f
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getUser()
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.getIdString()
        L29:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L3f
        L2f:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L42
            java.lang.String r0 = r5.getInteractId()
            boolean r0 = android.text.TextUtils.equals(r0, r4)
            if (r0 == 0) goto L42
        L3f:
            return r2
        L40:
            r0 = 0
            goto L29
        L42:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.LJIILJJIL(java.lang.String, java.lang.String, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge):boolean");
    }

    public final void LJJIJIL(List<LinkmicPositionItem> list, boolean z, boolean z2) {
        LinkmicPositionItem next;
        LJJ(list);
        Iterator<LinkmicPositionItem> it = this.g.iterator();
        while (it.hasNext()) {
            LinkmicPositionItem next2 = it.next();
            if (z) {
                next2.setStatus(LinkmicPositionItem.LinkmicPositionStatus.NORMAL.ordinal());
            } else {
                next2.setActiveName("");
                next2.setVerifyStatus(0);
                next2.setPositionType(LinkmicPositionItem.LinkmicPositionType.NORMAL.ordinal());
            }
        }
        if (list != null) {
            for (LinkmicPositionItem linkmicPositionItem : list) {
                Iterator<LinkmicPositionItem> it2 = this.g.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (next.getPosition() == linkmicPositionItem.getPosition()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                LinkmicPositionItem linkmicPositionItem2 = next;
                if (linkmicPositionItem2 == null) {
                    this.g.add(linkmicPositionItem);
                } else if (z) {
                    linkmicPositionItem2.setStatus(linkmicPositionItem.getStatus());
                } else {
                    linkmicPositionItem2.setActiveName(linkmicPositionItem.getActiveName());
                    linkmicPositionItem2.setVerifyStatus(linkmicPositionItem.getVerifyStatus());
                    linkmicPositionItem2.setPositionType(linkmicPositionItem.getPositionType());
                }
            }
        }
        if (z2) {
            Iterator it3 = ((ArrayList) this.p).iterator();
            while (it3.hasNext()) {
                ((C0CAI) it3.next()).LJIILIIL(this.g);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    public final void A(List<? extends IAnchorLinkUserBridge> list, ClientUIInfo clientUIInfo, long j, String api) {
        Intrinsics.checkNotNullParameter(api, "api");
        if (!C0Q6W.LJJJJJL()) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (!LJJIJL(list, clientUIInfo, j, api)) {
                String str = this.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("list not updated, from=");
                sb.append(api);
                sb.append(" version=");
                sb.append(j);
                sb.append(" current=");
                sb.append(this.v);
                ALogger.e(str, StringBuilderCache.release(sb));
                return;
            }
            String str2 = this.c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshList from=");
            sb2.append(api);
            sb2.append(" version=");
            sb2.append(j);
            sb2.append(" onOnlineListChanged callback");
            ALogger.w(str2, StringBuilderCache.release(sb2));
            this.u = new C0AZI(System.currentTimeMillis(), api, "", null);
            Iterator it = ((ArrayList) this.p).iterator();
            while (it.hasNext()) {
                ((C0CAI) it.next()).LJIILJJIL(this.e);
            }
            LJJIII(this.e);
            C0C58.LJIIL().LJIJJLI = LIZJ();
            return;
        }
        String str3 = this.c;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("refreshOnlineUserList list is empty! version=");
        sb3.append(j);
        sb3.append(" from=");
        sb3.append(api);
        ALogger.e(str3, StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJL(java.util.List<? extends com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge> r29, com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r30, long r31, java.lang.String r33) {
        /*
            Method dump skipped, instructions count: 1789
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.LJJIJL(java.util.List, com.bytedance.android.livesdkapi.depend.message.ClientUIInfo, long, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00fd A[PHI: r2
      0x00fd: PHI (r2v7 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>) = 
      (r2v4 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>)
      (r2v9 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>)
      (r2v11 java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge>)
     binds: [B:44:0x00fb, B:42:0x00f5, B:59:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013d  */
    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F(java.util.List<? extends com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge> r19, com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r20, long r21, java.lang.String r23, java.util.Map<java.lang.Long, ? extends com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge> r24) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.F(java.util.List, com.bytedance.android.livesdkapi.depend.message.ClientUIInfo, long, java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r2 != null) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJIIJIL(java.util.Map<java.lang.Long, ? extends com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge> r14, com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r15, long r16, java.lang.String r18, java.util.concurrent.CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge> r19) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.LJJIJIIJIL(java.util.Map, com.bytedance.android.livesdkapi.depend.message.ClientUIInfo, long, java.lang.String, java.util.concurrent.CopyOnWriteArrayList):boolean");
    }
}
