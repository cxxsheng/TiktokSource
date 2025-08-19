package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Re, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21326318Re {
    public final Function0<Unit> LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21326318Re) {
            return CheckNpe.checkEqual(((C21326318Re) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabComponentReqHolder$TaskEntry:%s,%s", LIZ());
    }

    public C21326318Re(Function0<Unit> task, String tag) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = task;
        this.LIZIZ = tag;
    }
}
