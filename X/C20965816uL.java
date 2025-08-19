package X;

import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS145S0100000_5;
import Y.AObjectS180S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult;
import com.bytedance.android.live.revlink.impl.pk.vm.pk.PkContributorDataContext$1;
import com.bytedance.android.live.revlink.impl.pk.vm.pk.PkContributorDataContext$2;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage;
import com.bytedance.android.livesdk.link.model.IMvpListInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.android.livesdk.message.model.ILinkMicArmiesMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.16uL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20965816uL extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final LiveData<Map<String, PkBaseResult>> b;
    public final LiveData<IBattleStatsMeta> c;
    public final InterfaceC1487320ohL d;
    public final InterfaceC20901816k1 e;
    public final InterfaceC1641590siA f;
    public final InterfaceC1628390sMs g;
    public final C951570alE h;
    public final C951570alE i;
    public final List<IMvpListInfo> j;
    public final IRoom k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS145S0100000_5 f4333m;
    public final AObjectS180S0100000_43 n;

    public final InterfaceC1162704Zy<List<IMvpListInfo.IMvpExtra>> Zk1() {
        return (InterfaceC1162704Zy) this.h.LIZ(this, o[0]);
    }

    public final InterfaceC1162704Zy<List<IMvpListInfo.IMvpExtra>> al1() {
        return (InterfaceC1162704Zy) this.i.LIZ(this, o[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20965816uL.class, "leftMvpRankList", "getLeftMvpRankList()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20965816uL.class, "rightMvpRankList", "getRightMvpRankList()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void bl1(InterfaceC1638720sdX interfaceC1638720sdX) {
        List listEmptyList;
        if (interfaceC1638720sdX instanceof ILinkMicBattleMessageBridge) {
            ((ArrayList) this.j).clear();
            Zk1().setValue(new ArrayList());
            al1().setValue(new ArrayList());
        } else {
            if (!(interfaceC1638720sdX instanceof ILinkMicArmiesMessageBridge)) {
                return;
            }
            ILinkMicArmiesMessage iLinkMicArmiesMessage = (ILinkMicArmiesMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicArmiesMessage.class);
            ((ArrayList) this.j).clear();
            List<IMvpListInfo> list = this.j;
            List<IMvpListInfo> listLIZ = C2528309ok.LIZ(iLinkMicArmiesMessage);
            if (listLIZ == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(listLIZ)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ((ArrayList) list).addAll(listEmptyList);
            cl1(this.j);
        }
    }

    public final void cl1(List<? extends IMvpListInfo> list) {
        List<IMvpListInfo.IMvpExtra> list2;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        ((ArrayList) this.j).clear();
        ((ArrayList) this.j).addAll(arrayList);
        if (arrayList.isEmpty()) {
            Zk1().setValue(new ArrayList());
            al1().setValue(new ArrayList());
            return;
        }
        InterfaceC1162704Zy<List<IMvpListInfo.IMvpExtra>> interfaceC1162704ZyZk1 = Zk1();
        List<IMvpListInfo.IMvpExtra> rankList = ((IMvpListInfo) arrayList.get(0)).getRankList();
        List<IMvpListInfo.IMvpExtra> list3 = null;
        if (rankList != null) {
            list2 = CollectionsKt___CollectionsKt.toList(rankList);
        } else {
            list2 = null;
        }
        interfaceC1162704ZyZk1.setValue(list2);
        if (arrayList.size() >= 2) {
            InterfaceC1162704Zy<List<IMvpListInfo.IMvpExtra>> interfaceC1162704ZyAl1 = al1();
            List<IMvpListInfo.IMvpExtra> rankList2 = ((IMvpListInfo) arrayList.get(1)).getRankList();
            if (rankList2 != null) {
                list3 = CollectionsKt___CollectionsKt.toList(rankList2);
            }
            interfaceC1162704ZyAl1.setValue(list3);
        }
    }

    public C20965816uL(MutableLiveData pkResult, MutableLiveData battleStatsMeta, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA, InterfaceC1628390sMs interfaceC1628390sMs) {
        IRoomBase iRoomBaseSF0;
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        C17G4 roomContext;
        Intrinsics.checkNotNullParameter(pkResult, "pkResult");
        Intrinsics.checkNotNullParameter(battleStatsMeta, "battleStatsMeta");
        this.b = pkResult;
        this.c = battleStatsMeta;
        this.d = interfaceC1487320ohL;
        this.e = interfaceC20901816k1;
        this.f = interfaceC1641590siA;
        this.g = interfaceC1628390sMs;
        this.h = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.i = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.j = new ArrayList();
        PkBaseResult pkBaseResult = PkBaseResult.NOT_FINISH;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        this.k = (IRoom) iRoomBaseSF0;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.l = compositeDisposable;
        AObjectS145S0100000_5 aObjectS145S0100000_5 = new AObjectS145S0100000_5(this, 31);
        this.f4333m = aObjectS145S0100000_5;
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 144);
        this.n = aObjectS180S0100000_43;
        if (interfaceC1641590siA != null) {
            Observable observableI91 = interfaceC1641590siA.i91(C2482809hP.LIZJ(C2482709hO.LJFF), false, null);
            if (observableI91 != null && (disposableSubscribe2 = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new PkContributorDataContext$1(this), 873))) != null) {
                DisposableKt.bind(disposableSubscribe2, compositeDisposable);
            }
            C2482709hO c2482709hO = C2482709hO.LJFF;
            Lazy lazy = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            Observable observableI912 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJJIFFI.getValue(), false, null);
            if (observableI912 != null && (disposableSubscribe = observableI912.subscribe(new AConsumerS130S0100000_43((Function1) new PkContributorDataContext$2(this), 874))) != null) {
                DisposableKt.bind(disposableSubscribe, compositeDisposable);
            }
        }
        pkResult.observeForever(aObjectS180S0100000_43);
        battleStatsMeta.observeForever(aObjectS145S0100000_5);
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 50)), compositeDisposable);
    }
}
