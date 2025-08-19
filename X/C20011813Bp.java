package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.ml.infra.init.LaunchInitTaskImpl;
import com.ss.ugc.clientai.core.api.MLLogger;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20011813Bp {
    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C19937712su.LIZ = new SmartServiceManager() { // from class: X.12zS
            @Override // com.ss.ugc.clientai.core.api.SmartServiceManager
            public final SmartService LIZIZ(String serviceName) {
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                LaunchInitTaskImpl.LIZIZ("service_manager");
                ConcurrentHashMap<String, C131X> concurrentHashMap = C19947412uT.LIZ;
                C131X c131x = concurrentHashMap.get(serviceName);
                if (c131x == null) {
                    C131X c131x2 = new C131X(serviceName);
                    concurrentHashMap.put(serviceName, c131x2);
                    return c131x2;
                }
                return c131x;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
            /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
            @Override // com.ss.ugc.clientai.core.api.SmartServiceManager
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.ugc.clientai.core.api.SmartService getService(java.lang.String r6) {
                /*
                    Method dump skipped, instructions count: 1128
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19978312zS.getService(java.lang.String):com.ss.ugc.clientai.core.api.SmartService");
            }
        };
        C595002Dp.LIZ = C19944012tv.g;
        context.getApplicationContext();
        C13C2.LIZ = new C20012513Bw() { // from class: X.13Bv
            @Override // X.C20012513Bw
            public final ScheduledExecutorService LIZ() {
                ScheduledExecutorService scheduledExecutorService = C822360W7r.LIZ;
                return C822360W7r.LIZ;
            }
        };
        InterfaceC20011113Bi interfaceC20011113Bi = new InterfaceC20011113Bi() { // from class: X.13Bt
            @Override // X.InterfaceC20011113Bi
            public final C20012313Bu getLogger() {
                return C20012813Bz.LIZ;
            }

            @Override // X.InterfaceC20011113Bi
            public final void isTestChannel() {
            }

            @Override // X.InterfaceC20011113Bi
            public final ExecutorService LIZ() {
                ExecutorService executorService = C822370W7s.LIZ;
                return C822370W7s.LIZ;
            }

            @Override // X.InterfaceC20011113Bi
            public final ScheduledExecutorService LIZIZ() {
                ScheduledExecutorService scheduledExecutorService = C822360W7r.LIZ;
                return C822360W7r.LIZ;
            }
        };
        C20011713Bo.LIZ = context.getApplicationContext();
        C20011713Bo.LIZIZ = interfaceC20011113Bi;
        C13C1.LIZ = new MLLogger.ILogger() { // from class: X.13Bs
            @Override // com.ss.ugc.clientai.core.api.MLLogger.ILogger
            public final void customErrorReport(String str, String str2, Throwable th) {
                C20012313Bu c20012313Bu = C20012813Bz.LIZ;
                if (str == null) {
                    str = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                c20012313Bu.getClass();
                if (th == null) {
                    CrashlyticsWrapper.log(str, str2);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(". erMsg:");
                sb.append(th.getMessage());
                CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
            }
        };
    }
}
