package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AEK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AEK {

    @SerializedName("row")
    public final int LIZ;

    @SerializedName("lyrics")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AEK)) {
            return false;
        }
        C0AEK c0aek = (C0AEK) obj;
        return this.LIZ == c0aek.LIZ && Intrinsics.areEqual(this.LIZIZ, c0aek.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeiLyricsInfo(row=");
        sb.append(this.LIZ);
        sb.append(", lyrics=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C0AEK() {
        this(0, null);
    }

    public C0AEK(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
