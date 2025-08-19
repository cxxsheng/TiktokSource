package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UYR, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UYR {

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
        if (obj != null && !(obj instanceof C0UYR)) {
            return false;
        }
        String str2 = this.LIZ;
        C0UYR c0uyr = (C0UYR) obj;
        if (c0uyr != null) {
            str = c0uyr.LIZ;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str2, str);
    }
}
