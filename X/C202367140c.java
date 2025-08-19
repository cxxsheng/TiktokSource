package X;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.140c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C202367140c {
    public final String LIZ;
    public long LIZIZ;
    public final long LIZJ;

    public final int hashCode() {
        long j = this.LIZJ;
        return (int) (j ^ (j >>> 32));
    }

    public C202367140c(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        this.LIZ = methodName;
        this.LIZJ = SystemClock.elapsedRealtime();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.helper.FeedCreateStatisticsHelper.FeedCreateStatisticsItem.MethodInfo");
        if (this.LIZJ == ((C202367140c) obj).LIZJ) {
            return true;
        }
        return false;
    }
}
