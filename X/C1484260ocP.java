package X;

import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484260ocP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZIZ(tag, msg, false);
    }

    public static void LIZIZ(String tag, String msg, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        List<C18N8> list = C18N3.LIZ;
        LogLevel logLevel = LogLevel.ERROR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Annie_");
        sb.append(tag);
        C18N3.LIZ(new C18N5(StringBuilderCache.release(sb), logLevel, null, msg, 4), z);
    }

    public static void LIZJ(String tag, Throwable th, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        List<C18N8> list = C18N3.LIZ;
        LogLevel logLevel = LogLevel.ERROR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Annie_");
        sb.append(tag);
        C18N3.LIZ(new C18N5(StringBuilderCache.release(sb), logLevel, th, null, 8), z);
    }

    public static void LIZLLL(String tag, String msg, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        List<C18N8> list = C18N3.LIZ;
        LogLevel logLevel = LogLevel.INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Annie_");
        sb.append(tag);
        C18N3.LIZ(new C18N5(StringBuilderCache.release(sb), logLevel, null, msg, 4), z);
    }
}
