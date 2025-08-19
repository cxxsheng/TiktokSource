package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fbw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314491Fbw {
    public static final ConcurrentHashMap<String, Pair<C1793080weV, Object>> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(String md5, String taskFlag) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        ConcurrentHashMap<String, Pair<C1793080weV, Object>> concurrentHashMap = LIZ;
        Pair<C1793080weV, Object> pair = concurrentHashMap.get(md5);
        if (pair != null) {
            synchronized (pair.getSecond()) {
                try {
                    pair.getSecond().notify();
                    int iLIZ = pair.getFirst().LIZ();
                    if (pair.getFirst().LIZIZ() == 0) {
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[结束][");
                        sb.append(taskFlag);
                        sb.append("][");
                        sb.append(md5);
                        sb.append("][清空]");
                        String strRelease = StringBuilderCache.release(sb);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZJ("LLL", strRelease);
                        concurrentHashMap.remove(md5);
                    } else {
                        C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[结束][");
                        sb2.append(taskFlag);
                        sb2.append("][");
                        sb2.append(md5);
                        sb2.append("][");
                        sb2.append(iLIZ);
                        sb2.append(']');
                        String strRelease2 = StringBuilderCache.release(sb2);
                        c2318031Fhe2.getClass();
                        C2318031Fhe.LIZIZ("LLL", strRelease2, null);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.n.FileDownloadStatusManager", "finishDownload", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public static void LIZIZ(String md5, String taskFlag) {
        C1793080weV first;
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        synchronized (C2314491Fbw.class) {
            ConcurrentHashMap<String, Pair<C1793080weV, Object>> concurrentHashMap = LIZ;
            if (concurrentHashMap.get(md5) == null) {
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[开始][");
                sb.append(taskFlag);
                sb.append("][");
                sb.append(md5);
                sb.append("][空]");
                String strRelease = StringBuilderCache.release(sb);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZJ("LLL", strRelease);
                concurrentHashMap.put(md5, new Pair<>(new C1793080weV(1), new Object()));
                return;
            }
            Pair<C1793080weV, Object> pair = concurrentHashMap.get(md5);
            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[开始][");
            sb2.append(taskFlag);
            sb2.append("][");
            sb2.append(md5);
            sb2.append("][等等:");
            Integer numValueOf = null;
            if (pair != null && (first = pair.getFirst()) != null) {
                numValueOf = Integer.valueOf(first.LIZIZ());
            }
            sb2.append(numValueOf);
            sb2.append(']');
            String strRelease2 = StringBuilderCache.release(sb2);
            c2318031Fhe2.getClass();
            C2318031Fhe.LIZLLL("LLL", strRelease2);
            if (pair != null && pair.getSecond() != null) {
                synchronized (pair.getSecond()) {
                    try {
                        pair.getFirst().LIZJ();
                        pair.getSecond().wait();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.eff1.n.FileDownloadStatusManager", "stdow", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
    }
}
