package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T0L, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T0L {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T0L) {
            return CheckNpe.checkEqual(((C0T0L) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SocialStickerInputIndicatorUIState:%s,%s", LIZ());
    }

    public C0T0L(String hintContent, int i) {
        Intrinsics.checkNotNullParameter(hintContent, "hintContent");
        this.LIZ = hintContent;
        this.LIZIZ = i;
    }
}
