package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856440yIh implements State {
    public final boolean a;
    public final String b;

    public C1856440yIh() {
        this(3);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.a), this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1856440yIh) {
            return CheckNpe.checkEqual(((C1856440yIh) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatPermissionGuideState:%s,%s", LIZIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1856440yIh(int i) {
        String str;
        if ((i & 2) != 0) {
            str = "";
        } else {
            str = null;
        }
        this(false, str);
    }

    public C1856440yIh(boolean z, String mobShowAction) {
        Intrinsics.checkNotNullParameter(mobShowAction, "mobShowAction");
        this.a = z;
        this.b = mobShowAction;
    }

    public static C1856440yIh LIZ(C1856440yIh c1856440yIh, boolean z, String mobShowAction, int i) {
        if ((i & 1) != 0) {
            z = c1856440yIh.a;
        }
        if ((i & 2) != 0) {
            mobShowAction = c1856440yIh.b;
        }
        c1856440yIh.getClass();
        Intrinsics.checkNotNullParameter(mobShowAction, "mobShowAction");
        return new C1856440yIh(z, mobShowAction);
    }
}
