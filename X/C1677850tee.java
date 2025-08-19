package X;

import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLandscapeInterceptExperiment;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677850tee {
    public static Integer LIZ;
    public static long LIZIZ;
    public static final HashSet<String> LIZJ = new HashSet<>();

    public static void LIZ(String condition, String pageName, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (!((Boolean) PadLandscapeInterceptExperiment.LIZJ.getValue()).booleanValue()) {
            return;
        }
        String str2 = condition + '_' + pageName;
        HashSet<String> hashSet = LIZJ;
        if (hashSet.contains(str2)) {
            return;
        }
        hashSet.add(str2);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("condition", condition);
        eventMapBuilderNewBuilder.appendParam("page_name", pageName);
        eventMapBuilderNewBuilder.appendParam("schema", str);
        DuxWindowAdaptManager.INSTANCE.getClass();
        eventMapBuilderNewBuilder.appendParam("screen_mode_int", DuxWindowAdaptManager.LJIIJJI());
        if (((Number) PadLandscapeInterceptExperiment.LIZIZ.getValue()).intValue() == 1000) {
            z = true;
        } else {
            z = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_first_launch", Boolean.valueOf(z));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_no_adapt_landscape_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.init.PadMobHelper", "com.ss.android.ugc.aweme.pad_impl.init.PadMobHelper", "mobPadLandscapeIntercept", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
