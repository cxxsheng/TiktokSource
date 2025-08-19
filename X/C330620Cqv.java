package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330620Cqv {

    @SerializedName("image")
    public final C01J8 LIZ;

    @SerializedName("effect_config")
    public final C0D3A LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C330620Cqv) {
            return CheckNpe.checkEqual(((C330620Cqv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BgStyle:%s,%s", LIZ());
    }

    public C330620Cqv(C01J8 image, C0D3A effectConfig) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        this.LIZ = image;
        this.LIZIZ = effectConfig;
    }
}
