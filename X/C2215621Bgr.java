package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Bgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215621Bgr {
    public final Integer LIZ = 1;
    public final String LIZIZ;
    public final C2215641Bgt LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedirectModel(redirectType=");
        sb.append(this.LIZ);
        sb.append(", chapterId=");
        sb.append(this.LIZIZ);
        sb.append(", target=");
        sb.append(this.LIZJ);
        sb.append(", paragraphContentOffset=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2215621Bgr(String str, int i, int i2) {
        this.LIZIZ = str;
        this.LIZJ = new C2215641Bgt(i, i2, null);
    }
}
