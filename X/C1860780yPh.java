package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860780yPh {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("icon_id")
    public final int LIZIZ;

    @SerializedName("ratio")
    public final float LIZJ;

    @SerializedName("icon_accessibility")
    public final String LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1860780yPh) {
            return CheckNpe.checkEqual(((C1860780yPh) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReadState:%s,%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C1860780yPh() {
        this("", 0, 0.0f, "");
    }

    public C1860780yPh(String text, int i, float f, String iconAccessibility) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(iconAccessibility, "iconAccessibility");
        this.LIZ = text;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = iconAccessibility;
    }
}
