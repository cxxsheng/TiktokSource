package X;

import android.content.Context;
import android.widget.Toast;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.utils.MusicBaseUtil;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DQO, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DQO {
    public final C1DRO LIZ;
    public final RenamedArrayMap<String, Boolean> LIZIZ = new RenamedArrayMap<>();

    public C1DQO() {
        boolean z = false;
        this.LIZ = new C1DRO(true, z, z, "music_choose_page", 6);
    }

    public final void LIZ(MusicBuzModel musicModel) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        C1DRO c1dro = this.LIZ;
        if (c1dro != null) {
            String mid = musicModel.getMusic().getMid();
            if (mid == null) {
                mid = "";
            }
            c1dro.LIZ(mid);
        }
    }

    public final void LIZIZ(final MusicBuzModel buzModel, Context context, boolean z, final C1DQW c1dqw) {
        String uri;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!MusicBaseUtil.LIZ(buzModel, context, true, false)) {
            c1dqw.LIZ(buzModel, "checkValidMusic = false");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "todo 不可用音乐", 1));
            return;
        }
        if (buzModel.getMusicType() == MusicBuzModel.MusicType.LOCAL) {
            String localPath = buzModel.getLocalPath();
            if (localPath == null) {
                localPath = "";
            }
            c1dqw.onSuccess(localPath, buzModel);
            return;
        }
        if (!buzModel.isOnlineMusic()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download music:");
        UrlModel playUrl = buzModel.getMusic().getPlayUrl();
        if (playUrl != null) {
            uri = playUrl.getUri();
        } else {
            uri = null;
        }
        sb.append(uri);
        Logger.e("MusicDownloadHelper", StringBuilderCache.release(sb));
        c1dqw.onShowLoading();
        this.LIZIZ.put(buzModel.getMusic().getMid(), Boolean.TRUE);
        C1DRX c1drxLJFF = IMusicExternalServiceKt.LIZ().LJFF();
        if (c1drxLJFF != null) {
            c1drxLJFF.start("MusicDownloadPlayHelper start");
        }
        this.LIZ.LIZIZ(buzModel, z, new InterfaceC20148213ll() { // from class: X.1DQP
            @Override // X.InterfaceC20148213ll
            public final void onCancel() {
            }

            @Override // X.InterfaceC20148213ll
            public final void onStart() {
            }

            @Override // X.InterfaceC20148213ll
            public final void onProgress(int i) {
                C1DQW c1dqw2 = c1dqw;
                if (c1dqw2 != null) {
                    c1dqw2.onProgress(i);
                }
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZIZ(DownloadException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                C1DQW c1dqw2 = c1dqw;
                if (c1dqw2 != null) {
                    MusicBuzModel musicBuzModel = buzModel;
                    error.getErrorCode();
                    String errorMsg = error.getErrorMsg();
                    Intrinsics.checkNotNullExpressionValue(errorMsg, "getErrorMsg(...)");
                    c1dqw2.LIZ(musicBuzModel, errorMsg);
                }
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                String mid;
                Music music;
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                MusicBuzModel musicBuzModel = buzModel;
                AVMusicWaveBean aVMusicWaveBean = new AVMusicWaveBean();
                MusicBuzModel musicBuzModel2 = buzModel;
                if (musicWaveBean != null) {
                    if (musicBuzModel2 == null || (music = musicBuzModel2.getMusic()) == null || (mid = music.getMid()) == null) {
                        mid = "";
                    }
                    aVMusicWaveBean.setMusicId(mid);
                    aVMusicWaveBean.setMusicLength(musicWaveBean.getMusicLength());
                    aVMusicWaveBean.setMusicWavePointArray(musicWaveBean.getMusicWavePointArray());
                    aVMusicWaveBean.setVideoLenght(musicWaveBean.getVideoLenght());
                }
                musicBuzModel.setMusicWaveBean(aVMusicWaveBean);
                buzModel.setLocalPath(musicFile);
                C1DQW c1dqw2 = c1dqw;
                if (c1dqw2 != null) {
                    c1dqw2.onSuccess(musicFile, buzModel);
                }
            }
        });
    }
}
