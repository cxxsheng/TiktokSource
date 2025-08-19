package X;

import com.ss.android.ugc.aweme.search.monitor.TraceType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0Z9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899350Z9u extends C2380511I0o {
    public final long LIZJ;
    public final boolean LIZLLL;
    public final JSONArray LJ;

    @Override // X.C2380511I0o
    public final int hashCode() {
        long j = this.LIZJ;
        return (((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode();
    }

    @Override // X.C2380511I0o
    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C899350Z9u.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.monitor.LynxCardUpdateTrace");
        C899350Z9u c899350Z9u = (C899350Z9u) obj;
        if (this.LIZIZ == c899350Z9u.LIZIZ && this.LIZJ == c899350Z9u.LIZJ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C899350Z9u(C2380421I0f rootTrace, long j, boolean z, JSONArray extra) {
        super(rootTrace, TraceType.LYNX_CARD_UPDATE);
        Intrinsics.checkNotNullParameter(rootTrace, "rootTrace");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZJ = j;
        this.LIZLLL = z;
        this.LJ = extra;
    }
}
