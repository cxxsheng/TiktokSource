package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968020bBl {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("count")
    public final int LIZIZ;

    @SerializedName("use_mock_data")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968020bBl)) {
            return false;
        }
        C968020bBl c968020bBl = (C968020bBl) obj;
        return Intrinsics.areEqual(this.LIZ, c968020bBl.LIZ) && this.LIZIZ == c968020bBl.LIZIZ && this.LIZJ == c968020bBl.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxConfig(url=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", useMockData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C968020bBl() {
        this(null, 0, 0);
    }

    public C968020bBl(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
