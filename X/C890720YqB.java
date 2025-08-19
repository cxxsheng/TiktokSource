package X;

import com.ss.android.ugc.aweme.commercialize.model.InteractiveInformation;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdLoadMoreInfo;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdStackInfo;
import com.ss.android.ugc.aweme.commercialize.search.settings.SearchLoadMoreNeedAddDescSettings;
import com.ss.android.ugc.aweme.commercialize.service.SearchAdLoadMoreParamsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890720YqB implements InterfaceC888420YmT {
    @Override // X.InterfaceC888420YmT
    public final String LIZJ() {
        SearchAdLoadMoreInfo searchAdLoadMoreInfoLIZLLL = LIZLLL();
        if (searchAdLoadMoreInfoLIZLLL == null) {
            return null;
        }
        return GsonUtil.toJson(searchAdLoadMoreInfoLIZLLL);
    }

    public static SearchAdLoadMoreInfo LIZLLL() {
        SearchAdStackInfo searchAdStackInfoLIZLLL = SearchAdLoadMoreParamsService.LJ().LIZLLL();
        if (searchAdStackInfoLIZLLL != null) {
            return searchAdStackInfoLIZLLL.getSearchAdLoadMoreInfo();
        }
        return null;
    }

    @Override // X.InterfaceC888420YmT
    public final void LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdStyleType() == 10) {
            LIZIZ(aweme);
        }
    }

    public final void LJ(String str) {
        SearchAdLoadMoreInfo searchAdLoadMoreInfoLIZLLL;
        if (str == null || (searchAdLoadMoreInfoLIZLLL = LIZLLL()) == null) {
            return;
        }
        for (InteractiveInformation interactiveInformation : C0G0D.LIZ(searchAdLoadMoreInfoLIZLLL.getInteractiveInformations())) {
            if (Intrinsics.areEqual(interactiveInformation.getAwemeId(), str)) {
                interactiveInformation.setEnterDetail(1);
            }
        }
    }

    public final void LJFF(String str) {
        SearchAdLoadMoreInfo searchAdLoadMoreInfoLIZLLL;
        if (str == null || (searchAdLoadMoreInfoLIZLLL = LIZLLL()) == null) {
            return;
        }
        for (InteractiveInformation interactiveInformation : C0G0D.LIZ(searchAdLoadMoreInfoLIZLLL.getInteractiveInformations())) {
            if (Intrinsics.areEqual(interactiveInformation.getAwemeId(), str)) {
                interactiveInformation.setLike(1);
            }
        }
    }

    @Override // X.InterfaceC888420YmT
    public final void LIZIZ(Aweme aweme) {
        SearchAdLoadMoreInfo searchAdLoadMoreInfoLIZLLL = LIZLLL();
        if (searchAdLoadMoreInfoLIZLLL != null && aweme != null && !aweme.isAwemeFromDongCheDi() && !aweme.isAwemeFromXiGua()) {
            Iterator it = C0G0D.LIZ(searchAdLoadMoreInfoLIZLLL.getInteractiveInformations()).iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((InteractiveInformation) it.next()).getAwemeId(), aweme.getAid())) {
                    return;
                }
            }
            InteractiveInformation interactiveInformation = new InteractiveInformation();
            interactiveInformation.setAwemeId(aweme.getAid());
            interactiveInformation.setAd(Integer.valueOf(aweme.isAd() ? 1 : 0));
            if (((Boolean) SearchLoadMoreNeedAddDescSettings.LIZ.getValue()).booleanValue()) {
                String desc = aweme.getDesc();
                if (desc == null) {
                    desc = "";
                }
                interactiveInformation.setAwemeDescription(desc);
            }
            CopyOnWriteArrayList<InteractiveInformation> interactiveInformations = searchAdLoadMoreInfoLIZLLL.getInteractiveInformations();
            if (interactiveInformations != null) {
                interactiveInformations.add(interactiveInformation);
            }
        }
    }

    public final void LJI(String str) {
        SearchAdLoadMoreInfo searchAdLoadMoreInfoLIZLLL;
        Integer numValueOf;
        if (str == null || (searchAdLoadMoreInfoLIZLLL = LIZLLL()) == null) {
            return;
        }
        for (InteractiveInformation interactiveInformation : C0G0D.LIZ(searchAdLoadMoreInfoLIZLLL.getInteractiveInformations())) {
            if (Intrinsics.areEqual(interactiveInformation.getAwemeId(), str)) {
                Integer playCount = interactiveInformation.getPlayCount();
                if (playCount != null) {
                    numValueOf = Integer.valueOf(playCount.intValue() + 1);
                } else {
                    numValueOf = null;
                }
                interactiveInformation.setPlayCount(numValueOf);
            }
        }
    }

    public final void LJII(int i, long j, String str) {
        SearchAdLoadMoreInfo searchAdLoadMoreInfoLIZLLL;
        float f;
        if (str == null || (searchAdLoadMoreInfoLIZLLL = LIZLLL()) == null) {
            return;
        }
        if (j <= 0) {
            j = 0;
        }
        for (InteractiveInformation interactiveInformation : C0G0D.LIZ(searchAdLoadMoreInfoLIZLLL.getInteractiveInformations())) {
            if (Intrinsics.areEqual(interactiveInformation.getAwemeId(), str)) {
                interactiveInformation.setPlayDuration(Long.valueOf(j));
                if (i == 0) {
                    f = 0.0f;
                } else {
                    f = j / i;
                }
                interactiveInformation.setPlayPercent(Float.valueOf(f));
            }
        }
    }
}
