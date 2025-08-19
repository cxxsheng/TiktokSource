package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.middlelayer.alog.ILiveALogService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aMU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936230aMU implements ILiveALogService {
    @Override // X.InterfaceC925620a5N
    public final void LIZ(StackTraceElement[] traceElement) {
        Intrinsics.checkNotNullParameter(traceElement, "traceElement");
        ALogger.stacktrace(6, "ttlive_exception", traceElement);
    }

    @Override // X.InterfaceC925620a5N
    public final void d(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALogger.d(tag, str);
    }

    @Override // X.InterfaceC925620a5N
    public final void e(String tag, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ALogger.e(tag, throwable);
    }

    @Override // com.bytedance.android.live.middlelayer.alog.ILiveALogService, X.InterfaceC925620a5N
    public final void i(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALogger.i(tag, str);
    }

    @Override // com.bytedance.android.live.middlelayer.alog.ILiveALogService, X.InterfaceC925620a5N
    public final void w(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALogger.w(tag, str);
    }

    @Override // com.bytedance.android.live.middlelayer.alog.ILiveALogService, X.InterfaceC925620a5N
    public final void e(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALogger.e(tag, str);
    }

    @Override // X.InterfaceC925620a5N
    public final void e(String tag, String str, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ALogger.e(tag, str, throwable);
    }
}
