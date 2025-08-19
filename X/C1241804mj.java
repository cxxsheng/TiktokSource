package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1241804mj {
    public final Function0<Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniChangeMusicBottomBarAction:%s", this.LIZ);
    }

    public C1241804mj(Function0<Unit> submit) {
        Intrinsics.checkNotNullParameter(submit, "submit");
        this.LIZ = submit;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1241804mj)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1241804mj) obj).LIZ}, new Object[]{this.LIZ});
    }
}
