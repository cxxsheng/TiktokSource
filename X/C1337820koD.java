package X;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.music.ab.MusicDetailAccessCameraNoNet;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* renamed from: X.0koD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337820koD {
    public final Activity LIZIZ;
    public InterfaceC1337830koE LIZJ;
    public Effect LIZLLL;
    public Effect LJ;
    public C1343630kxa LJFF;
    public C1343640kxb LJI;
    public ReuseMobParamModel LJII;
    public String LJIIIIZZ = "";
    public final C1DRP LIZ = new C1DRP(true, true, true, "music_detail_page");

    public final void LIZ(MusicModel musicModel) {
        if (this.LIZIZ != null && musicModel != null) {
            if (!AccountProxyService.userService().isLogin() && AvOutsideServiceImpl.LIZ().abTestService().needLoginBeforeRecord() && !IExternalService.Companion.getOrDefault().abTestService().isRecordNotLoginEnabled("single_song")) {
                String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1181fe);
                Activity activity = this.LIZIZ;
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("login_title", string);
                AccountProxyService.showLogin(activity, "single_song", "click_music_shoot", c0vss.LIZ);
                return;
            }
            if (!((Boolean) MusicDetailAccessCameraNoNet.LIZ.getValue()).booleanValue() && !NetworkUtils.isNetworkAvailable(this.LIZIZ)) {
                DuxToast.showToast(this.LIZIZ, R.string.network_unavailable, (Drawable) null);
                return;
            }
            musicModel.setForceUseDownloader(false);
            if (C1337870koI.LIZIZ().configService().shortVideoConfig().isRecording() && TextUtils.isEmpty(this.LJIIIIZZ)) {
                ToolsLogUtil.d(C432510Gqs.LIZIZ, "start downloadMusicOnly");
                this.LIZ.LIZ(musicModel, new C1337840koF(this, musicModel), true);
                return;
            }
            C1281390jLC c1281390jLC = new C1281390jLC("music_detail_page", "gotoRecord", "音乐详情页");
            IExternalService.Companion.getOrDefault().infoService().setRecordPresetMusic(musicModel, this.LJIIIIZZ);
            InterfaceC1337830koE interfaceC1337830koE = this.LIZJ;
            String str = this.LJIIIIZZ;
            if (str == null) {
                str = "";
            }
            interfaceC1337830koE.LIZ(str, musicModel, c1281390jLC);
        }
    }

    public C1337820koD(Activity activity, C1337810koC c1337810koC) {
        this.LIZIZ = activity;
        this.LIZJ = c1337810koC;
    }
}
