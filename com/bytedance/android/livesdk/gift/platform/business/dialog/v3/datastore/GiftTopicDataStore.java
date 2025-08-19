package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import X.C07VH;
import X.C100R;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1611370rvQ;
import X.C1643770slg;
import X.C1643860slp;
import X.C1646440spz;
import X.C1646760sqV;
import X.C1649330sue;
import X.C1650200sw3;
import X.C1652380szZ;
import X.C1652790t0E;
import X.C20924216nd;
import X.C20936016pX;
import X.C21116817db;
import X.C21117317dg;
import X.C658270Pl8;
import X.InterfaceC1645700son;
import X.InterfaceC1652600szv;
import X.InterfaceC20867216eR;
import X.InterfaceC21118217dp;
import Y.AConsumerS120S0100000_33;
import Y.AFunctionS465S0100000_33;
import android.text.format.DateUtils;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.model.IGiftTopic;
import com.bytedance.android.livesdk.gift.model.IScrollPageNameInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopicShowFrom;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollGuideStatus;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftTopicDataStore extends BaseMVIDataStore<GiftTopicDataStore> implements C07VH, InterfaceC1652600szv {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final C1643860slp e;
    public final C1643770slg f;
    public final GiftSearchDataStore g;
    public final CompositeDisposable h;
    public final ReadOnlyProperty i;
    public final ReadOnlyProperty j;
    public final ReadOnlyProperty k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC21118217dp f6483m;
    public final InterfaceC21118217dp n;
    public final InterfaceC21118217dp o;
    public final InterfaceC21118217dp p;
    public final BehaviorSubject<Map<String, Object>> q;
    public final BehaviorSubject<Long> r;
    public final ReadOnlyProperty s;

    /* renamed from: t, reason: collision with root package name */
    public final ReadOnlyProperty f6484t;
    public final InterfaceC21118217dp u;
    public final InterfaceC21118217dp v;
    public long w;
    public Pair<Long, Long> x;
    public long y;

    @Override // X.InterfaceC1652600szv
    public final void clickSearch() {
        this.g.LJIIIIZZ();
    }

    @Override // X.C07VH
    public final void onStop() {
        this.h.clear();
    }

    @Override // com.bytedance.android.anya.BaseMVIDataStore
    public final boolean LIZJ() {
        C1650200sw3.LIZ.getClass();
        return C1650200sw3.LIZ();
    }

    public final InterfaceC21118217dp<GiftTopicDataStore, Pair<Long, IGiftTopic>> LJIILIIL() {
        return (InterfaceC21118217dp) this.j.getValue(this, z[1]);
    }

    public final InterfaceC21118217dp<GiftTopicDataStore, Pair<Long, List<IGiftTopic>>> LJIILJJIL() {
        return (InterfaceC21118217dp) this.i.getValue(this, z[0]);
    }

    public final InterfaceC21118217dp<GiftTopicDataStore, GiftTopicShowFrom> LJIILL() {
        return (InterfaceC21118217dp) this.k.getValue(this, z[2]);
    }

    public final InterfaceC21118217dp<GiftTopicDataStore, Boolean> LJIIZILJ() {
        return (InterfaceC21118217dp) this.l.getValue(this, z[3]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Long, IGiftTopic> LJIJ() {
        return (Pair) this.o.getValue(this, z[6]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Long, List<IGiftTopic>> LJIJI() {
        return (Pair) this.f6483m.getValue(this, z[4]);
    }

    public final void LJJ() {
        LIZLLL(null, new ALambdaS916S0100000_32(this, 310));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIJJ() {
        return ((Boolean) this.n.getValue(this, z[5])).booleanValue();
    }

    @Override // X.InterfaceC1652600szv
    public final Observable<C100R> observeCurrentSelectTopic() {
        Observable map = this.r.map(new AFunctionS465S0100000_33(AFLambdaS396S0000000_38.get$arr$(16), 0));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1652600szv
    public final Observable<C1652380szZ> observeTopicDataChange() {
        Observable map = this.q.map(new AFunctionS465S0100000_33(new ALambdaS916S0100000_32(this, 308), 0));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJJII() {
        Preference preference = C1649330sue.LJLLLL;
        KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
        if (!DateUtils.isToday(((Number) preference.getValue(null, kPropertyArr[92])).longValue())) {
            preference.setValue(null, kPropertyArr[92], Long.valueOf(System.currentTimeMillis()));
            C1649330sue.LJLLLLLL.setValue(null, kPropertyArr[93], new HashMap());
            C1649330sue.LJLZ.setValue(null, kPropertyArr[94], Boolean.FALSE);
        }
    }

    public final IScrollPageNameInfo LJIILLIIL() {
        long j = this.w;
        if (j == 0 || (j > 0 && System.currentTimeMillis() < this.w + C1652790t0E.LIZ(C1646440spz.LJIIJJI()))) {
            return (IScrollPageNameInfo) this.v.getValue(this, z[11]);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, Object> LJIIJJI() {
        long id;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Constants.EXTRA_KEY_TOPICS, LJIJI().getSecond());
        linkedHashMap.put("page_type", LJIJI().getFirst());
        IGiftTopic second = LJIJ().getSecond();
        if (second != null) {
            id = second.getId();
        } else {
            id = -1;
        }
        linkedHashMap.put("selected_topic_id", Long.valueOf(id));
        linkedHashMap.put("show_from", ((GiftTopicShowFrom) this.p.getValue(this, z[7])).getFrom());
        return linkedHashMap;
    }

    @Override // X.C07VH
    public final void onStart() {
        if (C1646760sqV.LJFF() && C1646760sqV.LIZJ()) {
            LJJII();
            long jLIZJ = C1646440spz.LJIIJJI().LIZJ();
            if (jLIZJ > 0) {
                RxUtilKt.LIZIZ(Observable.timer(jLIZJ, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS916S0100000_32(this, 309), 6)), this.h);
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftTopicDataStore.class, "currentShowTopicList", "getCurrentShowTopicList()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftTopicDataStore.class, "currentSelectTopic", "getCurrentSelectTopic()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftTopicDataStore.class, "currentTopicShowFrom", "getCurrentTopicShowFrom()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftTopicDataStore.class, "topShowStatus", "getTopShowStatus()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftTopicDataStore.class, "_currentShowTopicList", "get_currentShowTopicList()Lkotlin/Pair;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GiftTopicDataStore.class, "_topShowStatus", "get_topShowStatus()Z", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GiftTopicDataStore.class, "_currentSelectedTopic", "get_currentSelectedTopic()Lkotlin/Pair;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(GiftTopicDataStore.class, "_currentTopicShowFrom", "get_currentTopicShowFrom()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v3/stateMachine/GiftTopicShowFrom;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(GiftTopicDataStore.class, "interactPageScrollGuideShowStatus", "getInteractPageScrollGuideShowStatus()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(GiftTopicDataStore.class, "interactPageScrollGuideInfo", "getInteractPageScrollGuideInfo()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(GiftTopicDataStore.class, "_interactPageScrollGuideShowStatus", "get_interactPageScrollGuideShowStatus()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v3/stateMachine/ScrollGuideStatus;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(GiftTopicDataStore.class, "_interactPageScrollGuideInfo", "get_interactPageScrollGuideInfo()Lcom/bytedance/android/livesdk/gift/model/IScrollPageNameInfo;", 0);
        Reflection.property1(propertyReference1Impl12);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    public final void LJJI(long j) {
        this.y = j;
        LIZLLL("selectTabChange", new ALambdaS58S0100100_32(this, j, 10));
    }

    public final void LJIIIZ(boolean z2) {
        if (!C1646760sqV.LJFF()) {
            return;
        }
        if ((!LJIJI().getSecond().isEmpty()) && z2) {
            LIZLLL(null, new ALambdaS916S0100000_32(this, 305));
        } else {
            LIZLLL(null, new ALambdaS916S0100000_32(this, 306));
        }
    }

    public final void LJIIJ(long j) {
        if (C1646760sqV.LJFF() && LJIJI().getFirst().longValue() == j && (!LJIJI().getSecond().isEmpty())) {
            LIZLLL(null, new ALambdaS916S0100000_32(this, 307));
        }
    }

    public final void LJIL(int i) {
        Pair<Long, Long> pair = null;
        if (i == 15) {
            IScrollPageNameInfo iScrollPageNameInfoLJIILLIIL = LJIILLIIL();
            if (iScrollPageNameInfoLJIILLIIL != null) {
                pair = new Pair<>(Long.valueOf(i), Long.valueOf(iScrollPageNameInfoLJIILLIIL.getRelatedTopicId()));
            }
            this.x = pair;
            return;
        }
        this.x = null;
    }

    public static void LJJIFFI(GiftTopicShowFrom giftTopicShowFrom) {
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZ("show_from", giftTopicShowFrom.getFrom());
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_find_cluster_bar_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.InterfaceC1652600szv
    public final void selectTopic(long j, long j2) {
        LIZLLL(null, new ALambdaS58S0100100_32(this, j, 11));
    }

    public final void LJIIIIZZ(ScrollGuideStatus status, IScrollPageNameInfo iScrollPageNameInfo) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (C1646760sqV.LJ() || !C1646760sqV.LIZJ()) {
            return;
        }
        if (status == ScrollGuideStatus.END) {
            this.w = System.currentTimeMillis();
        }
        InterfaceC21118217dp interfaceC21118217dp = this.u;
        KProperty<?>[] kPropertyArr = z;
        if (status != interfaceC21118217dp.getValue(this, kPropertyArr[10]) || !Intrinsics.areEqual(iScrollPageNameInfo, this.v.getValue(this, kPropertyArr[11]))) {
            LIZLLL(null, new ALambdaS255S0300000_32(status, iScrollPageNameInfo, this, 24));
        }
    }

    public GiftTopicDataStore(C1643860slp topicRepo, C1643770slg giftListService, GiftSearchDataStore giftSearchDataStore) {
        Intrinsics.checkNotNullParameter(topicRepo, "topicRepo");
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        Intrinsics.checkNotNullParameter(giftSearchDataStore, "giftSearchDataStore");
        this.e = topicRepo;
        this.f = giftListService;
        this.g = giftSearchDataStore;
        this.h = new CompositeDisposable();
        C21117317dg c21117317dgLIZ = LJFF(new Pair(-1L, CollectionsKt__CollectionsKt.emptyList())).LIZ();
        KProperty<Object>[] kPropertyArr = z;
        this.i = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.j = LJFF(new Pair(-1L, null)).LIZ().LIZ(kPropertyArr[1]);
        this.k = LJFF(GiftTopicShowFrom.UNKNOWN).LIZ().LIZ(kPropertyArr[2]);
        this.l = LJFF(Boolean.FALSE).LIZ().LIZ(kPropertyArr[3]);
        this.f6483m = LJIILJJIL();
        this.n = LJIIZILJ();
        this.o = LJIILIIL();
        this.p = LJIILL();
        BehaviorSubject<Map<String, Object>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.q = behaviorSubjectCreate;
        BehaviorSubject<Long> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.r = behaviorSubjectCreate2;
        C21116817db c21116817dbLIZ = LJFF(ScrollGuideStatus.IDLE).LIZ().LIZ(kPropertyArr[8]);
        this.s = c21116817dbLIZ;
        C21116817db c21116817dbLIZ2 = LJII(null).LIZ().LIZ(kPropertyArr[9]);
        this.f6484t = c21116817dbLIZ2;
        this.u = (InterfaceC21118217dp) c21116817dbLIZ.getValue(this, kPropertyArr[8]);
        this.v = (InterfaceC21118217dp) c21116817dbLIZ2.getValue(this, kPropertyArr[9]);
        Intrinsics.checkNotNullExpressionValue(BehaviorSubject.create(), "create(...)");
    }
}
