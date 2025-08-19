package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: X.0PPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648690PPs {
    public final AbstractC648660PPp LIZ;
    public boolean LIZIZ;
    public MusicPanel LIZJ;
    public DownloadTask LIZLLL;
    public boolean LJ;

    public final void LIZLLL() {
        if (this.LIZLLL != null) {
            this.LJ = true;
            Downloader.getInstance(C1621630sBy.LJI()).pause(this.LIZLLL.getDownloadId());
        }
    }

    public final void LJ() {
        if (this.LIZLLL != null) {
            this.LJ = false;
            if (this.LIZIZ) {
                Downloader.getInstance(C1621630sBy.LJI()).cancel(this.LIZLLL.getDownloadId());
            }
            DownloadTask downloadTask = this.LIZLLL;
            if (downloadTask != null) {
                downloadTask.subThreadListener(null);
            }
            this.LIZLLL = null;
        }
        this.LIZIZ = false;
    }

    public C648690PPs(AbstractC648660PPp abstractC648660PPp) {
        this.LIZ = abstractC648660PPp;
    }

    public final boolean LIZIZ(long j) {
        MusicPanel musicPanel = this.LIZJ;
        if (musicPanel == null || !this.LIZIZ || musicPanel.getMusic().getId() != j) {
            return false;
        }
        return true;
    }

    public final Boolean LIZJ(MusicPanel musicPanel) {
        boolean z;
        if (this.LIZJ == null) {
            return Boolean.FALSE;
        }
        if (Objects.equals(musicPanel.getTopUserIdString(), this.LIZJ.getTopUserIdString()) && musicPanel.getMusic().getId() == this.LIZJ.getMusic().getId()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final String LIZ(KtvMusic ktvMusic) {
        String strLIZIZ = this.LIZ.LIZIZ(ktvMusic);
        File file = new File(strLIZIZ);
        if (!file.exists()) {
            if (file.mkdirs()) {
                C648540PPd.LIZ();
            } else {
                HashMap map = new HashMap();
                map.put("cache_path", strLIZIZ);
                map.put("music_id", String.valueOf(ktvMusic.getId()));
                map.put("music_name", ktvMusic.getTitle());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mkdirs return false, dir=");
                sb.append(file);
                throw new IOException(StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZIZ);
        sb2.append(this.LIZ.LIZ(ktvMusic));
        return StringBuilderCache.release(sb2);
    }
}
