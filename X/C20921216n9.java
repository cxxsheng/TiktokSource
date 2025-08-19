package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16n9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20921216n9 {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20921216n9) {
            return CheckNpe.checkEqual(((C20921216n9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BattleInviteBizData:%s,%s,%s,%s", LIZ());
    }

    public C20921216n9(long j, String titleStr, String inviteMode, boolean z) {
        Intrinsics.checkNotNullParameter(titleStr, "titleStr");
        Intrinsics.checkNotNullParameter(inviteMode, "inviteMode");
        this.LIZ = titleStr;
        this.LIZIZ = inviteMode;
        this.LIZJ = z;
        this.LIZLLL = j;
    }
}
