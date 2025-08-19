package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ueo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716390ueo implements State {
    public static final /* synthetic */ int c = 0;
    public final int a;
    public final boolean b;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1716390ueo) {
            return CheckNpe.checkEqual(((C1716390ueo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NewMsgTipsState:%s,%s", LIZ());
    }

    public C1716390ueo() {
        this(0, false);
    }

    public final boolean LIZIZ() {
        if (this.a == 0 && this.b) {
            return true;
        }
        return false;
    }

    public C1716390ueo(int i, boolean z) {
        this.a = i;
        this.b = z;
    }
}
