package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470480IQh {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RefreshPostReachModuleEvent:%s", this.LIZ);
    }

    public C470480IQh(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C470480IQh)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C470480IQh) obj).LIZ}, new Object[]{this.LIZ});
    }
}
