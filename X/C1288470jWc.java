package X;

import android.content.Context;
import android.util.Printer;
import androidx.core.util.Pools;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0jWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288470jWc {
    public final void LIZ() throws NoSuchFieldException, SecurityException {
        IHostContextDepend iHostContextDepend;
        Context applicationContext;
        JSONObject jSONObject;
        Printer printer;
        int i = Keva.getRepo("ab_repo_cold_boot").getInt("key_main_thread_looper_printer", 0);
        if ((i != 0 && i != 4) || (iHostContextDepend = C1544500qBZ.LIZLLL) == null || (applicationContext = iHostContextDepend.getApplicationContext()) == null) {
            return;
        }
        try {
            jSONObject = FastJSONObject.LIZIZ(C3274018r.LIZ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.adl13", "in", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        if (!jSONObject.optBoolean("enable")) {
            return;
        }
        C1288540jWj c1288540jWj = C1288530jWi.LIZIZ;
        if (C1288500jWf.LIZ) {
            return;
        }
        C1288500jWf.LIZ = true;
        Intrinsics.checkExpressionValueIsNotNull(applicationContext.getApplicationContext(), "context.applicationContext");
        int i2 = C1288490jWe.LIZ;
        int iOptInt = jSONObject.optInt("duplicate_check_threshold", 0);
        C1288490jWe.LIZ = iOptInt;
        if (iOptInt > 0) {
            C1288490jWe.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            C1288480jWd c1288480jWd = new Printer() { // from class: X.0jWd
                @Override // android.util.Printer
                public final void println(String str) {
                    boolean z;
                    int i3 = C1288490jWe.LIZ;
                    if (C1288490jWe.LJFF.nextInt(100) < C1288490jWe.LIZ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1288490jWe.LJ = z;
                    if (z && str != null && str.charAt(0) == '>') {
                        Pools.Pool pool = C1288490jWe.LIZLLL;
                        Iterator it = ((HashSet) C1288490jWe.LIZJ).iterator();
                        while (it.hasNext()) {
                            try {
                                pool.release(it.next());
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.ad.sec10.DuplicateEventChecker", "println", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        ((HashSet) C1288490jWe.LIZJ).clear();
                    }
                }
            };
            if (!C1288460jWb.LIZIZ) {
                C1288460jWb.LIZIZ = true;
                C1288460jWb.LIZ = new C1288450jWa();
                try {
                    Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Looper").getDeclaredField("mLogging");
                    declaredField.setAccessible(true);
                    printer = (Printer) declaredField.get(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.ad.sec10.LooperPrinterUtils", "gcupri6", "java/lang/Exception", ProfileManager.VERSION);
                    printer = null;
                }
                C1288460jWb.LIZJ = printer;
                if (C1288460jWb.LIZJ != null) {
                    ((ArrayList) C1288460jWb.LIZ.LIZ).add(C1288460jWb.LIZJ);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(C1288460jWb.LIZ);
            }
            if (C1288460jWb.LIZ != null && C1288460jWb.LIZ.LIZJ != null && !((ArrayList) C1288460jWb.LIZ.LIZJ).contains(c1288480jWd)) {
                ((ArrayList) C1288460jWb.LIZ.LIZJ).add(c1288480jWd);
                C1288460jWb.LIZ.LIZLLL = true;
            }
        }
        C1288500jWf.LIZIZ = new C1288510jWg(null, c1288540jWj, jSONObject.optJSONArray("duplicate_filter_list"), jSONObject.optJSONArray("validate_skip_list"));
    }
}
