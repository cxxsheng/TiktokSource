package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1106, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1106 {
    public final int LIZ;
    public final User LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass1106) {
            return CheckNpe.checkEqual(((AnonymousClass1106) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelationUser:%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ AnonymousClass1106(int i, User user) {
        this(i, 0, user, "");
    }

    public static AnonymousClass1106 LIZ(AnonymousClass1106 anonymousClass1106, int i) {
        int i2 = anonymousClass1106.LIZ;
        User user = anonymousClass1106.LIZIZ;
        String requestId = anonymousClass1106.LIZLLL;
        anonymousClass1106.getClass();
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return new AnonymousClass1106(i2, i, user, requestId);
    }

    public AnonymousClass1106(int i, int i2, User user, String requestId) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.LIZ = i;
        this.LIZIZ = user;
        this.LIZJ = i2;
        this.LIZLLL = requestId;
    }
}
