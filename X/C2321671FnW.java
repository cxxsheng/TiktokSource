package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321671FnW {

    @SerializedName("is_complete")
    public final boolean LIZ;

    @SerializedName("bonus_text")
    public final String LIZIZ;

    @SerializedName("bonus_icon")
    public final String LIZJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C2321671FnW() {
        this(true, "", "");
    }

    public C2321671FnW(boolean z, String bonusText, String bonusIcon) {
        Intrinsics.checkNotNullParameter(bonusText, "bonusText");
        Intrinsics.checkNotNullParameter(bonusIcon, "bonusIcon");
        this.LIZ = z;
        this.LIZIZ = bonusText;
        this.LIZJ = bonusIcon;
    }
}
