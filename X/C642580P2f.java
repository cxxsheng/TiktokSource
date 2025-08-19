package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642580P2f implements C0P30 {
    public final ConcurrentHashMap<InterceptModule, ConcurrentHashMap<String, CopyOnWriteArrayList<C0P4G>>> LIZ = new ConcurrentHashMap<>();

    public final void LIZLLL() {
        this.LIZ.clear();
    }

    @Override // X.C0P30
    public final C0P27 LIZIZ(C642590P2g intcCall) {
        CopyOnWriteArrayList<C0P4G> copyOnWriteArrayList;
        C0P27 c0p27LIZ;
        Intrinsics.checkNotNullParameter(intcCall, "intcCall");
        ConcurrentHashMap<String, CopyOnWriteArrayList<C0P4G>> concurrentHashMap = this.LIZ.get(intcCall.LIZ);
        if (concurrentHashMap != null && (copyOnWriteArrayList = concurrentHashMap.get(intcCall.LIZIZ.LIZ)) != null) {
            Iterator<C0P4G> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C0P4G next = it.next();
                try {
                    c0p27LIZ = next.LIZ(intcCall);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.ba.int2.InterceptorManager", "invokeIntcCall", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invokeIntcCall: ");
                    sb.append(intcCall);
                    sb.append(", ");
                    sb.append(next);
                    sb.append(", ");
                    sb.append(e.getMessage());
                    sb.append(" stack: ");
                    sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(e));
                    C0P9S.LIZIZ("InterceptorManager", StringBuilderCache.release(sb));
                }
                if (c0p27LIZ.LIZ) {
                    return c0p27LIZ;
                }
            }
            return new C0P27(null, false);
        }
        return new C0P27(null, false);
    }

    @Override // X.C0P30
    public final void LIZ(InterceptModule intcModule, C0P4Q intcStep, C0P4G interceptor) {
        CopyOnWriteArrayList<C0P4G> copyOnWriteArrayListPutIfAbsent;
        ConcurrentHashMap<String, CopyOnWriteArrayList<C0P4G>> concurrentHashMapPutIfAbsent;
        Intrinsics.checkNotNullParameter(intcModule, "intcModule");
        Intrinsics.checkNotNullParameter(intcStep, "intcStep");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ConcurrentHashMap<InterceptModule, ConcurrentHashMap<String, CopyOnWriteArrayList<C0P4G>>> concurrentHashMap = this.LIZ;
        ConcurrentHashMap<String, CopyOnWriteArrayList<C0P4G>> concurrentHashMap2 = concurrentHashMap.get(intcModule);
        if (concurrentHashMap2 == null && (concurrentHashMapPutIfAbsent = concurrentHashMap.putIfAbsent(intcModule, (concurrentHashMap2 = new ConcurrentHashMap<>()))) != null) {
            concurrentHashMap2 = concurrentHashMapPutIfAbsent;
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<C0P4G>> concurrentHashMap3 = concurrentHashMap2;
        String str = intcStep.LIZ;
        CopyOnWriteArrayList<C0P4G> copyOnWriteArrayList = concurrentHashMap3.get(str);
        if (copyOnWriteArrayList == null && (copyOnWriteArrayListPutIfAbsent = concurrentHashMap3.putIfAbsent(str, (copyOnWriteArrayList = new CopyOnWriteArrayList<>()))) != null) {
            copyOnWriteArrayList = copyOnWriteArrayListPutIfAbsent;
        }
        copyOnWriteArrayList.add(interceptor);
    }

    @Override // X.C0P30
    public final void LIZJ(InterceptModule intcModule, C0P4Q intcStep, C642660P2n interceptor) {
        CopyOnWriteArrayList<C0P4G> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(intcModule, "intcModule");
        Intrinsics.checkNotNullParameter(intcStep, "intcStep");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ConcurrentHashMap<String, CopyOnWriteArrayList<C0P4G>> concurrentHashMap = this.LIZ.get(intcModule);
        if (concurrentHashMap != null && (copyOnWriteArrayList = concurrentHashMap.get(intcStep.LIZ)) != null) {
            copyOnWriteArrayList.remove(interceptor);
        }
    }
}
