package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.utils.StreamUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0WAT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WAT {
    @JvmStatic
    public static final String LIZ(C0WAR c0war) {
        Object objLIZIZ;
        InputStream data;
        if (c0war == null) {
            objLIZIZ = null;
        } else {
            try {
                objLIZIZ = c0war.LIZIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.ut.ResourceUtils", "reaasstr", "java/lang/Throwable", ProfileManager.VERSION);
                objLIZIZ = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objLIZIZ);
            }
        }
        Result.m1866constructorimpl(objLIZIZ);
        if (Result.m1872isFailureimpl(objLIZIZ)) {
            objLIZIZ = null;
        }
        String str = (String) objLIZIZ;
        if (c0war == null || (data = c0war.getData()) == null) {
            return null;
        }
        return StreamUtils.readAndClose(data, str);
    }
}
