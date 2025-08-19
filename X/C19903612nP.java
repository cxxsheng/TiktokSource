package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12nP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19903612nP {
    public String LIZ;
    public float LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19903612nP) {
            return CheckNpe.checkEqual(((C19903612nP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextItemStruct:%s,%s,%s", LIZ());
    }

    public C19903612nP(String textStr, float f, boolean z) {
        Intrinsics.checkNotNullParameter(textStr, "textStr");
        this.LIZ = textStr;
        this.LIZIZ = f;
        this.LIZJ = z;
    }
}
