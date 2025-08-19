package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.TrueViewPlayRecorder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.12YT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12YT {
    public static final List<C12YU> LIZ = new ArrayList();

    public static void LIZ(String str, String str2, String str3, String str4, long j, JSONObject jSONObject) {
        synchronized (C12YT.class) {
            List<C12YU> list = LIZ;
            if (list != null && !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    C12YU c12yu = (C12YU) it.next();
                    if (c12yu != null) {
                        try {
                            c12yu.LIZ();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.log.com120", "hint16", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                }
            }
        }
        if (TextUtils.equals("click", str2) || TextUtils.equals("realtime_click", str2)) {
            C21400218iD.LJIIIZ();
            TrueViewPlayRecorder.LIZ.LJII(str3);
        }
        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ(str, str2, str3, null, Long.toString(j), str4);
        c19818112ZcLIZ.LJIIJ(jSONObject);
        c19818112ZcLIZ.LJIIIZ();
    }
}
