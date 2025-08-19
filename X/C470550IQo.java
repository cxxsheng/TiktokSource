package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IQo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470550IQo {
    public final long LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C470550IQo) {
            return CheckNpe.checkEqual(((C470550IQo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerPanelShowData:%s,%s", LIZ());
    }

    public C470550IQo(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
