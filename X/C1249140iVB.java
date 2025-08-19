package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iVB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249140iVB {

    @SerializedName("page_name")
    public final String LIZ;

    @SerializedName("extras_names")
    public final String[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1249140iVB)) {
            return false;
        }
        C1249140iVB c1249140iVB = (C1249140iVB) obj;
        return Intrinsics.areEqual(this.LIZ, c1249140iVB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1249140iVB.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String[] strArr = this.LIZIZ;
        return iHashCode + (strArr != null ? Arrays.hashCode(strArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlPositionEntry(pageName=");
        sb.append(this.LIZ);
        sb.append(", extrasNames=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1249140iVB(String str, String[] strArr) {
        this.LIZ = str;
        this.LIZIZ = strArr;
    }
}
