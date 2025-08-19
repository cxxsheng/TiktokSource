package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404790FnG {

    @SerializedName("value")
    public final String LIZ;

    @SerializedName("color")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C404790FnG) {
            return CheckNpe.checkEqual(((C404790FnG) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextConfig:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C404790FnG() {
        this("", "");
    }

    public C404790FnG(String value, String color) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(color, "color");
        this.LIZ = value;
        this.LIZIZ = color;
    }
}
