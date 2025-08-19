package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1H, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O1H {

    @SerializedName("orientation")
    public final String LIZ;

    public C0O1H() {
        this(null);
    }

    public final boolean LIZ() {
        return Intrinsics.areEqual(this.LIZ, "vertical");
    }

    public C0O1H(String str) {
        this.LIZ = str;
    }
}
