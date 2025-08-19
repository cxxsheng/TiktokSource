package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C372001Pv {

    @SerializedName("component_versions")
    public final List<C415290GAa> LIZ;

    @SerializedName("isv_component_bundle_url")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C372001Pv)) {
            return false;
        }
        C372001Pv c372001Pv = (C372001Pv) obj;
        return Intrinsics.areEqual(this.LIZ, c372001Pv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c372001Pv.LIZIZ);
    }

    public final int hashCode() {
        List<C415290GAa> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IsvInfo(componentVersions=");
        sb.append(this.LIZ);
        sb.append(", isvComponentBundleUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C415290GAa> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C372001Pv() {
        this(null, null);
    }

    public C372001Pv(List<C415290GAa> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
