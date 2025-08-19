package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0V2F, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V2F {
    public final int LIZ;
    public final int LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorCodeTask{mErrorCode=");
        sb.append(this.LIZ);
        sb.append(", mType=");
        sb.append(this.LIZIZ);
        sb.append(", mInfo='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", mDetail='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0V2F(int i) {
        this.LIZ = i;
        this.LIZIZ = 4;
    }

    public C0V2F(int i, int i2, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
