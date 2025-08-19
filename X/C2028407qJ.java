package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07qJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2028407qJ {

    @SerializedName("fullScreenTextVOList")
    public final List<C2182908a8> LIZ;

    @SerializedName("popupTextVOList")
    public final List<C2182908a8> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2028407qJ)) {
            return false;
        }
        C2028407qJ c2028407qJ = (C2028407qJ) obj;
        return Intrinsics.areEqual(this.LIZ, c2028407qJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2028407qJ.LIZIZ);
    }

    public final int hashCode() {
        List<C2182908a8> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C2182908a8> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponDetailCommonContentData(fullScreenTextVOList=");
        sb.append(this.LIZ);
        sb.append(", popupTextVOList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C2182908a8> LIZ() {
        return this.LIZ;
    }

    public final List<C2182908a8> LIZIZ() {
        return this.LIZIZ;
    }

    public C2028407qJ() {
        this(null, null);
    }

    public C2028407qJ(List<C2182908a8> list, List<C2182908a8> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
