package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0iIR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1241240iIR {
    public final Uri LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UriRequest(uri=");
        sb.append(this.LIZ);
        sb.append(", fromScene=");
        sb.append(this.LIZIZ);
        sb.append(", onlyCheck=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1241240iIR(Uri uri, String str, boolean z) {
        this.LIZ = uri;
        this.LIZIZ = str;
        this.LIZJ = z;
    }
}
