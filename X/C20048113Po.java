package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.video.bean.GetPlayAddressScene;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* renamed from: X.13Po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20048113Po {
    public static final C20048213Pp LIZ = new InterfaceC20041313My() { // from class: X.13Pp
        @Override // X.InterfaceC20041313My
        public final boolean LIZ(String str) {
            IAwemeService iAwemeServiceLJIJI;
            Aweme awemeById;
            if (TextUtils.isEmpty(str) || (iAwemeServiceLJIJI = AwemeService.LJIJI()) == null || (awemeById = iAwemeServiceLJIJI.getAwemeById(str)) == null) {
                return false;
            }
            return awemeById.isAd();
        }

        @Override // X.InterfaceC20041313My
        public final boolean LIZIZ(SimVideoUrlModel simVideoUrlModel) {
            C20048713Pu c20048713PuLIZJ;
            C20041013Mv superResolutionStrategyConfigV2 = C01VX.LIZ().getConfig().getCommonConfig().getSuperResolutionStrategyConfigV2();
            if (superResolutionStrategyConfigV2 == null || !superResolutionStrategyConfigV2.LJIILIIL) {
                return false;
            }
            VideoUrlModel videoUrlModelLJIILJJIL = C20055213Sh.LJIILJJIL(simVideoUrlModel);
            String str = null;
            if (videoUrlModelLJIILJJIL != null && (c20048713PuLIZJ = LocalVideoPlayerManager.LIZLLL().LIZJ(GetPlayAddressScene.FORCE_SR, videoUrlModelLJIILJJIL)) != null) {
                str = c20048713PuLIZJ.LIZ;
            }
            return !TextUtils.isEmpty(str);
        }
    };
}
