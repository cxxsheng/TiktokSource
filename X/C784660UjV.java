package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784660UjV {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("rank")
    public final int LIZIZ;

    @SerializedName("button_text")
    public final String LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C784660UjV) {
            return CheckNpe.checkEqual(((C784660UjV) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InterestItemConfig:%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C784660UjV() {
        this("", 0, "");
    }

    public C784660UjV(String type, int i, String buttonText) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        this.LIZ = type;
        this.LIZIZ = i;
        this.LIZJ = buttonText;
    }
}
