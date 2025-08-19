package X;

import android.app.Activity;
import android.content.Context;
import android.media.MediaPlayer;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.CookieManager;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.CutMusicParams;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.music.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.music_legacy.MusicProviderConfig;
import java.io.File;
import java.util.HashMap;

/* renamed from: X.1DQL, reason: invalid class name */
/* loaded from: classes44.dex */
public class C1DQL implements InterfaceC2199501Avx {
    public C1DQU LIZ;
    public DoubleBallLoadingDialog LIZIZ;
    public C1DQ3 LIZJ;
    public C1DRO LIZLLL;
    public C1DQX LJ;
    public int LJFF;
    public boolean LJI;
    public MusicBuzModel LJII;
    public int LJIIIIZZ;
    public C1DQK LJIIIZ;
    public boolean LJIIJ;
    public final RenamedArrayMap<String, Boolean> LJIIJJI;
    public long LJIIL;
    public final boolean LJIILIIL;
    public InterfaceC20284914Iq LJIILJJIL;

    public static String LIZJ(int i) {
        switch (i) {
            case 0:
            case 1:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
                return "change_music_page";
            case 2:
                return "search_music";
            case 3:
                return "change_music_page_detail";
            case 4:
            default:
                return "";
            case 7:
                return "personal_homepage";
        }
    }

    public static String LIZLLL(int i) {
        switch (i) {
            case 0:
                return "edit_page_list";
            case 1:
                return "edit_page_favourite";
            case 2:
                return "edit_page_search";
            case 3:
                return "edit_page_banner";
            case 4:
            default:
                return "";
            case 5:
            case 6:
                return "edit_page_local";
            case 7:
                return "single_song";
            case 8:
                return "edit_page_fm";
            case 9:
                return "sticker_rec";
            case 10:
                return "challenge_rec";
        }
    }

    @Override // X.InterfaceC2199501Avx
    public final void LJJII(String str) {
    }

    @Override // X.InterfaceC2199501Avx
    public final void pause() {
        LJ();
    }

    public void LJ() {
        C1DQK c1dqk = this.LJIIIZ;
        if (c1dqk != null) {
            c1dqk.cancel();
        }
        this.LIZJ.pause();
    }

