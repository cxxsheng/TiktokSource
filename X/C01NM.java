package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NM {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("component_bundle_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01NM)) {
            return false;
        }
        C01NM c01nm = (C01NM) obj;
        return Intrinsics.areEqual(this.LIZ, c01nm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01nm.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentBriefList(name=");
        sb.append(this.LIZ);
        sb.append(", componentBundleUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C01NM() {
        this(null, null);
    }

    public C01NM(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
