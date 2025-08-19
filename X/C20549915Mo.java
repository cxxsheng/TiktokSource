package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;

/* renamed from: X.15Mo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20549915Mo {
    public static C21550619Fl LIZ(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (C21550619Fl) GsonHelper.get().fromJson(str, new TypeToken<C21550619Fl>() { // from class: X.15Mp
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.mo.liv728", "con1fmsstr2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
