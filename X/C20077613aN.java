package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.video.model.PlayConfig;
import com.ss.android.ugc.aweme.video.resolution.ResolutionWrapper;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use PlayRequest instead")
/* renamed from: X.13aN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20077613aN {
    public final Video LIZ;
    public final ResolutionWrapper LIZIZ;
    public final int LIZJ;
    public final PlayConfig LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public Bundle LJIILIIL;

    public C20077613aN(Video video, ResolutionWrapper resolutionWrapper, int i, PlayConfig playConfig, boolean z) {
        Intrinsics.checkNotNullParameter(resolutionWrapper, "resolutionWrapper");
        Intrinsics.checkNotNullParameter(playConfig, "playConfig");
        this.LIZ = video;
        this.LIZIZ = resolutionWrapper;
        this.LIZJ = i;
        this.LIZLLL = playConfig;
        this.LJ = z;
        this.LJFF = true;
        this.LJI = -1;
        this.LJII = -1;
        this.LJIIIIZZ = -1;
        this.LJIIIZ = -1;
        this.LJIIJ = true;
    }
}
