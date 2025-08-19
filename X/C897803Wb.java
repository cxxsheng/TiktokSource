package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils.AppLogEventObserver;
import com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils.InteractiveFeatureHelper;
import com.ss.android.ugc.aweme.feed.service.IRecommendStatisticsService;
import io.reactivex.functions.Consumer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.03Wb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C897803Wb implements IRecommendStatisticsService {
    @Override // com.ss.android.ugc.aweme.feed.service.IRecommendStatisticsService
    public final JSONArray getFeatureSequence() {
        InteractiveFeatureHelper interactiveFeatureHelper = InteractiveFeatureHelper.a;
        if (!InteractiveFeatureHelper.c) {
            return null;
        }
        return InteractiveFeatureHelper.LJFF(new Consumer() { // from class: X.03Wa
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ((C03WY) obj).LJIIL(1);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IRecommendStatisticsService
    public final JSONArray getFeatureSequenceWithOutChangeData() {
        InteractiveFeatureHelper interactiveFeatureHelper = InteractiveFeatureHelper.a;
        if (!InteractiveFeatureHelper.c) {
            return null;
        }
        return InteractiveFeatureHelper.LJFF(new Consumer() { // from class: X.03Wc
            @Override // io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IRecommendStatisticsService
    public final void addFeatureSequenceProvider(C03WZ provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        InteractiveFeatureHelper interactiveFeatureHelper = InteractiveFeatureHelper.a;
        ((List) InteractiveFeatureHelper.e.getValue()).add(provider);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IRecommendStatisticsService
    public final void removeFeatureSequenceProvider(C03WZ provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        InteractiveFeatureHelper interactiveFeatureHelper = InteractiveFeatureHelper.a;
        ((List) InteractiveFeatureHelper.e.getValue()).remove(provider);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IRecommendStatisticsService
    public final void onEventV3ForFeedMobLancet(String event, JSONObject params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        AppLogEventObserver.LIZ(event, params);
    }
}
