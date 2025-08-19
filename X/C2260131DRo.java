package X;

import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.musicprovider.util.RhythmMusicUtil;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DRo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260131DRo implements C1DRY {
    public final String LIZ;
    public final String LIZIZ;
    public final CountDownLatch LIZJ;
    public final String LIZLLL;
    public int LJ;
    public C2260101DRl LJFF;
    public C1DRT LJI;

    @Override // X.C1DRY
    public final void cancel() {
        Downloader.getInstance(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication()).removeSubThreadListener(this.LJ, this.LJFF);
        this.LJI = null;
    }

    @Override // X.C1DRY
    public final void release() {
        Downloader.getInstance(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication()).removeSubThreadListener(this.LJ, this.LJFF);
        this.LJI = null;
    }

    public C2260131DRo(String beatUrl, String musicId, CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter(beatUrl, "beatUrl");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        this.LIZ = beatUrl;
        this.LIZIZ = musicId;
        this.LIZJ = countDownLatch;
        String strLIZIZ = RhythmMusicUtil.LIZIZ(beatUrl);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getImageBeatFileName(...)");
        this.LIZLLL = strLIZIZ;
        FileUtils.LIZJ(RhythmMusicUtil.MUSIC_RHYTHM_DIR, false);
        this.LJ = -1;
    }
}
