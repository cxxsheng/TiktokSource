package X;

import android.text.TextUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.16eI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20866316eI {
    @JvmStatic
    public static void LIZ(String str, boolean z, boolean z2) {
        Object obj;
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> onlineUserList;
        String string;
        HashMap map = new HashMap();
        map.put("mode", str);
        String str2 = ProfileManager.VERSION;
        String str3 = "0";
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("stream_mix_on_client", obj);
        if (!z && !((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).Cc1()) {
            str2 = "0";
        }
        map.put("is_in", str2);
        if (TextUtils.equals(str, "multi_linker")) {
            InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null && (onlineUserList = linkUserCenter.getOnlineUserList()) != null && (string = Integer.valueOf(onlineUserList.size()).toString()) != null) {
                str3 = string;
            }
            map.put("linkers_count", str3);
        }
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.monitorPerformance("link_mic");
            HashMap mapLIZ = C20867016eP.LIZ();
            mapLIZ.putAll(map);
            iPerformanceManager.onModuleStart("link_mic", mapLIZ);
        }
    }
}
