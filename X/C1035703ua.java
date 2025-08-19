package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1035703ua {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("prompts")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1035703ua)) {
            return false;
        }
        C1035703ua c1035703ua = (C1035703ua) obj;
        return Intrinsics.areEqual(this.LIZ, c1035703ua.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1035703ua.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivatePendantData(message=");
        sb.append(this.LIZ);
        sb.append(", prompts=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C1035703ua() {
        this(null, null);
    }

    public C1035703ua(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
