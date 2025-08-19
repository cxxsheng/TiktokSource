package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.challenge.ChallengeDetailServiceImpl;
import com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService;
import com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.model.LiveHashTagCallbackAdapter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346790l2g implements IChallengeDetailService {
    public static final C1346790l2g LIZJ = new C1346790l2g();
    public final /* synthetic */ IChallengeDetailService LIZIZ;

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    @Deprecated(message = "")
    public final void LIZIZ() {
        this.LIZIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    @Deprecated(message = "")
    public final void LIZJ(List<? extends Aweme> list) {
        this.LIZIZ.LIZJ(list);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    @Deprecated(message = "")
    public final void LIZLLL(List<? extends Aweme> list) {
        this.LIZIZ.LIZLLL(list);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    @Deprecated(message = "")
    public final void LJ(View view) {
        this.LIZIZ.LJ(view);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final ChallengeDetailParam LJFF(Challenge challenge) {
        return this.LIZIZ.LJFF(challenge);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final AmeBaseFragment LJI(Challenge challenge) {
        return this.LIZIZ.LJI(challenge);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final DialogFragment LJII(FragmentActivity fragmentActivity, ChallengeDetailParam challengeDetailParam, LiveHashTagCallbackAdapter liveHashTagCallbackAdapter) {
        return this.LIZIZ.LJII(fragmentActivity, challengeDetailParam, liveHashTagCallbackAdapter);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final void LJIIIIZZ(Activity activity, String str, String str2) {
        this.LIZIZ.LJIIIIZZ(activity, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final Dialog LJIIIZ(Context context, ChallengeSelectParams challengeSelectParams, C2360681HMh c2360681HMh) {
        return this.LIZIZ.LJIIIZ(context, challengeSelectParams, c2360681HMh);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final AbstractC1023460cdB<Aweme, ChallengeAwemeList> LJIIJ() {
        return this.LIZIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final void LJIIJJI(FragmentActivity fragmentActivity, ChallengeDetailParam challengeDetailParam) {
        this.LIZIZ.LJIIJJI(fragmentActivity, challengeDetailParam);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final ChallengeAwemeList LJIIL(String str, String str2, int i, long j) {
        return this.LIZIZ.LJIIL(str, str2, i, j);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final Observable<String> LJIILIIL(ChallengeSelectParams challengeSelectParams) {
        return this.LIZIZ.LJIILIIL(challengeSelectParams);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final void LJIILJJIL(String str, String str2, Music music, C1345590l0k c1345590l0k) {
        this.LIZIZ.LJIILJJIL(str, str2, music, c1345590l0k);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final ChallengeDetail LJIILL(String str) {
        return this.LIZIZ.LJIILL(str);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final void LJIILLIIL(Aweme aweme) {
        this.LIZIZ.LJIILLIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService
    public final SearchSugChallengeList searchSugChallenge(String str, String str2) {
        return this.LIZIZ.searchSugChallenge(str, str2);
    }

    public C1346790l2g() {
        IChallengeDetailService.LIZ.getClass();
        IChallengeDetailService iChallengeDetailServiceLIZ = ChallengeDetailServiceImpl.LIZ();
        Intrinsics.checkNotNull(iChallengeDetailServiceLIZ);
        this.LIZIZ = iChallengeDetailServiceLIZ;
    }
}
