package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FuB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409080FuB {

    @SerializedName("cover_url")
    public final String LIZ;

    @SerializedName("vid")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409080FuB)) {
            return false;
        }
        C409080FuB c409080FuB = (C409080FuB) obj;
        return Intrinsics.areEqual(this.LIZ, c409080FuB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409080FuB.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoInfo(coverUrl=");
        sb.append(this.LIZ);
        sb.append(", vid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C409080FuB() {
        this(null, null);
    }

    public C409080FuB(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
