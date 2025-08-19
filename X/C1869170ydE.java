package X;

import android.util.Log;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ydE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869170ydE {
    public static C1869180ydF LIZ(LogMonitor logMonitor, byte[] bArr) {
        Object objCreateFailure;
        Object obj = null;
        if (bArr == null) {
            return null;
        }
        try {
            C1869140ydB<String> c1869140ydBLIZ = C1869150ydC.LIZ(0, bArr);
            if (c1869140ydBLIZ == null) {
                if (logMonitor != null) {
                    logMonitor.logLoadError(-203, "资源文件中不存在uuid", new Pair[0]);
                }
                objCreateFailure = null;
            } else {
                String str = c1869140ydBLIZ.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str, "it.value");
                objCreateFailure = new C1869180ydF(str, c1869140ydBLIZ.LIZ);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.tem.UUIdParser$Companion", "ge", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null) {
            obj = objCreateFailure;
        } else if (logMonitor != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("资源文件读取异常，原因是：");
            sb.append(Log.getStackTraceString(thM1869exceptionOrNullimpl));
            String strRelease = StringBuilderCache.release(sb);
            Pair<String, String>[] pairArr = new Pair[1];
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            pairArr[0] = new Pair<>(MiPushCommandMessage.KEY_REASON, message);
            logMonitor.logLoadError(-202, strRelease, pairArr);
        }
        return (C1869180ydF) obj;
    }
}
