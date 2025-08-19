package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10nV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19394610nV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String actionType) {
        String str;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (i > 0) {
            str = "num";
        } else {
            str = "none";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("dot_type", str);
        eventMapBuilderNewBuilder.appendParam("dot_num", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_add_friend_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.innerview.titlebar.TitleBarStatistics", "com.ss.android.ugc.aweme.familiar.innerview.titlebar.TitleBarStatistics", "mobFamiliarAddFriend", "(Ljava/lang/String;I)V", "0");
    }
}
