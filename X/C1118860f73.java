package X;

import Y.ACallableS5S0200100_21;
import Y.AContinuationS307S0200000_21;
import Y.AContinuationS661S0100000_9;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.search.widget.experiment.SearchWidgetLocalWordsExperiment;
import com.ss.android.ugc.aweme.search.widget.network.SearchWidgetToastApi;
import com.ss.android.ugc.aweme.search.widget.network.SuggestWordsApi;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0f73, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118860f73 {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.ArrayList] */
    public static void LIZ(Function2 consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && C3194015p.LIZ) {
            if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                consumer.invoke(C1121150fAk.LIZ(), null);
                return;
            }
            SuggestWordsApi.LIZ.getClass();
            SuggestWordsApi value = SuggestWordsApi.Companion.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Task<SuggestWordResponse> widgetSuggestWords = value.getWidgetSuggestWords(3, "30118", 0);
            if (((Boolean) SearchWidgetLocalWordsExperiment.LIZ.getValue()).booleanValue()) {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                long jCurrentTimeMillis = System.currentTimeMillis();
                widgetSuggestWords.continueWith(new AContinuationS307S0200000_21(booleanRef, consumer, 4), Task.UI_THREAD_EXECUTOR);
                Task.callInBackground(new ACallableS5S0200100_21(jCurrentTimeMillis, booleanRef, consumer, 1));
                return;
            }
            widgetSuggestWords.continueWith(new AContinuationS307S0200000_21(consumer, objectRef, 3), Task.UI_THREAD_EXECUTOR);
            return;
        }
        consumer.invoke(objectRef.element, null);
    }

    public static void LIZIZ(String str, int i, Function1 consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        SearchWidgetToastApi.LIZ.getClass();
        SearchWidgetToastApi value = SearchWidgetToastApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        value.recordWidgetToast(str, i).continueWith(new AContinuationS661S0100000_9(consumer, 7), Task.UI_THREAD_EXECUTOR);
    }
}
