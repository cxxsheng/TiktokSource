package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01yM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C549501yM {
    public static void LIZ(int i, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        CrashlyticsWrapper.log("ug_share_clipboard", "ug_share_clipboard " + eventName + " schemeType " + i + ' ');
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", eventName);
        eventMapBuilderNewBuilder.appendParam("status", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_clipboard", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.UgClipboardReporter", "com.bytedance.android.ug.UgClipboardReporter", "reportClipBoardEvent", "(Ljava/lang/String;I)V", "0");
    }
}
