package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* renamed from: X.18QQ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18QQ {
    public static volatile Gson LIZ;
    public static volatile Gson LIZIZ;

    public static Gson LIZ(Gson gson) {
        System.currentTimeMillis();
        int i = C18QR.LIZ;
        if (i == 1 || i == 100) {
            if (LIZ == null) {
                synchronized (C18QQ.class) {
                    if (LIZ == null) {
                        try {
                            gson = gson.newBuilder().create();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.gso7", "optgs", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        LIZ = gson;
                    }
                }
            }
            return LIZ;
        }
        return gson;
    }
}