    @Override // X.InterfaceC2199501Avx
    public void LJJI() {
        this.LIZJ.LIZLLL(new InterfaceC20284514Im() { // from class: X.1DQM
            @Override // X.InterfaceC20284514Im
            public final void LJJIFFI() {
                C1DQX c1dqx = this.LIZ.LJ;
                if (c1dqx != null) {
                    c1dqx.LJJIFFI();
                }
            }

            @Override // X.InterfaceC20284514Im
            public final void LJJII() {
                C1DQX c1dqx = this.LIZ.LJ;
                if (c1dqx != null) {
                    c1dqx.LJJII();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:41:0x010d  */
            /* JADX WARN: Type inference failed for: r2v4, types: [X.1DQK, android.os.CountDownTimer, java.lang.Object] */
            @Override // X.InterfaceC20285014Ir
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(int r10) {
                /*
                    Method dump skipped, instructions count: 327
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1DQM.LIZ(int):void");
            }
        });
    }

    @Override // X.InterfaceC2199501Avx
    public final void resume() {
        C1DQK c1dqk = this.LJIIIZ;
        if (c1dqk != null) {
            CallbackContextCarrier.captureAndSet(c1dqk);
            c1dqk.start();
        }
        this.LIZJ.resume();
    }

    public C1DQL() {
        this.LJIIJJI = new RenamedArrayMap<>();
        this.LJIIL = -1L;
        this.LJIILIIL = true;
    }

    @Override // X.InterfaceC2199501Avx
    public void onDestroy() {
        this.LJIIJJI.clear();
        C1DQK c1dqk = this.LJIIIZ;
        if (c1dqk != null) {
            c1dqk.cancel();
        }
        if (this.LIZ != null) {
            this.LIZ = null;
        }
        if (this.LJ != null) {
            this.LJ = null;
        }
        C1DRO c1dro = this.LIZLLL;
        c1dro.LJFF.LIZJ();
        C1234160i71 c1234160i71 = c1dro.LJI;
        if (c1234160i71 != null) {
            c1234160i71.LJ();
        }
        this.LIZJ.release();
    }

    @Override // X.InterfaceC2199501Avx
    public final void LJJIIZ(boolean z) {
        this.LJI = z;
    }

    @Override // X.InterfaceC2199501Avx
    public final void LJJIJ(int i) {
        this.LJFF = i;
    }

    public final void LJFF(InterfaceC20284914Iq interfaceC20284914Iq) {
        this.LJIILJJIL = interfaceC20284914Iq;
        this.LIZJ.LIZ(interfaceC20284914Iq);
    }

    @Override // X.InterfaceC2199501Avx
    public final void LJJIIJ(String str) {
        this.LJIIJJI.put(str, Boolean.FALSE);
        C1DQK c1dqk = this.LJIIIZ;
        if (c1dqk != null) {
            c1dqk.cancel();
        }
        this.LIZLLL.LIZ(str);
    }

    public C1DQL(C1DQU c1dqu) {
        this.LJIIJJI = new RenamedArrayMap<>();
        this.LJIIL = -1L;
        this.LJIILIIL = true;
        this.LIZ = c1dqu;
        this.LIZJ = new C1DQ3();
        this.LIZLLL = new C1DRO(true, true, true, "music_choose_page");
    }

    @Override // X.InterfaceC2199501Avx
    public final void LJJIIJZLJL(int i, MusicModel musicModel) {
        LJJIFFI(musicModel, i, true);
    }

    public boolean LIZ(MusicBuzModel musicBuzModel, Context context) {
        return MusicAbilityServiceImpl.LJ().LIZLLL(musicBuzModel, context, true);
    }

    @Override // X.InterfaceC2199501Avx
    public final void LJJIFFI(MusicModel musicModel, int i, boolean z) {
        LIZIZ(MusicBuzModel.cover2MusicBuzModel(musicModel), i, z, false, false);
    }

    @Override // X.InterfaceC2199501Avx
    public void LJJIII(int i, MusicBuzModel musicBuzModel, boolean z) {
        C1DQU c1dqu;
        Activity curActivity;
        this.LJIIL = SystemClock.elapsedRealtime();
        if (musicBuzModel != null && (c1dqu = this.LIZ) != null && (curActivity = c1dqu.getCurActivity()) != null) {
            if (!NetworkUtils.isNetworkAvailable(curActivity)) {
                DmtToast.makeNegativeToast(curActivity, R.string.network_unavailable).show();
                return;
            }
            this.LJIIIIZZ = i;
            if (!LIZ(musicBuzModel, curActivity)) {
                return;
            }
            C1DQB.LIZIZ(musicBuzModel);
            this.LJII = musicBuzModel;
            this.LJIIJ = z;
            this.LIZJ.pause();
            String localPath = musicBuzModel.getLocalPath();
            C14IP c14ip = new C14IP();
            if (musicBuzModel.getMusic().getPlayUrl() != null) {
                c14ip.LJIIIIZZ = musicBuzModel.getMusic().getPlayUrl().getUrlKey();
            }
            c14ip.LJII = musicBuzModel.getMusic().getMid();
            if (musicBuzModel.getMusicType() != MusicBuzModel.MusicType.ONLINE) {
                return;
            }
            MusicProviderConfig.getInstance().getClass();
            String strLIZIZ = MusicProviderConfig.LIZIZ(localPath);
            c14ip.LJFF = musicBuzModel.getRealAuditionDuration();
            File file = new File(strLIZIZ);
            if (!TextUtils.isEmpty(strLIZIZ) && file.exists() && file.length() > 0 && !localPath.startsWith("http")) {
                c14ip.LIZ = strLIZIZ;
                C1DQ3 c1dq3 = this.LIZJ;
                if (c1dq3 != null) {
                    c1dq3.LJI(c14ip, z);
                }
                C1DQX c1dqx = this.LJ;
                if (c1dqx == null) {
                    return;
                }
                c1dqx.LJL();
                return;
            }
            if (musicBuzModel.getMusic().isNeedSetCookie()) {
                String cookie = CookieManager.getInstance().getCookie(musicBuzModel.getMusic().getPlayUrl().getUrlList().get(0));
                HashMap<String, String> map = new HashMap<>();
                map.put("cookie", cookie);
                c14ip.LJI = map;
            }
            c14ip.LIZIZ = musicBuzModel.getMusic().getPlayUrl().getUrlList();
            C1DQ3 c1dq32 = this.LIZJ;
            if (c1dq32 != null) {
                c1dq32.LJI(c14ip, z);
            }
            C1DQX c1dqx2 = this.LJ;
            if (c1dqx2 == null) {
                return;
            }
            c1dqx2.LJL();
        }
    }

    @Override // X.InterfaceC2199501Avx
    public final void LJJIIZI(MusicBuzModel musicBuzModel, int i, boolean z, boolean z2) {
        LIZIZ(musicBuzModel, i, false, z, z2);
    }

    public final void LJI(String str, MusicBuzModel musicBuzModel, String str2, CutMusicParams cutMusicParams) {
        C1DQU c1dqu = this.LIZ;
        if (c1dqu == null) {
            return;
        }
        this.LJI = true;
        if (c1dqu.getCurActivity() == null) {
            return;
        }
        LJ();
        if (C2259741DQb.LIZ == null) {
            synchronized (C2259741DQb.class) {
                if (C2259741DQb.LIZ == null) {
                    C2259741DQb.LIZ = new MediaPlayer();
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(C2259741DQb.LIZ);
        DoubleBallLoadingDialog doubleBallLoadingDialog = this.LIZIZ;
        if (doubleBallLoadingDialog != null) {
            doubleBallLoadingDialog.dismiss();
        }
        if (cutMusicParams == null) {
            this.LIZ.LLLLLIL(str, musicBuzModel, str2);
        } else {
            this.LIZ.Kb();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r15, int r16, boolean r17, final boolean r18, final boolean r19) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DQL.LIZIZ(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel, int, boolean, boolean, boolean):void");
    }
}
