package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1880707Ic {
    public final C07IZ LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1880707Ic) {
            return CheckNpe.checkEqual(((C1880707Ic) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PromptItem:%s,%s", LIZ());
    }

    public C1880707Ic(C07IZ prompt, boolean z) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        this.LIZ = prompt;
        this.LIZIZ = z;
    }
}
