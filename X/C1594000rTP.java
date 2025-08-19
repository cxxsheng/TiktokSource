package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0rTP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1594000rTP {
    public static boolean LIZJ(InterfaceC1594020rTR interfaceC1594020rTR) {
        if (!interfaceC1594020rTR.LJII() && interfaceC1594020rTR.LJI() == -1) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(InterfaceC1594020rTR interfaceC1594020rTR) {
        List<String> listLIZJ;
        ILandscapeAreaCommon landscapeAreaCommon = interfaceC1594020rTR.getLandscapeAreaCommon();
        if (landscapeAreaCommon != null && landscapeAreaCommon.getShowFontColor() && (listLIZJ = interfaceC1594020rTR.LIZJ()) != null && listLIZJ.size() > 1) {
            return true;
        }
        return false;
    }

    public static String LIZ(InterfaceC1594020rTR interfaceC1594020rTR) {
        if (interfaceC1594020rTR.LJIIIIZZ()) {
            return "welcome";
        }
        if (interfaceC1594020rTR.LIZIZ()) {
            return "official";
        }
        if (interfaceC1594020rTR.getMedal() != null) {
            return "medal";
        }
        ILandscapeAreaCommon landscapeAreaCommon = interfaceC1594020rTR.getLandscapeAreaCommon();
        if (landscapeAreaCommon != null && landscapeAreaCommon.isStarMessage()) {
            return "star";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    public static int LIZIZ(InterfaceC1594020rTR interfaceC1594020rTR) {
        String str;
        List<String> listLIZJ = interfaceC1594020rTR.LIZJ();
        if (listLIZJ != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) != null) {
            try {
                if (str.length() != 0) {
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#".concat(str));
                    if (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor != 0) {
                        return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.pub.ico5", "gtcolint3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return -1;
    }
}
