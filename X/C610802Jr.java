package X;

import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;

/* renamed from: X.02Jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C610802Jr {
    public static void LIZ(JsonObject jsonObject) {
        C02EJ.LIZ().LIZIZ(jsonObject);
        try {
            ABManager.getInstance().getABValueProvider().LJIIIIZZ("abmock_saved2", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.SaveABValue", "saveSuccessful", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(th);
        }
    }
}
