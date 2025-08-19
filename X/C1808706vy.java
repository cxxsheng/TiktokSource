package X;

import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.common.utility.UIUtils;

/* renamed from: X.06vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1808706vy {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view) {
        if (view == null) {
            return;
        }
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(38);
        UIUtils.setLayoutParams(view, iLJIIJ, iLJIIJ);
    }

    public static boolean LIZIZ(Boolean bool) {
        boolean zBooleanValue;
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        if (bool != null || ((iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (bool = roomDataContext.isAnchor()) != null)) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return !zBooleanValue;
    }
}
