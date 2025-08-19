package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Utk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791010Utk {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("cell_mode")
    public final C791020Utl LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C791010Utk)) {
            return false;
        }
        C791010Utk c791010Utk = (C791010Utk) obj;
        return this.LIZ == c791010Utk.LIZ && Intrinsics.areEqual(this.LIZIZ, c791010Utk.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C791020Utl c791020Utl = this.LIZIZ;
        return i + (c791020Utl == null ? 0 : c791020Utl.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonTag(type=");
        sb.append(this.LIZ);
        sb.append(", cellMode=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C791020Utl LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C791010Utk() {
        this(0, null);
    }

    public C791010Utk(int i, C791020Utl c791020Utl) {
        this.LIZ = i;
        this.LIZIZ = c791020Utl;
    }
}
