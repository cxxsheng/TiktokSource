package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lt3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379260lt3 {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1379260lt3) {
            return CheckNpe.checkEqual(((C1379260lt3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerPageInfo:%s,%s,%s", LIZ());
    }

    public C1379260lt3(String panel, String categoryKey, long j) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        this.LIZ = panel;
        this.LIZIZ = categoryKey;
        this.LIZJ = j;
    }
}
