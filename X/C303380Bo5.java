package X;

import com.bytedance.android.live.browser.jsbridge.base.GetCurrentCameraIdResultModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bo5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303380Bo5 extends AbstractC303390Bo6<JsonObject, GetCurrentCameraIdResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Bo7] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        InterfaceC1162204Zt<Long> cameraId;
        Long value;
        InterfaceC1162204Zt<Long> cameraId2;
        Room value2;
        EpisodeExtraInfo episodeComponentData;
        InterfaceC1162204Zt<Long> cameraId3;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Long lValueOf = null;
        long jLongValue = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (cameraId = roomContextLIZLLL.getCameraId()) != null && cameraId.getValue().longValue() > 0) {
            if (roomContextLIZLLL != null && (cameraId3 = roomContextLIZLLL.getCameraId()) != null) {
                value = cameraId3.getValue();
            } else {
                value = null;
                if (roomContextLIZLLL != null) {
                }
                if (!Intrinsics.areEqual(value, lValueOf) && roomContextLIZLLL != null && (cameraId2 = roomContextLIZLLL.getCameraId()) != null) {
                    jLongValue = cameraId2.getValue().longValue();
                }
            }
            InterfaceC1162204Zt<Room> room = roomContextLIZLLL.getRoom();
            if (room != null && (value2 = room.getValue()) != null && (episodeComponentData = value2.getEpisodeComponentData()) != null) {
                lValueOf = Long.valueOf(episodeComponentData.defaultCameraId);
            }
            if (!Intrinsics.areEqual(value, lValueOf)) {
                jLongValue = cameraId2.getValue().longValue();
            }
        }
        GetCurrentCameraIdResultModel getCurrentCameraIdResultModel = new GetCurrentCameraIdResultModel();
        getCurrentCameraIdResultModel.LIZ(GetCurrentCameraIdResultModel.Code.Success);
        ?? r1 = new Object() { // from class: X.0Bo7

            @SerializedName("cameraId")
            public String LIZ;

            public final void LIZ(String str) {
                this.LIZ = str;
            }
        };
        r1.LIZ(String.valueOf(jLongValue));
        getCurrentCameraIdResultModel.LIZIZ(r1);
        finishWithResult(getCurrentCameraIdResultModel);
    }
}
