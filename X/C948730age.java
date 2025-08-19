package X;

import com.bytedance.android.dynamic.LiveDynamicPageFetchType;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0age, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948730age {
    public final boolean LIZ;
    public final Function0<HTSLiveLiveDynamicDetailsForAnchorData> LIZIZ;
    public final Function0<HTSLiveLiveDynamicDetailsForAudienceData> LIZJ;
    public final Function0<C948540agL> LIZLLL;
    public final Function0<C948430agA> LJ;
    public final Function0<C781050Udg> LJFF;
    public final Function1<? super Function1<? super HTSLiveLiveDynamicDetailsForAnchorData, HTSLiveLiveDynamicDetailsForAnchorData>, Unit> LJI;
    public final Function1<? super Function1<? super HTSLiveLiveDynamicDetailsForAudienceData, HTSLiveLiveDynamicDetailsForAudienceData>, Unit> LJII;
    public final Function1<? super Function1<? super C781050Udg, C781050Udg>, Unit> LJIIIIZZ;
    public final Function1<? super Function1<? super C948430agA, C948430agA>, Unit> LJIIIZ;
    public final Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit> LJIIJ;
    public final Function1<? super Function0<Unit>, Unit> LJIIJJI;
    public final Function0<Boolean> LJIIL;
    public final Function1<? super Function1<? super Boolean, Boolean>, Unit> LJIILIIL;
    public final Function0<String> LJIILJJIL;
    public final Function1<? super Function1<? super String, String>, Unit> LJIILL;
    public final Function0<String> LJIILLIIL;
    public final Function1<? super Function1<? super String, String>, Unit> LJIIZILJ;
    public final Function0<Unit> LJIJ;
    public final Function0<Unit> LJIJI;
    public final Function0<Boolean> LJIJJ;
    public final Function0<Boolean> LJIJJLI;
    public final Function1<? super Function1<? super Boolean, Boolean>, Unit> LJIL;
    public final Function0<HTSLivePaidLiveContainer> LJJ;
    public final Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit> LJJI;
    public final Function1<? super Function1<? super Boolean, Boolean>, Unit> LJJIFFI;
    public final Function0<Boolean> LJJII;

    public C948730age(boolean z, Function0<HTSLiveLiveDynamicDetailsForAnchorData> anchorData, Function0<HTSLiveLiveDynamicDetailsForAudienceData> audienceData, Function0<C948540agL> anchorProfileData, Function0<C948430agA> initialVideoListData, Function0<C781050Udg> anchorChallengeListData, Function1<? super Function1<? super HTSLiveLiveDynamicDetailsForAnchorData, HTSLiveLiveDynamicDetailsForAnchorData>, Unit> setAnchorData, Function1<? super Function1<? super HTSLiveLiveDynamicDetailsForAudienceData, HTSLiveLiveDynamicDetailsForAudienceData>, Unit> setAudienceData, Function1<? super Function1<? super C781050Udg, C781050Udg>, Unit> setAnchorChallengeListData, Function1<? super Function1<? super C948430agA, C948430agA>, Unit> setInitialVideoListData, Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit> refreshPage, Function1<? super Function0<Unit>, Unit> dynamicLoadMore, Function0<Boolean> canCreatePaidLive, Function1<? super Function1<? super Boolean, Boolean>, Unit> setCanCreatePaidLive, Function0<String> paidLivePermission, Function1<? super Function1<? super String, String>, Unit> setPaidLivePermission, Function0<String> replayRight, Function1<? super Function1<? super String, String>, Unit> setReplayRight, Function0<Unit> fetchPaidLive, Function0<Unit> foldPaidLive, Function0<Boolean> checkLastTicketIdShouldRequest, Function0<Boolean> paidLiveFold, Function1<? super Function1<? super Boolean, Boolean>, Unit> setPaidLiveFold, Function0<HTSLivePaidLiveContainer> paidLiveData, Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit> setPaidLiveData, Function1<? super Function1<? super Boolean, Boolean>, Unit> setHasAnchorColumn, Function0<Boolean> hasAnchorColumn) {
        Intrinsics.checkNotNullParameter(anchorData, "anchorData");
        Intrinsics.checkNotNullParameter(audienceData, "audienceData");
        Intrinsics.checkNotNullParameter(anchorProfileData, "anchorProfileData");
        Intrinsics.checkNotNullParameter(initialVideoListData, "initialVideoListData");
        Intrinsics.checkNotNullParameter(anchorChallengeListData, "anchorChallengeListData");
        Intrinsics.checkNotNullParameter(setAnchorData, "setAnchorData");
        Intrinsics.checkNotNullParameter(setAudienceData, "setAudienceData");
        Intrinsics.checkNotNullParameter(setAnchorChallengeListData, "setAnchorChallengeListData");
        Intrinsics.checkNotNullParameter(setInitialVideoListData, "setInitialVideoListData");
        Intrinsics.checkNotNullParameter(refreshPage, "refreshPage");
        Intrinsics.checkNotNullParameter(dynamicLoadMore, "dynamicLoadMore");
        Intrinsics.checkNotNullParameter(canCreatePaidLive, "canCreatePaidLive");
        Intrinsics.checkNotNullParameter(setCanCreatePaidLive, "setCanCreatePaidLive");
        Intrinsics.checkNotNullParameter(paidLivePermission, "paidLivePermission");
        Intrinsics.checkNotNullParameter(setPaidLivePermission, "setPaidLivePermission");
        Intrinsics.checkNotNullParameter(replayRight, "replayRight");
        Intrinsics.checkNotNullParameter(setReplayRight, "setReplayRight");
        Intrinsics.checkNotNullParameter(fetchPaidLive, "fetchPaidLive");
        Intrinsics.checkNotNullParameter(foldPaidLive, "foldPaidLive");
        Intrinsics.checkNotNullParameter(checkLastTicketIdShouldRequest, "checkLastTicketIdShouldRequest");
        Intrinsics.checkNotNullParameter(paidLiveFold, "paidLiveFold");
        Intrinsics.checkNotNullParameter(setPaidLiveFold, "setPaidLiveFold");
        Intrinsics.checkNotNullParameter(paidLiveData, "paidLiveData");
        Intrinsics.checkNotNullParameter(setPaidLiveData, "setPaidLiveData");
        Intrinsics.checkNotNullParameter(setHasAnchorColumn, "setHasAnchorColumn");
        Intrinsics.checkNotNullParameter(hasAnchorColumn, "hasAnchorColumn");
        this.LIZ = z;
        this.LIZIZ = anchorData;
        this.LIZJ = audienceData;
        this.LIZLLL = anchorProfileData;
        this.LJ = initialVideoListData;
        this.LJFF = anchorChallengeListData;
        this.LJI = setAnchorData;
        this.LJII = setAudienceData;
        this.LJIIIIZZ = setAnchorChallengeListData;
        this.LJIIIZ = setInitialVideoListData;
        this.LJIIJ = refreshPage;
        this.LJIIJJI = dynamicLoadMore;
        this.LJIIL = canCreatePaidLive;
        this.LJIILIIL = setCanCreatePaidLive;
        this.LJIILJJIL = paidLivePermission;
        this.LJIILL = setPaidLivePermission;
        this.LJIILLIIL = replayRight;
        this.LJIIZILJ = setReplayRight;
        this.LJIJ = fetchPaidLive;
        this.LJIJI = foldPaidLive;
        this.LJIJJ = checkLastTicketIdShouldRequest;
        this.LJIJJLI = paidLiveFold;
        this.LJIL = setPaidLiveFold;
        this.LJJ = paidLiveData;
        this.LJJI = setPaidLiveData;
        this.LJJIFFI = setHasAnchorColumn;
        this.LJJII = hasAnchorColumn;
    }
}
