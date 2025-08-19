package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fl9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403480Fl9 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("count")
    public int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C403480Fl9) {
            return CheckNpe.checkEqual(((C403480Fl9) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveSmallWidgetCarouselConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C403480Fl9() {
        this(false, 0);
    }

    public C403480Fl9(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
