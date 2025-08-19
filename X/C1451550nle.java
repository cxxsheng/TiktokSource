package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nle, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451550nle {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;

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
        if (!Intrinsics.areEqual(C1451550nle.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowTeaLog.Page");
        C1451550nle c1451550nle = (C1451550nle) obj;
        if (!Intrinsics.areEqual(this.LIZ, c1451550nle.LIZ)) {
            return false;
        }
        String str = this.LIZIZ;
        if ((str == null && c1451550nle.LIZIZ == null) || Intrinsics.areEqual(str, c1451550nle.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C1451550nle(String status, String str, long j) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
        this.LIZIZ = str;
        this.LIZJ = j;
    }
}
