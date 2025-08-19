package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942670aWs {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.d("scan_", msg);
    }

    @JvmStatic
    public static final void LIZIZ(String handler, String str, boolean z) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(handler);
            sb.append(", should handle: ");
            sb.append(z);
            sb.append(", reason: ");
            sb.append(str);
            ALog.i("scan_", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(handler);
        sb2.append(", should handle: ");
        sb2.append(z);
        ALog.i("scan_", StringBuilderCache.release(sb2));
    }
}
