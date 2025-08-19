package X;

import com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition;
import com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuideType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0euL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110980euL {
    public final ChannelGuideType LIZ;
    public final String LIZIZ;
    public final ChannelGuidePosition LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1110980euL) {
            return CheckNpe.checkEqual(((C1110980euL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChannelGuideConfig:%s,%s,%s,%s", LIZ());
    }

    public C1110980euL(ChannelGuideType type, String componentId, ChannelGuidePosition position, String tabId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = type;
        this.LIZIZ = componentId;
        this.LIZJ = position;
        this.LIZLLL = tabId;
    }
}
