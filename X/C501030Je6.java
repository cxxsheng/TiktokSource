package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Je6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501030Je6 {
    public final C501010Je4 LIZ;
    public final C501020Je5 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C501030Je6)) {
            return false;
        }
        C501030Je6 c501030Je6 = (C501030Je6) obj;
        return Intrinsics.areEqual(this.LIZ, c501030Je6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c501030Je6.LIZIZ);
    }

    public final int hashCode() {
        C501010Je4 c501010Je4 = this.LIZ;
        int iHashCode = (c501010Je4 == null ? 0 : c501010Je4.hashCode()) * 31;
        C501020Je5 c501020Je5 = this.LIZIZ;
        return iHashCode + (c501020Je5 != null ? c501020Je5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACTTitleConfig(mainTitleConfig=");
        sb.append(this.LIZ);
        sb.append(", subTitleConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C501030Je6() {
        this(new C501010Je4((Function1) null, (Function1) null, 7), new C501020Je5((Function1) null, (Function1) null, (Function1) null, 15));
    }

    public C501030Je6(C501010Je4 c501010Je4, C501020Je5 c501020Je5) {
        this.LIZ = c501010Je4;
        this.LIZIZ = c501020Je5;
    }
}
