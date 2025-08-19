package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cHN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009940cHN {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_all_label")
    public final boolean LIZIZ;

    @SerializedName("enable_labels")
    public final String[] LIZJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final String[] LIZJ() {
        return this.LIZJ;
    }

    public C1009940cHN() {
        this(false, false, new String[]{"show", "othershow", "realtime_click", "break"});
    }

    public C1009940cHN(boolean z, boolean z2, String[] enableLabels) {
        Intrinsics.checkNotNullParameter(enableLabels, "enableLabels");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = enableLabels;
    }
}
