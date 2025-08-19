package X;

import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarComponentData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameDataChannelConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264870AJm {
    public static ImageModel LIZ(com.bytedance.android.live.base.model.ImageModel imageModel) {
        ImageModel imageModel2 = new ImageModel();
        if (imageModel != null) {
            imageModel2.setWidth(imageModel.width);
            imageModel2.setHeight(imageModel.height);
            imageModel2.setLoaded(imageModel.isLoaded());
            imageModel2.setUri(imageModel.getUri());
            imageModel2.setUrls(imageModel.getUrls());
        }
        return imageModel2;
    }

    public static Room LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.Room room) {
        if (room == null) {
            return null;
        }
        Room room2 = new Room();
        room2.setId(Long.valueOf(room.getId()));
        room2.setHasGamePromote(Long.valueOf(room.hasGamePromote));
        room2.setIdStr(room.getIdStr());
        room2.setMessage(room.message);
        room2.setOwnerUserId(room.getOwnerUserIdString());
        room2.setPrompts(room.prompts);
        room2.setRequestId(room.getRequestId());
        room2.setRoomId(Long.valueOf(room.getRoomId()));
        room2.setDiggCount(room.diggCount);
        room2.setUserCount(room.getUserCount());
        User owner = room.getOwner();
        com.bytedance.android.gamecp.host_api.model.user.User user = new com.bytedance.android.gamecp.host_api.model.user.User();
        if (owner != null) {
            String idStr = owner.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
            user.setId(idStr);
            user.setIdStr(owner.getIdString());
            user.setAvatarLarge(LIZ(owner.getAvatarLarge()));
            user.setAvatarMedium(LIZ(owner.getAvatarMedium()));
            user.setAvatarThumb(LIZ(owner.getAvatarThumb()));
            user.setNickName(owner.getNickName());
        }
        room2.setOwner(user);
        LiveToolbarData liveToolbarData = room.toolbarData;
        com.bytedance.android.gamecp.host_api.model.toolbar.LiveToolbarData liveToolbarData2 = new com.bytedance.android.gamecp.host_api.model.toolbar.LiveToolbarData();
        boolean z = true;
        if (liveToolbarData != null) {
            List<IToolbarComponentData> toolbarDataList = liveToolbarData.getToolbarDataList();
            ArrayList arrayList = new ArrayList();
            if (toolbarDataList != null && (!toolbarDataList.isEmpty())) {
                for (IToolbarComponentData iToolbarComponentData : toolbarDataList) {
                    ToolbarComponentData toolbarComponentData = new ToolbarComponentData();
                    toolbarComponentData.setId(iToolbarComponentData.getId());
                    toolbarComponentData.setExtraData(iToolbarComponentData.getExtraData());
                    arrayList.add(toolbarComponentData);
                }
            }
            liveToolbarData2.setToolbarDataList(arrayList);
        }
        room2.setToolbarData(liveToolbarData2);
        room2.setStreamUrl(room.buildPullUrl());
        RoomGameData roomGameData = room.roomGameData;
        com.bytedance.android.gamecp.host_api.model.toolbar.RoomGameData roomGameData2 = new com.bytedance.android.gamecp.host_api.model.toolbar.RoomGameData();
        if (roomGameData != null) {
            RoomGameDataChannelConfig roomGameDataChannelConfig = roomGameData.getRoomGameDataChannelConfig();
            com.bytedance.android.gamecp.host_api.model.toolbar.RoomGameDataChannelConfig roomGameDataChannelConfig2 = new com.bytedance.android.gamecp.host_api.model.toolbar.RoomGameDataChannelConfig();
            if (roomGameDataChannelConfig != null) {
                roomGameDataChannelConfig2.setFusionTagId(roomGameDataChannelConfig.getFusionTagId());
                roomGameDataChannelConfig2.setGameId(roomGameDataChannelConfig.getGameId());
                roomGameDataChannelConfig2.setLiveStayLimit(roomGameDataChannelConfig.getLiveStayLimit());
            }
            roomGameData2.setRoomGameDataChannelConfig(roomGameDataChannelConfig2);
        }
        room2.setRoomGameData(roomGameData2);
        if (room.getStreamType() != LiveMode.SCREEN_RECORD) {
            z = false;
        }
        room2.setScreenRecord(Boolean.valueOf(z));
        room2.setPromoteInstanceId(room.getDygamePromoteInstanceId());
        return room2;
    }
}
