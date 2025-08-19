package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784230Uio {

    @SerializedName("count")
    public final int LIZ;

    @SerializedName("interval")
    public final int LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784230Uio)) {
            return false;
        }
        C784230Uio c784230Uio = (C784230Uio) obj;
        return this.LIZ == c784230Uio.LIZ && this.LIZIZ == c784230Uio.LIZIZ && Intrinsics.areEqual(this.LIZJ, c784230Uio.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchTransferScanGuideSettingsData(count=");
        sb.append(this.LIZ);
        sb.append(", interval=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C784230Uio() {
        this(3, 604800, "扫一扫支持识万物啦");
    }

    public C784230Uio(int i, int i2, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
    }
}
