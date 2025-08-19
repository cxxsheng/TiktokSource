package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.moment3.db.bean.AwemeCacheBean;
import com.ss.android.ugc.aweme.closefriends.moment3.db.converter.AwemeCacheConverter;
import com.ss.android.ugc.aweme.closefriends.moment3.db.entity.AwemeCacheEntity;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wX3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1788460wX3 {
    public final InterfaceC1788490wX6 LIZ;
    public final ReentrantReadWriteLock LIZIZ;
    public final PublishSubject<C1406170maS> LIZJ;
    public final C1788430wX0 LIZLLL;

    public C1788460wX3() {
        C1788500wX7 cacheSource = C1788500wX7.LIZIZ;
        Intrinsics.checkNotNullParameter(cacheSource, "cacheSource");
        this.LIZ = cacheSource;
        this.LIZIZ = new ReentrantReadWriteLock();
        PublishSubject<C1406170maS> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZJ = publishSubjectCreate;
        this.LIZLLL = new C1788430wX0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    public final List<AwemeCacheBean> LIZIZ(InterfaceC1788490wX6 cacheSource) {
        List list;
        ?? EmptyList;
        Intrinsics.checkNotNullParameter(cacheSource, "cacheSource");
        C1788430wX0 c1788430wX0 = this.LIZLLL;
        c1788430wX0.getClass();
        InterfaceC1788440wX1 interfaceC1788440wX1LIZ = C1788430wX0.LIZ();
        List list2 = null;
        if (interfaceC1788440wX1LIZ != null) {
            c1788430wX0.LIZ.readLock().lock();
            try {
                cacheSource.getSource();
                List listLIZIZ = interfaceC1788440wX1LIZ.LIZIZ("color_ring");
                Result.m1866constructorimpl(listLIZIZ);
                list = listLIZIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom1.db.que1.bas20", "qalbsosy", "java/lang/Throwable", ProfileManager.VERSION);
                ?? CreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(CreateFailure);
                list = CreateFailure;
            }
            if (Result.m1873isSuccessimpl(list)) {
                C813402zp.LIZ("AwemeDbCacheQuery queryAllBySourceSync try dao.queryAllBySource success, source = " + cacheSource);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(list);
            if (thM1869exceptionOrNullimpl != null) {
                C813402zp.LIZ("AwemeDbCacheQuery queryAllBySourceSync run dao.queryAllBySource() error as " + thM1869exceptionOrNullimpl);
            }
            c1788430wX0.LIZ.readLock().unlock();
            if (!Result.m1872isFailureimpl(list)) {
                if (!Result.m1872isFailureimpl(list)) {
                    list2 = list;
                }
                List list3 = list2;
                if (list3 != null) {
                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        EmptyList.add(AwemeCacheConverter.LIZIZ((AwemeCacheEntity) it.next()));
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                list2 = EmptyList;
            }
        }
        if (list2 != null) {
            this.LIZJ.onNext(new C1406170maS(list2, CollectionsKt__CollectionsKt.emptyList()));
        }
        return list2;
    }

    public final List<AwemeCacheBean> LIZJ(String uid) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(uid, "uid");
        C1788430wX0 c1788430wX0 = this.LIZLLL;
        c1788430wX0.getClass();
        InterfaceC1788440wX1 interfaceC1788440wX1LIZ = C1788430wX0.LIZ();
        Object obj = null;
        if (interfaceC1788440wX1LIZ != null) {
            c1788430wX0.LIZ.readLock().lock();
            try {
                objCreateFailure = interfaceC1788440wX1LIZ.LIZLLL(uid);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom1.db.que1.bas20", "qbuidsy", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                C813402zp.LIZ("AwemeDbCacheQuery queryByUidSync try dao.queryByAids success, uid = " + uid);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C813402zp.LIZ("AwemeDbCacheQuery queryByUidSync run dao.queryByAids() error as " + thM1869exceptionOrNullimpl);
            }
            c1788430wX0.LIZ.readLock().unlock();
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                List list = (List) obj;
                if (list != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(AwemeCacheConverter.LIZIZ((AwemeCacheEntity) it.next()));
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List r10) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1788460wX3.LIZ(java.util.List):void");
    }
}
