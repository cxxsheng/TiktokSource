package com.bytedance.android.livesdk.ktvimpl.feed;

import X.AbstractC650230PVq;
import X.C0AEK;
import X.C0PPY;
import X.C0PV8;
import X.C0PW4;
import X.C0PXP;
import X.C0PZ1;
import X.C0Q6W;
import X.C1637570sbg;
import X.C648510PPa;
import X.C648520PPb;
import X.C648540PPd;
import X.C649780PTx;
import X.C650240PVr;
import X.C651090PYy;
import X.C653970PeC;
import X.C653980PeD;
import X.C656340Pi1;
import X.C661500PqL;
import X.C945080aal;
import X.InterfaceC648530PPc;
import X.InterfaceC656350Pi2;
import Y.AConsumerS102S0100000_15;
import Y.AFunctionS448S0100000_15;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.feed.KtvComponentMidiFeedViewModel;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.ss.avframework.livestreamv2.filter.KtvMidiData;
import com.ss.avframework.livestreamv2.filter.LiveCoreKaraokFilter;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1S0000200_15;
import kotlin.jvm.internal.ALambdaS20S0000100_15;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvComponentMidiFeedViewModel implements C0PXP, InterfaceC656350Pi2 {
    public final KtvComponentFeedViewModel a;
    public boolean b;
    public long d;
    public ScheduledFuture<?> e;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6710m;
    public long n;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 404));
    public final MutableLiveData<List<C653970PeC>> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final MutableLiveData<C0PW4> i = new MutableLiveData<>();
    public final MutableLiveData<C656340Pi1> j = new MutableLiveData<>();
    public final CompositeDisposable k = new CompositeDisposable();
    public final C651090PYy o = new InterfaceC648530PPc() { // from class: X.0PYy
        @Override // X.InterfaceC648530PPc
        public final void onFailed(int i, String errorMsg) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        }

        @Override // X.InterfaceC648530PPc
        public final void LIZ(int i, long j, String midiSavePath) {
            Intrinsics.checkNotNullParameter(midiSavePath, "midiSavePath");
            KtvComponentMidiFeedViewModel ktvComponentMidiFeedViewModel = this.LIZ;
            if (ktvComponentMidiFeedViewModel.d == j) {
                ktvComponentMidiFeedViewModel.LIZ(j, midiSavePath);
            }
        }
    };
    public final AtomicBoolean p = new AtomicBoolean(false);

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> dD0(long j, long j2) {
        return null;
    }

    @Override // X.InterfaceC656350Pi2
    public final C653970PeC vL0(long j) {
        return null;
    }

    public final void LIZIZ() {
        Disposable disposable = this.l;
        if (disposable == null || disposable.isDisposed()) {
            C661500PqL.LIZIZ("KtvComponentMidiViewModel", "startFeedBackShowTimer");
            this.l = Observable.timer(C0Q6W.LJJL(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 508), 221));
        }
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0PYy] */
    public KtvComponentMidiFeedViewModel(KtvComponentFeedViewModel ktvComponentFeedViewModel) {
        this.a = ktvComponentFeedViewModel;
    }

    public final void LIZJ(C0PV8 c0pv8) {
        String strLJIJI;
        List<C653970PeC> value;
        if (KtvSettingHelper.LJ() && c0pv8.LJIIIZ() > 0 && c0pv8.LJIILIIL() != 2 && (strLJIJI = c0pv8.LJIJI()) != null && strLJIJI.length() > 0) {
            if (c0pv8.LJIIIZ() != this.d || (value = this.f.getValue()) == null || value.isEmpty()) {
                this.d = c0pv8.LJIIIZ();
                String strLJI = C648540PPd.LJI(this.d, c0pv8.LJIJI());
                if (new File(strLJI).exists()) {
                    LIZ(this.d, strLJI);
                    return;
                }
                C0PPY c0ppy = C648520PPb.LIZ;
                long j = this.d;
                String strLJIJI2 = c0pv8.LJIJI();
                if (strLJIJI2 == null) {
                    strLJIJI2 = "";
                }
                C648510PPa c648510PPa = new C648510PPa(j, strLJIJI2, strLJI);
                WeakReference weakReference = new WeakReference(this.o);
                c0ppy.getClass();
                C0PPY.LIZ(c648510PPa, weakReference);
            }
        }
    }

    @Override // X.InterfaceC656350Pi2
    public final Observable<C653970PeC> bQ(long j) {
        List<C653970PeC> value = this.f.getValue();
        if (value != null && !value.isEmpty()) {
            Observable<C653970PeC> observableFilter = Observable.just(this.f.getValue()).filter(new C0PZ1(AFLambdaS365S0000000_12.get$arr$(48))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(49), 10)).filter(new C0PZ1(new ALambdaS20S0000100_15(j, 7)));
            Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
            return observableFilter;
        }
        Observable<C653970PeC> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    @Override // X.C0PXP
    public final void ad(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        if (abstractC650230PVq instanceof C0PV8) {
            C0PV8 c0pv8 = (C0PV8) abstractC650230PVq;
            int iLIZLLL = c0pv8.LIZLLL();
            if (iLIZLLL != 0) {
                if (iLIZLLL != 3) {
                    if (iLIZLLL != 4) {
                        if (iLIZLLL == 5) {
                            LIZJ(c0pv8);
                            return;
                        }
                        return;
                    }
                } else {
                    if (c0pv8.LJIIIZ() <= 0) {
                        return;
                    }
                    List<C0AEK> listLJIIJJI = c0pv8.LJIIJJI();
                    if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
                        return;
                    }
                    String strLJIJI = c0pv8.LJIJI();
                    if (strLJIJI != null && strLJIJI.length() != 0) {
                        return;
                    }
                    this.g.setValue(Boolean.TRUE);
                    return;
                }
            }
            if (KtvSettingHelper.LJ()) {
                LIZJ(c0pv8);
                return;
            }
            if (c0pv8.LJIIIZ() <= 0 || c0pv8.LJIIIZ() == this.d || c0pv8.LJIILIIL() == 2) {
                return;
            }
            String strLJIJI2 = c0pv8.LJIJI();
            if (strLJIJI2 != null && strLJIJI2.length() != 0) {
                long jLJIIIZ = c0pv8.LJIIIZ();
                this.d = jLJIIIZ;
                String strLJI = C648540PPd.LJI(jLJIIIZ, strLJIJI2);
                if (new File(strLJI).exists()) {
                    LIZ(this.d, strLJI);
                    return;
                }
                C0PPY c0ppy = C648520PPb.LIZ;
                C648510PPa c648510PPa = new C648510PPa(this.d, strLJIJI2, strLJI);
                WeakReference weakReference = new WeakReference(this.o);
                c0ppy.getClass();
                C0PPY.LIZ(c648510PPa, weakReference);
                return;
            }
            this.g.setValue(Boolean.TRUE);
            return;
        }
        if (abstractC650230PVq instanceof C649780PTx) {
            if (!this.b) {
                this.b = true;
                this.e = TTExecutors.getScheduledThreadPool().schedule((Runnable) this.c.getValue(), 0L, TimeUnit.SECONDS);
            }
            C649780PTx c649780PTx = (C649780PTx) abstractC650230PVq;
            List<C653970PeC> value = this.f.getValue();
            if (value == null || value.isEmpty()) {
                return;
            }
            if (System.currentTimeMillis() - this.n < ((Number) KtvSettingHelper.LJLILLLLZI.getValue()).longValue() && this.n != 0) {
                return;
            }
            this.n = System.currentTimeMillis();
            C661500PqL.LIZIZ("KtvComponentMidiFeedViewModel", String.valueOf(c649780PTx));
            this.j.setValue(new C656340Pi1(c649780PTx.LJIIJ(), c649780PTx.LJIIIZ(), 0.0f, c649780PTx.LJII(), c649780PTx.LJFF(), Integer.valueOf(c649780PTx.LJ()), c649780PTx.LIZJ(), false, 128));
            return;
        }
        if (!(abstractC650230PVq instanceof C0PW4)) {
            return;
        }
        this.i.setValue(abstractC650230PVq);
    }

    @Override // X.InterfaceC656350Pi2
    public final Single<List<C653970PeC>> BW(long j, long j2) {
        List<C653970PeC> value = this.f.getValue();
        if (value != null && !value.isEmpty()) {
            return Observable.just(this.f.getValue()).filter(new C0PZ1(AFLambdaS365S0000000_12.get$arr$(50))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(51), 10)).filter(new C0PZ1(new ALambdaS1S0000200_15(j2, j, 4))).toList();
        }
        return null;
    }

    public final void LIZ(long j, final String str) {
        if (this.b && this.p.get()) {
            if (TextUtils.isEmpty(str)) {
                this.g.setValue(Boolean.TRUE);
                return;
            }
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0Pe6
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<List<C653970PeC>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    List<KtvMidiData> midiDrawingData = LiveCoreKaraokFilter.getMidiDrawingData(str);
                    if (midiDrawingData != null) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(midiDrawingData, new Comparator() { // from class: X.0Pe8
                            @Override // java.util.Comparator
                            public final int compare(Object obj, Object obj2) {
                                return ((KtvMidiData) obj).getStartMs() - ((KtvMidiData) obj2).getStartMs();
                            }
                        });
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(midiDrawingData, 10));
                        Iterator<T> it = midiDrawingData.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new C653970PeC(new C653980PeD(r6.getStartMs(), r6.getStartMs() + r6.getDurationMs()), ((KtvMidiData) it.next()).getPitch(), null));
                        }
                        if (!arrayList.isEmpty()) {
                            emitter.onSuccess(arrayList);
                            return;
                        }
                    }
                    emitter.onError(new Exception("getMidiDrawingData error"));
                }
            });
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(singleCreate.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 507), 221), new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(j, this, 16), 221)), this.k);
        }
    }

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> e81(long j, long j2) {
        boolean z;
        List<C653970PeC> value = this.f.getValue();
        if (value != null && !value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = null;
        if (z) {
            return null;
        }
        List<C653970PeC> value2 = this.f.getValue();
        if (value2 != null) {
            arrayList = new ArrayList();
            for (Object obj : value2) {
                C653980PeD c653980PeD = ((C653970PeC) obj).LIZ;
                if (c653980PeD.LIZ < j2 && c653980PeD.LIZIZ > j) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }
}
