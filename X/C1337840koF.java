package X;

import Y.ARunnableS18S1300000_28;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.music_legacy.DownloadException;
import t.TimonTransmit;

/* renamed from: X.0koF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337840koF implements InterfaceC20148213ll {
    public final /* synthetic */ MusicModel LIZ;
    public final /* synthetic */ C1337820koD LIZIZ;

    @Override // X.InterfaceC20148213ll
    public final void onCancel() {
        ToolsLogUtil.d(C432510Gqs.LIZIZ, "downloadMusicOnly canceled");
    }

    @Override // X.InterfaceC20148213ll
    public final void onStart() {
        ToolsLogUtil.d(C432510Gqs.LIZIZ, "downloadMusicOnly started");
    }

    @Override // X.InterfaceC20148213ll
    public final void LIZIZ(DownloadException downloadException) {
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadMusicOnly failed error = ");
        sb.append(downloadException.getErrorMsg());
        ToolsLogUtil.e(c432510Gqs, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC20148213ll
    public final void onProgress(int i) {
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadMusicOnly progress: ");
        sb.append(i);
        ToolsLogUtil.d(c432510Gqs, StringBuilderCache.release(sb));
    }

    public C1337840koF(C1337820koD c1337820koD, MusicModel musicModel) {
        this.LIZIZ = c1337820koD;
        this.LIZ = musicModel;
    }

    @Override // X.InterfaceC20148213ll
    public final void LIZ(String str, MusicWaveBean musicWaveBean) {
        ToolsLogUtil.d(C432510Gqs.LIZIZ, "downloadMusicOnly succeed");
        Activity activity = this.LIZIZ.LIZIZ;
        if (activity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new ARunnableS18S1300000_28(this, this.LIZ, musicWaveBean, str, 0));
        }
    }
}
