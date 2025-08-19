package X;

import com.bytedance.android.livesdk.room.state.WidgetLevel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Jj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1119604Jj extends C1128804Mx {
    public final WidgetLevel LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RoomWidgetLoadFinishData:%s", this.LIZ);
    }

    public C1119604Jj(WidgetLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.LIZ = level;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1119604Jj)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1119604Jj) obj).LIZ}, new Object[]{this.LIZ});
    }
}
