package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871440Y0l {
    public final String LIZ;
    public final boolean LIZIZ;
    public final Function0<Unit> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C871440Y0l)) {
            return false;
        }
        C871440Y0l c871440Y0l = (C871440Y0l) obj;
        return Intrinsics.areEqual(this.LIZ, c871440Y0l.LIZ) && this.LIZIZ == c871440Y0l.LIZIZ && Intrinsics.areEqual(this.LIZJ, c871440Y0l.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Function0<Unit> function0 = this.LIZJ;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentConfig(content=");
        sb.append(this.LIZ);
        sb.append(", addQuote=");
        sb.append(this.LIZIZ);
        sb.append(", onClickContent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C871440Y0l(String str) {
        this(str, null, false);
    }

    public C871440Y0l(String content, Function0 function0, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = z;
        this.LIZJ = function0;
    }
}
