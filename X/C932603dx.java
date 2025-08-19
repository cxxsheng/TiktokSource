package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.PendingVideoState;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03dx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C932603dx {
    public final String LIZ;
    public final String LIZIZ;
    public final PendingVideoState LIZJ;
    public final long LIZLLL;
    public final RemindEvent LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C932603dx)) {
            return false;
        }
        C932603dx c932603dx = (C932603dx) obj;
        return Intrinsics.areEqual(this.LIZ, c932603dx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c932603dx.LIZIZ) && this.LIZJ == c932603dx.LIZJ && this.LIZLLL == c932603dx.LIZLLL && Intrinsics.areEqual(this.LJ, c932603dx.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        return ((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendingAntiAddictVideo(currentAid=");
        sb.append(this.LIZ);
        sb.append(", lastAid=");
        sb.append(this.LIZIZ);
        sb.append(", state=");
        sb.append(this.LIZJ);
        sb.append(", insertTime=");
        sb.append(this.LIZLLL);
        sb.append(", remindEvent=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C932603dx LIZ(C932603dx c932603dx, PendingVideoState state) {
        String currentAid = c932603dx.LIZ;
        String str = c932603dx.LIZIZ;
        long j = c932603dx.LIZLLL;
        RemindEvent remindEvent = c932603dx.LJ;
        Intrinsics.checkNotNullParameter(currentAid, "currentAid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(remindEvent, "remindEvent");
        return new C932603dx(currentAid, str, state, j, remindEvent);
    }

    public C932603dx(String currentAid, String str, PendingVideoState state, long j, RemindEvent remindEvent) {
        Intrinsics.checkNotNullParameter(currentAid, "currentAid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(remindEvent, "remindEvent");
        this.LIZ = currentAid;
        this.LIZIZ = str;
        this.LIZJ = state;
        this.LIZLLL = j;
        this.LJ = remindEvent;
    }
}
