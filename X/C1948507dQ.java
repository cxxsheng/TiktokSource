package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.07dQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1948507dQ {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("safe_interval")
    public final long LIZ;

    @SerializedName("max_show_times")
    public final int LIZIZ;

    @SerializedName("max_close_times")
    public final int LIZJ;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTipsConfig(safeInterval=");
        sb.append(this.LIZ);
        sb.append(", maxShowTimes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1948507dQ(long j, int i, int i2) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
