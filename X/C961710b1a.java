package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961710b1a {

    @SerializedName("enter_from_navigation")
    public final String LIZ;

    @SerializedName("enter_from_wellbeing")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961710b1a)) {
            return false;
        }
        C961710b1a c961710b1a = (C961710b1a) obj;
        return Intrinsics.areEqual(this.LIZ, c961710b1a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c961710b1a.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeManagementSchemaConfig(navigationPanel=");
        sb.append(this.LIZ);
        sb.append(", teenagerProtectionTools=");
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

    public C961710b1a() {
        this(null, null);
    }

    public C961710b1a(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
