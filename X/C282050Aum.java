package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282050Aum {
    public final Map<String, String> LIZ;
    public Room LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveAddWidgetLogger$ReportData:%s", this.LIZ);
    }

    public C282050Aum(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C282050Aum)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C282050Aum) obj).LIZ}, new Object[]{this.LIZ});
    }
}
