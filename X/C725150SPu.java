package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725150SPu {

    @SerializedName("menu")
    public final String LIZ;

    @SerializedName("config")
    public final String LIZIZ;

    @SerializedName("disable")
    public final boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C725150SPu) {
            return CheckNpe.checkEqual(((C725150SPu) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomBarFeatureExpConfig:%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C725150SPu(String menu, String config, boolean z) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = menu;
        this.LIZIZ = config;
        this.LIZJ = z;
    }
}
