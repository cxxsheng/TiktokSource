package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09nm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2522309nm {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("avatar")
    public final String LIZIZ;

    @SerializedName("points")
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2522309nm) {
            return CheckNpe.checkEqual(((C2522309nm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("User:%s,%s,%s", LIZ());
    }

    public C2522309nm() {
        this("", "", "0");
    }

    public C2522309nm(String name, String avatar, String point) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(point, "point");
        this.LIZ = name;
        this.LIZIZ = avatar;
        this.LIZJ = point;
    }
}
