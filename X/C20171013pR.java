package X;

import com.bytedance.ies.ugc.nunki.impl.schedule.NunkiScheduleType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13pR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20171013pR {
    public final NunkiScheduleType LIZ;
    public final int LIZIZ;

    public C20171013pR() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20171013pR) {
            return CheckNpe.checkEqual(((C20171013pR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NunkiScheduleParam:%s,%s", LIZ());
    }

    public /* synthetic */ C20171013pR(int i) {
        this(NunkiScheduleType.DEFAULT, 0);
    }

    public C20171013pR(NunkiScheduleType scheduleType, int i) {
        Intrinsics.checkNotNullParameter(scheduleType, "scheduleType");
        this.LIZ = scheduleType;
        this.LIZIZ = i;
    }
}
