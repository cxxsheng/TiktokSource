package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07iS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1979707iS {
    public final Aweme LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1979707iS)) {
            return false;
        }
        C1979707iS c1979707iS = (C1979707iS) obj;
        return Intrinsics.areEqual(this.LIZ, c1979707iS.LIZ) && this.LIZIZ == c1979707iS.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1979707iS.LIZJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        return ((((aweme == null ? 0 : aweme.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletTabChangeCinemaEvent(aweme=");
        sb.append(this.LIZ);
        sb.append(", toSingle=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1979707iS(Aweme aweme, boolean z, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = aweme;
        this.LIZIZ = z;
        this.LIZJ = eventType;
    }
}
