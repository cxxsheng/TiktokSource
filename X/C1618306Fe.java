package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.VS_ROOM_DRAWER_CONFIG;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.MatchDrawer;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSConfigDrawer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1618306Fe {
    public static final boolean LIZJ(C1567205y7 c1567205y7) {
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        return DataCenterExtensionsKt.isAnchor(c1567205y7.getDataCenter(), false);
    }

    public static final boolean LJII(C1567205y7 c1567205y7) {
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        return !LJIIJ(c1567205y7);
    }

    public static final boolean LIZLLL(C1567205y7 c1567205y7) {
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        Room roomLJIJ = LJIJ(c1567205y7);
        if (roomLJIJ == null || (roomSpecificSceneTypeInfo = roomLJIJ.sceneTypeInfo) == null || !roomSpecificSceneTypeInfo.isCommentaryRoom()) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(C1567205y7 c1567205y7) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        DataCenter dataCenter = c1567205y7.getDataCenter();
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_longer_video_within_live_type", (String) Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJFF(C1567205y7 c1567205y7) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        DataCenter dataCenter = c1567205y7.getDataCenter();
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_enter_from_preview_live_mix", (String) Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJIIIZ(C1567205y7 c1567205y7) {
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        if (!C1619206Fn.LIZIZ(c1567205y7) && !LJIIL(c1567205y7)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJ(C1567205y7 c1567205y7) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        DataCenter dataCenter = c1567205y7.getDataCenter();
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public static final boolean LJIILIIL(C1567205y7 c1567205y7) {
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, c1567205y7.getDataCenter(), 0L, 2);
        if (roomContextLIZLLL != null && roomContextLIZLLL.Tn1()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILL(C1567205y7 c1567205y7) {
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, c1567205y7.getDataCenter(), 0L, 2);
        if (roomContextLIZLLL != null && roomContextLIZLLL.LLJJIJIIJIL()) {
            return true;
        }
        return false;
    }

    public static final LiveMode LJIILLIIL(C1567205y7 c1567205y7) {
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        DataCenter dataCenter = c1567205y7.getDataCenter();
        if (dataCenter == null) {
            return null;
        }
        return (LiveMode) dataCenter.get("data_live_mode", (String) null);
    }

    public static final Room LJIJ(C1567205y7 c1567205y7) {
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        DataCenter dataCenter = c1567205y7.getDataCenter();
        if (dataCenter == null) {
            return null;
        }
        return (Room) dataCenter.get("data_room", (String) null);
    }

    public static final boolean LJIIIIZZ(C1567205y7 c1567205y7) {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJn1;
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        if (!LJII(c1567205y7) || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, c1567205y7.getDataCenter(), 0L, 2)) == null || (interfaceC1162204ZtJn1 = roomContextLIZLLL.Jn1()) == null || !interfaceC1162204ZtJn1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJJI(C1567205y7 c1567205y7) {
        Room roomPn1;
        EpisodeExtraInfo episodeExtraInfo;
        EpisodeMod episodeMod;
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, c1567205y7.getDataCenter(), 0L, 2);
        if (roomContextLIZLLL != null && (roomPn1 = roomContextLIZLLL.pn1()) != null && (episodeExtraInfo = roomPn1.episodeExtra) != null && (episodeMod = episodeExtraInfo.mod) != null && episodeMod.episodeStage == 2) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIL(C1567205y7 c1567205y7) {
        Room roomPn1;
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, c1567205y7.getDataCenter(), 0L, 2);
        if (roomContextLIZLLL != null && (roomPn1 = roomContextLIZLLL.pn1()) != null) {
            return roomPn1.isMergeVSRoom();
        }
        return false;
    }

    public static final int LJIIZILJ(C1567205y7 c1567205y7) {
        InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epCl1;
        IDynamicStrategyContext value;
        PropertyOwner<C1594080rTX> propertyOwnerZK0;
        C1594080rTX c1594080rTX;
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, c1567205y7.getDataCenter(), 0L, 2);
        if (roomContextLIZLLL == null || (interfaceC1702406epCl1 = roomContextLIZLLL.Cl1()) == null || (value = interfaceC1702406epCl1.getValue()) == null || (propertyOwnerZK0 = value.ZK0("live_component_strategy")) == null || (c1594080rTX = propertyOwnerZK0.c) == null) {
            return 0;
        }
        return c1594080rTX.LIZIZ(0);
    }

    public static final boolean LIZ(C1567205y7 c1567205y7) {
        int iIntValue;
        EpisodeExtraInfo episodeExtraInfo;
        VSConfigDrawer vSConfigDrawer;
        MatchDrawer matchDrawer;
        Integer displayMode;
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        if (!LJIILIIL(c1567205y7)) {
            return false;
        }
        Integer[] numArr = {3, 2};
        Room roomLJIJ = LJIJ(c1567205y7);
        if (roomLJIJ != null && (episodeExtraInfo = roomLJIJ.episodeExtra) != null && (vSConfigDrawer = episodeExtraInfo.vsConfigDrawer) != null && (matchDrawer = vSConfigDrawer.drawer) != null && (displayMode = matchDrawer.getDisplayMode()) != null) {
            iIntValue = displayMode.intValue();
        } else {
            iIntValue = 0;
        }
        if (!ArraysKt___ArraysKt.contains(numArr, Integer.valueOf(iIntValue)) || !VS_ROOM_DRAWER_CONFIG.INSTANCE.getValue().getEnableLandscapeEntrance()) {
            return false;
        }
        return true;
    }

    public static final boolean LJI(C1567205y7 c1567205y7) {
        Room value;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, c1567205y7.getDataCenter(), 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (value != null) {
            StreamUrl streamUrl = value.getStreamUrl();
            if (streamUrl != null && streamUrl.streamOrientation == 2) {
                return true;
            }
            StreamUrlExtra streamUrlExtraSafely = value.getStreamUrlExtraSafely();
            if (streamUrlExtraSafely.getWidth() > streamUrlExtraSafely.getHeight()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean LJIILJJIL(C1567205y7 c1567205y7) {
        int iIntValue;
        EpisodeExtraInfo episodeExtraInfo;
        VSConfigDrawer vSConfigDrawer;
        MatchDrawer matchDrawer;
        Integer displayMode;
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        Integer[] numArr = {3, 1};
        Room roomLJIJ = LJIJ(c1567205y7);
        if (roomLJIJ != null && (episodeExtraInfo = roomLJIJ.episodeExtra) != null && (vSConfigDrawer = episodeExtraInfo.vsConfigDrawer) != null && (matchDrawer = vSConfigDrawer.drawer) != null && (displayMode = matchDrawer.getDisplayMode()) != null) {
            iIntValue = displayMode.intValue();
        } else {
            iIntValue = 0;
        }
        if (!ArraysKt___ArraysKt.contains(numArr, Integer.valueOf(iIntValue)) || !VS_ROOM_DRAWER_CONFIG.INSTANCE.getValue().getEnablePortraitEntrance()) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(C1567205y7 c1567205y7, ElementType elementType, boolean z) {
        Intrinsics.checkNotNullParameter(c1567205y7, "<this>");
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        try {
            DataCenter dataCenter = c1567205y7.getDataCenter();
            DataCenter dataCenter2 = null;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_component_show_state", new C1618406Ff("state_init", elementType.getTag(), (Element<?>) null, z));
                dataCenter2 = dataCenter;
            }
            Result.m1866constructorimpl(dataCenter2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.w.lay1.liv743", "inssta1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
