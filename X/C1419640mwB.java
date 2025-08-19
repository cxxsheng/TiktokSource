package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mwB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1419640mwB {

    @SerializedName("privilege_name")
    public final String LIZ;

    @SerializedName("toast_text")
    public final String LIZIZ;

    @SerializedName("wear_status")
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1419640mwB) {
            return CheckNpe.checkEqual(((C1419640mwB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PrivilegeMethod$Params:%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C1419640mwB() {
        this("", "", 0);
    }

    public C1419640mwB(String privilegeName, String toastText, int i) {
        Intrinsics.checkNotNullParameter(privilegeName, "privilegeName");
        Intrinsics.checkNotNullParameter(toastText, "toastText");
        this.LIZ = privilegeName;
        this.LIZIZ = toastText;
        this.LIZJ = i;
    }
}
