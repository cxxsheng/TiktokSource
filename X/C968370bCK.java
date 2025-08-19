package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968370bCK {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("pointData")
    public final C968360bCJ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968370bCK)) {
            return false;
        }
        C968370bCK c968370bCK = (C968370bCK) obj;
        return this.LIZ == c968370bCK.LIZ && Intrinsics.areEqual(this.LIZIZ, c968370bCK.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C968360bCJ c968360bCJ = this.LIZIZ;
        return i + (c968360bCJ == null ? 0 : c968360bCJ.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SinglePointInfo(type=");
        sb.append(this.LIZ);
        sb.append(", pointData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C968360bCJ LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C968370bCK() {
        this(0, null);
    }

    public C968370bCK(int i, C968360bCJ c968360bCJ) {
        this.LIZ = i;
        this.LIZIZ = c968360bCJ;
    }
}
