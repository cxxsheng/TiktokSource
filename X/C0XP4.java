package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XP4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XP4 {
    public final C0XPC LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnUpdateSideBarDataEvent:%s", this.LIZ);
    }

    public C0XP4(C0XPC data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XP4)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0XP4) obj).LIZ}, new Object[]{this.LIZ});
    }
}
