package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m6K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387490m6K {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String secUID, String version) {
        Intrinsics.checkNotNullParameter(secUID, "secUID");
        Intrinsics.checkNotNullParameter(version, "version");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_reporter_");
        sb.append(secUID);
        sb.append("_last_cancelled");
        return C535270KsE.LIZIZ.getString(StringBuilderCache.release(sb), "").equals(version);
    }

    public static void LIZIZ(String secUID, String version) {
        Intrinsics.checkNotNullParameter(secUID, "secUID");
        Intrinsics.checkNotNullParameter(version, "version");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_reporter_");
        sb.append(secUID);
        sb.append("_last_cancelled");
        C535270KsE.LIZIZ.storeString(StringBuilderCache.release(sb), version);
    }
}
