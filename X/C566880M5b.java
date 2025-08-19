package X;

import android.database.Cursor;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566880M5b {
    public boolean LIZ;
    public final int LIZIZ;
    public final Cursor LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C566880M5b) {
            return CheckNpe.checkEqual(((C566880M5b) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MediaChooseViewModel2$CacheCursor:%s,%s,%s", LIZ());
    }

    public C566880M5b(int i, Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.LIZ = true;
        this.LIZIZ = i;
        this.LIZJ = cursor;
    }
}
