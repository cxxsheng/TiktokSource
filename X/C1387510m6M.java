package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m6M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387510m6M {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String version, String secUID) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(secUID, "secUID");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_launcher_");
        sb.append(secUID);
        sb.append("_launch_time_");
        sb.append(version);
        return C535270KsE.LIZIZ.getInt(StringBuilderCache.release(sb), 0);
    }
}
