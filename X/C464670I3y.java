package X;

import Y.AConsumerS98S0100000_10;
import android.content.Context;
import android.util.SparseArray;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.example.ug.explore.api.experiment.UgRefreshOptExpV2;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.0I3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464670I3y {
    public static Disposable LIZ;
    public static Job LIZIZ;
    public static final SparseArray<AppWidgetKey> LIZJ = new SparseArray<>();

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (((C464680I3z) UgRefreshOptExpV2.LIZIZ.getValue()).LIZ()) {
            LIZ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS98S0100000_10((Function1) AFLambdaS363S0000000_10.get$arr$(26), 6));
        }
    }

    public static void LIZJ(AppWidgetKey appWidgetKey, int[] widgetIds) {
        String value;
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        for (int i : widgetIds) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (appWidgetKey != null) {
                value = appWidgetKey.getValue();
            } else {
                value = null;
            }
            eventMapBuilderNewBuilder.appendParam("install_name", value);
            eventMapBuilderNewBuilder.appendParam("widget_id", i);
            eventMapBuilderNewBuilder.appendParam("result", "success");
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C464610I3s.LIZIZ(mapBuilder, "ug_desktop_widget_refresh_trigger");
        }
    }

    public static void LIZIZ(AppWidgetKey appWidgetKey, int i, String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        String value = null;
        if (appWidgetKey == null) {
            appWidgetKey = LIZJ.get(i, null);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (appWidgetKey != null) {
            value = appWidgetKey.getValue();
        }
        eventMapBuilderNewBuilder.appendParam("install_name", value);
        eventMapBuilderNewBuilder.appendParam("widget_id", i);
        eventMapBuilderNewBuilder.appendParam("result", result);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C464610I3s.LIZIZ(mapBuilder, "ug_desktop_widget_system_resfresh");
    }
}
