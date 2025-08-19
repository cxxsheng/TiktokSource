package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCommonMobWidget;
import com.ss.android.ugc.aweme.feed.widget.interactwidget.PreviewInteractGroupWidget;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zrw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917290Zrw {
    public static void LIZ(boolean z, Aweme aweme, VHPreviewContext previewContext, String mobStr, HashMap map) {
        IRoom liveRoom;
        Room room;
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        Intrinsics.checkNotNullParameter(mobStr, "mobStr");
        if ((!z || previewContext.fl1().getValue().intValue() != 2 || !PreviewInteractGroupWidget.p.LIZJ()) && aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("anchor_id", room.getOwnerUserIdString());
            eventMapBuilderNewBuilder.appendParam("room_id", Long.valueOf(room.getId()));
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", previewContext.j);
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            Object requestId = aweme.getRequestId();
            if (requestId == null) {
                requestId = 0;
            }
            eventMapBuilderNewBuilder.appendParam("request_id", requestId);
            List<String> list = LivePreviewCommonMobWidget.V0;
            eventMapBuilderNewBuilder.appendParam("live_type", C917310Zry.LIZ(room));
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(mobStr, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.interactwidget.PreviewInteractGroupWidget", "com.ss.android.ugc.aweme.feed.widget.interactwidget.PreviewInteractGroupWidget$Companion", "logInteract", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/bytedance/livesdk/preview/viewmodel/VHPreviewContext;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
        }
    }
}
