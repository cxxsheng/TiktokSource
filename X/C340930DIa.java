package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DIa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340930DIa {

    @SerializedName("good_price_list")
    public final List<C0DIY> LIZ;

    @SerializedName("module_title")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C340930DIa)) {
            return false;
        }
        C340930DIa c340930DIa = (C340930DIa) obj;
        return Intrinsics.areEqual(this.LIZ, c340930DIa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c340930DIa.LIZIZ);
    }

    public final int hashCode() {
        List<C0DIY> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceBarData(goodPriceList=");
        sb.append(this.LIZ);
        sb.append(", moduleTitle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0DIY> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C340930DIa() {
        this(null, null);
    }

    public C340930DIa(List<C0DIY> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
