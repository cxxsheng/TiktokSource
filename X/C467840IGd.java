package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IGd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467840IGd {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode: ");
        sb.append(this.LIZ);
        sb.append(", errorMsg: ");
        sb.append(this.LIZIZ);
        sb.append(", errorDetail: ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C467840IGd(int i, String str, String str2) {
        this.LIZIZ = str;
        this.LIZ = i;
        this.LIZJ = str2;
    }
}
