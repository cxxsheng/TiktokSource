package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.07dA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1946907dA {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("caption")
    public final String LIZIZ;

    @SerializedName("show_time")
    public final long LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1946907dA() {
        this(0, "", 0L);
    }

    public final boolean LIZLLL() {
        String str;
        if (this.LIZ <= 0 || (str = this.LIZIZ) == null || str.length() <= 0 || this.LIZJ <= 0) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecTipsConfig(type=");
        sb.append(this.LIZ);
        sb.append(", caption='");
        sb.append(this.LIZIZ);
        sb.append("', showTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1946907dA(int i, String str, long j) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = j;
    }
}
