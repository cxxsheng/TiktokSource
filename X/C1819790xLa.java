package X;

import android.content.Context;
import android.content.Intent;
import com.bytedance.android.xr.api.IXrDouyinApi;
import com.bytedance.android.xr.impl.notification.MissCallNotificationWidget;
import com.bytedance.android.xr.impl.notification.MissFeedNotificationWidget;
import com.bytedance.android.xr.impl.notification.XrMultiRingNotification;
import com.bytedance.android.xr.impl.notification.XrSingleRingNotification;
import com.bytedance.android.xr.xrsdk_api.model.VoipMissCallInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1819790xLa implements IXrDouyinApi {
    public static final C1819790xLa LIZ = new C1819790xLa();

    @Override // com.bytedance.android.xr.api.IXrDouyinApi
    public final AbstractC1820110xM6 createXrMissCallNotification(C1824700xTV user, long j, boolean z, VoipMissCallInfo missCallInfo, InterfaceC1820120xM7 callback, String token) {
        AbstractC1820110xM6 missFeedNotificationWidget;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(missCallInfo, "missCallInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(token, "token");
        if (!missCallInfo.isFeed() && !missCallInfo.isGame()) {
            missFeedNotificationWidget = new MissCallNotificationWidget((int) j, z, user, 1, token, missCallInfo);
        } else {
            missFeedNotificationWidget = new MissFeedNotificationWidget(missCallInfo, token, user);
        }
        missFeedNotificationWidget.LJIIJJI(callback);
        return missFeedNotificationWidget;
    }

    @Override // com.bytedance.android.xr.api.IXrDouyinApi
    public final AbstractC1820110xM6 createXrRingNotification(Context context, Intent intent, boolean z, String roomId, C1824700xTV user, InterfaceC1819890xLk callback, String token) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(token, "token");
        if (z) {
            return new XrMultiRingNotification(context, intent, roomId, user, callback, token);
        }
        return new XrSingleRingNotification(context, intent, roomId, user, callback, token);
    }
}
