package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MlZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C582100MlZ {

    @SerializedName("config_list")
    public final List<C582110Mla> LIZ;

    @SerializedName("size_redundancy")
    public final float LIZIZ;

    @SerializedName("max_screen_width")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C582100MlZ) {
            return CheckNpe.checkEqual(((C582100MlZ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SettingsMediaMessageCoverConfig$SizeConfig:%s,%s,%s", LIZJ());
    }

    public final List<C582110Mla> LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public C582100MlZ(List<C582110Mla> configList, float f, int i) {
        Intrinsics.checkNotNullParameter(configList, "configList");
        this.LIZ = configList;
        this.LIZIZ = f;
        this.LIZJ = i;
    }
}
