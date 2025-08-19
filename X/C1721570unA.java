package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0unA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721570unA implements State {
    public static final C1721560un9 b = new C1721560un9();
    public final AbstractC1721600unD a;

    public C1721570unA() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatVerifiedState:%s", this.a);
    }

    public /* synthetic */ C1721570unA(int i) {
        this(C1721610unE.LIZ);
    }

    public C1721570unA(AbstractC1721600unD style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.a = style;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1721570unA)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1721570unA) obj).a}, new Object[]{this.a});
    }
}
