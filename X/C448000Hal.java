package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Hal, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C448000Hal implements InterfaceC448890HcC {
    public final Map<String, String> LIZ() {
        boolean zIsPad;
        String str;
        IPadCommonService iPadCommonServiceLIZJ;
        try {
            iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.int1.PushInitializerHelper$1", "gexcomp", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (iPadCommonServiceLIZJ != null) {
            zIsPad = iPadCommonServiceLIZJ.isPad();
        } else {
            zIsPad = false;
        }
        HashMap map = new HashMap();
        if (zIsPad) {
            str = "pad";
        } else {
            str = "phone";
        }
        map.put("platform", str);
        return map;
    }
}
