package com.bytedance.android.live.ktv.common.karaokestation.viewmodel;

import X.C0ATK;
import X.C0BZ7;
import X.C0C07;
import X.C0E5W;
import X.C12M5;
import X.C268710AYg;
import X.C269880Ab9;
import X.C270860Acj;
import X.C271280AdP;
import X.C271290AdQ;
import X.C271300AdR;
import X.C271310AdS;
import X.C271320AdT;
import X.C271380AdZ;
import X.C289910BHu;
import X.InterfaceC270380Abx;
import X.InterfaceC271260AdN;
import X.InterfaceC271390Ada;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.KtvCommonModel;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.live.ktv.common.model.KtvMode;
import com.bytedance.android.live.ktv.common.model.api.GetListenSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetTabListResponse;
import com.bytedance.android.live.ktv.common.model.api.PlaylistLabel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.ALambdaS0S1300100_5;
import kotlin.jvm.internal.ALambdaS0S2302400_5;
import kotlin.jvm.internal.ALambdaS1S0301100_5;
import kotlin.jvm.internal.ALambdaS22S0200100_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommonOrderSongViewModel extends ViewModel implements InterfaceC271390Ada {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f5811m = 0;
    public final InterfaceC271260AdN a;
    public final Map<Integer, Boolean> b;
    public final Lazy c;
    public final Map<String, Boolean> d;
    public final Map<Integer, C271290AdQ> e;
    public final Map<String, String> f;
    public final C271300AdR g;
    public final MutableLiveData<Pair<Integer, UpdateTabType>> h;
    public final MutableLiveData<Pair<C271280AdP, List<C270860Acj>>> i;
    public final MutableLiveData<C270860Acj> j;
    public final Map<Integer, C271280AdP> k;
    public final MutableLiveData<List<C270860Acj>> l;

    @Override // X.InterfaceC271390Ada
    public final void clearData() {
    }

    @Override // X.InterfaceC271390Ada
    public final int ls0() {
        return this.a.LJII();
    }

    public CommonOrderSongViewModel() {
        this(new InterfaceC271260AdN() { // from class: X.0Ack
            @Override // X.InterfaceC271260AdN
            public final void Di(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            @Override // X.InterfaceC271260AdN
            public final String LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC271260AdN
            public final String LJ() {
                return null;
            }

            @Override // X.InterfaceC271260AdN
            public final C0BZ7 LJI() {
                return null;
            }

            @Override // X.InterfaceC271260AdN
            public final int LJII() {
                return -1;
            }

            @Override // X.InterfaceC271260AdN
            public final void LJJIJIL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
            }

            @Override // X.InterfaceC271260AdN
            public final void LJJJJIZL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
            }

            @Override // X.InterfaceC271260AdN
            public final String ej() {
                return "";
            }

            @Override // X.InterfaceC271260AdN
            public final C270900Acn getRoomInfo() {
                return new C270900Acn(0);
            }

            @Override // X.InterfaceC271260AdN
            public final Map<String, C270860Acj> LIZJ(C271280AdP firstLevelTabData) {
                Intrinsics.checkNotNullParameter(firstLevelTabData, "firstLevelTabData");
                return null;
            }

            @Override // X.InterfaceC271260AdN
            public final void Q3(C270860Acj secondLevelTabData) {
                Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
            }

            @Override // X.InterfaceC271260AdN
            public final void Vc(MusicPanel musicPanel) {
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
            }

            @Override // X.InterfaceC271260AdN
            public final void g4(C271280AdP firstLevelTabData) {
                Intrinsics.checkNotNullParameter(firstLevelTabData, "firstLevelTabData");
            }

            @Override // X.InterfaceC271260AdN
            public final void LIZ(C271280AdP firstLevelTabData, List<PlaylistLabel> list) {
                Intrinsics.checkNotNullParameter(firstLevelTabData, "firstLevelTabData");
            }

            @Override // X.InterfaceC271260AdN
            public final void LIZIZ(boolean z, Throwable th, C270860Acj secondLevelTabData, long j) {
                Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
            }

            @Override // X.InterfaceC271260AdN
            public final void LJFF(boolean z, Throwable th, C271280AdP firstLevelTabData, long j) {
                Intrinsics.checkNotNullParameter(firstLevelTabData, "firstLevelTabData");
            }
        });
    }

    @Override // X.InterfaceC271390Ada
    public final Pair<Integer, UpdateTabType> GX() {
        return this.h.getValue();
    }

    public final CompositeDisposable getCompositeDisposable() {
        return (CompositeDisposable) this.c.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        getCompositeDisposable().clear();
    }

    @Override // X.InterfaceC271390Ada
    public final C271280AdP Oq(int i) {
        return (C271280AdP) ((LinkedHashMap) this.k).get(Integer.valueOf(i));
    }

    @Override // X.InterfaceC271390Ada
    public final void QV0(C270860Acj secondLevelTabData) {
        Map<String, C270860Acj> map;
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        if (secondLevelTabData.LJIILJJIL == null) {
            C271280AdP c271280AdP = (C271280AdP) ((LinkedHashMap) this.k).get(Integer.valueOf(secondLevelTabData.LJIIIIZZ));
            if (c271280AdP != null && (map = c271280AdP.LIZ) != null) {
                map.put(secondLevelTabData.LIZ, secondLevelTabData);
            }
        }
        this.j.setValue(secondLevelTabData);
    }

    @Override // X.InterfaceC271390Ada
    public final C270860Acj Tj(int i) {
        Map<String, C270860Acj> map;
        Collection<C270860Acj> collectionValues;
        C271280AdP c271280AdP = (C271280AdP) ((LinkedHashMap) this.k).get(Integer.valueOf(i));
        Object obj = null;
        if (c271280AdP == null || (map = c271280AdP.LIZ) == null || (collectionValues = map.values()) == null) {
            return null;
        }
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C270860Acj) next).LJII) {
                obj = next;
                break;
            }
        }
        return (C270860Acj) obj;
    }

    @Override // X.InterfaceC271390Ada
    public final List<C270860Acj> Zi1(int i) {
        Map<String, C270860Acj> map;
        Collection<C270860Acj> collectionValues;
        C271280AdP c271280AdP = (C271280AdP) ((LinkedHashMap) this.k).get(Integer.valueOf(i));
        if (c271280AdP != null && (map = c271280AdP.LIZ) != null && (collectionValues = map.values()) != null) {
            return CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues);
        }
        return null;
    }

    @Override // X.InterfaceC271390Ada
    public final void yW(C271280AdP firstLevelTabData) {
        Intrinsics.checkNotNullParameter(firstLevelTabData, "firstLevelTabData");
        this.k.put(Integer.valueOf(firstLevelTabData.LIZLLL), firstLevelTabData);
        this.i.setValue(new Pair<>(firstLevelTabData, CollectionsKt___CollectionsKt.toMutableList((Collection) firstLevelTabData.LIZ.values())));
    }

    @Override // X.InterfaceC271390Ada
    public final void JL(C270860Acj c270860Acj) {
        List<C270860Acj> mutableList;
        Map<String, C270860Acj> map;
        Collection<C270860Acj> collectionValues;
        Map<String, C270860Acj> map2;
        if (c270860Acj != null) {
            C271280AdP c271280AdP = (C271280AdP) ((LinkedHashMap) this.k).get(Integer.valueOf(c270860Acj.LJIIIIZZ));
            if (c271280AdP != null && (map2 = c271280AdP.LIZ) != null) {
                map2.put(c270860Acj.LIZ, c270860Acj);
            }
            MutableLiveData<List<C270860Acj>> mutableLiveData = this.l;
            C271280AdP c271280AdP2 = (C271280AdP) ((LinkedHashMap) this.k).get(Integer.valueOf(c270860Acj.LJIIIIZZ));
            if (c271280AdP2 != null && (map = c271280AdP2.LIZ) != null && (collectionValues = map.values()) != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues);
            } else {
                mutableList = null;
            }
            mutableLiveData.setValue(mutableList);
        }
    }

    @Override // X.InterfaceC271390Ada
    public final void jt0(C270860Acj secondLevelTabData) {
        List<C270860Acj> mutableList;
        Map<String, C270860Acj> map;
        Collection<C270860Acj> collectionValues;
        Map<String, C270860Acj> map2;
        Collection<C270860Acj> collectionValues2;
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        secondLevelTabData.LJII = true;
        C271280AdP c271280AdP = (C271280AdP) ((LinkedHashMap) this.k).get(Integer.valueOf(secondLevelTabData.LJIIIIZZ));
        if (c271280AdP != null && (map2 = c271280AdP.LIZ) != null && (collectionValues2 = map2.values()) != null) {
            for (C270860Acj c270860Acj : collectionValues2) {
                if (Intrinsics.areEqual(c270860Acj.LIZ, secondLevelTabData.LIZ)) {
                    c270860Acj.LJII = secondLevelTabData.LJII;
                } else {
                    c270860Acj.LJII = false;
                }
            }
        }
        MutableLiveData<List<C270860Acj>> mutableLiveData = this.l;
        C271280AdP c271280AdP2 = (C271280AdP) ((LinkedHashMap) this.k).get(Integer.valueOf(secondLevelTabData.LJIIIIZZ));
        if (c271280AdP2 != null && (map = c271280AdP2.LIZ) != null && (collectionValues = map.values()) != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues);
        } else {
            mutableList = null;
        }
        mutableLiveData.setValue(mutableList);
    }

    public CommonOrderSongViewModel(InterfaceC271260AdN orderSongHandler) {
        Intrinsics.checkNotNullParameter(orderSongHandler, "orderSongHandler");
        this.a = orderSongHandler;
        this.b = new LinkedHashMap();
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(484));
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
        this.g = new C271300AdR();
        this.h = new MutableLiveData<>(new Pair(Integer.valueOf(FirstLevelTab.Unknown.getValue()), UpdateTabType.DEFAULT));
        this.i = new MutableLiveData<>(new Pair(new C271280AdP(0, 15), new ArrayList()));
        this.j = new MutableLiveData<>(new C270860Acj(0, 0, 65535));
        this.k = new LinkedHashMap();
        this.l = new MutableLiveData<>(new ArrayList());
    }

    @Override // X.InterfaceC271390Ada
    public final void Br(LifecycleOwner lifeCycleOwner, Observer<Pair<C271280AdP, List<C270860Acj>>> observer) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.i.observe(lifeCycleOwner, observer);
    }

    @Override // X.InterfaceC271390Ada
    public final void LJJIJIL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
        this.a.LJJIJIL(musicPanel, favoriteCallback);
    }

    @Override // X.InterfaceC271390Ada
    public final void LJJJJIZL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
        this.a.LJJJJIZL(musicPanel, favoriteCallback);
    }

    @Override // X.InterfaceC271390Ada
    public final void gv(LifecycleOwner lifeCycleOwner, Observer<Pair<Integer, UpdateTabType>> observer) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.h.observe(lifeCycleOwner, observer);
    }

    @Override // X.InterfaceC271390Ada
    public final void hp(LifecycleOwner lifeCycleOwner, Observer<List<C270860Acj>> observer) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.l.observe(lifeCycleOwner, observer);
    }

    @Override // X.InterfaceC271390Ada
    public final void sj0(LifecycleOwner lifeCycleOwner, Observer<C270860Acj> observer) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.j.observe(lifeCycleOwner, observer);
    }

    @Override // X.InterfaceC271390Ada
    public final void Vb1(int i, UpdateTabType updateTabType) {
        Intrinsics.checkNotNullParameter(updateTabType, "updateTabType");
        Pair<Integer, UpdateTabType> value = this.h.getValue();
        if (value != null && value.getFirst().intValue() == i) {
            return;
        }
        this.h.setValue(new Pair<>(Integer.valueOf(i), updateTabType));
    }

    @Override // X.InterfaceC271390Ada
    public final C270860Acj ra0(int i, String secondLevelTabName) {
        Map<String, C270860Acj> map;
        Intrinsics.checkNotNullParameter(secondLevelTabName, "secondLevelTabName");
        C271280AdP c271280AdP = (C271280AdP) ((LinkedHashMap) this.k).get(Integer.valueOf(i));
        if (c271280AdP != null && (map = c271280AdP.LIZ) != null) {
            return map.get(secondLevelTabName);
        }
        return null;
    }

    @Override // X.InterfaceC271390Ada
    public final void Di(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.a.Di(context, musicPanel, viewHolder);
    }

    public final void bl1(final int i, final int i2, final GetTabListResponse getTabListResponse) {
        Single.create(new SingleOnSubscribe() { // from class: X.0AdO
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> emitter) {
                Map mutableMap;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                PluginProperty<Map<String, Map<String, Object>>> pluginProperty = C0C07.LJIIZILJ;
                Map mapLIZ = pluginProperty.LIZ();
                if (mapLIZ == null) {
                    mapLIZ = new LinkedHashMap();
                }
                Map map = (Map) mapLIZ.get(String.valueOf(i));
                if (map != null && (mutableMap = MapsKt__MapsKt.toMutableMap(map)) != null) {
                    mutableMap.put(String.valueOf(i2), new C0ATK(i2, i, getTabListResponse));
                    mapLIZ.put(String.valueOf(i), mutableMap);
                } else {
                    String strValueOf = String.valueOf(i);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int i3 = i2;
                    linkedHashMap.put(String.valueOf(i3), new C0ATK(i3, i, getTabListResponse));
                    mapLIZ.put(strValueOf, linkedHashMap);
                }
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, mapLIZ);
                this.e.put(Integer.valueOf(i), new C271290AdQ(i, getTabListResponse.getFirstLevelTab(), getTabListResponse.getDefaultTab()));
                RxBus.LIZJ().LIZ(new C2059707vM(this.e));
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.computation()).subscribe();
    }

    public static void al1(String str, List list, List list2) {
        if (list2 != null && !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                list.add(new MusicPanel((KtvMusic) it.next(), 1, str, false, MusicPanel.MusicPanelSource.KTV, null, null, 536870868));
            }
        }
    }

    public final void Yk1(C270860Acj c270860Acj, C271280AdP c271280AdP, Map<String, Long> map, long j, int i, long j2, long j3, String str) {
        int iLJII;
        long j4 = j2;
        long j5 = j3;
        c270860Acj.LJII = Intrinsics.areEqual(c270860Acj.LIZ, c271280AdP.LIZJ);
        map.put(c270860Acj.LIZ, Long.valueOf(System.currentTimeMillis()));
        C0BZ7 c0bz7LJI = this.a.LJI();
        if (c0bz7LJI != null) {
            if (!c0bz7LJI.LIZIZ() || C269880Ab9.LIZ() == KtvMode.SOLO_KTV) {
                iLJII = c0bz7LJI.LJII();
            } else {
                iLJII = c0bz7LJI.LJIIIIZZ();
            }
        } else {
            iLJII = 20;
        }
        if (!Intrinsics.areEqual(c270860Acj.LIZ, "recommend")) {
            j4 = 0;
        }
        if (!Intrinsics.areEqual(c270860Acj.LIZ, "recommend")) {
            j5 = 0;
        }
        C271380AdZ.LIZIZ(this, j, true, iLJII, i, c270860Acj, j4, j5, str, null, 256);
    }

    @Override // X.InterfaceC271390Ada
    public final void Vt(long j, final int i, String defaultLabelName, final int i2, long j2, long j3, boolean z, String str, Function1<? super Boolean, Unit> function1) {
        Object obj;
        Intrinsics.checkNotNullParameter(defaultLabelName, "defaultLabelName");
        if (!z && this.b.containsKey(Integer.valueOf(i))) {
            if (Intrinsics.areEqual(((LinkedHashMap) this.b).get(Integer.valueOf(i)), Boolean.TRUE)) {
                C271320AdT c271320AdT = C271310AdS.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("firstLevelTabValue == ");
                sb.append(i);
                String msg = StringBuilderCache.release(sb);
                c271320AdT.getClass();
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALogger.i("ttlive_ktv_common", msg);
                return;
            }
        }
        this.b.put(Integer.valueOf(i), Boolean.TRUE);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C271280AdP c271280AdP = new C271280AdP(i, 7);
        C0BZ7 c0bz7LJI = this.a.LJI();
        if (c0bz7LJI != null && c0bz7LJI.LIZJ()) {
            Map<String, Object> map = C0C07.LJIIZILJ.LIZ().get(String.valueOf(i2));
            Boolean boolValueOf = null;
            if (map != null) {
                obj = map.get(String.valueOf(i));
            } else {
                obj = null;
            }
            C0ATK c0atk = (C0ATK) GsonProtectorUtils.fromJson(C0E5W.LIZJ, GsonProtectorUtils.toJson(new Gson(), obj), C0ATK.class);
            PluginProperty<Boolean> pluginProperty = C0C07.LJIJ;
            Boolean boolLIZ = pluginProperty.LIZ();
            IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
            if (iMiddlewareHostAction != null) {
                boolValueOf = Boolean.valueOf(iMiddlewareHostAction.isPersonalRecommendOn());
            }
            if (!Intrinsics.areEqual(boolLIZ, boolValueOf)) {
                C289910BHu.LJ(pluginProperty, boolValueOf);
            } else if (!z && c0atk != null) {
                Zk1(c0atk.LIZIZ(), i, defaultLabelName, i2, function1, c271280AdP, jCurrentTimeMillis, j, j2, j3, str);
                Disposable disposableLJII = C268710AYg.LIZ.LJII(jCurrentTimeMillis, j, Integer.valueOf(i), i2, new Function1<C12M5<GetTabListResponse>, Unit>() { // from class: com.bytedance.android.live.ktv.common.karaokestation.viewmodel.CommonOrderSongViewModel$syncSecondLevelTabList$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C12M5<GetTabListResponse> c12m5) {
                        C12M5<GetTabListResponse> response = c12m5;
                        Intrinsics.checkNotNullParameter(response, "response");
                        this.this$0.bl1(i2, i, response.LIZJ);
                        return Unit.INSTANCE;
                    }
                }, new ALambdaS22S0200100_5(this, c271280AdP, jCurrentTimeMillis, 0));
                if (disposableLJII == null) {
                    return;
                }
                RxUtilKt.LIZIZ(disposableLJII, getCompositeDisposable());
                return;
            }
            Disposable disposableLJII2 = C268710AYg.LIZ.LJII(jCurrentTimeMillis, j, Integer.valueOf(i), i2, new ALambdaS0S2302400_5(this, i, defaultLabelName, i2, function1, c271280AdP, jCurrentTimeMillis, j, j2, j3, str, 0), new ALambdaS1S0301100_5(this, c271280AdP, jCurrentTimeMillis, i, function1, 0));
            if (disposableLJII2 != null) {
                RxUtilKt.LIZIZ(disposableLJII2, getCompositeDisposable());
                return;
            }
            return;
        }
        Disposable disposableLJII3 = C268710AYg.LIZ.LJII(jCurrentTimeMillis, j, Integer.valueOf(i), i2, new ALambdaS0S2302400_5(this, i, defaultLabelName, i2, function1, c271280AdP, jCurrentTimeMillis, j, j2, j3, str, 1), new ALambdaS1S0301100_5(this, c271280AdP, jCurrentTimeMillis, i, function1, 1));
        if (disposableLJII3 == null) {
            return;
        }
        RxUtilKt.LIZIZ(disposableLJII3, getCompositeDisposable());
    }

    @Override // X.InterfaceC271390Ada
    public final void uy0(long j, final boolean z, final int i, int i2, final C270860Acj secondLevelTabData, long j2, long j3, String str, final Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String str2 = secondLevelTabData.LIZ;
        C0BZ7 c0bz7LJI = this.a.LJI();
        if (c0bz7LJI != null && c0bz7LJI.LIZJ()) {
            Object obj = ((LinkedHashMap) this.d).get(str2);
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(obj, bool)) {
                if (function1 != null) {
                    function1.invoke(bool);
                    return;
                }
                return;
            }
        }
        this.d.put(str2, Boolean.TRUE);
        if (i2 == 5 && this.a.getRoomInfo().LIZLLL && Intrinsics.areEqual(str2, "recommend")) {
            String str3 = "";
            if (z) {
                this.f.put(str2, "");
                C271300AdR c271300AdR = this.g;
                c271300AdR.getClass();
                c271300AdR.LIZIZ = "";
                c271300AdR.LIZ = 0L;
            }
            KtvCommonModel ktvCommonModel = C268710AYg.LIZ;
            C271300AdR c271300AdR2 = this.g;
            String str4 = c271300AdR2.LIZIZ;
            long j4 = c271300AdR2.LIZ;
            String str5 = (String) ((LinkedHashMap) this.f).get(str2);
            if (str5 != null) {
                str3 = str5;
            }
            Disposable disposableLJ = ktvCommonModel.LJ(jCurrentTimeMillis, j, str4, j4, str3, z, new Function1<C12M5<GetListenSongListResponse>, Unit>() { // from class: com.bytedance.android.live.ktv.common.karaokestation.viewmodel.CommonOrderSongViewModel$syncSecondLevelTabSongList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C12M5<GetListenSongListResponse> c12m5) {
                    C12M5<GetListenSongListResponse> response = c12m5;
                    Intrinsics.checkNotNullParameter(response, "response");
                    this.this$0.d.put(str2, Boolean.FALSE);
                    this.this$0.a.LIZIZ(true, null, secondLevelTabData, jCurrentTimeMillis);
                    GetListenSongListResponse getListenSongListResponse = response.LIZJ;
                    Function1<Boolean, Unit> function12 = function1;
                    CommonOrderSongViewModel commonOrderSongViewModel = this.this$0;
                    String str6 = str2;
                    C270860Acj c270860Acj = secondLevelTabData;
                    boolean z2 = z;
                    GetListenSongListResponse getListenSongListResponse2 = getListenSongListResponse;
                    if (function12 != null) {
                        function12.invoke(Boolean.TRUE);
                    }
                    commonOrderSongViewModel.f.put(str6, getListenSongListResponse2.getQueryId());
                    c270860Acj.LJIIIZ = true;
                    getListenSongListResponse2.getQueryId();
                    c270860Acj.LJIIJ = 0;
                    if (z2) {
                        c270860Acj.LJFF.clear();
                    }
                    CommonOrderSongViewModel.al1(c270860Acj.LIZIZ, c270860Acj.LJFF, getListenSongListResponse2.getSongs());
                    commonOrderSongViewModel.a.Q3(c270860Acj);
                    commonOrderSongViewModel.QV0(c270860Acj);
                    C271300AdR c271300AdR3 = this.this$0.g;
                    String strValueOf = String.valueOf(response.LIZJ.getNextWantListenCursor());
                    c271300AdR3.getClass();
                    Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                    c271300AdR3.LIZIZ = strValueOf;
                    c271300AdR3.LIZ = response.LIZJ.getNextRecommendListCursor();
                    return Unit.INSTANCE;
                }
            }, new ALambdaS0S1300100_5(this, (CommonOrderSongViewModel) str2, (String) secondLevelTabData, (C270860Acj) jCurrentTimeMillis, (long) function1, (Function1<? super Boolean, Unit>) 0));
            if (disposableLJ != null) {
                RxUtilKt.LIZIZ(disposableLJ, getCompositeDisposable());
                return;
            }
            return;
        }
        int i3 = secondLevelTabData.LJIIJ;
        if (z) {
            i3 = 0;
        }
        final int i4 = i3;
        Disposable disposableLJI = C268710AYg.LIZ.LJI(jCurrentTimeMillis, j, str2, i3, i, (String) ((LinkedHashMap) this.f).get(str2), i2, j2, j3, str, new Function1<C12M5<GetSongListResponse>, Unit>() { // from class: com.bytedance.android.live.ktv.common.karaokestation.viewmodel.CommonOrderSongViewModel$syncSecondLevelTabSongList$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<GetSongListResponse> c12m5) {
                C12M5<GetSongListResponse> response = c12m5;
                Intrinsics.checkNotNullParameter(response, "response");
                this.this$0.d.put(str2, Boolean.FALSE);
                this.this$0.a.LIZIZ(true, null, secondLevelTabData, jCurrentTimeMillis);
                GetSongListResponse getSongListResponse = response.LIZJ;
                Function1<Boolean, Unit> function12 = function1;
                CommonOrderSongViewModel commonOrderSongViewModel = this.this$0;
                String str6 = str2;
                C270860Acj c270860Acj = secondLevelTabData;
                int i5 = i4;
                int i6 = i;
                boolean z2 = z;
                GetSongListResponse getSongListResponse2 = getSongListResponse;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
                commonOrderSongViewModel.f.put(str6, getSongListResponse2.getQueryId());
                c270860Acj.LJIIIZ = getSongListResponse2.getHasMore();
                getSongListResponse2.getQueryId();
                c270860Acj.LJIIJ = i5 + i6;
                if (z2) {
                    c270860Acj.LJFF.clear();
                }
                CommonOrderSongViewModel.al1(c270860Acj.LIZIZ, c270860Acj.LJFF, getSongListResponse2.getMusicList());
                commonOrderSongViewModel.a.Q3(c270860Acj);
                commonOrderSongViewModel.QV0(c270860Acj);
                return Unit.INSTANCE;
            }
        }, new ALambdaS0S1300100_5(this, (CommonOrderSongViewModel) str2, (String) secondLevelTabData, (C270860Acj) jCurrentTimeMillis, (long) function1, (Function1<? super Boolean, Unit>) 1));
        if (disposableLJI == null) {
            return;
        }
        RxUtilKt.LIZIZ(disposableLJI, getCompositeDisposable());
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0120 A[PHI: r10
      0x0120: PHI (r10v5 X.0Acj) = (r10v4 X.0Acj), (r10v7 X.0Acj) binds: [B:47:0x0108, B:52:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1(com.bytedance.android.live.ktv.common.model.api.GetTabListResponse r22, int r23, java.lang.String r24, int r25, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r26, X.C271280AdP r27, long r28, long r30, long r32, long r34, java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.karaokestation.viewmodel.CommonOrderSongViewModel.Zk1(com.bytedance.android.live.ktv.common.model.api.GetTabListResponse, int, java.lang.String, int, kotlin.jvm.functions.Function1, X.0AdP, long, long, long, long, java.lang.String):void");
    }
}
