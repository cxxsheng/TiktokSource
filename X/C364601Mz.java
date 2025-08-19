package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C364601Mz {

    @SerializedName("benefit_info_list")
    public final List<C405500FoP> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C364601Mz) && Intrinsics.areEqual(this.LIZ, ((C364601Mz) obj).LIZ);
    }

    public final int hashCode() {
        List<C405500FoP> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponPreviewResponseData(benefitInfoList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C405500FoP> LIZ() {
        return this.LIZ;
    }

    public C364601Mz() {
        this(null);
    }

    public C364601Mz(List<C405500FoP> list) {
        this.LIZ = list;
    }
}
