package X;

import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoLeftBottomAB;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uH7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701700uH7 {
    public static int LIZ(QModel qModel) {
        Object objLIZ;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            boolean zLJJJJIZL = videoItemParams.LJJJJIZL();
            if (C19452010wl.LIZIZ.LIZLLL().LJ()) {
                zLJJJJIZL = false;
            }
            if (zLJJJJIZL || C14BS.LIZIZ.LJII().LLJLLIL(videoItemParams.LJJIFFI()) || ((C19315810an.LIZIZ(videoItemParams.getAweme().getAuthor()) || C21629519e6.LJJJJLL(videoItemParams.getAweme())) && C21629519e6.LJIJI(videoItemParams.getAweme()))) {
                return 8;
            }
            Aweme aweme2 = videoItemParams.getAweme();
            List<AdLynxContainerModel> adLynxContainerModel = null;
            if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
            }
            if (C1567550qmk.LIZ(adLynxContainerModel) != null || videoItemParams.getAweme().isRelieve()) {
                return 8;
            }
            if (!C1693260u3V.LIZIZ.LJIIJ(videoItemParams) && !C1692800u2l.LJI(videoItemParams.getAweme())) {
                if (C1697760uAl.LIZIZ.LJIILJJIL(videoItemParams.getAweme()) || C1691500u0f.LIZIZ.LJIILIIL(videoItemParams.getAweme()) || C1694520u5X.LIZIZ.LJIIJJI(videoItemParams.getAweme()) || C1692490u2G.LIZIZ.LJIIIZ(videoItemParams.getAweme()) || ((aweme = videoItemParams.getAweme()) != null && C1693080u3D.LJIIJ(aweme))) {
                    return 8;
                }
                Aweme aweme3 = videoItemParams.getAweme();
                if (aweme3 != null && C1693080u3D.LJIILIIL(aweme3)) {
                    return 8;
                }
            }
            if (LongVideoLeftBottomAB.LIZ()) {
                ILongVideoPlusService.LIZ.getClass();
                if (ILongVideoPlusService.Companion.LIZ().LJJ(videoItemParams.getAweme())) {
                    if (!C1692520u2J.LIZIZ.LIZLLL(videoItemParams.getAweme()) && C21618419cJ.LJI(videoItemParams.getAweme()) != 0) {
                        Context context = videoItemParams.fragment.getContext();
                        if (context != null) {
                            QUIModuleBusinessScene businessScene = QUIModuleBusinessScene.FEED;
                            Aweme aweme4 = videoItemParams.getAweme();
                            String eventType = videoItemParams.getEventType();
                            int pageType = videoItemParams.getPageType();
                            Intrinsics.checkNotNullParameter(businessScene, "businessScene");
                            C1701720uH9 c1701720uH9 = C1701720uH9.LIZIZ;
                            if (c1701720uH9.LIZJ(videoItemParams) && c1701720uH9.LIZ(videoItemParams, businessScene)) {
                                objLIZ = C21596819Xf.LIZ(context, aweme4, eventType, pageType);
                            } else {
                                objLIZ = C21598619Xx.c;
                            }
                            if (!Intrinsics.areEqual(objLIZ, C21598619Xx.c) && !Intrinsics.areEqual(objLIZ, C21598819Xz.c)) {
                                return 8;
                            }
                        }
                    }
                    return 8;
                }
            }
            if (C819830Vz8.LIZ(videoItemParams)) {
                return 8;
            }
        }
        return 0;
    }
}
