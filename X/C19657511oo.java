package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19657511oo implements InterfaceC19626311jm {
    public static final /* synthetic */ int LIZIZ = 0;
    public final List<C19658011ot> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoLComponentTabState:%s", this.LIZ);
    }

    public C19657511oo(List<C19658011ot> navInfo) {
        Intrinsics.checkNotNullParameter(navInfo, "navInfo");
        this.LIZ = navInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19657511oo)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19657511oo) obj).LIZ}, new Object[]{this.LIZ});
    }
}
