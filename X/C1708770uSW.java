package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uSW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708770uSW {

    @SerializedName("show_style")
    public final int LIZ;

    @SerializedName("view_style")
    public final int LIZIZ;

    @SerializedName("emoji_style")
    public final int LIZJ;

    @SerializedName("enable_change_text")
    public final boolean LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1708770uSW) {
            return CheckNpe.checkEqual(((C1708770uSW) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeReplyEmojiConfig:%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C1708770uSW() {
        this(0, 0, 0, false);
    }

    public C1708770uSW(int i, int i2, int i3, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
    }
}
