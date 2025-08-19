package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275910Aks {
    public final String LIZ;
    public final Function1<Context, Unit> LIZIZ;
    public final Function1<Context, Unit> LIZJ;

    public C275910Aks() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C275910Aks)) {
            return false;
        }
        C275910Aks c275910Aks = (C275910Aks) obj;
        return Intrinsics.areEqual(this.LIZ, c275910Aks.LIZ) && Intrinsics.areEqual(this.LIZIZ, c275910Aks.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c275910Aks.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Function1<Context, Unit> function1 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<Context, Unit> function12 = this.LIZJ;
        return iHashCode2 + (function12 != null ? function12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseLiveRoomEvent(source=");
        sb.append(this.LIZ);
        sb.append(", doBeforeClose=");
        sb.append(this.LIZIZ);
        sb.append(", doAfterClose=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C275910Aks(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
