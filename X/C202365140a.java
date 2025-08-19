package X;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.140a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202365140a {
    public final String LIZ;
    public final String LIZIZ;
    public final Set<C202367140c> LIZJ;

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return (iHashCode * 31) + this.LIZIZ.hashCode();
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
        if (!Intrinsics.areEqual(C202365140a.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.helper.FeedCreateStatisticsHelper.FeedCreateStatisticsItem");
        C202365140a c202365140a = (C202365140a) obj;
        if (Intrinsics.areEqual(this.LIZ, c202365140a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c202365140a.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C202365140a(String str, String statisticsMethod) {
        Intrinsics.checkNotNullParameter(statisticsMethod, "statisticsMethod");
        this.LIZ = str;
        this.LIZIZ = statisticsMethod;
        this.LIZJ = new LinkedHashSet();
    }
}
