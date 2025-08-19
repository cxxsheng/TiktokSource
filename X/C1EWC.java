package X;

import com.bytedance.android.live.core.log.ALogger;
import com.ss.alog.middleware.ALogService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EWC, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EWC implements InterfaceC20867516eU, InterfaceC21223717uq, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21223717uq
    public final void LJII(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogService.LIZLLL(tag, msg);
    }

    @Override // X.InterfaceC21223717uq
    public final void LJIIJJI(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogService.dSafely(tag, msg);
    }

    @Override // X.InterfaceC20867516eU
    public final void LLF(String tag, StackTraceElement[] stackTraceElementArr) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALogger.stacktrace(6, tag, stackTraceElementArr);
    }

    @Override // X.InterfaceC21223717uq
    public final void LLI(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th != null) {
            ALogService.LIZIZ(tag, msg, th);
        } else {
            ALogService.LIZ(tag, msg);
        }
    }

    @Override // X.InterfaceC21223717uq
    public final void LLILLL(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th != null) {
            ALogService.LJII(tag, msg, th);
        } else {
            ALogService.LJI(tag, msg);
        }
    }
}
