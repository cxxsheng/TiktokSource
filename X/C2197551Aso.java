package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.apibean.DiversionSongInfo;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2197551Aso {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final List<DiversionSongInfo> LJ;
    public final String LJFF;
    public final C2197771AtA LJI;
    public final C12Y1 LJII;
    public final C2197771AtA LJIIIIZZ;
    public final View.OnClickListener LJIIIZ;
    public final Function1<String, Unit> LJIIJ;
    public final GuideUseLunaScene LJIIJJI;
    public final C2196311Aqo LJIIL;
    public final DiversionDialogTechData LJIILIIL;
    public final Function3<Boolean, String, C2196101AqT, Unit> LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2197551Aso)) {
            return false;
        }
        C2197551Aso c2197551Aso = (C2197551Aso) obj;
        return Intrinsics.areEqual(this.LIZ, c2197551Aso.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2197551Aso.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2197551Aso.LIZJ) && this.LIZLLL == c2197551Aso.LIZLLL && Intrinsics.areEqual(this.LJ, c2197551Aso.LJ) && Intrinsics.areEqual(this.LJFF, c2197551Aso.LJFF) && Intrinsics.areEqual(this.LJI, c2197551Aso.LJI) && Intrinsics.areEqual(this.LJII, c2197551Aso.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2197551Aso.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2197551Aso.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2197551Aso.LJIIJ) && this.LJIIJJI == c2197551Aso.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c2197551Aso.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2197551Aso.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c2197551Aso.LJIILJJIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LIZLLL) * 31;
        List<DiversionSongInfo> list = this.LJ;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        C2197771AtA c2197771AtA = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (c2197771AtA == null ? 0 : c2197771AtA.hashCode())) * 31;
        View.OnClickListener onClickListener = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31;
        Function1<String, Unit> function1 = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (function1 == null ? 0 : function1.hashCode())) * 31;
        GuideUseLunaScene guideUseLunaScene = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (guideUseLunaScene == null ? 0 : guideUseLunaScene.hashCode())) * 31;
        C2196311Aqo c2196311Aqo = this.LJIIL;
        int iHashCode10 = (((iHashCode9 + (c2196311Aqo == null ? 0 : c2196311Aqo.hashCode())) * 31) + this.LJIILIIL.hashCode()) * 31;
        Function3<Boolean, String, C2196101AqT, Unit> function3 = this.LJIILJJIL;
        return iHashCode10 + (function3 != null ? function3.hashCode() : 0);
    }

    public final String toString() {
        return "GuideUseLunaArtistDialogConfig(artistUrl=" + this.LIZ + ", artistName=" + this.LIZIZ + ", artistDesc=" + this.LIZJ + ", artistSongCount=" + this.LIZLLL + ", artistSongList=" + this.LJ + ", artistMaskText=" + this.LJFF + ", confirmBtnConfig=" + this.LJI + ", downLoadButtonConfig=" + this.LJII + ", confirmToastConfig=" + this.LJIIIIZZ + ", closeClick=" + this.LJIIIZ + ", onDismissListener=" + this.LJIIJ + ", scene=" + this.LJIIJJI + ", logDownloadParams=" + this.LJIIL + ", dialogTechData=" + this.LJIILIIL + ", exportAction=" + this.LJIILJJIL + ')';
    }

    public C2197551Aso(String str, String str2, String str3, int i, List list, String str4, C2197771AtA confirmBtnConfig, C12Y1 downLoadButtonConfig, C2197771AtA c2197771AtA, Function1 function1, GuideUseLunaScene guideUseLunaScene, C2196311Aqo c2196311Aqo, DiversionDialogTechData dialogTechData, Function3 function3) {
        ViewOnClickListenerC1202504gO viewOnClickListenerC1202504gO = new View.OnClickListener() { // from class: X.04gO
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1202504gO.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1202504gO viewOnClickListenerC1202504gO2, View view) {
                String simpleName;
                viewOnClickListenerC1202504gO2.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1202504gO2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pr.MusicProfileExportService$onGuideToLunaEntranceClick$config$3", "com_ss_android_ugc_aweme_dsp_profile_MusicProfileExportService$onGuideToLunaEntranceClick$config$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        Intrinsics.checkNotNullParameter(confirmBtnConfig, "confirmBtnConfig");
        Intrinsics.checkNotNullParameter(downLoadButtonConfig, "downLoadButtonConfig");
        Intrinsics.checkNotNullParameter(dialogTechData, "dialogTechData");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = list;
        this.LJFF = str4;
        this.LJI = confirmBtnConfig;
        this.LJII = downLoadButtonConfig;
        this.LJIIIIZZ = c2197771AtA;
        this.LJIIIZ = viewOnClickListenerC1202504gO;
        this.LJIIJ = function1;
        this.LJIIJJI = guideUseLunaScene;
        this.LJIIL = c2196311Aqo;
        this.LJIILIIL = dialogTechData;
        this.LJIILJJIL = function3;
    }
}
