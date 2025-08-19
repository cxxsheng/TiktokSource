package X;

import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.browser.jsbridge.base.LiveGetReplaySettingResultModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PEy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645890PEy extends C0Q0C<JsonObject, LiveGetReplaySettingResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0PEz] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        boolean z;
        Boolean boolValueOf;
        Boolean value;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Room value2 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value2 = room.getValue();
        }
        boolean zBooleanValue = false;
        if (value2 != null && value2.getId() != 0) {
            z = true;
        } else {
            z = false;
        }
        PreviewDataContext.c.getClass();
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
        if (z) {
            if (value2 != null && value2.isPaidLive()) {
                boolValueOf = Boolean.valueOf(value2.replay);
            } else {
                boolValueOf = LivePluginProperties.LIVE_GEN_PLAY_OPEN.LIZ();
            }
        } else if (startLiveViewModel != null) {
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtFl1 = startLiveViewModel.Fl1();
            if (interfaceC1162204ZtFl1 != null && interfaceC1162204ZtFl1.getValue().intValue() == 0) {
                boolValueOf = LivePluginProperties.LIVE_GEN_PLAY_OPEN.LIZ();
            } else {
                InterfaceC1162704Zy<Boolean> interfaceC1162704ZyZl1 = startLiveViewModel.Zl1();
                if (interfaceC1162704ZyZl1 != null && (value = interfaceC1162704ZyZl1.getValue()) != null) {
                    zBooleanValue = value.booleanValue();
                }
                boolValueOf = Boolean.valueOf(zBooleanValue);
            }
        } else {
            boolValueOf = Boolean.valueOf(zBooleanValue);
        }
        LiveGetReplaySettingResultModel liveGetReplaySettingResultModel = new LiveGetReplaySettingResultModel();
        liveGetReplaySettingResultModel.LIZ(LiveGetReplaySettingResultModel.Code.Success);
        ?? r1 = new Object() { // from class: X.0PEz

            @SerializedName("replayEnable")
            public Boolean LIZ;

            public final void LIZ(Boolean bool) {
                this.LIZ = bool;
            }
        };
        r1.LIZ(boolValueOf);
        liveGetReplaySettingResultModel.LIZIZ(r1);
        finishWithResult(liveGetReplaySettingResultModel);
    }
}
