package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.CommentEditOutData;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KKA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KKA {
    public final int LIZ;
    public final CommentEditOutData LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0KKA) {
            return CheckNpe.checkEqual(((C0KKA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentMultiPreviewEditEvent:%s,%s", LIZ());
    }

    public C0KKA(int i, CommentEditOutData outData) {
        Intrinsics.checkNotNullParameter(outData, "outData");
        this.LIZ = i;
        this.LIZIZ = outData;
    }
}
