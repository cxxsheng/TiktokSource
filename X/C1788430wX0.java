package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.moment3.db.bean.AwemeCacheBean;
import com.ss.android.ugc.aweme.closefriends.moment3.db.converter.AwemeCacheConverter;
import com.ss.android.ugc.aweme.closefriends.moment3.db.entity.AwemeCacheEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0wX0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1788430wX0 {
    public final ReentrantReadWriteLock LIZ = new ReentrantReadWriteLock();

    public static InterfaceC1788440wX1 LIZ() {
        Object objCreateFailure;
        String uid = AccountProxyService.userService().getCurUserId();
        if (uid == null || StringsKt__StringsKt.isBlank(uid)) {
            uid = AccountProxyService.userService().getCurUserId();
        }
        Intrinsics.checkNotNull(uid);
        Intrinsics.checkNotNullParameter(uid, "uid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme_database_");
        sb.append(uid);
        String strRelease = StringBuilderCache.release(sb);
        ConcurrentHashMap<String, C1788450wX2> concurrentHashMap = C1787880wW7.LIZ;
        C1788450wX2 c1788450wX2 = concurrentHashMap.get(uid);
        if (c1788450wX2 == null) {
            try {
                objCreateFailure = new C1788450wX2(C1787880wW7.LIZ(strRelease));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom1.db.awe131", "ofcuus", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C813402zp.LIZ("AwemeDbStorage ofCurrentUser try to create a db error as " + thM1869exceptionOrNullimpl);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                C813402zp.LIZ("AwemeDbStorage ofCurrentUser success");
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            c1788450wX2 = (C1788450wX2) objCreateFailure;
            C1788450wX2 c1788450wX2PutIfAbsent = concurrentHashMap.putIfAbsent(uid, c1788450wX2);
            if (c1788450wX2PutIfAbsent != null) {
                c1788450wX2 = c1788450wX2PutIfAbsent;
            }
        }
        C1788450wX2 c1788450wX22 = c1788450wX2;
        if (c1788450wX22 == null) {
            return null;
        }
        return c1788450wX22.LIZ.LIZJ();
    }

    public final boolean LIZIZ(List<AwemeCacheBean> beans) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(beans, "beans");
        InterfaceC1788440wX1 interfaceC1788440wX1LIZ = LIZ();
        if (interfaceC1788440wX1LIZ == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(beans, 10));
        Iterator<AwemeCacheBean> it = beans.iterator();
        while (it.hasNext()) {
            arrayList.add(AwemeCacheConverter.LIZ(it.next()));
        }
        this.LIZ.writeLock().lock();
        try {
            interfaceC1788440wX1LIZ.LIZ(arrayList);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom1.db.que1.bas20", "insalsy", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C813402zp.LIZ("AwemeDbCacheQuery insertAllSync try dao.insertAll error as " + thM1869exceptionOrNullimpl);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            StringBuilder sb = new StringBuilder("AwemeDbCacheQuery insertAllSync try dao.insertAll success, aids = ");
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(beans, 10));
            Iterator<AwemeCacheBean> it2 = beans.iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().getAid());
            }
            sb.append(arrayList2);
            C813402zp.LIZ(sb.toString());
        }
        boolean zM1873isSuccessimpl = Result.m1873isSuccessimpl(objCreateFailure);
        this.LIZ.writeLock().unlock();
        return zM1873isSuccessimpl;
    }

    public final List<AwemeCacheBean> LIZJ(List<String> aids) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(aids, "aids");
        InterfaceC1788440wX1 interfaceC1788440wX1LIZ = LIZ();
        Object obj = null;
        if (interfaceC1788440wX1LIZ == null) {
            return null;
        }
        this.LIZ.readLock().lock();
        try {
            objCreateFailure = interfaceC1788440wX1LIZ.LJ(aids);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom1.db.que1.bas20", "qbaid1sy", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            C813402zp.LIZ("AwemeDbCacheQuery queryByAidsSync try dao.queryByAids success, aids = " + aids);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C813402zp.LIZ("AwemeDbCacheQuery queryByAidsSync run dao.queryByAids() error as " + thM1869exceptionOrNullimpl);
        }
        this.LIZ.readLock().unlock();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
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
