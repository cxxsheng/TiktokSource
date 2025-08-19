package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070140dqT {

    @SerializedName("light")
    public final String LIZ;

    @SerializedName("dark")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1070140dqT)) {
            return false;
        }
        C1070140dqT c1070140dqT = (C1070140dqT) obj;
        return Intrinsics.areEqual(this.LIZ, c1070140dqT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1070140dqT.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryFeedColorState(light=");
        sb.append(this.LIZ);
        sb.append(", dark=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1070140dqT() {
        this(null, null);
    }

    public C1070140dqT(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
