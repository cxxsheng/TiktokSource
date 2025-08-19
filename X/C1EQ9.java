package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EQ9, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EQ9 {

    @SerializedName("right_text")
    public final String LIZ;

    @SerializedName("duration")
    public final int LIZIZ;

    @SerializedName("is_outside_touchable")
    public final boolean LIZJ;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public C1EQ9() {
        this("确认", 5000, true);
    }

    public C1EQ9(String rightText, int i, boolean z) {
        Intrinsics.checkNotNullParameter(rightText, "rightText");
        this.LIZ = rightText;
        this.LIZIZ = i;
        this.LIZJ = z;
    }
}
