package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hT8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209430hT8 {

    @SerializedName("replace_text")
    public final String LIZ;

    @SerializedName("offset_start")
    public final int LIZIZ;

    @SerializedName("offset_end")
    public final int LIZJ;

    @SerializedName("action_type")
    public final String LIZLLL;

    @SerializedName("link_style")
    public final String LJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1209430hT8) {
            return CheckNpe.checkEqual(((C1209430hT8) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Message$Display$PatchSpan:%s,%s,%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C1209430hT8(String replaceText, int i, int i2, String actionType, String linkStyle) {
        Intrinsics.checkNotNullParameter(replaceText, "replaceText");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(linkStyle, "linkStyle");
        this.LIZ = replaceText;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = actionType;
        this.LJ = linkStyle;
    }
}
