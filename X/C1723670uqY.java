package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723670uqY {

    @SerializedName("opt_flag")
    public final C1723720uqd LIZ;

    @SerializedName("theme")
    public final C1723710uqc LIZIZ;

    public final C1723720uqd LIZ() {
        return this.LIZ;
    }

    public final C1723710uqc LIZIZ() {
        return this.LIZIZ;
    }

    public C1723670uqY() {
        this(new C1723720uqd(false, false, false, false, false, false), new C1723710uqc(0, 0, null, null, null, null, null, null, null, null, null, 0, 4095, null));
    }

    public C1723670uqY(C1723720uqd optFlag, C1723710uqc theme) {
        Intrinsics.checkNotNullParameter(optFlag, "optFlag");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.LIZ = optFlag;
        this.LIZIZ = theme;
    }
}
