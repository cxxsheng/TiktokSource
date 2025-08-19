package com.bytedance.android.live.profit.redpacket;

import X.C07VH;
import X.C1486800ogV;
import X.C1616840s4F;
import X.C1643170ski;
import X.C1644810snM;
import X.C17HY;
import X.C17O1;
import X.C17ST;
import X.C17SY;
import X.C20878916gK;
import X.C21070817Qx;
import X.C21074917Sm;
import X.C21075117So;
import X.C21075617St;
import X.C21075917Sw;
import X.C21080117Um;
import X.C21102417bH;
import X.C658270Pl8;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS279S0000000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.ConnectableObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.redpacket.RedPacket;
import com.bytedance.android.live.profit.redpacket.RedPacketAction;
import com.bytedance.android.live.profit.redpacket.RedPacketState;
import com.bytedance.android.live.profit.redpacket.api.LuckyBoxApi;
import com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData;
import com.bytedance.android.live.profit.redpacket.trace.RedPacketTraceMonitor;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS1027S0100000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes39.dex */
public final class RedPacketRepository implements C07VH {
    public static final C21075617St y = new C21075617St(500);
    public final RedPacketScope a;
    public final InterfaceC1642330sjM b;
    public final InterfaceC1641580si9 c;
    public final CompositeDisposable d;
    public final Map<String, RedPacketDrawStatus> e;
    public final List<RedPacket> f;
    public final C1616840s4F<List<RedPacket>> g;
    public final C1616840s4F h;
    public final PropertyOwner<Unit> i;
    public final PropertyOwner j;
    public final PropertyOwner<Integer> k;
    public final PropertyOwner l;

    /* renamed from: m, reason: collision with root package name */
    public final PropertyOwner<Boolean> f6055m;
    public final PropertyOwner n;
    public final PropertyOwner<String> o;
    public final PropertyOwner p;
    public final PropertyOwner<List<ILuckyBoxReceiveResult.LuckyBoxResult>> q;
    public final PropertyOwner r;
    public final PropertyOwner<C21075117So> s;

    /* renamed from: t, reason: collision with root package name */
    public final PropertyOwner f6056t;
    public final PropertyOwner<String> u;
    public final PropertyOwner v;
    public final PublishSubject<C17SY> w;
    public final PublishSubject x;

    @Override // X.C07VH
    public final void onStop() {
        this.d.dispose();
        LIZ();
    }

