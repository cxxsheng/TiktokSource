package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSToolbarConfigData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06f3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1703806f3 {
    public static List<? extends VSToolbarConfigData> LIZ;
    public static IRoomAuthStatus LIZIZ;
    public static final Map<Integer, ToolbarButton> LIZJ = new HashMap();

    public static boolean LIZ(int i) {
        if (i != 1) {
            return i != 2 && i == 3;
        }
        return true;
    }

    public static void LIZIZ(List list, int i, ToolbarButton toolbarButton) {
        if (i != 1) {
            ((ArrayList) list).remove(toolbarButton);
        }
    }

    public static void LIZJ(List list, Boolean bool, ToolbarButton toolbarButton) {
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            ((ArrayList) list).remove(toolbarButton);
        }
    }

    public static List LIZLLL(DataCenter dataCenter, List input, int i, boolean z) {
        C078V c078vLIZJ;
        Intrinsics.checkNotNullParameter(input, "input");
        if (((ArrayList) input).isEmpty()) {
            return input;
        }
        ArrayList arrayList = new ArrayList(input);
        IRoomAuthStatus iRoomAuthStatus = LIZIZ;
        if (iRoomAuthStatus != null) {
            LIZIZ(arrayList, iRoomAuthStatus.getMultiplierPlayback(), ToolbarButton.VS_FAST_PLAY);
            LIZIZ(arrayList, iRoomAuthStatus.getDownloadVideo(), ToolbarButton.VS_CACHE);
            LIZIZ(arrayList, iRoomAuthStatus.getUgcVSReplayDelete(), ToolbarButton.VS_DELETE);
            LIZIZ(arrayList, iRoomAuthStatus.getUgcVsReplayVisibility(), ToolbarButton.VS_VISIBILITY_SETTING);
            LIZIZ(arrayList, iRoomAuthStatus.getCollect(), ToolbarButton.VS_COLLECT);
            LIZIZ(arrayList, iRoomAuthStatus.getTimedShutdown(), ToolbarButton.VS_SCHEDULE_CLOSE);
            LIZIZ(arrayList, iRoomAuthStatus.getDenounce(), ToolbarButton.REPORT);
            LIZIZ(arrayList, iRoomAuthStatus.getDislike(), ToolbarButton.VS_TEDIOUS);
            LIZIZ(arrayList, (int) iRoomAuthStatus.getRecordScreenLong(), ToolbarButton.RECORD_COMBINE);
            LIZJ(arrayList, Boolean.valueOf(iRoomAuthStatus.isEnableGift()), ToolbarButton.GIFT);
            LIZIZ(arrayList, iRoomAuthStatus.getShowShare(), ToolbarButton.VS_SHARE);
            LIZIZ(arrayList, iRoomAuthStatus.getShowShare(), ToolbarButton.VS_SHARE_UNFOLD);
            LIZIZ(arrayList, iRoomAuthStatus.getDenounce(), ToolbarButton.VS_REPORT);
            Boolean bool = Boolean.TRUE;
            LIZJ(arrayList, bool, ToolbarButton.VS_CAST_SCREEN);
            LIZJ(arrayList, bool, ToolbarButton.REPLAY_CAST_SCREEN);
            LIZJ(arrayList, Boolean.valueOf(iRoomAuthStatus.isEnableDanmaku()), ToolbarButton.VS_RECORD_PORTAIT_DAMAKU_ENABLE);
            LIZJ(arrayList, Boolean.valueOf(iRoomAuthStatus.isEnableDanmaku()), ToolbarButton.VS_BARRAGE_SETTING);
        }
        List<? extends VSToolbarConfigData> list = LIZ;
        if (list != null && !list.isEmpty()) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        return arrayList;
                    }
                    c078vLIZJ = C1673506aA.LIZLLL();
                } else {
                    c078vLIZJ = C1673506aA.LJFF();
                }
            } else {
                c078vLIZJ = C1673506aA.LIZJ();
            }
            Intrinsics.checkNotNull(c078vLIZJ);
            List<? extends VSToolbarConfigData> list2 = LIZ;
            if (list2 != null) {
                LJ(dataCenter, list2, c078vLIZJ, z, arrayList);
            }
            return arrayList;
        }
        return arrayList;
    }

    public static void LJ(DataCenter dataCenter, List list, C078V c078v, boolean z, List list2) {
        ToolbarButton toolbarButton;
        Episode episodeLIZ;
        IRoomAuthStatus roomAuthStatus;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            VSToolbarConfigData vSToolbarConfigData = (VSToolbarConfigData) list.get(i);
            if (vSToolbarConfigData.getToolbarType() == 1) {
                toolbarButton = ToolbarButton.VS_ACTIVITY_ONE;
            } else if (vSToolbarConfigData.getToolbarType() == 2) {
                toolbarButton = ToolbarButton.VS_ACTIVITY_TWO;
            } else if (vSToolbarConfigData.getToolbarType() == 3) {
                toolbarButton = ToolbarButton.VS_ACTIVITY_THREE;
            } else if (vSToolbarConfigData.getToolbarType() == 7 && !z) {
                toolbarButton = ToolbarButton.VS_LANDSCAPE_OPERATION;
            } else {
                toolbarButton = null;
            }
            if (vSToolbarConfigData.getToolbarType() == 7 && z) {
                vSToolbarConfigData.setDisplayType(0);
            }
            if (vSToolbarConfigData.getToolbarType() == 1 && (dataCenter == null || (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) == null || (roomAuthStatus = episodeLIZ.getRoomAuthStatus()) == null || !roomAuthStatus.enableOperateTopic())) {
                vSToolbarConfigData.setDisplayType(0);
            }
            if (vSToolbarConfigData.getToolbarType() == 8 || vSToolbarConfigData.getToolbarType() == 4) {
                vSToolbarConfigData.setDisplayType(0);
            }
            if (vSToolbarConfigData.getToolbarType() == 2) {
                if (vSToolbarConfigData.getDisplayType() != 3 && vSToolbarConfigData.getDisplayType() != 2) {
                    vSToolbarConfigData.setDisplayType(0);
                } else {
                    vSToolbarConfigData.setDisplayType(2);
                }
            }
            if (vSToolbarConfigData.getToolbarType() == 3) {
                if (vSToolbarConfigData.getDisplayType() != 3 && vSToolbarConfigData.getDisplayType() != 2) {
                    vSToolbarConfigData.setDisplayType(0);
                } else {
                    vSToolbarConfigData.setDisplayType(2);
                }
            }
            if (toolbarButton != null) {
                ((HashMap) LIZJ).put(Integer.valueOf(vSToolbarConfigData.getToolbarType()), toolbarButton);
                if (vSToolbarConfigData.getDisplayType() == 0) {
                    if (list2 != null) {
                        ((ArrayList) list2).remove(toolbarButton);
                    }
                    c078v.LJFF(null, toolbarButton);
                } else {
                    if (list2 != null) {
                        ((ArrayList) list2).remove(toolbarButton);
                    }
                    c078v.LJFF(null, toolbarButton);
                }
            }
        }
    }
}
