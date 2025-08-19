package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0I55, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0I55 implements C0I5F {
    public final /* synthetic */ C0I54 LIZ;

    public C0I55(C0I54 c0i54) {
        this.LIZ = c0i54;
    }

    public final void LIZIZ(C464880I4t c464880I4t) {
        C0I5G.LIZ().LIZIZ.LIZIZ = true;
        C0I5G.LIZ().LIZIZ.LIZLLL = System.currentTimeMillis();
        C0I5G.LIZ().LIZIZ.LIZLLL();
        C0HQY.LIZLLL("[init] ", "settings# onSuccess, and dispatch~~~");
        this.LIZ.LIZJ(c464880I4t, null);
    }

    public final void LIZ(Exception exc) {
        C0I57 c0i57 = this.LIZ.d;
        String string = "";
        c0i57.LIZ.readLock().lock();
        try {
            try {
                string = c0i57.LIZIZ.getString("kite_settings", "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.kite_device.ca.cac15", "gdis3ca", "java/lang/Exception", ProfileManager.VERSION);
                C0HQY.LIZJ("[cache] ", e);
            }
            try {
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.kite_device.co.DispatcherService$2", "ofai", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (TextUtils.isEmpty(string)) {
                C0HQY.LIZIZ("[init] ", "settings请求/解析失败，直接关闭整个逻辑");
                return;
            }
            C0HQY.LJFF("[init] ", O.C("settings请求/解析失败，使用SP兜底逻辑: ", string, "\n失败原因: ", exc.getMessage()));
            this.LIZ.c.LIZ(new JSONObject(string));
            C0HQY.LIZLLL("[init] ", "settings# onFailed, and dispatch~~~");
            C0I54 c0i54 = this.LIZ;
            c0i54.LIZJ(c0i54.a.LIZ(), null);
            C0I5G.LIZ().LIZIZ.LIZIZ = false;
            C0I5G.LIZ().LIZIZ.LJ = exc;
            C0I5G.LIZ().LIZIZ.LIZLLL = System.currentTimeMillis();
            C0I5G.LIZ().LIZIZ.LIZLLL();
        } finally {
            c0i57.LIZ.readLock().unlock();
        }
    }
}
