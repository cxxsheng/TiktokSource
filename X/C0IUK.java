package X;

import android.os.Debug;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IUK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IUK {
    public static WeakReference<C471480IUd> LIZ;
    public static CopyOnWriteArrayList<Function1<Long, Unit>> LIZIZ;

    @JvmStatic
    public static final void LIZ(Function1<? super Long, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LIZIZ == null) {
            LIZIZ = new CopyOnWriteArrayList<>();
        }
        CopyOnWriteArrayList<Function1<Long, Unit>> copyOnWriteArrayList = LIZIZ;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(listener);
        }
        WeakReference<C471480IUd> weakReference = LIZ;
        if (weakReference == null || weakReference.get() == null) {
            LIZ = new WeakReference<>(new Object() { // from class: X.0IUd
                public final void finalize() {
                    long j;
                    try {
                        CopyOnWriteArrayList<Function1<Long, Unit>> copyOnWriteArrayList2 = C0IUK.LIZIZ;
                        if (copyOnWriteArrayList2 != null) {
                            Iterator<Function1<Long, Unit>> it = copyOnWriteArrayList2.iterator();
                            while (it.hasNext()) {
                                Function1<Long, Unit> next = it.next();
                                Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
                                Debug.getMemoryInfo(memoryInfo);
                                try {
                                    String memoryStat = memoryInfo.getMemoryStat("summary.total-pss");
                                    Intrinsics.checkNotNullExpressionValue(memoryStat, "getMemoryStat(...)");
                                    j = Long.parseLong(memoryStat);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.dep1.GcWatcher", "getTotalPss", "java/lang/Throwable", ProfileManager.VERSION);
                                    j = 0;
                                }
                                next.invoke(Long.valueOf(j));
                            }
                        }
                        CopyOnWriteArrayList<Function1<Long, Unit>> copyOnWriteArrayList3 = C0IUK.LIZIZ;
                        if (copyOnWriteArrayList3 != null) {
                            copyOnWriteArrayList3.clear();
                        }
                        C0IUK.LIZ = null;
                        C0IUK.LIZIZ = null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.GcWatcher$GcWatcherInternal", "fin10", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("GcWatcher", "Error in finalize", e);
                    }
                }
            });
        }
    }
}
