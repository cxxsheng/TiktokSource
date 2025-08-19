package X;

import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0K4F, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K4F {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(Object obj) {
        try {
            return GsonUtil.LJIIJJI(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.gso3", "tjstrornu", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            IMLog.LIZJ(message);
            return null;
        }
    }

    public static Map LIZ(String str) {
        if (str == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        try {
            return BtmExtKt.toMap(new JSONObject(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.gso3", "jstrtma", "java/lang/Exception", ProfileManager.VERSION);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public static Object LIZIZ(Class clazz, String str) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            return GsonUtil.LJ(clazz, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.gso3", "paornu", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            IMLog.LIZJ(message);
            return null;
        }
    }
}
