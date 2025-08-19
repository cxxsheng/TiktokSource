package com.bytedance.android.live.core.utils;

import X.C21248617yr;
import X.InterfaceC1593910rTG;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DataCenterMiddlewareExKt {
    public static final IRoom LIZ = (IRoom) ((FlexModel) C21248617yr.LIZLLL(IRoom.class));

    public static final IRoom getEMPTY_IROOM() {
        return LIZ;
    }

    public static final IRoom safeRoom(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        return (IRoom) dataCenter.get("data_room", (String) null);
    }

    public static final boolean LIZJ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        InterfaceC1593910rTG interfaceC1593910rTG = (InterfaceC1593910rTG) dataCenter.get("data_room", (String) null);
        if (interfaceC1593910rTG != null) {
            return interfaceC1593910rTG.isMediaRoom();
        }
        return false;
    }

    public static final LiveMode getMiddlewareLiveMode(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Object obj = dataCenter.get("data_live_mode", (String) LiveMode.UNDEFINED);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (LiveMode) obj;
    }

    public static final boolean isInPreview(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Object obj = dataCenter.get("data_current_is_preview", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Boolean) obj).booleanValue();
    }

    public static final boolean isMiddlewareMergeVSRoom(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        InterfaceC1593910rTG interfaceC1593910rTG = (InterfaceC1593910rTG) dataCenter.get("data_room", (String) null);
        if (interfaceC1593910rTG != null) {
            return interfaceC1593910rTG.isMergeVSRoom();
        }
        return false;
    }

    public static final IRoom middlewareRoom(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Object obj = dataCenter.get("data_room", (String) LIZ);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (IRoom) obj;
    }

    public static final boolean LIZ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        if (!zBooleanValue || obj2 != LiveMode.MEDIA) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        if (!zBooleanValue || obj2 != LiveMode.SCREEN_RECORD) {
            return false;
        }
        return true;
    }

    public static final boolean isMiddlewareBroadcastAudio(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        if (!zBooleanValue || obj2 != LiveMode.AUDIO) {
            return false;
        }
        return true;
    }

    public static final boolean isMiddlewareBroadcastVideo(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        LiveMode liveMode = LiveMode.VIDEO;
        Object obj2 = dataCenter.get("data_live_mode", (String) liveMode);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        if (!zBooleanValue || obj2 != liveMode) {
            return false;
        }
        return true;
    }

    public static final DataCenterCommonFields middlewareCommon(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        IRoom iRoom = (IRoom) dataCenter.get("data_room");
        Object obj = dataCenter.get("data_is_portrait");
        if (obj == null) {
            obj = Boolean.TRUE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = dataCenter.get("data_is_anchor");
        if (obj2 == null) {
            obj2 = Boolean.FALSE;
        }
        return new DataCenterCommonFields(iRoom, zBooleanValue, ((Boolean) obj2).booleanValue());
    }

    public static final boolean isMiddlewareAnchor(DataCenter dataCenter, boolean z) {
        Boolean bool;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.valueOf(z))) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean isMiddlewarePortrait(DataCenter dataCenter, boolean z) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Object obj = dataCenter.get("data_is_portrait", (String) Boolean.valueOf(z));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Boolean) obj).booleanValue();
    }
}
