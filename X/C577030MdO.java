package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MdO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577030MdO {

    @SerializedName("whitelist")
    public final ArrayList<String> LIZ;

    @SerializedName("blacklist")
    public final ArrayList<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C577030MdO)) {
            return false;
        }
        C577030MdO c577030MdO = (C577030MdO) obj;
        return Intrinsics.areEqual(this.LIZ, c577030MdO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c577030MdO.LIZIZ);
    }

    public final int hashCode() {
        ArrayList<String> arrayList = this.LIZ;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList<String> arrayList2 = this.LIZIZ;
        return iHashCode + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSpecificAweTypeSupportStatusConfig(whitelist=");
        sb.append(this.LIZ);
        sb.append(", blacklist=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<String> LIZ() {
        return this.LIZIZ;
    }

    public final ArrayList<String> LIZIZ() {
        return this.LIZ;
    }

    public C577030MdO() {
        this(null, null);
    }

    public C577030MdO(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        this.LIZ = arrayList;
        this.LIZIZ = arrayList2;
    }
}
