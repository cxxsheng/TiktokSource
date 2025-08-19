package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CYY, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CYY {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CYY) {
            return CheckNpe.checkEqual(((C1CYY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveChatMessage$MessageAppendData:%s,%s,%s,%s", LIZ());
    }

    public C1CYY() {
        this("", "", false, false);
    }

    public C1CYY(String typerMsgId, String text, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(typerMsgId, "typerMsgId");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = typerMsgId;
        this.LIZIZ = text;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
