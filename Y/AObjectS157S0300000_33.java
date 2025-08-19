package Y;

import X.C0Y1L;
import X.C1653870t1y;
import X.C1656400t63;
import X.C1656410t64;
import X.C1666750tMk;
import X.C21615119bm;
import X.C2401111IsM;
import X.InterfaceC1659530tB6;
import X.InterfaceC1668730tPw;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public class AObjectS157S0300000_33 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final Object invoke$2(AObjectS157S0300000_33 aObjectS157S0300000_33) {
        C1656400t63.z0((C1656400t63) aObjectS157S0300000_33.l0, (FeedPlayCompletedParam) aObjectS157S0300000_33.l1, (VideoItemParams) aObjectS157S0300000_33.l2);
        return null;
    }

    public static final Object invoke$3(AObjectS157S0300000_33 aObjectS157S0300000_33) {
        C1656410t64.z0((C1656410t64) aObjectS157S0300000_33.l0, (FeedPlayCompletedParam) aObjectS157S0300000_33.l1, (VideoItemParams) aObjectS157S0300000_33.l2);
        return null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS157S0300000_33 aObjectS157S0300000_33) {
        ((TagLayout) aObjectS157S0300000_33.l0).LIZJ((Aweme) aObjectS157S0300000_33.l1, (List) aObjectS157S0300000_33.l2, TagLayout.o);
        return null;
    }

    public static final Object invoke$1(AObjectS157S0300000_33 aObjectS157S0300000_33) {
        ((TagLayout) aObjectS157S0300000_33.l0).LIZJ((Aweme) aObjectS157S0300000_33.l1, (List) aObjectS157S0300000_33.l2, TagLayout.o);
        return null;
    }

    public static final Object invoke$4(AObjectS157S0300000_33 aObjectS157S0300000_33) {
        C21615119bm c21615119bmLJ;
        C1666750tMk c1666750tMk = (C1666750tMk) aObjectS157S0300000_33.l0;
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS157S0300000_33.l1;
        FeedPlayCompletedParam feedPlayCompletedParam = (FeedPlayCompletedParam) aObjectS157S0300000_33.l2;
        c1666750tMk.getClass();
        InterfaceC1668730tPw interfaceC1668730tPw = videoItemParams.commerceDelegate;
        if (interfaceC1668730tPw != null) {
            c21615119bmLJ = interfaceC1668730tPw.LIZLLL();
        } else {
            c21615119bmLJ = videoItemParams.LJ();
        }
        int iLIZLLL = feedPlayCompletedParam.LIZLLL();
        if (CommonAdDataBaseUtils.LJJJJJL(videoItemParams.getEventType())) {
            iLIZLLL = C0Y1L.LIZIZ().LJFF;
        }
        if (c21615119bmLJ != null) {
            c21615119bmLJ.LIZLLL(iLIZLLL, feedPlayCompletedParam.LJFF());
            return null;
        }
        return null;
    }

    public static final Object invoke$5(AObjectS157S0300000_33 aObjectS157S0300000_33) {
        C21615119bm c21615119bmLJ;
        C1666750tMk c1666750tMk = (C1666750tMk) aObjectS157S0300000_33.l0;
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS157S0300000_33.l1;
        FeedResumeParam feedResumeParam = (FeedResumeParam) aObjectS157S0300000_33.l2;
        c1666750tMk.getClass();
        InterfaceC1668730tPw interfaceC1668730tPw = videoItemParams.commerceDelegate;
        if (interfaceC1668730tPw != null) {
            c21615119bmLJ = interfaceC1668730tPw.LIZLLL();
        } else {
            c21615119bmLJ = videoItemParams.LJ();
        }
        if (c21615119bmLJ != null) {
            c21615119bmLJ.LIZJ(c1666750tMk.qContext.context(), feedResumeParam.LIZJ());
            return null;
        }
        return null;
    }

    public static final Object invoke$6(AObjectS157S0300000_33 aObjectS157S0300000_33) {
        Fragment fragmentP;
        FragmentActivity activity;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Aweme aweme;
        NearbyBubbleStruct nearbyBubbleStruct;
        C1653870t1y c1653870t1y = (C1653870t1y) aObjectS157S0300000_33.l0;
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS157S0300000_33.l1;
        FeedPlayCompletedParam feedPlayCompletedParam = (FeedPlayCompletedParam) aObjectS157S0300000_33.l2;
        c1653870t1y.getClass();
        if (videoItemParams != null) {
            if (videoItemParams.getAweme() != c1653870t1y.l && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
                Fragment fragmentP2 = interfaceC1659530tB6.getFragmentP();
                if ("homepage_hot".equals(videoItemParams.getEventType()) && fragmentP2 != null && (aweme = videoItemParams.getAweme()) != null && (nearbyBubbleStruct = aweme.nearbyTabBubble) != null && feedPlayCompletedParam != null) {
                    FragmentActivity activity2 = fragmentP2.getActivity();
                    Integer num = nearbyBubbleStruct.nearbyTabBubbleType;
                    if (num != null && num.intValue() == 1) {
                        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                        if (c2401111IsM.LLJJIII(aweme) > 0 && activity2 != null) {
                            if (c2401111IsM.LLIILZL(aweme)) {
                                c2401111IsM.LJJJJI(activity2, aweme.getAid(), "aweme_play_completed", 0);
                            }
                            c1653870t1y.l = videoItemParams.getAweme();
                        }
                    }
                }
            }
            InterfaceC1659530tB6 interfaceC1659530tB62 = videoItemParams.mFeedContext;
            if (interfaceC1659530tB62 != null && (fragmentP = interfaceC1659530tB62.getFragmentP()) != null && (activity = fragmentP.getActivity()) != null && videoItemParams.getEventType() == "homepage_hot") {
                C2401111IsM.LIZIZ.LLJLLL(videoItemParams.getPageType(), activity, videoItemParams.getAweme(), videoItemParams.getEventType(), "finish_video");
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object invoke$7(AObjectS157S0300000_33 aObjectS157S0300000_33) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Aweme aweme;
        NearbyBubbleStruct nearbyBubbleStruct;
        C2401111IsM c2401111IsM;
        int iLLLFZ;
        C1653870t1y c1653870t1y = (C1653870t1y) aObjectS157S0300000_33.l0;
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS157S0300000_33.l1;
        FeedPlayProgressParam feedPlayProgressParam = (FeedPlayProgressParam) aObjectS157S0300000_33.l2;
        c1653870t1y.getClass();
        if (videoItemParams != null && feedPlayProgressParam != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
            Fragment fragmentP = interfaceC1659530tB6.getFragmentP();
            if ("homepage_hot".equals(videoItemParams.getEventType()) && fragmentP != null && (aweme = videoItemParams.getAweme()) != null && (nearbyBubbleStruct = aweme.nearbyTabBubble) != null) {
                FragmentActivity activity = fragmentP.getActivity();
                Integer num = nearbyBubbleStruct.nearbyTabBubbleType;
                if (num != null && num.intValue() != 0) {
                    if (videoItemParams.getAweme() != c1653870t1y.l && (iLLLFZ = (c2401111IsM = C2401111IsM.LIZIZ).LLLFZ(aweme)) > 0 && feedPlayProgressParam.LJ() > iLLLFZ && activity != null) {
                        c2401111IsM.LJJJJI(activity, aweme.getAid(), "aweme_play_progress_server", 9);
                        c1653870t1y.l = videoItemParams.getAweme();
                        return null;
                    }
                    return null;
                }
                if (videoItemParams.getAweme() == c1653870t1y.l || TextUtils.isEmpty(nearbyBubbleStruct.nearbyTabBubbleText)) {
                    return null;
                }
                C2401111IsM c2401111IsM2 = C2401111IsM.LIZIZ;
                if (feedPlayProgressParam.LJ() <= c2401111IsM2.LJJJIL() || activity == null) {
                    return null;
                }
                c2401111IsM2.LJJJJI(activity, aweme.getAid(), "aweme_play_progress", 0);
                c1653870t1y.l = videoItemParams.getAweme();
                return null;
            }
            return null;
        }
        return null;
    }

    public AObjectS157S0300000_33(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
