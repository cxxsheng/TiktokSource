package X;

import Y.ACallableS410S0100000_23;
import Y.AContinuationS671S0100000_23;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedRefreshParam;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cdP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023600cdP {
    public static boolean LIZ;
    public static boolean LIZIZ = true;
    public static final MutableLiveData<Pair<List<FamiliarFeed>, FamiliarFeedStashType>> LIZJ = new MutableLiveData<>();
    public static final FullFeedFamiliarFetchPresenter LIZLLL;

    static {
        FullFeedFamiliarFetchPresenter fullFeedFamiliarFetchPresenter = new FullFeedFamiliarFetchPresenter();
        fullFeedFamiliarFetchPresenter.bindModel(new FamiliarFeedModel(null));
        LIZLLL = fullFeedFamiliarFetchPresenter;
    }

    public static void LIZIZ() {
        if (LIZIZ && AccountProxyService.userService().isLogin()) {
            C986103ma.LIZ("FamiliarFeedPreRequestManager", "点击底 tab,触发预请求");
            LIZ = true;
            LIZIZ = false;
            FamiliarFeedStashType familiarFeedStashTypeLIZJ = C1023550cdK.LIZJ(new FTFeedRefreshParam(null, false, FamiliarFeedStashType.CACHE, false, 7));
            C2254131D4m.LIZ.getClass();
            C2254131D4m.LJFF(familiarFeedStashTypeLIZJ, "first_enter");
            Task.call(new ACallableS410S0100000_23(familiarFeedStashTypeLIZJ, 34), ThreadPoolHelper.getIOExecutor()).continueWith(new AContinuationS671S0100000_23(familiarFeedStashTypeLIZJ, 5), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static void LIZ(FamiliarFeedStashType type, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", "data_preload");
        Intrinsics.checkNotNullParameter(type, "type");
        eventMapBuilderNewBuilder.appendParam("cache_type", type.getValue());
        eventMapBuilderNewBuilder.appendParam("is_cache", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_preload_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.preload.FamiliarFeedPreRequestManager", "com.ss.android.ugc.aweme.feed.preload.FamiliarFeedPreRequestManager", "mobPreload", "(Lcom/ss/android/ugc/aweme/feed/preload/refactor/FamiliarFeedStashType;Z)V", "0");
    }
}
