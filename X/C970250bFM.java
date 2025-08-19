package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970250bFM {
    public final JsonObject LIZ;
    public final C970240bFL LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970250bFM)) {
            return false;
        }
        C970250bFM c970250bFM = (C970250bFM) obj;
        return Intrinsics.areEqual(this.LIZ, c970250bFM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c970250bFM.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C970240bFL c970240bFL = this.LIZIZ;
        return iHashCode + (c970240bFL == null ? 0 : c970240bFL.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PetElfAchieveResponse(response=");
        sb.append(this.LIZ);
        sb.append(", petElfInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C970250bFM(JsonObject response, C970240bFL c970240bFL) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = response;
        this.LIZIZ = c970240bFL;
    }
}
