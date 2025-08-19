package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203001B3v implements InterfaceC534800KrT {
    public final List<Aweme> LIZ;
    public final PullType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2203001B3v) {
            return CheckNpe.checkEqual(((C2203001B3v) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLFeedChannelRequestEvent:%s,%s", LIZ());
    }

    public C2203001B3v(InterfaceC2203121B4h awemes, PullType pullType) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        this.LIZ = awemes;
        this.LIZIZ = pullType;
    }
}
