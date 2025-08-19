package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422880GbL {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("toast_text")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C422880GbL) {
            return CheckNpe.checkEqual(((C422880GbL) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowToastConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C422880GbL() {
        this(true, "该模板不可用");
    }

    public C422880GbL(boolean z, String toastText) {
        Intrinsics.checkNotNullParameter(toastText, "toastText");
        this.LIZ = z;
        this.LIZIZ = toastText;
    }
}
