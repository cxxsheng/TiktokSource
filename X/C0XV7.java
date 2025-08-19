package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XV7, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XV7 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XV7) {
            return CheckNpe.checkEqual(((C0XV7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimeManagerBubbleShowConfig:%s,%s,%s,%s", LIZ());
    }

    public C0XV7(String tag, String bubbleText, String identifier, int i) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.LIZ = tag;
        this.LIZIZ = bubbleText;
        this.LIZJ = identifier;
        this.LIZLLL = i;
    }
}
