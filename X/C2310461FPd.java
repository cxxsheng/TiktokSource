package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.specact.legacy.LottieFileManager;
import com.ss.android.ugc.aweme.specact.pendant.manager.Reason;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.io.InputStream;

/* renamed from: X.1FPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310461FPd implements InterfaceC1139950ff4 {
    public final /* synthetic */ C2310561FPn LIZ;
    public final /* synthetic */ C1FPH LIZIZ;
    public final /* synthetic */ C1139960ff5 LIZJ;
    public final /* synthetic */ UniversalPendantManager LIZLLL;
    public final /* synthetic */ InterfaceC2310391FOw LJ;

    @Override // X.InterfaceC1139950ff4
    public final void onFail() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("加载playable(type=");
        sb.append(this.LIZLLL.h);
        sb.append(")相关资源出错，不执行View的加载");
        campaignLogger.e("newpendant", StringBuilderCache.release(sb));
        String str = C2310571FPo.LIZ;
        UniversalPendantManager universalPendantManager = this.LIZLLL;
        C2310571FPo.LJ(3, universalPendantManager.a, universalPendantManager.q);
        Reason reason = C1108560eqR.LIZ;
        C1108560eqR.LIZ(Reason.PLAYABLE_FILE_LOAD_EXCEPTION);
        this.LIZLLL.LJJJIL(5, this.LIZ);
    }

    @Override // X.InterfaceC1139950ff4
    public final void onSuccess() {
        Boolean boolValueOf;
        InputStream inputStreamLJ;
        InputStream inputStreamLJ2;
        String strLJIIIIZZ;
        InputStream inputStreamLJ3;
        C1743760vMx c1743760vMxLIZLLL;
        C1743760vMx c1743760vMxLIZLLL2;
        C1743760vMx c1743760vMxLIZLLL3;
        boolean z;
        Reason reason = C1108560eqR.LIZ;
        C1108560eqR.LIZ(Reason.PLAYABLE_RESOURCE_DOWNLOAD_SUCCESS);
        try {
            C2310561FPn c2310561FPn = this.LIZ;
            boolean z2 = false;
            if (c2310561FPn != null) {
                if (c2310561FPn.LIZLLL == 3) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = null;
            }
            String str = "capsule_change_lottie";
            if (C098S.LIZIZ(boolValueOf)) {
                CampaignLogger.INSTANCE.d("newpendant", "加载AlphaVideo相关资源成功，AlphaVideoView开始处理");
                C2310561FPn c2310561FPn2 = this.LIZ;
                if (c2310561FPn2 == null || !c2310561FPn2.LIZ) {
                    str = "new_year_normal_button";
                } else {
                    this.LIZIZ.LJIILIIL = 0;
                }
                C1FPH c1fph = this.LIZIZ;
                try {
                    c1743760vMxLIZLLL = this.LIZJ.LIZLLL(str);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.UniversalPendantManager$loadResourceAndBindLottie$callback$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    c1743760vMxLIZLLL = null;
                }
                c1fph.LJIIJ = c1743760vMxLIZLLL;
                C1FPH c1fph2 = this.LIZIZ;
                try {
                    c1743760vMxLIZLLL2 = this.LIZJ.LIZLLL("new_year_normal_button_collapsed");
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.spe.pen1.man.UniversalPendantManager$loadResourceAndBindLottie$callback$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZLLL.LJJJIL(1, this.LIZ);
                    Reason reason2 = C1108560eqR.LIZ;
                    C1108560eqR.LIZ(Reason.ALPHA_VIDEO_FILE_EXCEPTION);
                    c1743760vMxLIZLLL2 = null;
                }
                c1fph2.LJIIJJI = c1743760vMxLIZLLL2;
                C1FPH c1fph3 = this.LIZIZ;
                try {
                    this.LIZJ.LIZLLL("new_year_normal_button_collapsed_right");
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.spe.pen1.man.UniversalPendantManager$loadResourceAndBindLottie$callback$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZLLL.LJJJIL(2, this.LIZ);
                    Reason reason3 = C1108560eqR.LIZ;
                    C1108560eqR.LIZ(Reason.ALPHA_VIDEO_FILE_EXCEPTION);
                }
                c1fph3.getClass();
                C1FPH c1fph4 = this.LIZIZ;
                C2310561FPn c2310561FPn3 = this.LIZ;
                if (c2310561FPn3 != null && c2310561FPn3.LIZJ) {
                    z2 = true;
                }
                c1fph4.LJIILJJIL = z2;
                if (c2310561FPn3 != null) {
                    C1139960ff5 c1139960ff5 = this.LIZJ;
                    UniversalPendantManager universalPendantManager = this.LIZLLL;
                    if (c2310561FPn3.LIZIZ) {
                        try {
                            c1743760vMxLIZLLL3 = c1139960ff5.LIZLLL("new_year_normal_button_entry");
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.spe.pen1.man.UniversalPendantManager$loadResourceAndBindLottie$callback$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                            universalPendantManager.LJJJIL(3, c2310561FPn3);
                            c1743760vMxLIZLLL3 = null;
                        }
                        c1fph4.LJIIL = c1743760vMxLIZLLL3;
                        c1fph4.LJ = true;
                    }
                }
            } else {
                CampaignLogger.INSTANCE.d("newpendant", "加载lottie相关资源成功，LottieView开始处理");
                C2310561FPn c2310561FPn4 = this.LIZ;
                if (c2310561FPn4 == null || !c2310561FPn4.LIZ) {
                    str = "new_year_normal_button";
                } else {
                    this.LIZIZ.LJIILIIL = 0;
                }
                this.LIZIZ.LIZ = this.LIZJ.LJ(str);
                C1FPH c1fph5 = this.LIZIZ;
                try {
                    inputStreamLJ = this.LIZJ.LJ("new_year_normal_button_collapsed");
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.spe.pen1.man.UniversalPendantManager$loadResourceAndBindLottie$callback$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZLLL.LJJJIL(1, this.LIZ);
                    Reason reason4 = C1108560eqR.LIZ;
                    C1108560eqR.LIZ(Reason.LOTTIE_JSON_EXCEPTION);
                    inputStreamLJ = null;
                }
                c1fph5.LIZIZ = inputStreamLJ;
                C1FPH c1fph6 = this.LIZIZ;
                try {
                    inputStreamLJ2 = this.LIZJ.LJ("new_year_normal_button_collapsed_right");
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.spe.pen1.man.UniversalPendantManager$loadResourceAndBindLottie$callback$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZLLL.LJJJIL(2, this.LIZ);
                    Reason reason5 = C1108560eqR.LIZ;
                    C1108560eqR.LIZ(Reason.LOTTIE_JSON_EXCEPTION);
                    inputStreamLJ2 = null;
                }
                c1fph6.LIZJ = inputStreamLJ2;
                C1FPH c1fph7 = this.LIZIZ;
                C2310561FPn c2310561FPn5 = this.LIZ;
                if (c2310561FPn5 != null && c2310561FPn5.LIZJ) {
                    z2 = true;
                }
                c1fph7.LJIILJJIL = z2;
                if (c2310561FPn5 != null) {
                    C1139960ff5 c1139960ff52 = this.LIZJ;
                    UniversalPendantManager universalPendantManager2 = this.LIZLLL;
                    if (c2310561FPn5.LIZIZ) {
                        try {
                            inputStreamLJ3 = c1139960ff52.LJ("new_year_normal_button_entry");
                        } catch (Exception e7) {
                            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.spe.pen1.man.UniversalPendantManager$loadResourceAndBindLottie$callback$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                            universalPendantManager2.LJJJIL(3, c2310561FPn5);
                            inputStreamLJ3 = null;
                        }
                        c1fph7.LIZLLL = inputStreamLJ3;
                        c1fph7.LJ = true;
                    }
                }
                C1FPH c1fph8 = this.LIZIZ;
                C1139960ff5 c1139960ff53 = this.LIZJ;
                if (!c1139960ff53.LJI) {
                    CrashlyticsWrapper.catchException(new RuntimeException("HAS NOT inited"));
                }
                LottieFileManager lottieFileManager = c1139960ff53.LJFF;
                if (lottieFileManager != null) {
                    strLJIIIIZZ = lottieFileManager.LJIIIIZZ();
                } else {
                    strLJIIIIZZ = null;
                }
                c1fph8.LJFF = strLJIIIIZZ;
            }
            C1FPK c1fpk = this.LIZLLL.d;
            if (c1fpk != null) {
                C1FPH c1fph9 = this.LIZIZ;
                c1fph9.getClass();
                c1fpk.LJ(new C1FPG(c1fph9), this.LJ);
            }
        } catch (Exception e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.spe.pen1.man.UniversalPendantManager$loadResourceAndBindLottie$callback$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
            this.LIZLLL.LJJJIL(4, this.LIZ);
            CampaignLogger.INSTANCE.e("newpendant", "在获取lottie文件流时，发生错误 " + e8);
            String str2 = C2310571FPo.LIZ;
            UniversalPendantManager universalPendantManager3 = this.LIZLLL;
            C2310571FPo.LJ(4, universalPendantManager3.a, universalPendantManager3.q);
        }
    }

    public C2310461FPd(C2310561FPn c2310561FPn, C1FPH c1fph, C1139960ff5 c1139960ff5, UniversalPendantManager universalPendantManager, InterfaceC2310391FOw interfaceC2310391FOw) {
        this.LIZ = c2310561FPn;
        this.LIZIZ = c1fph;
        this.LIZJ = c1139960ff5;
        this.LIZLLL = universalPendantManager;
        this.LJ = interfaceC2310391FOw;
    }
}
