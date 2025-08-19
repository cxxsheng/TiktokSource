package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gs4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433250Gs4 {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C433250Gs4)) {
            return false;
        }
        C433250Gs4 c433250Gs4 = (C433250Gs4) obj;
        return Intrinsics.areEqual(this.LIZ, c433250Gs4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c433250Gs4.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMChallengeDetailFetchSuccessEvent(challengeId=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C433250Gs4(String challengeId, String str) {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        this.LIZ = challengeId;
        this.LIZIZ = str;
    }
}
