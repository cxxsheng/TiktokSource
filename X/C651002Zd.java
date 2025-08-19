package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Zd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C651002Zd {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String reason, String str, String str2) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("activity_id", str);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, str2);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, reason);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("msg_floor_fail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.mesentra.mf.MessageEntranceMobHelper", "com.ss.android.ugc.aweme.specact.mesentra.mf.MessageEntranceMobHelper", "mobFail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
