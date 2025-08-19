package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.18pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21448118pw {
    public final int LIZ;
    public final int LIZIZ;
    public int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadSliceModel(sliceId=");
        sb.append(this.LIZ);
        sb.append(", offset=");
        sb.append(this.LIZIZ);
        sb.append(", size=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21448118pw(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
