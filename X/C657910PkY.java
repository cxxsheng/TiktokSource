package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657910PkY {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url:");
        sb.append(this.LIZ);
        sb.append(";savePath:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C657910PkY(String url, String str, String str2, int i) {
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
