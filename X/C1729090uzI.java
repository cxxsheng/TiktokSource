package X;

import Y.AActionS416S0200000_34;
import Y.AConsumerS121S0100000_34;
import Y.AFunctionS466S0100000_34;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ViewScrollPreload$onSrollerScan$10;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ViewScrollPreload$onSrollerScan$11;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ViewScrollPreload$onSrollerScan$12;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ViewScrollPreload$onSrollerScan$2;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ViewScrollPreload$onSrollerScan$3;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ViewScrollPreload$onSrollerScan$4;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ViewScrollPreload$onSrollerScan$5;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ViewScrollPreload$onSrollerScan$9;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.detail.FailBackScanStrategy;
import com.ss.android.ugc.aweme.im.service.experiment.ImConvPagePerfOpt1Exp;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0uzI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729090uzI implements InterfaceC1715450udI, InterfaceC1728980uz7 {
    public final String LIZ;
    public final InterfaceC1704820uM9 LIZIZ;
    public final ScanStrategy LIZJ;
    public final InterfaceC1729100uzJ LIZLLL;
    public final InterfaceC1728790uyo LJ;
    public final int LJFF;
    public volatile boolean LJI;
    public boolean LJII;
    public final Map<Integer, Integer> LJIIIIZZ;

    @Override // X.InterfaceC1728980uz7
    public final boolean LIZLLL() {
        return this.LJI;
    }

    @Override // X.InterfaceC1728980uz7
    public final boolean isRunning() {
        return this.LJII;
    }

    @Override // X.InterfaceC1728980uz7
    public final void onDestroy() {
        String tag = this.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        C0UX8.LIZ.remove(tag);
        this.LIZLLL.release();
    }

    @Override // X.InterfaceC1728980uz7
    public final void LJ(boolean z) {
        this.LJI = z;
    }

    @Override // X.InterfaceC1728980uz7
    public final ScanStrategy LIZJ(RecyclerView.Adapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return this.LIZJ;
    }

    public final void LJIIIIZZ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Object obj = this.LIZLLL;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.RecycledViewPool");
        recyclerView.setRecycledViewPool((RecyclerView.RecycledViewPool) obj);
        String tag = this.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        C0UX8.LIZ.put(tag, this);
    }

    public final Map<Integer, Integer> LJFF(Map<Integer, Integer> map) {
        int iIntValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Integer numLIZ = this.LJ.LIZ(((Number) entry.getKey()).intValue());
            if (numLIZ != null) {
                iIntValue = Math.min(((Number) entry.getValue()).intValue(), numLIZ.intValue());
            } else {
                iIntValue = ((Number) entry.getValue()).intValue();
            }
            linkedHashMap.put(key, Integer.valueOf(iIntValue));
        }
        return linkedHashMap;
    }

    public final List<C962480b2p> LJII(Map<Integer, Integer> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int iIntValue = (entry.getValue().intValue() - this.LIZLLL.LIZJ(entry.getKey().intValue())) + 2;
            Integer numLIZ = this.LIZIZ.LIZ(entry.getKey().intValue());
            if (numLIZ != null && iIntValue > 0) {
                arrayList.add(new C962480b2p(entry.getKey().intValue(), numLIZ.intValue(), iIntValue));
            }
        }
        return arrayList;
    }

    public final Map<Integer, Integer> LJI(List<Integer> list) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        if (list.isEmpty()) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Integer> it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            int iIntValue4 = it.next().intValue();
            if (i == this.LJFF) {
                int iIntValue5 = list.get(i2).intValue();
                Integer num = (Integer) linkedHashMap.get(Integer.valueOf(iIntValue5));
                if (num != null) {
                    iIntValue3 = num.intValue();
                } else {
                    iIntValue3 = 0;
                }
                linkedHashMap.put(Integer.valueOf(iIntValue5), Integer.valueOf(iIntValue3 - 1));
                i2++;
            } else {
                i++;
            }
            Integer num2 = (Integer) linkedHashMap.get(Integer.valueOf(iIntValue4));
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            int i3 = iIntValue + 1;
            linkedHashMap.put(Integer.valueOf(iIntValue4), Integer.valueOf(i3));
            Integer num3 = (Integer) ((LinkedHashMap) this.LJIIIIZZ).get(Integer.valueOf(iIntValue4));
            if (num3 != null) {
                iIntValue2 = num3.intValue();
            } else {
                iIntValue2 = 0;
            }
            if (i3 > iIntValue2) {
                this.LJIIIIZZ.put(Integer.valueOf(iIntValue4), Integer.valueOf(i3));
            }
        }
        return this.LJIIIIZZ;
    }

    public C1729090uzI(FailBackScanStrategy scanStrategy, C1729320uzf preloadCache) {
        C1704810uM8 layoutProvider = C1704810uM8.LIZ;
        C1728680uyd itemTypeConfig = C1728680uyd.LIZ;
        Intrinsics.checkNotNullParameter(layoutProvider, "layoutProvider");
        Intrinsics.checkNotNullParameter(scanStrategy, "scanStrategy");
        Intrinsics.checkNotNullParameter(preloadCache, "preloadCache");
        Intrinsics.checkNotNullParameter(itemTypeConfig, "itemTypeConfig");
        this.LIZ = "CHAT_ROOM_SCROLL_PRELOAD";
        this.LIZIZ = layoutProvider;
        this.LIZJ = scanStrategy;
        this.LIZLLL = preloadCache;
        this.LJ = itemTypeConfig;
        this.LJFF = 15;
        this.LJIIIIZZ = new LinkedHashMap();
    }

    @Override // X.InterfaceC1715450udI
    public final View LIZ(int i, Activity activity, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.LIZLLL.LIZ(i, activity, parent);
    }

    @Override // X.InterfaceC1728980uz7
    public final void LIZIZ(AdapterController controller, Pair range, C1728970uz6 notify) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(notify, "notify");
        int iIntValue = ((Number) range.getFirst()).intValue();
        int iIntValue2 = ((Number) range.getSecond()).intValue();
        this.LJII = true;
        if (((C1726180uub) ImConvPagePerfOpt1Exp.LIZIZ.getValue()).LIZ()) {
            this.LIZLLL.LIZLLL();
            Observable map = Observable.just(new IntRange(iIntValue, iIntValue2)).map(new AFunctionS466S0100000_34(new ALambdaS897S0100000_13(controller, (AdapterController<Message>) 409), 11)).map(new AFunctionS466S0100000_34(new ViewScrollPreload$onSrollerScan$2(this), 11));
            final ViewScrollPreload$onSrollerScan$3 viewScrollPreload$onSrollerScan$3 = (ViewScrollPreload$onSrollerScan$3) new Function1<Map<Integer, ? extends Integer>, Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ViewScrollPreload$onSrollerScan$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Map<Integer, ? extends Integer> map2) {
                    Map<Integer, ? extends Integer> it = map2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!it.isEmpty());
                }
            };
            map.filter(new Predicate(viewScrollPreload$onSrollerScan$3) { // from class: X.0uzK
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(viewScrollPreload$onSrollerScan$3, "function");
                    this.a = viewScrollPreload$onSrollerScan$3;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).map(new AFunctionS466S0100000_34(new ViewScrollPreload$onSrollerScan$4(this), 11)).map(new AFunctionS466S0100000_34(new ViewScrollPreload$onSrollerScan$5(this), 11)).doOnNext(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 665), 64)).doOnComplete(new AActionS416S0200000_34(this, notify, 1)).subscribe();
            return;
        }
        Observable map2 = Observable.just(new IntRange(iIntValue, iIntValue2)).map(new AFunctionS466S0100000_34(new ALambdaS897S0100000_13(controller, (AdapterController<Message>) 410), 11)).observeOn(ImThreadManager.LIZLLL()).map(new AFunctionS466S0100000_34(new ViewScrollPreload$onSrollerScan$9(this), 11));
        final ViewScrollPreload$onSrollerScan$10 viewScrollPreload$onSrollerScan$10 = (ViewScrollPreload$onSrollerScan$10) new Function1<Map<Integer, ? extends Integer>, Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ViewScrollPreload$onSrollerScan$10
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Map<Integer, ? extends Integer> map3) {
                Map<Integer, ? extends Integer> it = map3;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(!it.isEmpty());
            }
        };
        map2.filter(new Predicate(viewScrollPreload$onSrollerScan$10) { // from class: X.0uzK
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(viewScrollPreload$onSrollerScan$10, "function");
                this.a = viewScrollPreload$onSrollerScan$10;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS466S0100000_34(new ViewScrollPreload$onSrollerScan$11(this), 11)).map(new AFunctionS466S0100000_34(new ViewScrollPreload$onSrollerScan$12(this), 11)).doOnNext(new AConsumerS121S0100000_34(new ALambdaS507S0200000_34(range, (Pair<Integer, Integer>) this, (C1729090uzI) 87), 64)).doOnComplete(new AActionS416S0200000_34(this, notify, 0)).subscribe();
    }
}
