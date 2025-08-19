package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06we, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1812906we {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append('/');
        sb.append(path);
        return StringBuilderCache.release(sb);
    }
}
