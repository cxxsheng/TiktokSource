package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08We, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2172108We {

    @SerializedName("font_normal")
    public final String LIZ;

    @SerializedName("font_middle")
    public final String LIZIZ;

    @SerializedName("font_large")
    public final String LIZJ;

    @SerializedName("fe_extra_data")
    public final C2172208Wf LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2172108We) {
            return CheckNpe.checkEqual(((C2172108We) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScreenData:%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C2172108We(String fontNormal, String fontMiddle, String fontLarge, C2172208Wf feExtraData) {
        Intrinsics.checkNotNullParameter(fontNormal, "fontNormal");
        Intrinsics.checkNotNullParameter(fontMiddle, "fontMiddle");
        Intrinsics.checkNotNullParameter(fontLarge, "fontLarge");
        Intrinsics.checkNotNullParameter(feExtraData, "feExtraData");
        this.LIZ = fontNormal;
        this.LIZIZ = fontMiddle;
        this.LIZJ = fontLarge;
        this.LIZLLL = feExtraData;
    }
}
