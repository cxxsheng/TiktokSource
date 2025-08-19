package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965270b7K {

    @SerializedName("parental_mini_app_schema")
    public final String LIZ;

    @SerializedName("child_mini_app_schema")
    public final String LIZIZ;

    @SerializedName("guardian_platform_child_entry_mini_app_schema")
    public final String LIZJ;

    @SerializedName("guardian_platform_child_request_binding_mini_app_schema")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965270b7K)) {
            return false;
        }
        C965270b7K c965270b7K = (C965270b7K) obj;
        return Intrinsics.areEqual(this.LIZ, c965270b7K.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965270b7K.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965270b7K.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c965270b7K.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenagerProtectionToolsSettings(parentalMiniAppSchema=");
        sb.append(this.LIZ);
        sb.append(", childMiniAppSchema=");
        sb.append(this.LIZIZ);
        sb.append(", guardianPlatformChildEntryMiniAppSchema=");
        sb.append(this.LIZJ);
        sb.append(", childRequestBindingMiniAppScheme=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C965270b7K() {
        this("", "", null, null);
    }

    public C965270b7K(String parentalMiniAppSchema, String childMiniAppSchema, String str, String str2) {
        Intrinsics.checkNotNullParameter(parentalMiniAppSchema, "parentalMiniAppSchema");
        Intrinsics.checkNotNullParameter(childMiniAppSchema, "childMiniAppSchema");
        this.LIZ = parentalMiniAppSchema;
        this.LIZIZ = childMiniAppSchema;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
