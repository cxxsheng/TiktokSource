package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Paf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651780Paf {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C651780Paf) {
            return CheckNpe.checkEqual(((C651780Paf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvRoomSelectedMusicTipsViewBinder$KtvRoomSelectedMusicTipsData:%s,%s", LIZ());
    }

    public C651780Paf(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
