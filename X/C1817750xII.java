package X;

import com.bytedance.android.xr.group.VoipStartFailedReason;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xII, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817750xII {
    public static void LIZIZ(String path, XrMediaType startMediaType, String callType, VoipStartFailedReason reason) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(startMediaType, "startMediaType");
        Intrinsics.checkNotNullParameter(callType, "callType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZ(path, startMediaType, callType, reason.getCode(), reason.getReason());
    }

    public static void LIZ(String path, XrMediaType startMediaType, String callType, int i, String reason) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(startMediaType, "startMediaType");
        Intrinsics.checkNotNullParameter(callType, "callType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("start_media_type", startMediaType.getValue());
        eventMapBuilderNewBuilder.appendParam("call_type", callType);
        eventMapBuilderNewBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        eventMapBuilderNewBuilder.appendParam("code", i);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, reason);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_voip_call_action_status", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.group.VoipStartCallMonitor", "com.bytedance.android.xr.group.VoipStartCallMonitor$Companion", "logEvent", "(Ljava/lang/String;Lcom/bytedance/android/xrsdk/api/model/XrMediaType;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }
}
