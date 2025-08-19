package X;

import android.content.Intent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.gamora.editor.NextStepType;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rlw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709730Rlw {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final Intent LIZJ;
    public final NextStepType LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C709730Rlw) {
            return CheckNpe.checkEqual(((C709730Rlw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GoNextActionData:%s,%s,%s,%s", LIZ());
    }

    public C709730Rlw(boolean z, boolean z2, Intent intent, NextStepType nextActionType) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(nextActionType, "nextActionType");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = intent;
        this.LIZLLL = nextActionType;
    }
}
