package X;

import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Su7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740280Su7 {
    public final InfiniMusicPreloadApi LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MusicPrepareTaskConfig:%s", this.LIZ);
    }

    public C740280Su7(InfiniMusicPreloadApi infiniMusicPreloadApi) {
        Intrinsics.checkNotNullParameter(infiniMusicPreloadApi, "infiniMusicPreloadApi");
        this.LIZ = infiniMusicPreloadApi;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C740280Su7)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C740280Su7) obj).LIZ}, new Object[]{this.LIZ});
    }
}
