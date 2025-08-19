package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02I3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02I3 {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("id")
    public final long LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02I3)) {
            return false;
        }
        C02I3 c02i3 = (C02I3) obj;
        return this.LIZ == c02i3.LIZ && Intrinsics.areEqual(this.LIZIZ, c02i3.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenUrlInfo(id=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02I3() {
        this(0L, null);
    }

    public C02I3(long j, String str) {
        this.LIZ = j;
        this.LIZIZ = str;
    }
}
