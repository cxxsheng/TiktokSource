package X;

import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0iK2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242230iK2 {
    public static final C1242230iK2 LIZ = new C1242230iK2();

    public final void LIZ(final String logType, final JSONObject message) {
        Intrinsics.checkNotNullParameter(logType, "logType");
        Intrinsics.checkNotNullParameter(message, "message");
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZLLL(new Runnable() { // from class: X.0iK3
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:24:0x0097 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:4:0x0016, B:6:0x001c, B:8:0x0024, B:9:0x0028, B:11:0x0030, B:12:0x0035, B:13:0x0063, B:15:0x0069, B:17:0x0070, B:18:0x0076, B:20:0x007d, B:22:0x0083, B:23:0x008d, B:24:0x0097), top: B:30:0x0016 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r9 = this;
                    kotlin.Lazy r0 = com.bytedance.ies.security.settings.TTNetAlertReportSettings.LIZIZ
                    java.lang.Object r8 = r0.getValue()
                    X.039B r8 = (X.C039B) r8
                    java.lang.String r6 = r1
                    org.json.JSONObject r7 = r2
                    java.lang.String r5 = "ttnet_log"
                    java.lang.String r4 = "preprocess_strategy_"
                    boolean r0 = r8.LJFF()
                    if (r0 == 0) goto Lb3
                    java.util.Map r0 = r8.LIZLLL()     // Catch: java.lang.Throwable -> La0
                    if (r0 == 0) goto L9d
                    java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> La0
                    java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> La0
                    if (r0 == 0) goto L9d
                    int r3 = r0.intValue()     // Catch: java.lang.Throwable -> La0
                L28:
                    java.lang.String r0 = "origin_url"
                    boolean r0 = r7.has(r0)     // Catch: java.lang.Throwable -> La0
                    if (r0 != 0) goto L63
                    X.0iK5 r1 = new X.0iK5     // Catch: java.lang.Throwable -> La0
                    r1.<init>()     // Catch: java.lang.Throwable -> La0
                L35:
                    org.json.JSONObject r2 = r1.LIZ(r7)     // Catch: java.lang.Throwable -> La0
                    org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Throwable -> La0
                    r7.<init>()     // Catch: java.lang.Throwable -> La0
                    java.lang.String r0 = "flag"
                    r7.put(r0, r5)     // Catch: java.lang.Throwable -> La0
                    java.lang.String r0 = "hit_strategy"
                    r7.put(r0, r6)     // Catch: java.lang.Throwable -> La0
                    r7.put(r5, r2)     // Catch: java.lang.Throwable -> La0
                    java.lang.String r2 = "hit_rule"
                    java.lang.String r0 = r1.name()     // Catch: java.lang.Throwable -> La0
                    java.lang.String r0 = O.O.C(r4, r0)     // Catch: java.lang.Throwable -> La0
                    r7.put(r2, r0)     // Catch: java.lang.Throwable -> La0
                    java.lang.String r0 = "network_atk"
                    X.C1236240iAN.LIZLLL(r3, r0, r7)     // Catch: java.lang.Throwable -> La0
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La0
                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> La0
                    goto L9f
                L63:
                    java.lang.Integer r2 = r8.LJ()     // Catch: java.lang.Throwable -> La0
                    if (r2 == 0) goto L97
                    int r1 = r2.intValue()     // Catch: java.lang.Throwable -> La0
                    r0 = 2
                    if (r1 != r0) goto L76
                    X.0VsX r1 = new X.0VsX     // Catch: java.lang.Throwable -> La0
                    r1.<init>()     // Catch: java.lang.Throwable -> La0
                    goto L35
                L76:
                    int r1 = r2.intValue()     // Catch: java.lang.Throwable -> La0
                    r0 = 3
                    if (r1 != r0) goto L97
                    java.util.Map r0 = r8.LIZJ()     // Catch: java.lang.Throwable -> La0
                    if (r0 != 0) goto L8d
                    X.0VsW r1 = new X.0VsW     // Catch: java.lang.Throwable -> La0
                    java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()     // Catch: java.lang.Throwable -> La0
                    r1.<init>(r0)     // Catch: java.lang.Throwable -> La0
                    goto L35
                L8d:
                    X.0VsW r1 = new X.0VsW     // Catch: java.lang.Throwable -> La0
                    java.util.Map r0 = r8.LIZJ()     // Catch: java.lang.Throwable -> La0
                    r1.<init>(r0)     // Catch: java.lang.Throwable -> La0
                    goto L35
                L97:
                    X.0iK4 r1 = new X.0iK4     // Catch: java.lang.Throwable -> La0
                    r1.<init>()     // Catch: java.lang.Throwable -> La0
                    goto L35
                L9d:
                    r3 = 0
                    goto L28
                L9f:
                    return
                La0:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.ie.sec.pro13.ttn12"
                    java.lang.String r0 = "prttnet1l"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r0)
                Lb3:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1242240iK3.run():void");
            }
        });
    }
}
