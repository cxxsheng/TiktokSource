package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pgA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525030pgA {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;
    public final InputStream LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webResponseCompat(mimeType=");
        sb.append(this.LIZ);
        sb.append(" encoding=");
        sb.append(this.LIZIZ);
        sb.append(" statusCode=");
        sb.append(this.LIZJ);
        sb.append(" reasonPhrase=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1525030pgA(String str, String str2, int i, String reasonPhrase, Map<String, String> map, InputStream inputStream) {
        Intrinsics.checkNotNullParameter(reasonPhrase, "reasonPhrase");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = reasonPhrase;
        this.LJ = map;
        this.LJFF = inputStream;
    }
}
