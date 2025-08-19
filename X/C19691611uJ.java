package X;

import com.bytedance.android.gamecp.business.gamedetail.base.model.GroupJoinStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11uJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19691611uJ implements InterfaceC19626311jm {
    public static final /* synthetic */ int LIZIZ = 0;
    public final GroupJoinStatus LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FansGroupState:%s", this.LIZ);
    }

    public C19691611uJ(GroupJoinStatus joinStatus) {
        Intrinsics.checkNotNullParameter(joinStatus, "joinStatus");
        this.LIZ = joinStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19691611uJ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19691611uJ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
