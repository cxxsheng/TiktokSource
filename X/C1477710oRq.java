package X;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477710oRq {
    public final Context LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final C1477620oRh LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL, Boolean.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1477710oRq) {
            return CheckNpe.checkEqual(((C1477710oRq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XplayBasicEnv:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1477710oRq(Context context, String roomOwnerUserId, boolean z, String userId, C1477620oRh startParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomOwnerUserId, "roomOwnerUserId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(startParams, "startParams");
        this.LIZ = context;
        this.LIZIZ = roomOwnerUserId;
        this.LIZJ = z;
        this.LIZLLL = userId;
        this.LJ = true;
        this.LJFF = startParams;
    }
}
