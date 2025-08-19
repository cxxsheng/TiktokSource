package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L5I, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L5I {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Bundle bundle = new Bundle();
        bundle.putString(MiPushMessage.KEY_TOPIC, topic);
        SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager().LJFF(bundle);
    }

    public static EventMapBuilder LIZ(String str, EventMapBuilder eventMapBuilder) {
        if (eventMapBuilder == null) {
            eventMapBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilder, "newBuilder(...)");
        }
        if (!TextUtils.isEmpty(str)) {
            eventMapBuilder.appendParam("event_type", str);
        }
        C0L4L.LIZ(eventMapBuilder);
        return eventMapBuilder;
    }
}
