package X;

import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.common.utility.UIUtils;

/* renamed from: X.0x82, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1811390x82 {
    public static final float LIZ;
    public static final float LIZIZ;
    public static final float LIZJ;

    public static float LIZ() {
        ServerRoom serverRoom;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (XrConfigFetchImpl.LJJJJI().LJJJ() || (xrRoomInfoLIZJ != null && (serverRoom = xrRoomInfoLIZJ.LIZJ) != null && serverRoom.getInitState() != null && xrRoomInfoLIZJ.LIZJ.getInitState().getEntrance_type() == 2)) {
            return LIZIZ;
        }
        return LIZ;
    }

    static {
        XQContext xQContext = XQContext.INSTANCE;
        LIZ = UIUtils.dip2Px(xQContext.getContextSecurity(), 50.0f) + UIUtils.getStatusBarHeight(xQContext.getContextSecurity());
        LIZIZ = UIUtils.dip2Px(xQContext.getContextSecurity(), 80.0f) + UIUtils.getStatusBarHeight(xQContext.getContextSecurity());
        UIUtils.dip2Px(xQContext.getContextSecurity(), 80.0f);
        UIUtils.getStatusBarHeight(xQContext.getContextSecurity());
        LIZJ = UIUtils.dip2Px(xQContext.getContextSecurity(), 20.0f) + UIUtils.getStatusBarHeight(xQContext.getContextSecurity());
    }
}
