package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418700GNd {
    public final Function0<Boolean> LIZ;
    public final boolean LIZIZ;
    public final C417880GJz LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418700GNd)) {
            return false;
        }
        C418700GNd c418700GNd = (C418700GNd) obj;
        return Intrinsics.areEqual(this.LIZ, c418700GNd.LIZ) && this.LIZIZ == c418700GNd.LIZIZ && Intrinsics.areEqual(this.LIZJ, c418700GNd.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C417880GJz c417880GJz = this.LIZJ;
        return iHashCode + (c417880GJz == null ? 0 : c417880GJz.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnifyLoadingExtraConfig(aiProcessAsync=");
        sb.append(this.LIZ);
        sb.append(", forceMuteMusic=");
        sb.append(this.LIZIZ);
        sb.append(", mobConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C418700GNd() {
        this(AFLambdaS305S0000000_9.get$arr$(103), false, null);
    }

    public C418700GNd(Function0<Boolean> aiProcessAsync, boolean z, C417880GJz c417880GJz) {
        Intrinsics.checkNotNullParameter(aiProcessAsync, "aiProcessAsync");
        this.LIZ = aiProcessAsync;
        this.LIZIZ = z;
        this.LIZJ = c417880GJz;
    }
}
