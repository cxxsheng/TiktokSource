package X;

import Y.AObjectS50S0000000_48;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.model.CutMusicParams;
import com.ss.android.ugc.aweme.music.model.MobClick;
import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DQN, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DQN implements InterfaceC20148213ll {
    public final /* synthetic */ MusicBuzModel LIZ;
    public final /* synthetic */ Function0 LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ CutMusicParams LIZLLL;
    public final /* synthetic */ C1DQL LJ;

    @Override // X.InterfaceC20148213ll
    public final void onStart() {
    }

    @Override // X.InterfaceC20148213ll
    public final void onCancel() {
        this.LIZIZ.invoke();
    }

    @Override // X.InterfaceC20148213ll
    public final void onProgress(int i) {
        DoubleBallLoadingDialog doubleBallLoadingDialog;
        C1DQU c1dqu = this.LJ.LIZ;
        if (c1dqu != null && c1dqu.LLILLIZIL() && this.LJ.LIZ.getCurActivity() != null && (doubleBallLoadingDialog = this.LJ.LIZIZ) != null) {
            doubleBallLoadingDialog.setProgress(i);
        }
    }

    @Override // X.InterfaceC20148213ll
    public final void LIZIZ(DownloadException downloadException) throws JSONException {
        Object urlList = "";
        C1DQL c1dql = this.LJ;
        DoubleBallLoadingDialog doubleBallLoadingDialog = c1dql.LIZIZ;
        if (doubleBallLoadingDialog != null) {
            doubleBallLoadingDialog.dismiss();
            c1dql.LIZIZ = null;
        }
        C1DQU c1dqu = this.LJ.LIZ;
        if (c1dqu != null && c1dqu.LLILLIZIL() && this.LJ.LIZ.getCurActivity() != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("is_success", String.valueOf(0));
                jSONObject.put("downloadStrategy", String.valueOf(IMusicExternalServiceKt.LIZ().LJIIIZ().LJII()));
                jSONObject.put("musid_id", this.LIZ.getMusic().getMid());
                StringBuilder sb = new StringBuilder("");
                if (this.LIZ.getMusic().getPlayUrl() != null) {
                    urlList = this.LIZ.getMusic().getPlayUrl().getUrlList();
                }
                sb.append(urlList);
                jSONObject.put("url", sb.toString());
                jSONObject.put("error_msg", downloadException.getErrorMsg());
                jSONObject.put("error_code", downloadException.getErrorCode());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.ui.MusicDownloadPlayHelper$3", "ofai", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.LJ.LIZ.Ma(this.LIZ);
            C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("music_download_end");
            mobClickObtain.setLabelName("perf_monitor");
            mobClickObtain.setExtValueString(this.LIZ.getMusic().getMid());
            mobClickObtain.setJsonObject(jSONObject);
            c1dqsLJIIJ.onEvent(mobClickObtain);
            IMusicExternalServiceKt.LIZ().LJIIJ().onEventV3("music_download_end_v3", jSONObject);
            this.LIZIZ.invoke();
        }
    }

    @Override // X.InterfaceC20148213ll
    public final void LIZ(String str, MusicWaveBean musicWaveBean) throws JSONException {
        Object urlList = "";
        if (musicWaveBean != null) {
            AVMusicWaveBean aVMusicWaveBean = new AVMusicWaveBean();
            aVMusicWaveBean.setMusicWavePointArray(musicWaveBean.getMusicWavePointArray());
            aVMusicWaveBean.setMusicLength(musicWaveBean.getMusicLength());
            aVMusicWaveBean.setVideoLenght(musicWaveBean.getVideoLenght());
            this.LIZ.setMusicWaveBean(aVMusicWaveBean);
        }
        this.LJ.LJI(str, this.LIZ, this.LIZJ, this.LIZLLL);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_success", String.valueOf(1));
            jSONObject.put("downloadStrategy", String.valueOf(IMusicExternalServiceKt.LIZ().LJIIIZ().LJII()));
            jSONObject.put("music_id", this.LIZ.getMusic().getMid());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            if (this.LIZ.getMusic().getPlayUrl() != null) {
                urlList = this.LIZ.getMusic().getPlayUrl().getUrlList();
            }
            sb.append(urlList);
            jSONObject.put("url", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.ui.MusicDownloadPlayHelper$3", "osu", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("music_download_end");
        mobClickObtain.setLabelName("perf_monitor");
        mobClickObtain.setExtValueString(this.LIZ.getMusic().getMid());
        mobClickObtain.setJsonObject(jSONObject);
        c1dqsLJIIJ.onEvent(mobClickObtain);
        IMusicExternalServiceKt.LIZ().LJIIJ().onEventV3("music_download_end_v3", jSONObject);
        this.LIZIZ.invoke();
    }

    public C1DQN(C1DQL c1dql, MusicBuzModel musicBuzModel, AObjectS50S0000000_48 aObjectS50S0000000_48, String str, CutMusicParams cutMusicParams) {
        this.LJ = c1dql;
        this.LIZ = musicBuzModel;
        this.LIZIZ = aObjectS50S0000000_48;
        this.LIZJ = str;
        this.LIZLLL = cutMusicParams;
    }
}
