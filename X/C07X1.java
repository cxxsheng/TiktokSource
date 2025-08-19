package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.07X1, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07X1 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tabName: ");
        sb.append(this.LIZIZ);
        sb.append(", changeInfo:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C07X1(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
