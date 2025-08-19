package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.minilunaplayer.views.cover.NetCardEntityType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AQK, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AQK extends C1AQL {
    public final String LIZ;
    public final C1AQS LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1AQK)) {
            return false;
        }
        C1AQK c1aqk = (C1AQK) obj;
        return Intrinsics.areEqual(this.LIZ, c1aqk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1aqk.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C1AQS c1aqs = this.LIZIZ;
        return iHashCode + (c1aqs == null ? 0 : c1aqs.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverPageViewData(coverUrl=");
        sb.append(this.LIZ);
        sb.append(", anchorViewData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1AQK(String coverUrl, C1AQS c1aqs) {
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        final NetCardEntityType netCardEntityType = NetCardEntityType.COVER;
        new Object(netCardEntityType) { // from class: X.1AQL
            {
                Intrinsics.checkNotNullParameter(netCardEntityType, "type");
            }
        };
        this.LIZ = coverUrl;
        this.LIZIZ = c1aqs;
    }
}
