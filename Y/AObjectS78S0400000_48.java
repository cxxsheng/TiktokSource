package Y;

import X.C0UY4;
import X.C1D37;
import X.C2253651D2q;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.feed.experiment.DailyWeeklyAndRecommendGuideTagShowConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler;
import com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public class AObjectS78S0400000_48 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS78S0400000_48 aObjectS78S0400000_48) {
        IFamiliarRecommendTagHandler.BindResult bindResultLJ;
        String tabName;
        C2253651D2q c2253651D2q = (C2253651D2q) aObjectS78S0400000_48.l0;
        TagLayout tagLayout = (TagLayout) aObjectS78S0400000_48.l1;
        Aweme aweme = (Aweme) aObjectS78S0400000_48.l2;
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS78S0400000_48.l3;
        c2253651D2q.getClass();
        IFamiliarRecommendTagHandler iFamiliarRecommendTagHandler = tagLayout.f8670m;
        if (iFamiliarRecommendTagHandler != null) {
            String str = tagLayout.b;
            FeedParam feedParam = tagLayout.c;
            if (feedParam != null) {
                tabName = feedParam.getTabName();
            } else {
                tabName = "";
            }
            bindResultLJ = iFamiliarRecommendTagHandler.LJ(aweme, str, tabName);
        } else {
            bindResultLJ = IFamiliarRecommendTagHandler.BindResult.NONE;
        }
        if (DailyWeeklyAndRecommendGuideTagShowConfig.LIZ(videoItemParams) && bindResultLJ == IFamiliarRecommendTagHandler.BindResult.RECOMMEND_GUIDE_TAG) {
            c2253651D2q.w.LIZLLL();
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS78S0400000_48 aObjectS78S0400000_48) {
        IFamiliarRecommendTagHandler.BindResult bindResultLJ;
        String tabName;
        C2253651D2q c2253651D2q = (C2253651D2q) aObjectS78S0400000_48.l0;
        TagLayout tagLayout = (TagLayout) aObjectS78S0400000_48.l1;
        Aweme aweme = (Aweme) aObjectS78S0400000_48.l2;
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS78S0400000_48.l3;
        c2253651D2q.getClass();
        IFamiliarRecommendTagHandler iFamiliarRecommendTagHandler = tagLayout.f8670m;
        if (iFamiliarRecommendTagHandler != null) {
            String str = tagLayout.b;
            FeedParam feedParam = tagLayout.c;
            if (feedParam != null) {
                tabName = feedParam.getTabName();
            } else {
                tabName = "";
            }
            bindResultLJ = iFamiliarRecommendTagHandler.LJ(aweme, str, tabName);
        } else {
            bindResultLJ = IFamiliarRecommendTagHandler.BindResult.NONE;
        }
        if (DailyWeeklyAndRecommendGuideTagShowConfig.LIZ(videoItemParams) && bindResultLJ == IFamiliarRecommendTagHandler.BindResult.RECOMMEND_GUIDE_TAG) {
            c2253651D2q.w.LIZLLL();
            return null;
        }
        JXBrandExposeServiceImpl.LJ().LIZ(aweme, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(tagLayout, 0), videoItemParams.getEventType(), videoItemParams.feedItemFragment, videoItemParams.fragment);
        return null;
    }

    public static final Object invoke$2(AObjectS78S0400000_48 aObjectS78S0400000_48) {
        boolean zLIZLLL;
        String tabName;
        C2253651D2q c2253651D2q = (C2253651D2q) aObjectS78S0400000_48.l0;
        C1D37 c1d37 = (C1D37) aObjectS78S0400000_48.l1;
        TagLayout tagLayout = (TagLayout) aObjectS78S0400000_48.l2;
        Aweme aweme = (Aweme) aObjectS78S0400000_48.l3;
        c2253651D2q.getClass();
        if (c1d37.LIZIZ) {
            String str = c1d37.LIZJ;
            String str2 = c1d37.LIZLLL;
            IFamiliarRecommendTagHandler iFamiliarRecommendTagHandler = tagLayout.f8670m;
            if (iFamiliarRecommendTagHandler != null) {
                Aweme aweme2 = tagLayout.d;
                String str3 = tagLayout.b;
                FeedParam feedParam = tagLayout.c;
                if (feedParam != null) {
                    tabName = feedParam.getTabName();
                } else {
                    tabName = "";
                }
                zLIZLLL = iFamiliarRecommendTagHandler.LIZLLL(aweme2, str, str3, tabName, str2);
            } else {
                zLIZLLL = false;
            }
            C0UY4 c0uy4 = DailyWeeklyAndRecommendGuideTagShowConfig.LIZ;
            if (DailyWeeklyAndRecommendGuideTagShowConfig.LIZ(c2253651D2q.k) && zLIZLLL) {
                c2253651D2q.w.LJIILIIL(c1d37.LIZJ);
                return null;
            }
            JXBrandExposeService jXBrandExposeServiceLJ = JXBrandExposeServiceImpl.LJ();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(tagLayout, 0);
            String eventType = c2253651D2q.k.getEventType();
            VideoItemParams videoItemParams = c2253651D2q.k;
            jXBrandExposeServiceLJ.LIZ(aweme, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, eventType, videoItemParams.feedItemFragment, videoItemParams.fragment);
            return null;
        }
        Boolean bool = Boolean.FALSE;
        IFamiliarRecommendTagHandler iFamiliarRecommendTagHandler2 = tagLayout.f8670m;
        if (iFamiliarRecommendTagHandler2 == null) {
            return null;
        }
        iFamiliarRecommendTagHandler2.LJIIIIZZ(tagLayout.d, bool, tagLayout.b, false);
        return null;
    }

    public AObjectS78S0400000_48(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
