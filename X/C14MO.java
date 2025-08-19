package X;

import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14MO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14MO {
    public final Aweme LIZ;
    public final long LIZIZ;
    public final FeedScene LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14MO) {
            return CheckNpe.checkEqual(((C14MO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HangoutShowDurationParams:%s,%s,%s,%s", LIZ());
    }

    public C14MO(Aweme aweme, long j, FeedScene scene, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = aweme;
        this.LIZIZ = j;
        this.LIZJ = scene;
        this.LIZLLL = i;
    }
}
