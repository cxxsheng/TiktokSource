package com.bytedance.android.gamecp.base.log;

import X.C1EWE;
import android.util.Log;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostMonitorService;
import com.bytedance.android.gamecp.host_api.service.IHostService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameCPLogger {
    static {
        new GameCPLogger();
    }

    @JvmStatic
    public static final String getStack(Throwable th) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (th == null) {
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(threadCurrentThread);
            sb2.append('-');
            sb2.append(threadCurrentThread.getId());
            sb.append(StringBuilderCache.release(sb2));
            sb.append("\n");
            StackTraceElement[] stackTrace = threadCurrentThread.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            int length = stackTrace.length;
            while (i < length) {
                sb.append(stackTrace[i].toString());
                sb.append("\n");
                i++;
            }
        } else {
            sb.append(th.getMessage());
            sb.append("\n");
            StackTraceElement[] stackTrace2 = th.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace2, "getStackTrace(...)");
            int length2 = stackTrace2.length;
            while (i < length2) {
                sb.append(stackTrace2[i].toString());
                sb.append("\n");
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCP_");
        sb.append(tag);
        C1EWE.LIZIZ(3, StringBuilderCache.release(sb), msg);
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCP_");
        sb.append(tag);
        C1EWE.LIZIZ(6, StringBuilderCache.release(sb), msg);
    }

    @JvmStatic
    public static final void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCP_");
        sb.append(tag);
        C1EWE.LIZIZ(4, StringBuilderCache.release(sb), msg);
    }

    @JvmStatic
    public static final void LIZLLL(Throwable th, String str) {
        IHostMonitorService hostMonitorService;
        C1EWE.LIZLLL("GameCP_exception", str, th);
        IHostService hostService = HostProxy.getHostService();
        if (hostService != null && (hostMonitorService = hostService.getHostMonitorService()) != null) {
            hostMonitorService.LJJJJI("GameCP_exception", str, th);
        }
    }

    @JvmStatic
    public static final void LJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCP_");
        sb.append(tag);
        C1EWE.LIZIZ(5, StringBuilderCache.release(sb), msg);
    }

    @JvmStatic
    public static final void e(String tag, String msg, Throwable t2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t2, "t");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCP_");
        sb.append(tag);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(msg);
        sb2.append(Log.getStackTraceString(t2));
        C1EWE.LIZIZ(6, strRelease, StringBuilderCache.release(sb2));
    }
}
