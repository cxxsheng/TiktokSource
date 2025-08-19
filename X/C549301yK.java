package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01yK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C549301yK {

    @SerializedName("msg_type")
    public final int LIZ;

    @SerializedName("payload")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C549301yK)) {
            return false;
        }
        C549301yK c549301yK = (C549301yK) obj;
        return this.LIZ == c549301yK.LIZ && Intrinsics.areEqual(this.LIZIZ, c549301yK.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveVideoSEIMsg(type=");
        sb.append(this.LIZ);
        sb.append(", payload=");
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

    public C549301yK() {
        this(0, null);
    }

    public C549301yK(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
