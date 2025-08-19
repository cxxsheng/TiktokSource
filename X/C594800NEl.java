package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594800NEl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ALog.e("MallPitayaSignal", LIZ(message));
    }

    public static void LIZJ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ALog.i("MallPitayaSignal", LIZ(message));
    }

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", timeStamp=");
        sb.append(System.currentTimeMillis());
        return StringBuilderCache.release(sb);
    }
}
