package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.CancelExamineStoreModel;

/* renamed from: X.0TqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763320TqB {
    public static final Keva LIZ;
    public static CancelExamineStoreModel LIZIZ;

    static {
        Object objFromJson;
        Keva repo = Keva.getRepo("TOOLS_PUBLISH_REPO_NAME");
        LIZ = repo;
        String string = repo.getString("CancelExamineStoreKey", "");
        Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
        if (string != null && string.length() != 0) {
            try {
                objFromJson = gson.fromJson(string, CancelExamineStoreModel.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pub12.pub13.can15", "res7", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            objFromJson = null;
        }
        LIZIZ = (CancelExamineStoreModel) objFromJson;
    }
}
