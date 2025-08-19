package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.abtest.ClientABTestKey;
import com.bytedance.android.gamecp.host_api.service.IHostLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Type;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11sY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19680711sY {
    @JvmStatic
    public static String LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return HostProxy.getHostService().getHostContext().LJJLIIJ(key);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.liv272", "getVid", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1EWE.LIZLLL("LiveClientABUtils", "getVid", thM1869exceptionOrNullimpl);
                return null;
            }
            return null;
        }
    }

    @JvmStatic
    public static Object LIZ(ClientABTestKey key, boolean z) {
        Object objLJJLIIIJJIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            IHostLiveService liveService = HostProxy.getHostService().getLiveService();
            String key2 = key.LIZ;
            Intrinsics.checkNotNullExpressionValue(key2, "key");
            Type type = key.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(type, "type");
            objLJJLIIIJJIZ = liveService.getLiveSettingValue(key2, type, null, null, Boolean.FALSE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.liv272", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            objLJJLIIIJJIZ = null;
        }
        if (objLJJLIIIJJIZ == null) {
            try {
                objLJJLIIIJJIZ = HostProxy.getHostService().getHostContext().LJJLIIIJJIZ(key, z);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.g.com.ut.liv272", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                C1EWE.LIZLLL("LiveClientABUtils", null, th2);
            }
        }
        if (objLJJLIIIJJIZ == null) {
            return key.LIZJ;
        }
        return objLJJLIIIJJIZ;
    }
}
