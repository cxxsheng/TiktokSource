package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* renamed from: X.0DYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345280DYt {
    public static final /* synthetic */ int LIZ = 0;

    public static C345310DYw LIZ() {
        Object objFromJson = null;
        try {
            String shoppingDescString = C346720Dbn.LIZIZ.getShoppingDescString();
            if (shoppingDescString != null && shoppingDescString.length() > 0) {
                objFromJson = new Gson().fromJson(shoppingDescString, C345310DYw.class);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.set.v2.com133", "gsho9des1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C345310DYw) objFromJson;
    }
}
