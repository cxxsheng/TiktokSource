package X;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1416, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1416 {
    public final String LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final long LJ;
    public long LJFF;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AnonymousClass1416.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper.FeedModelStatisticsItem");
        AnonymousClass1416 anonymousClass1416 = (AnonymousClass1416) obj;
        if (Intrinsics.areEqual(this.LIZ, anonymousClass1416.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1416.LIZIZ)) {
            return true;
        }
        return false;
    }

    public AnonymousClass1416(String requestType, String str) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this.LIZ = requestType;
        this.LIZIZ = str;
        this.LJ = SystemClock.elapsedRealtime();
    }
}
