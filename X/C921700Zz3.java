package X;

import com.bytedance.android.livesdk.api.ILoggerDepend;
import com.bytedance.android.livesdk.api.LoggerDependHolder;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Zz3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921700Zz3 extends AbstractC1816306xC<C1777606qx> {
    public static void LJFF(Map<String, String> map) {
        String strIsDeviceTypePad;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C1777606qx.class);
        if (filter instanceof C921700Zz3) {
            filter.getClass();
            ILoggerDepend loggerDepend = LoggerDependHolder.getLoggerDepend();
            String str = "0";
            if (loggerDepend == null) {
                strIsDeviceTypePad = "0";
            } else {
                strIsDeviceTypePad = loggerDepend.isDeviceTypePad();
            }
            HashMap map2 = (HashMap) map;
            map2.put("is_pad", strIsDeviceTypePad);
            ILoggerDepend loggerDepend2 = LoggerDependHolder.getLoggerDepend();
            if (loggerDepend2 != null && loggerDepend2.isUIPhysicalLandscapeInResConfiguration()) {
                str = ProfileManager.VERSION;
            }
            map2.put("liveroom_orientation", str);
        }
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map<String, String> map) {
        String str;
        super.filter(map);
        ILoggerDepend loggerDepend = LoggerDependHolder.getLoggerDepend();
        String strIsDeviceTypePad = "0";
        if (loggerDepend == null || !loggerDepend.isUIPhysicalLandscapeInResConfiguration()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("liveroom_orientation", str);
        ILoggerDepend loggerDepend2 = LoggerDependHolder.getLoggerDepend();
        if (loggerDepend2 != null) {
            strIsDeviceTypePad = loggerDepend2.isDeviceTypePad();
        }
        map.put("is_pad", strIsDeviceTypePad);
    }
}
