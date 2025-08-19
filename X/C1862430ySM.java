package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ySM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862430ySM {

    @SerializedName("emoji_parsing_opt")
    public final boolean LIZ;

    @SerializedName("emoji_regex_parsing_length")
    public final int LIZIZ;

    @SerializedName("emoji_regex_parsing_mob_rate")
    public final int LIZJ;

    @SerializedName("match_emoji_parsing_one")
    public final boolean LIZLLL;

    @SerializedName("update_emoji_span_partial")
    public final boolean LJ;

    @SerializedName("emoji_selection_bug_fix")
    public final boolean LJFF;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1862430ySM) {
            return CheckNpe.checkEqual(((C1862430ySM) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ABImTextLengthExpandEmojiOptConfig:%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LJ;
    }

    public C1862430ySM() {
        this(false, -1, 20, false, false, true);
    }

    public C1862430ySM(boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
    }
}
