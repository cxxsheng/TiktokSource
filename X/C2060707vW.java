package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2060707vW {

    @SerializedName("channel")
    public final String LIZ;

    @SerializedName("check_update_after_init")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2060707vW)) {
            return false;
        }
        C2060707vW c2060707vW = (C2060707vW) obj;
        return Intrinsics.areEqual(this.LIZ, c2060707vW.LIZ) && this.LIZIZ == c2060707vW.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.LIZIZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoConfig(channel=");
        sb.append(this.LIZ);
        sb.append(", checkUpdateAfterInit=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C2060707vW() {
        this(null, false);
    }

    public C2060707vW(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
