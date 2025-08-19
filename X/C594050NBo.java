package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594050NBo {

    @SerializedName("icons")
    public final ArrayList<Object> LIZ;

    @SerializedName("card")
    public final C0NDY LIZIZ;

    @SerializedName("session")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C594050NBo)) {
            return false;
        }
        C594050NBo c594050NBo = (C594050NBo) obj;
        return Intrinsics.areEqual(this.LIZ, c594050NBo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c594050NBo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c594050NBo.LIZJ);
    }

    public final int hashCode() {
        ArrayList<Object> arrayList = this.LIZ;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        C0NDY c0ndy = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0ndy == null ? 0 : c0ndy.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataInfo(tabList=");
        sb.append(this.LIZ);
        sb.append(", showCardInfo=");
        sb.append(this.LIZIZ);
        sb.append(", session=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C594050NBo() {
        this(null, null, null);
    }

    public C594050NBo(ArrayList<Object> arrayList, C0NDY c0ndy, String str) {
        this.LIZ = arrayList;
        this.LIZIZ = c0ndy;
        this.LIZJ = str;
    }
}
