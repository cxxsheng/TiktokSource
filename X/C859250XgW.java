package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859250XgW implements InterfaceC778360UYl {
    public String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C859250XgW) {
            return CheckNpe.checkEqual(((C859250XgW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MateObdItemSectionTitle:%s,%s,%s,%s", LIZ());
    }

    public C859250XgW(String title, String subtitle, boolean z, int i) {
        subtitle = (i & 2) != 0 ? "" : subtitle;
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.LIZ = title;
        this.LIZIZ = subtitle;
        this.LIZJ = z;
        this.LIZLLL = false;
    }
}
