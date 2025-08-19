package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724890usW {
    public static final /* synthetic */ int LIZLLL = 0;
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final int hashCode() {
        return (this.LIZ * 31) + this.LIZIZ.hashCode();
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
        if (!Intrinsics.areEqual(C1724890usW.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.ActiveFetchItem");
        C1724890usW c1724890usW = (C1724890usW) obj;
        if (this.LIZ == c1724890usW.LIZ && Intrinsics.areEqual(this.LIZIZ, c1724890usW.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C1724890usW(int i, String id, int i2) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = i;
        this.LIZIZ = id;
        this.LIZJ = i2;
    }
}
