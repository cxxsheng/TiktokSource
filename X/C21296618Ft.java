package X;

import com.bytedance.android.livesdkapi.room.state.IRoomState;
import java.util.Map;

/* renamed from: X.18Ft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21296618Ft {
    public static final boolean LIZLLL(IRoomState iRoomState) {
        if (iRoomState == null) {
            return false;
        }
        return iRoomState.getExtra().getBoolean("EXTRA_BOOL_FROM_AD");
    }

    public static final String LIZ(IRoomState iRoomState) {
        Map<String, String> reportParams;
        if (iRoomState != null && (reportParams = iRoomState.getReportParams()) != null) {
            return reportParams.get("action_type");
        }
        return null;
    }

    public static final String LIZIZ(IRoomState iRoomState) {
        Map<String, String> reportParams;
        if (iRoomState != null && (reportParams = iRoomState.getReportParams()) != null) {
            return reportParams.get("enter_from_merge");
        }
        return null;
    }

    public static final String LIZJ(IRoomState iRoomState) {
        Map<String, String> reportParams;
        if (iRoomState != null && (reportParams = iRoomState.getReportParams()) != null) {
            return reportParams.get("enter_method");
        }
        return null;
    }

    public static final String LJ(IRoomState iRoomState) {
        Map<String, String> reportParams;
        if (iRoomState != null && (reportParams = iRoomState.getReportParams()) != null) {
            return reportParams.get("is_other_channel");
        }
        return null;
    }
}
