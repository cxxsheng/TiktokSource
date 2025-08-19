package X;

import android.util.Log;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yd5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869080yd5 {
    public static final C1869100yd7 LIZ(C1868540ycD loadContext, byte[] bArr) {
        Object objCreateFailure;
        long jNanoTime;
        C1869130ydA<String> c1869130ydALIZ;
        int i;
        Intrinsics.checkNotNullParameter(loadContext, "loadContext");
        if (bArr != null) {
            C1869120yd9 c1869120yd9 = C1869100yd7.LIZJ;
            LogMonitor logMonitor = loadContext.LJIIL;
            c1869120yd9.getClass();
            try {
                jNanoTime = System.nanoTime();
                c1869130ydALIZ = C1869090yd6.LIZ(0, bArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.evi.tem.EvilTemplateParser$Companion", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (c1869130ydALIZ != null) {
                C1869130ydA<String> c1869130ydALIZ2 = C1869090yd6.LIZ(c1869130ydALIZ.LIZ, bArr);
                if (c1869130ydALIZ2 != null) {
                    C1869130ydA<String> c1869130ydALIZ3 = C1869090yd6.LIZ(c1869130ydALIZ2.LIZ, bArr);
                    if (c1869130ydALIZ3 != null) {
                        String version = c1869130ydALIZ2.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(version, "version");
                        C972750bJO c972750bJOLIZ = C972760bJP.LIZ(version);
                        C972750bJO other = C972760bJP.LIZ("0.7.7");
                        Intrinsics.checkNotNullParameter(other, "other");
                        int i2 = c972750bJOLIZ.a;
                        int i3 = other.a;
                        if (i2 == i3 && (i2 = c972750bJOLIZ.b) == (i3 = other.b)) {
                            i = c972750bJOLIZ.c - other.c;
                        } else {
                            i = i2 - i3;
                        }
                        if (i > 0) {
                            if (logMonitor != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("脚本不能在当前SDK上运行。脚本支持的最低运行SDK版本为:");
                                sb.append(version);
                                sb.append(",而当前SDK的版本为");
                                sb.append("0.7.7");
                                logMonitor.logLoadError(-206, StringBuilderCache.release(sb), new Pair<>("template_min_version", version), new Pair<>("sdk_version", "0.7.7"));
                                return null;
                            }
                            return null;
                        }
                        String uuid = c1869130ydALIZ.LIZIZ;
                        C972750bJO c972750bJOLIZ2 = C972760bJP.LIZ(version);
                        Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
                        String str = c1869130ydALIZ3.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(str, "templateJsonResult.value");
                        objCreateFailure = new C1869100yd7(c972750bJOLIZ2, uuid, str, c1869130ydALIZ3.LIZJ);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("线程：");
                        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                        sb2.append(threadCurrentThread.getName());
                        sb2.append("，模版反序列化：");
                        sb2.append((System.nanoTime() - jNanoTime) / 1000000.0d);
                        C1869110yd8.LIZ(StringBuilderCache.release(sb2));
                        Result.m1866constructorimpl(objCreateFailure);
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl == null) {
                            return (C1869100yd7) objCreateFailure;
                        }
                        if (logMonitor != null) {
                            String str2 = "资源文件读取异常，原因是：" + Log.getStackTraceString(thM1869exceptionOrNullimpl);
                            Pair<String, String>[] pairArr = new Pair[1];
                            String message = thM1869exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            pairArr[0] = new Pair<>(MiPushCommandMessage.KEY_REASON, message);
                            logMonitor.logLoadError(-202, str2, pairArr);
                            return null;
                        }
                        return null;
                    }
                    if (logMonitor != null) {
                        logMonitor.logLoadError(-205, "资源文件中不存在模板", new Pair[0]);
                        return null;
                    }
                    return null;
                }
                if (logMonitor != null) {
                    logMonitor.logLoadError(-204, "资源文件中不存在minVersion", new Pair[0]);
                    return null;
                }
                return null;
            }
            if (logMonitor != null) {
                logMonitor.logLoadError(-203, "资源文件中不存在uuid", new Pair[0]);
                return null;
            }
            return null;
        }
        return null;
    }
}
