package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404860FnN {
    public final List<Integer> LIZ;
    public final String LIZIZ;
    public final Function1<User, Boolean> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C404860FnN) {
            return CheckNpe.checkEqual(((C404860FnN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelationReasonRule:%s,%s,%s", LIZ());
    }

    public C404860FnN(String result, List scene, Function1 needIntercept) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(needIntercept, "needIntercept");
        this.LIZ = scene;
        this.LIZIZ = result;
        this.LIZJ = needIntercept;
    }
}
