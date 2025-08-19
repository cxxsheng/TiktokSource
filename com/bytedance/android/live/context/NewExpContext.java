package com.bytedance.android.live.context;

import X.AbstractC1620850sAi;
import X.C1620840sAh;
import X.C1620930sAq;
import X.C1620950sAs;
import X.InterfaceC1611180rv7;
import X.InterfaceC1620800sAd;
import X.InterfaceC1620830sAg;
import X.InterfaceC1620880sAl;
import Y.AActionS80S0400000_32;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.observer.ExpBizPerfObserver;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.experience.log.ExpOptLog;
import com.bytedance.android.live.room.api.experience.perf.LivePerfBizLevel;
import com.bytedance.android.live.room.api.experience.perf.LivePerfBizType;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class NewExpContext extends AbstractC1620850sAi implements InterfaceC1620880sAl {
    public final int c;
    public boolean f;
    public boolean g;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(5));
    public final CompositeDisposable e = new CompositeDisposable();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 10));
    public final C1620840sAh i = new C1620840sAh();
    public final Map<InterfaceC1611180rv7, Pair<ExpBizPerfObserver, Disposable>> j = new LinkedHashMap();

    @Override // X.InterfaceC1620870sAk
    public final C1620840sAh wP() {
        return this.i;
    }

    @Override // X.InterfaceC1620870sAk
    public final List<InterfaceC1620830sAg> QX0() {
        return (List) this.h.getValue();
    }

    public final void release() {
        if (this.f) {
            return;
        }
        this.f = true;
        Map<InterfaceC1611180rv7, Pair<ExpBizPerfObserver, Disposable>> map = this.j;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Pair) ((Map.Entry) it.next()).getValue()).getSecond());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((Disposable) it2.next()).dispose();
        }
        ((LinkedHashMap) this.j).clear();
        Iterator<T> it3 = QX0().iterator();
        while (it3.hasNext()) {
            ((InterfaceC1620830sAg) it3.next()).onRelease();
        }
        this.e.clear();
    }

    public NewExpContext(int i) {
        this.c = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Zk1(ExpBizPerfObserver expBizPerfObserver) {
        if (expBizPerfObserver.LIZJ && this.g) {
            if (!((Boolean) C1620950sAs.LJFF.c).booleanValue()) {
                expBizPerfObserver.LIZIZ(new C1620930sAq(LivePerfBizType.Normal, LivePerfBizLevel.Default));
            } else {
                if (((Boolean) C1620950sAs.LJII.c).booleanValue()) {
                    return;
                }
                expBizPerfObserver.LIZIZ(new C1620930sAq(LivePerfBizType.Degrade, LivePerfBizLevel.P0));
            }
        }
    }

    @Override // X.InterfaceC1620880sAl
    public final void unregisterExpBizListener(InterfaceC1611180rv7 scene, InterfaceC1620800sAd listener) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Pair pair = (Pair) ((LinkedHashMap) this.j).get(scene);
        if (pair != null && (disposable = (Disposable) pair.getSecond()) != null) {
            ExpOptLog expOptLog = ExpOptLog.LIZ;
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZLLL((String) this.d.getValue());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(scene.getDesc());
            sb.append(" 业务反注册了体验性能回调");
            simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
            ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1620880sAl
    public final Disposable registerExpBizListener(InterfaceC1611180rv7 scene, InterfaceC1620800sAd listener) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ExpOptLog expOptLog = ExpOptLog.LIZ;
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL((String) this.d.getValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene.getDesc());
        sb.append(" 业务注册了体验性能回调");
        simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
        ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
        Pair pair = (Pair) ((LinkedHashMap) this.j).get(scene);
        if (pair == null || (disposable = (Disposable) pair.getSecond()) == null) {
            ExpBizPerfObserver expBizPerfObserver = new ExpBizPerfObserver(scene, listener);
            Disposable disposableLIZ = Disposables.LIZ(new AActionS80S0400000_32(this, expBizPerfObserver, this.i.LIZ.LIZIZ().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(expBizPerfObserver, 17), 8)), scene, 0));
            Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
            this.j.put(scene, TuplesKt.to(expBizPerfObserver, disposableLIZ));
            return disposableLIZ;
        }
        return disposable;
    }
}
