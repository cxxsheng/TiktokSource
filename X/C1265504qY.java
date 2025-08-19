package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04qY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1265504qY {
    public final Function0<Unit> LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Function0<Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1265504qY) {
            return CheckNpe.checkEqual(((C1265504qY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationEntranceSceneAction:%s,%s,%s", LIZ());
    }

    public C1265504qY(Function0<Unit> onClick, Function0<Boolean> getPromptStatus, Function0<Unit> setPromptStatus) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(getPromptStatus, "getPromptStatus");
        Intrinsics.checkNotNullParameter(setPromptStatus, "setPromptStatus");
        this.LIZ = onClick;
        this.LIZIZ = getPromptStatus;
        this.LIZJ = setPromptStatus;
    }
}
