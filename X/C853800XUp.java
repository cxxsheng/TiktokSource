package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853800XUp {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileDot-");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C018Q.LIZ) {
            ALog.i(LIZ(tag), msg);
        }
    }
}
