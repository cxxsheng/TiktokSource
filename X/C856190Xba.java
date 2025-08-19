package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856190Xba implements State {
    public final C853210XSi a;

    public C856190Xba() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MessageSideBarState:%s", this.a);
    }

    public C856190Xba(C853210XSi badgeStatus) {
        Intrinsics.checkNotNullParameter(badgeStatus, "badgeStatus");
        this.a = badgeStatus;
    }

    public /* synthetic */ C856190Xba(int i) {
        this(new C853210XSi(false, -1, ""));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C856190Xba)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C856190Xba) obj).a}, new Object[]{this.a});
    }
}
