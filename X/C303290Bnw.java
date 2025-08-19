package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bnw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303290Bnw {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        try {
            Iterator it = ((HashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                it.next();
            }
            Npth.addTags(map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.npt", "addTags", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveNpthHelper", O.C("add tags error: ", e.getMessage()));
        }
    }
}
