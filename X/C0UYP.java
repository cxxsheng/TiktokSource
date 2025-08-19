package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UYP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UYP {

    @SerializedName("id")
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
        if (obj != null && !(obj instanceof C0UYP)) {
            return false;
        }
        String str2 = this.LIZ;
        C0UYP c0uyp = (C0UYP) obj;
        if (c0uyp != null) {
            str = c0uyp.LIZ;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str2, str);
    }
}
