package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.innerview.leftcorner.manager.FamiliarLeftCornerManager;

/* renamed from: X.15eO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20612115eO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z) {
        String str;
        String str2;
        boolean zLIZ = FamiliarLeftCornerManager.LIZ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
        String str3 = "new";
        if (zLIZ) {
            str = "new";
        } else {
            str = "none";
        }
        eventMapBuilderNewBuilder.appendParam("dot_type", str);
        if (z) {
            str2 = "click";
        } else {
            str2 = "show";
        }
        eventMapBuilderNewBuilder.appendParam("action_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_plus", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarExtensionStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarExtensionStatistics", "mobExtensionsViewShow", "(Z)V", "0");
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "homepage_familiar");
            if (!zLIZ) {
                str3 = "none";
            }
            eventMapBuilderNewBuilder2.appendParam("dot_type", str3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("plus_entrance_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarExtensionStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarExtensionStatistics", "mobExtensionsViewShow", "(Z)V", "0");
        }
    }
}
