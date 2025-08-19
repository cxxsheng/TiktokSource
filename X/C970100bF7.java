package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bF7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970100bF7 implements State {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;

    /* JADX WARN: Illegal instructions before constructor call */
    public C970100bF7() {
        Boolean bool = null;
        this(bool, bool, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970100bF7)) {
            return false;
        }
        C970100bF7 c970100bF7 = (C970100bF7) obj;
        return Intrinsics.areEqual(this.a, c970100bF7.a) && Intrinsics.areEqual(this.b, c970100bF7.b) && Intrinsics.areEqual(this.c, c970100bF7.c);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.c;
        return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisableInputActionState(isDisableInputAction=");
        sb.append(this.a);
        sb.append(", hasWallPaper=");
        sb.append(this.b);
        sb.append(", isStrangerBarShow=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C970100bF7(Boolean bool, Boolean bool2, Boolean bool3) {
        this.a = bool;
        this.b = bool2;
        this.c = bool3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C970100bF7(Boolean bool, Boolean bool2, int i) {
        Boolean bool3;
        bool = (i & 1) != 0 ? Boolean.FALSE : bool;
        bool2 = (i & 2) != 0 ? Boolean.FALSE : bool2;
        if ((i & 4) != 0) {
            bool3 = Boolean.FALSE;
        } else {
            bool3 = null;
        }
        this(bool, bool2, bool3);
    }
}
