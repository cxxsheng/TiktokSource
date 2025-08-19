package X;

import android.os.Build;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C603902Ha {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("result", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("msg", msg);
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String lowerCase = MODEL.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        eventMapBuilderNewBuilder.appendParam("model", lowerCase);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_icon_modify_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.icon_modify.PadIconModifyEvent", "com.ss.android.ugc.aweme.pad_impl.icon_modify.PadIconModifyEvent", "reportModifyResult", "(ZLjava/lang/String;)V", "0");
    }
}
