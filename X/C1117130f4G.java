package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f4G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117130f4G {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String clickPosition, String buttonText) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("click_position", clickPosition);
        eventMapBuilder.appendParam("main_button_text", buttonText);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("big_red_packet_after_open_result_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.BigRedStepEventHelper", "com.ss.android.ugc.aweme.goldbooster.popup.BigRedStepEventHelper", "innerPageClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
