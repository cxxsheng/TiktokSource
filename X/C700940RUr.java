package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RUr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700940RUr {

    @SerializedName("enable_style_beauty")
    public final boolean LIZ;

    @SerializedName("style_bubble_text")
    public final String LIZIZ;

    @SerializedName("style_bubble_show_time")
    public final long LIZJ;

    @SerializedName("check_exclusion_opt")
    public final boolean LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C700940RUr) {
            return CheckNpe.checkEqual(((C700940RUr) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordPageAddStyleBeautyConfig:%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C700940RUr() {
        this(false, "试试更多主题风格", 5000L, true);
    }

    public C700940RUr(boolean z, String styleBubbleText, long j, boolean z2) {
        Intrinsics.checkNotNullParameter(styleBubbleText, "styleBubbleText");
        this.LIZ = z;
        this.LIZIZ = styleBubbleText;
        this.LIZJ = j;
        this.LIZLLL = z2;
    }
}
