package X;

import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntrance;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WxY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844330WxY implements InterfaceC780500Ucn {
    public final List<ServiceEntrance> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrialCourseServiceViewItem:%s", this.LIZ);
    }

    public C844330WxY(List<ServiceEntrance> entrances) {
        Intrinsics.checkNotNullParameter(entrances, "entrances");
        this.LIZ = entrances;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C844330WxY)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C844330WxY) obj).LIZ}, new Object[]{this.LIZ});
    }
}