    public final void LJII() {
        CollectionsKt__MutableCollectionsJVMKt.sortWith(this.f, new Comparator<RedPacket>() { // from class: X.17Sc
            @Override // java.util.Comparator
            public final int compare(RedPacket redPacket, RedPacket redPacket2) {
                RedPacket a2 = redPacket;
                RedPacket b = redPacket2;
                Intrinsics.checkNotNullParameter(a2, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                return C21073717Sa.LIZ(a2.getState().getInfo(), b.getState().getInfo());
            }
        });
        this.g.LIZJ(CollectionsKt___CollectionsKt.toMutableList((Collection) this.f));
    }

    public final void LIZ() {
        Iterator it = CollectionsKt___CollectionsKt.toMutableList((Collection) this.f).iterator();
        while (it.hasNext()) {
            ((RedPacket) it.next()).LIZIZ(RedPacketAction.Dispose.INSTANCE);
        }
        ((ArrayList) this.f).clear();
        ((LinkedHashMap) this.e).clear();
    }

    public final void LIZLLL() {
        RxUtilKt.LIZIZ(RedPacketApiDataSource.LIZIZ(this.b.k6().getId()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 219), 131), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 220), 131)), this.d);
    }

    @Override // X.C07VH
    public final void onStart() {
        if (this.a.getRedPacketContext().LIZ) {
            return;
        }
        if (C21070817Qx.LIZ("luckybox")) {
            ((C17O1) C658270Pl8.LIZ(C17O1.class)).Rq(this.b.k6().getRoomId(), ILuckyBoxResponseData.class, new ALambdaS874S0100000_43(this, 44), null, null, new ALambdaS1027S0100000_43(this, 7), this.d);
        } else {
            LIZLLL();
        }
        RedPacketIMDataSource redPacketIMDataSource = new RedPacketIMDataSource(this.c, this.d);
        RxUtilKt.LIZIZ(redPacketIMDataSource.c.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 221), 131)), this.d);
        RxUtilKt.LIZIZ(redPacketIMDataSource.g.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 222), 131)), this.d);
        RxUtilKt.LIZIZ(redPacketIMDataSource.i.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 223), 131)), this.d);
        RxUtilKt.LIZIZ(redPacketIMDataSource.k.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 224), 131)), this.d);
        RxUtilKt.LIZIZ(redPacketIMDataSource.f6052m.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 225), 131)), this.d);
    }

    public final void LJFF(String redPacketId) {
        Intrinsics.checkNotNullParameter(redPacketId, "redPacketId");
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            RedPacket redPacket = (RedPacket) it.next();
            if (Intrinsics.areEqual(redPacket.getState().getInfo().LIZ, redPacketId)) {
                redPacket.LIZIZ(new RedPacketAction.MarkRushed(C21075917Sw.LIZ));
            }
        }
        LJII();
    }

    public final RedPacket LIZIZ(C17SY c17sy) {
        RedPacket redPacket;
        C21075617St c21075617StLIZLLL = RedPacketUtilsKt.LIZLLL();
        if (c17sy.LIZIZ == 2) {
            this.e.put(c17sy.LIZ, RedPacketDrawStatus.JOINED);
        }
        if (c21075617StLIZLLL.compareTo(c17sy.LJ) < 0) {
            redPacket = new RedPacket(new RedPacketState.Waiting(c17sy));
        } else if (c21075617StLIZLLL.compareTo(c17sy.LJFF) < 0) {
            redPacket = new RedPacket(new RedPacketState.Available(c17sy));
        } else {
            redPacket = new RedPacket(new RedPacketState.Expired(c17sy));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createRedPacket ");
        sb.append(redPacket);
        C20878916gK.LJ("ttlive_red_packet", StringBuilderCache.release(sb));
        return redPacket;
    }

    public final void LJIIIIZZ(RedPacket redPacket) {
        Observable observableStartWith = redPacket.LIZIZ.map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(66), 30)).startWith((Observable<R>) redPacket.getState());
        Intrinsics.checkNotNullExpressionValue(observableStartWith, "startWith(...)");
        ConnectableObservableCompat connectableObservableCompatLIZIZ = RxCompatKt.LIZIZ(observableStartWith);
        C21102417bH.LIZ(redPacket.getState().getInfo().LJFF.LIZJ(RedPacketUtilsKt.LIZLLL()), y).takeUntil(connectableObservableCompatLIZIZ.filter(new C21074917Sm(AFLambdaS402S0000000_43.get$arr$(64)))).filter(new C21074917Sm((RedPacketRepository$setupRedPacket$2) new Function1<Long, Boolean>() { // from class: com.bytedance.android.live.profit.redpacket.RedPacketRepository$setupRedPacket$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                boolean z;
                Long it = l;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.longValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        })).take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(redPacket, 226), 131));
        connectableObservableCompatLIZIZ.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(redPacket, this, 43), 131));
        connectableObservableCompatLIZIZ.connect();
    }

    public final void LJIIIZ(List<C17SY> list) {
        Object next;
        int i;
        LIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZIZ((C17SY) it.next()));
        }
        ((ArrayList) this.f).addAll(arrayList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            LJIIIIZZ((RedPacket) it2.next());
        }
        LJII();
        LIZJ(LuckyBoxApi.ReceiveReqType.REQ_TYPE_NORMAL.getValue(), arrayList);
        DataCenter dataCenter = this.b.getDataCenter();
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) dataCenter.get("click_red_packet_from_preview", (String) bool);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check red packet from preview: ");
        sb.append(bool2);
        ALogger.i("RedPacketRepository", StringBuilderCache.release(sb));
        if (bool2.booleanValue()) {
            this.b.getDataCenter().lambda$put$1("click_red_packet_from_preview", bool);
            this.f6055m.onNext(Boolean.TRUE);
            this.f6055m.onComplete();
        }
        PropertyOwner<Integer> propertyOwner = this.k;
        Iterator<T> it3 = list.iterator();
        if (!it3.hasNext()) {
            next = null;
        } else {
            next = it3.next();
            if (it3.hasNext()) {
                int i2 = ((C17SY) next).LJIIIZ;
                do {
                    Object next2 = it3.next();
                    int i3 = ((C17SY) next2).LJIIIZ;
                    if (i2 < i3) {
                        next = next2;
                        i2 = i3;
                    }
                } while (it3.hasNext());
            }
        }
        C17SY c17sy = (C17SY) next;
        if (c17sy != null) {
            i = c17sy.LJIIIZ;
        } else {
            i = 0;
        }
        propertyOwner.LIZJ(Integer.valueOf(i));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((C17SY) it4.next()).LIZ);
        }
        linkedHashMap.put("boxId", arrayList2);
        RedPacketTraceMonitor.LIZ(RedPacketTraceMonitor.EventName.TTLIVE_PUBLISH_RED_PACKET.getEventName(), RedPacketTraceMonitor.Step.BOX_LIST_UPDATE.getStep(), linkedHashMap);
    }

    public final void LIZJ(int i, List list) {
        if (C17ST.LIZ() != 0 && C17ST.LIZ() != 2) {
            C21075617St c21075617StLIZLLL = RedPacketUtilsKt.LIZLLL();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                RedPacket redPacket = (RedPacket) obj;
                if (this.e.containsKey(redPacket.getState().getInfo().LIZ) && redPacket.getState().getInfo().LIZLLL.compareTo(C21075617St.g) > 0 && c21075617StLIZLLL.compareTo(redPacket.getState().getInfo().LJ) >= 0) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                C20878916gK.LJ("RedPacketRepository", "receive request: no awarded red packets");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                RedPacket redPacket2 = (RedPacket) next;
                if (((LinkedHashMap) this.e).get(redPacket2.getState().getInfo().LIZ) != RedPacketDrawStatus.UNREWARDED || redPacket2.getState().getInfo().LJIJI) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((RedPacket) it2.next()).getState().getInfo().LIZ);
            }
            if (!arrayList3.isEmpty()) {
                C17HY c17hy = C17HY.LIZ;
                C1643170ski c1643170ski = new C1643170ski();
                c17hy.getClass();
                C1644810snM c1644810snM = new C1644810snM(c1643170ski.LJ);
                c1644810snM.LIZ("box_id_str", CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                c1644810snM.LIZ("req_type", Integer.valueOf(i).toString());
                Observable map = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/luckybox/receive/", TypesJVMKt.getJavaType(Reflection.typeOf(ILuckyBoxReceiveResult.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(56), 28));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                C21080117Um c21080117UmRxRetryHelper = RxUtil.rxRetryHelper(3, 1000L);
                Intrinsics.checkNotNullExpressionValue(c21080117UmRxRetryHelper, "rxRetryHelper(...)");
                Single singleSingleOrError = RxUtilKt.LJ(RxCompatKt.LIZJ(map, c21080117UmRxRetryHelper)).singleOrError();
                Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
                RxUtilKt.LIZIZ(singleSingleOrError.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 218), 131), new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43((List) arrayList3, (List<String>) this, (RedPacketRepository) 41), 131)), this.d);
            }
        }
    }

    public RedPacketRepository(RedPacketScope redPacketScope, InterfaceC1642330sjM roomDataService, InterfaceC1641580si9 messageService) {
        Intrinsics.checkNotNullParameter(redPacketScope, "redPacketScope");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        this.a = redPacketScope;
        this.b = roomDataService;
        this.c = messageService;
        this.d = new CompositeDisposable();
        this.e = new LinkedHashMap();
        this.f = new ArrayList();
        List initialValue = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        C1616840s4F<List<RedPacket>> c1616840s4F = new C1616840s4F<>(initialValue, new AObjectS279S0000000_43(2));
        this.g = c1616840s4F;
        this.h = c1616840s4F;
        PropertyOwner<Unit> propertyOwner = new PropertyOwner<>(Unit.INSTANCE);
        this.i = propertyOwner;
        this.j = propertyOwner;
        PropertyOwner<Integer> propertyOwner2 = new PropertyOwner<>(0);
        this.k = propertyOwner2;
        this.l = propertyOwner2;
        PropertyOwner<Boolean> propertyOwner3 = new PropertyOwner<>(Boolean.FALSE);
        this.f6055m = propertyOwner3;
        this.n = propertyOwner3;
        PropertyOwner<String> propertyOwner4 = new PropertyOwner<>("");
        this.o = propertyOwner4;
        this.p = propertyOwner4;
        PropertyOwner<List<ILuckyBoxReceiveResult.LuckyBoxResult>> propertyOwner5 = new PropertyOwner<>(CollectionsKt__CollectionsKt.emptyList());
        this.q = propertyOwner5;
        this.r = propertyOwner5;
        PropertyOwner<C21075117So> propertyOwner6 = new PropertyOwner<>(new C21075117So(null, null, null));
        this.s = propertyOwner6;
        this.f6056t = propertyOwner6;
        PropertyOwner<String> propertyOwner7 = new PropertyOwner<>("");
        this.u = propertyOwner7;
        this.v = propertyOwner7;
        PublishSubject<C17SY> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.w = publishSubjectCreate;
        this.x = publishSubjectCreate;
    }
}
