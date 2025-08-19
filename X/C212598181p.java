package X;

import com.bytedance.android.livesdk.chatroom.end.vip.models.RestartLiveStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.181p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212598181p {
    public final RestartLiveStatus LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C212598181p) {
            return CheckNpe.checkEqual(((C212598181p) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveStateInfo:%s,%s", LIZ());
    }

    public /* synthetic */ C212598181p(RestartLiveStatus restartLiveStatus) {
        this(restartLiveStatus, 0L);
    }

    public C212598181p(RestartLiveStatus status, long j) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
        this.LIZIZ = j;
    }
}
