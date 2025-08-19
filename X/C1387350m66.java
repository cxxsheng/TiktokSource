package X;

import O.O;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.net.URI;

/* renamed from: X.0m66, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387350m66 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new URI(str).getHost();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uti.MusicUtil", "getMusicHostname", "java/lang/Exception", ProfileManager.VERSION);
                IMusicExternalServiceKt.LIZ().LJIIJ().LIZLLL(O.C("music url illegal", Log.getStackTraceString(e)));
                return null;
            }
        }
        return null;
    }
}
