package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1597, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1597 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(int i, int i2, String str) {
        String strLIZ = C159D.LIZ(i);
        if (i2 >= 0 && !TextUtils.isEmpty(strLIZ)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("notice_type", "number_dot");
            eventMapBuilderNewBuilder.appendParam("account_type", strLIZ);
            eventMapBuilderNewBuilder.appendParam("action_type", str);
            eventMapBuilderNewBuilder.appendParam("show_cnt", i2);
            eventMapBuilderNewBuilder.appendParam("enter_from", "message");
            eventMapBuilderNewBuilder.appendParam("notice_type", "number_dot");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.AggregatedLogger", "com.ss.android.ugc.aweme.socialnotice.utils.AggregatedLogger", "logAggregatedUnread", "(ILjava/lang/String;I)V", ProfileManager.VERSION);
        }
    }
}
