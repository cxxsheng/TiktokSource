package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import java.util.HashMap;

/* renamed from: X.16eP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20867016eP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.onModuleStop("revlink_gift_show");
            iPerformanceManager.monitorPerformance("revlink_gift_hide");
            iPerformanceManager.onModuleStart("revlink_gift_hide", LIZ());
        }
    }

    public static void LIZJ() {
        IPerformanceManager iPerformanceManager;
        C21000716zy c21000716zy = C21000716zy.LIZ;
        c21000716zy.getClass();
        if (((Boolean) C21000716zy.LJJIII.getValue(c21000716zy, C21000716zy.LIZIZ[25])).booleanValue() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
            iPerformanceManager.monitorPerformance("revlink_invite_panel_open");
            iPerformanceManager.onModuleStart("revlink_invite_panel", LIZ());
        }
    }

    public static HashMap LIZ() {
        String strLIZJ;
        String strLIZIZ;
        String strLIZ;
        String strLIZJ2;
        HashMap map = new HashMap();
        String strLJIIZILJ = "";
        if (C20982016wx.LIZLLL()) {
            C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI == null) {
                strLIZJ2 = "";
            } else {
                strLIZJ2 = c20900016jjLJJJJZI.LIZJ();
            }
            map.put("connection_type", strLIZJ2);
        } else {
            C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI2 == null) {
                strLIZJ = "";
            } else {
                strLIZJ = c20900016jjLJJJJZI2.LIZJ();
            }
            map.put("connection_type", strLIZJ);
            C20900016jj c20900016jjLJJJJZI3 = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI3 == null) {
                strLIZIZ = "";
            } else {
                strLIZIZ = c20900016jjLJJJJZI3.LIZIZ();
            }
            map.put("connection_sub_type", strLIZIZ);
        }
        C20900016jj c20900016jjLJJJJZI4 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI4 == null || (strLIZ = c20900016jjLJJJJZI4.LIZ()) == null) {
            strLIZ = "";
        }
        map.put("anchor_connect_status", strLIZ);
        C20900016jj c20900016jjLJJJJZI5 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI5 != null) {
            strLJIIZILJ = c20900016jjLJJJJZI5.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ);
        return map;
    }
}
