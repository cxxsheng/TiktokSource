package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568030M9m {
    public final Function0<Boolean> LIZ;
    public final Function0<Boolean> LIZIZ;

    public C568030M9m() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C568030M9m) {
            return CheckNpe.checkEqual(((C568030M9m) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlbumKitConfig:%s,%s", LIZ());
    }

    public /* synthetic */ C568030M9m(int i) {
        this(AFLambdaS310S0000000_13.get$arr$(19), AFLambdaS310S0000000_13.get$arr$(20));
    }

    public C568030M9m(Function0<Boolean> isDebug, Function0<Boolean> needAdapterAndroidR) {
        Intrinsics.checkNotNullParameter(isDebug, "isDebug");
        Intrinsics.checkNotNullParameter(needAdapterAndroidR, "needAdapterAndroidR");
        this.LIZ = isDebug;
        this.LIZIZ = needAdapterAndroidR;
    }
}
