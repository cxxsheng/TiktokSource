package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19VQ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19VQ {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19VQ) {
            return CheckNpe.checkEqual(((C19VQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VisualSpeechPageAdapter$VisualSpeechTabData:%s,%s", LIZ());
    }

    public C19VQ(int i, String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = i;
        this.LIZIZ = tabName;
    }
}
