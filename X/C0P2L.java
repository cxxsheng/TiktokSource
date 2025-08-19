package X;

import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2L, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2L {
    public final EventCategory LIZ;
    public final C0P5A LIZIZ;
    public final HashMap<String, Object> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0P2L) {
            return CheckNpe.checkEqual(((C0P2L) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Event:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0P2L(EventCategory eventCategory, C0P5A c0p5a) {
        this(eventCategory, c0p5a, new HashMap());
    }

    public C0P2L(EventCategory eventCategory, C0P5A eventType, HashMap<String, Object> eventInfo) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventInfo, "eventInfo");
        this.LIZ = eventCategory;
        this.LIZIZ = eventType;
        this.LIZJ = eventInfo;
    }
}
