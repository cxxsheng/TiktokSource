package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cYo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020750cYo<DATA> {
    public static final C1020420cYH LIZLLL = new C1020420cYH();
    public DATA LIZ;
    public Exception LIZIZ;
    public final Bundle LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1020750cYo)) {
            return false;
        }
        C1020750cYo c1020750cYo = (C1020750cYo) obj;
        return Intrinsics.areEqual(this.LIZ, c1020750cYo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1020750cYo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1020750cYo.LIZJ);
    }

    public final int hashCode() {
        DATA data = this.LIZ;
        int iHashCode = (data == null ? 0 : data.hashCode()) * 31;
        Exception exc = this.LIZIZ;
        int iHashCode2 = (iHashCode + (exc == null ? 0 : exc.hashCode())) * 31;
        Bundle bundle = this.LIZJ;
        return iHashCode2 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response(data=");
        sb.append(this.LIZ);
        sb.append(", error=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1020750cYo(DATA data, Exception exc, Bundle bundle) {
        this.LIZ = data;
        this.LIZIZ = exc;
        this.LIZJ = bundle;
    }
}
