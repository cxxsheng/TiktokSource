package X;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0N6P, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N6P {
    public final C592650N6e<String> LIZ;
    public final C592650N6e<String> LIZIZ;

    public C0N6P() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0N6P) {
            return CheckNpe.checkEqual(((C0N6P) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedFilter:%s,%s", LIZ());
    }

    public C0N6P(Object obj) {
        C592650N6e<String> c592650N6e = new C592650N6e<>(CameraPositionSearchWaitTime.DEFAULT);
        C592650N6e<String> c592650N6e2 = new C592650N6e<>(100);
        this.LIZ = c592650N6e;
        this.LIZIZ = c592650N6e2;
    }
}
