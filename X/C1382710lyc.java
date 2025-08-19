package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1382710lyc {

    @SerializedName("action")
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public C1382710lyc() {
        this("");
    }

    public C1382710lyc(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
    }
}
