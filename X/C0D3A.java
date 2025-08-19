package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D3A, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D3A {

    @SerializedName("mask_color")
    public final String LIZ;

    @SerializedName("blur")
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0D3A) {
            return CheckNpe.checkEqual(((C0D3A) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EffectConfig:%s,%s", LIZ());
    }

    public C0D3A(String maskColor, float f) {
        Intrinsics.checkNotNullParameter(maskColor, "maskColor");
        this.LIZ = maskColor;
        this.LIZIZ = f;
    }
}
