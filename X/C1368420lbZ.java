package X;

import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.filter.repository.internal.FilterDownloadState;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0lbZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368420lbZ implements InterfaceC1368470lbe {
    public final InterfaceC1368480lbf LIZ;
    public final InterfaceC1368380lbV LIZIZ;
    public final Supplier<AbstractC1368560lbn> LIZJ;
    public final int LIZLLL;
    public final AbstractC1633080sUR<C1368410lbY> LJ;
    public final ConcurrentHashMap<Integer, RunnableC1368430lba> LJFF;
    public final AtomicInteger LJI;
    public InterfaceC1368550lbm LJII;
    public final Lazy LJIIIIZZ;

    public final Observable<C1368410lbY> LJ() {
        Observable<C1368410lbY> observableHide = this.LJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1368470lbe
    public final void cancelAllDownload() {
        List<RunnableC1368430lba> list;
        synchronized (this.LJFF) {
            Collection<RunnableC1368430lba> collectionValues = this.LJFF.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            list = CollectionsKt___CollectionsKt.toList(collectionValues);
            this.LJFF.clear();
        }
        for (RunnableC1368430lba runnableC1368430lba : list) {
            runnableC1368430lba.d.onNext(new C1368410lbY(FilterDownloadState.FAILED, runnableC1368430lba.a, null, null));
            runnableC1368430lba.d.onComplete();
            Future<?> future = runnableC1368430lba.f;
            if (future != null) {
                future.cancel(true);
            }
        }
    }

    @Override // X.InterfaceC1368470lbe
    public final BehaviorSubject LIZ(C1368780lc9 filterMeta) {
        Intrinsics.checkNotNullParameter(filterMeta, "filterMeta");
        return LIZLLL(filterMeta, true);
    }

    @Override // X.InterfaceC1368470lbe
    public final BehaviorSubject LIZJ(C1368780lc9 filterMeta) {
        Intrinsics.checkNotNullParameter(filterMeta, "filterMeta");
        return LIZLLL(filterMeta, false);
    }

    @Override // X.InterfaceC1368470lbe
    public final FilterDownloadState LIZIZ(C1368780lc9 filterMeta) {
        BehaviorSubject<C1368410lbY> behaviorSubject;
        C1368410lbY value;
        Intrinsics.checkNotNullParameter(filterMeta, "filterMeta");
        RunnableC1368430lba runnableC1368430lba = this.LJFF.get(Integer.valueOf(filterMeta.LIZ));
        if (runnableC1368430lba != null && (behaviorSubject = runnableC1368430lba.d) != null && (value = behaviorSubject.getValue()) != null) {
            return value.LIZ;
        }
        return null;
    }

    public C1368420lbZ(InterfaceC1368480lbf filterFileService, Supplier downloaderSupplier) {
        C1368370lbU filterBackupService = C1368360lbT.LIZ;
        Intrinsics.checkNotNullParameter(filterFileService, "filterFileService");
        Intrinsics.checkNotNullParameter(filterBackupService, "filterBackupService");
        Intrinsics.checkNotNullParameter(downloaderSupplier, "downloaderSupplier");
        this.LIZ = filterFileService;
        this.LIZIZ = filterBackupService;
        this.LIZJ = downloaderSupplier;
        this.LIZLLL = 3;
        AbstractC1633080sUR serialized = PublishSubject.create().toSerialized();
        Intrinsics.checkNotNullExpressionValue(serialized, "toSerialized(...)");
        this.LJ = serialized;
        this.LJFF = new ConcurrentHashMap<>();
        this.LJI = new AtomicInteger(0);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 348));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BehaviorSubject LIZLLL(C1368780lc9 c1368780lc9, boolean z) {
        boolean z2;
        T t2;
        C1368410lbY c1368410lbY;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.LJFF) {
            ConcurrentHashMap<Integer, RunnableC1368430lba> concurrentHashMap = this.LJFF;
            Integer numValueOf = Integer.valueOf(c1368780lc9.LIZ);
            RunnableC1368430lba runnableC1368430lba = concurrentHashMap.get(numValueOf);
            if (runnableC1368430lba == null) {
                AFunctionS462S0100000_29 aFunctionS462S0100000_29 = new AFunctionS462S0100000_29(this, 9);
                BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
                Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
                RunnableC1368430lba runnableC1368430lba2 = new RunnableC1368430lba(c1368780lc9, this.LJI.getAndIncrement(), aFunctionS462S0100000_29, behaviorSubjectCreate, z);
                RunnableC1368430lba runnableC1368430lbaPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, runnableC1368430lba2);
                RunnableC1368430lba runnableC1368430lba3 = runnableC1368430lba2;
                if (runnableC1368430lbaPutIfAbsent != null) {
                    runnableC1368430lba3 = runnableC1368430lbaPutIfAbsent;
                }
                z2 = true;
                t2 = runnableC1368430lba3;
            } else {
                z2 = false;
                t2 = runnableC1368430lba;
            }
            objectRef.element = t2;
            c1368410lbY = null;
            if ((z2 || ((RunnableC1368430lba) t2).d.getValue() == null) && z) {
                ((RunnableC1368430lba) objectRef.element).e = z;
                c1368410lbY = new C1368410lbY(FilterDownloadState.PENDING, c1368780lc9, null, null);
            }
        }
        if (c1368410lbY != null) {
            ((RunnableC1368430lba) objectRef.element).d.onNext(c1368410lbY);
        }
        if (z2) {
            RunnableC1368430lba runnableC1368430lba4 = (RunnableC1368430lba) objectRef.element;
            runnableC1368430lba4.d.observeOn(Schedulers.io()).subscribe(new AConsumerS116S0100000_29(this, 58), C567970M9g.LIZ);
            runnableC1368430lba4.f = ((ExecutorService) this.LJIIIIZZ.getValue()).submit(runnableC1368430lba4);
        }
        return ((RunnableC1368430lba) objectRef.element).d;
    }
}
