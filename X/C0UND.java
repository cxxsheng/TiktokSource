package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UND, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UND {

    @SerializedName("text")
    public String LIZ;

    public final int hashCode() {
        String str = this.LIZ;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj != null && !(obj instanceof C0UND)) {
            return false;
        }
        String str2 = this.LIZ;
        C0UND c0und = (C0UND) obj;
        if (c0und != null) {
            str = c0und.LIZ;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str2, str);
    }
}
