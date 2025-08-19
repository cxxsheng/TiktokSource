package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.MediumVideoBannerStruct;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203441B5n implements InterfaceC534800KrT {
    public final int LIZ;
    public final MediumVideoBannerStruct LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2203441B5n) {
            return CheckNpe.checkEqual(((C2203441B5n) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BannerClickEvent:%s,%s", LIZ());
    }

    public C2203441B5n(int i, MediumVideoBannerStruct banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.LIZ = i;
        this.LIZIZ = banner;
    }
}
