package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0axH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959040axH {

    @SerializedName("rp_bg_color_android")
    public final String LIZ;

    @SerializedName("style")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959040axH) {
            return CheckNpe.checkEqual(((C959040axH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ABShareRedPacketData:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C959040axH() {
        this("#ff5f68", "");
    }

    public C959040axH(String rp_bg_color, String style) {
        Intrinsics.checkNotNullParameter(rp_bg_color, "rp_bg_color");
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = rp_bg_color;
        this.LIZIZ = style;
    }
}
