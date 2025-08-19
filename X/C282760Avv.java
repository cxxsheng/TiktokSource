package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.distribution.ExternalRoomExitReason;
import com.bytedance.android.livesdkapi.resolution.IResolutionService;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Avv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282760Avv {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(IRoom iRoom) {
        Room value;
        InterfaceC1162204Zt<Room> room;
        String multiStreamDefaultQualitySdkKey = null;
        if (iRoom == null) {
            return null;
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            WeakReference<IRoom> weakRoom = iFeatureService.getWeakRoom();
            if (weakRoom == null || (value = weakRoom.get()) == null) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
            }
            iFeatureService.handleRoom(iRoom);
            IResolutionService iResolutionService = (IResolutionService) ServiceManager.getService(IResolutionService.class);
            if (iResolutionService != null) {
                multiStreamDefaultQualitySdkKey = iResolutionService.getMultiStreamDefaultQualitySdkKey(iRoom);
            }
            iFeatureService.handleRoom(value);
        }
        return multiStreamDefaultQualitySdkKey;
    }

    public static ExternalRoomExitReason LIZJ(EndReason endReason) {
        if (!Intrinsics.areEqual(endReason, EndReason.ENTER_FAILED.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.PLAYER_ERROR.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.EMPTY_URL.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.PAD_SPLIT_REPEAT.INSTANCE)) {
            if (!(endReason instanceof EndReason.FETCH_FAILED) && !Intrinsics.areEqual(endReason, EndReason.AUDIENCE_BAN.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.FORCE_LOGIN_CANCEL.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.KICK_OUT_AFTER_LOGIN.INSTANCE)) {
                if (!Intrinsics.areEqual(endReason, EndReason.PING_KICK_OUT.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.WATCHER_KIT_OUT.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.SECRET_KICK_OUT.INSTANCE)) {
                    if (Intrinsics.areEqual(endReason, EndReason.MEDIA_END.INSTANCE)) {
                        return ExternalRoomExitReason.LIVE_END;
                    }
                    if (endReason instanceof EndReason.LIVE_END) {
                        return ExternalRoomExitReason.LIVE_END;
                    }
                    if (endReason instanceof EndReason.LIVE_END_NO_INTERCEPT) {
                        return ExternalRoomExitReason.LIVE_END;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.USER_CLOSE.INSTANCE)) {
                        return ExternalRoomExitReason.NORMAL;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.FINAL_CLEANUP.INSTANCE)) {
                        return ExternalRoomExitReason.FINAL_CLEANUP;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE)) {
                        return ExternalRoomExitReason.SLIDE;
                    }
                    if (!Intrinsics.areEqual(endReason, EndReason.NEW_ROOM_CREATE.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE)) {
                        if (Intrinsics.areEqual(endReason, EndReason.USER_KICK_OUT.INSTANCE)) {
                            return ExternalRoomExitReason.REPEAT_ENTER;
                        }
                        if (endReason instanceof EndReason.LIVE_DISTRIBUTION_EXIT) {
                            return ExternalRoomExitReason.LIVE_DISTRIBUTION_EXIT;
                        }
                        if (Intrinsics.areEqual(endReason, EndReason.DISLILE.INSTANCE)) {
                            return ExternalRoomExitReason.USER_PROACTIVE_LEAVE;
                        }
                        return ExternalRoomExitReason.ROOM_ERROR;
                    }
                    return ExternalRoomExitReason.NEW_ROOM_CREATE;
                }
                return ExternalRoomExitReason.USER_PASSIVE_KICTOUT;
            }
            return ExternalRoomExitReason.ROOM_ERROR;
        }
        return ExternalRoomExitReason.ROOM_ERROR;
    }

    public static void LIZIZ(Bundle bundle, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (bundle == null) {
            return;
        }
        if (C276370Alc.LIZ) {
            String strLIZJ = C276370Alc.LIZJ(bundle, "live.intent.extra.PULL_STREAM_DATA");
            if (!TextUtils.isEmpty(strLIZJ)) {
                bundle.remove("live.intent.extra.PULL_STREAM_DATA");
                C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_STREAM_DATA", new BinderC280170Ark(strLIZJ));
            }
            Serializable serializableLIZIZ = C276370Alc.LIZIZ(bundle);
            if (serializableLIZIZ != null && (serializableLIZIZ instanceof StreamUrl)) {
                bundle.remove("live.intent.extra.PULL_ORIGIN_STREAM_URL");
                C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_ORIGIN_STREAM_URL", new BinderC280170Ark(serializableLIZIZ));
            }
            String strLIZJ2 = C276370Alc.LIZJ(bundle, "live.intent.extra.PULL_SHARE_URL");
            if (!TextUtils.isEmpty(strLIZJ2)) {
                bundle.remove("live.intent.extra.PULL_SHARE_URL");
                C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_SHARE_URL", new BinderC280170Ark(strLIZJ2));
            }
        }
        bundle.putString("live_distribution_scene", scene);
        bundle.putBoolean("enter_preview_smooth", true);
        if (bundle.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", -1L) < 0) {
            bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
            bundle.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_inner");
        }
    }
}
