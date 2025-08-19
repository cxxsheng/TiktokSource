package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380571I0u {
    public final String LIZ;
    public final String LIZIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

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
        if (!Intrinsics.areEqual(C2380571I0u.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.monitor.CardType");
        if (Intrinsics.areEqual(this.LIZ, ((C2380571I0u) obj).LIZ)) {
            return true;
        }
        return false;
    }

    public C2380571I0u(String type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = str;
    }
}
