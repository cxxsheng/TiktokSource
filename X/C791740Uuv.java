package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uuv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791740Uuv implements QModel {
    public final C791750Uuw a;
    public final C791450UuS b;
    public final boolean c;
    public final boolean d;

    public C791740Uuv() {
        this(null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C791740Uuv)) {
            return false;
        }
        C791740Uuv c791740Uuv = (C791740Uuv) obj;
        return Intrinsics.areEqual(this.a, c791740Uuv.a) && Intrinsics.areEqual(this.b, c791740Uuv.b) && this.c == c791740Uuv.c && this.d == c791740Uuv.d;
    }

    public final int hashCode() {
        C791750Uuw c791750Uuw = this.a;
        int iHashCode = (c791750Uuw == null ? 0 : c791750Uuw.hashCode()) * 31;
        C791450UuS c791450UuS = this.b;
        return ((((iHashCode + (c791450UuS != null ? c791450UuS.hashCode() : 0)) * 31) + (this.c ? 1231 : 1237)) * 31) + (this.d ? 1231 : 1237);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FluxBusinessParams(pageParams=");
        sb.append(this.a);
        sb.append(", itemParams=");
        sb.append(this.b);
        sb.append(", isCleanMode=");
        sb.append(this.c);
        sb.append(", isPageSelected=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C791740Uuv(C791750Uuw c791750Uuw, int i) {
        this((i & 1) != 0 ? null : c791750Uuw, null, false, false);
    }

    public C791740Uuv(C791750Uuw c791750Uuw, C791450UuS c791450UuS, boolean z, boolean z2) {
        this.a = c791750Uuw;
        this.b = c791450UuS;
        this.c = z;
        this.d = z2;
    }

    public static C791740Uuv LIZ(C791740Uuv c791740Uuv, C791750Uuw c791750Uuw, C791450UuS c791450UuS, boolean z, int i) {
        boolean z2;
        if ((i & 1) != 0) {
            c791750Uuw = c791740Uuv.a;
        }
        if ((i & 2) != 0) {
            c791450UuS = c791740Uuv.b;
        }
        if ((i & 4) != 0) {
            z2 = c791740Uuv.c;
        } else {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z = c791740Uuv.d;
        }
        c791740Uuv.getClass();
        return new C791740Uuv(c791750Uuw, c791450UuS, z2, z);
    }
}
