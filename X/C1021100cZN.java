package X;

import O.O;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cZN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021100cZN {
    public static final HashMap<String, String> LIZ = new HashMap<>();

    public static void LIZ(int i, String tabID, String errorMessage) {
        Intrinsics.checkNotNullParameter(tabID, "tabID");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, O.C("current tabID:", tabID, ",error message:", errorMessage));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_tab_config_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.homepage.mob.PadHomePageMobHelper", "com.ss.android.ugc.aweme.pad_impl.homepage.mob.PadHomePageMobHelper", "mobPadConfigError", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
    }
}
