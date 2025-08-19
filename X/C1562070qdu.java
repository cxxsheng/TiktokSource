package X;

import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.AbsLogDelegate;
import com.lynx.tasm.base.LogSource;
import com.ss.android.agilelogger.ALog;

/* renamed from: X.0qdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562070qdu extends AbsLogDelegate {
    public static long LIZ;

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final int getMinimumLoggingLevel() {
        return -1;
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void k(String str, String str2) {
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void log(int i, String str, String str2) {
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final int type() {
        return 1;
    }

    public C1562070qdu() {
        try {
            LIZ = ALog.getALogSimpleWriteFuncAddr();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.log.lyn67", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new AndroidRuntimeException("Just warning log, No ALog dependency found"));
        }
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void d(String str, String str2) {
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        C595820NIj.LIZ(LogLevel.D, StringBuilderCache.release(sb), "Lynx");
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void e(String str, String str2) {
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        C595820NIj.LIZ(LogLevel.E, StringBuilderCache.release(sb), "Lynx");
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void i(String str, String str2) {
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        C595820NIj.LIZ(LogLevel.I, StringBuilderCache.release(sb), "Lynx");
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final boolean isLoggable(LogSource logSource, int i) {
        if (logSource != LogSource.JAVA || i < this.mMinimumLoggingLevel) {
            if (logSource == LogSource.Native && i == 8) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void v(String str, String str2) {
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        C595820NIj.LIZ(LogLevel.V, StringBuilderCache.release(sb), "Lynx");
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void w(String str, String str2) {
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        C595820NIj.LIZ(LogLevel.W, StringBuilderCache.release(sb), "Lynx");
    }
}
