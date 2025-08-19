package X;

import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenLogUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.PreviewCleanScreenUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04NY, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04NY implements IRoomLifecycleObserver {
    public final RoomSession a;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return IRoomLifecycleObserver.DefaultImpls.businessTypeV2(this);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public C04NY(RoomSession roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        IRoomLifecycleObserver.DefaultImpls.LIZ(room, enterExtra);
        if (this.a.LJLLLLLL != null) {
            C06WV c06wv = new Runnable() { // from class: X.06WV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PreviewCleanScreenUtils previewCleanScreenUtils = PreviewCleanScreenUtils.INSTANCE;
                    if (previewCleanScreenUtils.isPreviewCleanScreenEnter()) {
                        previewCleanScreenUtils.setPreviewCleanScreenEnter(false);
                        previewCleanScreenUtils.setIgnoreExitBtnAnimFrequencyLimit(true);
                        RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(true, ClearScreenHelper.LIZLLL()));
                        ClearScreenLogUtils.Companion.LIZLLL(null, "preview_enter", null);
                    }
                }
            };
            Long value = new SSettingKey<Long>() { // from class: X.04Na
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            MainThreadPostUtils.LIZJ(c06wv, value.longValue());
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String str, boolean z, Room room, RoomError roomError, EndReason endReason) {
        IRoomLifecycleObserver.DefaultImpls.onRoomExitV2(this, j, str, z, room, roomError, endReason);
    }
}
