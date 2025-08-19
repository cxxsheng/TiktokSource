package X;

import Y.ACallableS13S1000000_31;
import Y.AContinuationS97S1100000_38;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.miniapp.anchor.AnchorApi;
import com.ss.android.ugc.aweme.miniapp.anchor.RecommendAnchorViewModel;
import java.util.List;

/* renamed from: X.106j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192338106j {
    public static void LIZ(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, C0SI2 c0si2) {
        C0JXA c0jxaCreateRecommendAnchorViewModel = C2268221DjV.LIZ().getCommerceService().createRecommendAnchorViewModel(fragmentActivity, lifecycleOwner, c0si2.LIZ(), c0si2.getCallback());
        if (c0jxaCreateRecommendAnchorViewModel != null) {
            C192339106k c192339106k = (C192339106k) c0jxaCreateRecommendAnchorViewModel;
            RecommendAnchorViewModel recommendAnchorViewModel = c192339106k.LIZ;
            String str = c192339106k.LIZIZ;
            if (recommendAnchorViewModel.a == null) {
                recommendAnchorViewModel.a = new MutableLiveData<>();
            }
            MutableLiveData<List<AnchorPublishStruct>> mutableLiveData = recommendAnchorViewModel.a;
            IRetrofit iRetrofit = AnchorApi.LIZ;
            Task.callInBackground(new ACallableS13S1000000_31(str, 6)).continueWith(new AContinuationS97S1100000_38(mutableLiveData, str, 1), Task.UI_THREAD_EXECUTOR);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("params_for_special", "game_platform");
            eventMapBuilderNewBuilder.appendParam("target_app_id", "2210");
            eventMapBuilderNewBuilder.appendParam("request_id", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("gc_bind_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp.anchor.RecommendAnchorViewModel", "com.ss.android.ugc.aweme.miniapp.anchor.RecommendAnchorViewModel", "fetchRecommendAnchors", "(Ljava/lang/String;)V", "0");
        }
    }
}
