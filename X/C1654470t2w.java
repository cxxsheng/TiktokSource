package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0t2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1654470t2w {
    public boolean LIZ;
    public boolean LIZIZ;

    public C1654470t2w() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1654470t2w) {
            return CheckNpe.checkEqual(((C1654470t2w) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiCardHelper$LynxCommentCardStatus:%s,%s", LIZ());
    }

    public C1654470t2w(int i) {
        this.LIZ = false;
        this.LIZIZ = false;
    }
}
