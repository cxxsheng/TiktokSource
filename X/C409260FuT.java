package X;

import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequestBody;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FuT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409260FuT {
    public final long LIZ;
    public final String LIZIZ;
    public final SolariaNearLineRequestBody LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C409260FuT) {
            return CheckNpe.checkEqual(((C409260FuT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DelaySendBody:%s,%s,%s,%s", LIZ());
    }

    public C409260FuT(long j, String type, SolariaNearLineRequestBody body, long j2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(body, "body");
        this.LIZ = j;
        this.LIZIZ = type;
        this.LIZJ = body;
        this.LIZLLL = j2;
    }
}
