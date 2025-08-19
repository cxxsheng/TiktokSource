package X;

import com.bytedance.timon.ext.alog.AlogLoggerImpl;
import com.bytedance.timon.ext.keva.KevaStoreImpl;
import com.bytedance.timon.foundation.impl.LocalTimonLogger;
import com.bytedance.timon.foundation.interfaces.IAppLog;
import com.bytedance.timon.foundation.interfaces.IEventMonitor;
import com.bytedance.timon.foundation.interfaces.IExceptionMonitor;
import com.bytedance.timon.foundation.interfaces.ILogger;
import com.bytedance.timon.foundation.interfaces.IStore;
import com.bytedance.timon.foundation.interfaces.ITimonLogger;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iM4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243490iM4 {
    public static ILogger LIZ;
    public static IStore LIZIZ;
    public static IAppLog LIZJ;
    public static IEventMonitor LIZLLL;
    public static IExceptionMonitor LJ;
    public static ITimonLogger LJFF = new LocalTimonLogger();

    public static IAppLog LIZ() {
        IAppLog iAppLog = LIZJ;
        if (iAppLog != null) {
            return iAppLog;
        }
        Object service = ServiceManager.get().getService(IAppLog.class);
        IAppLog iAppLog2 = (IAppLog) service;
        LIZJ = iAppLog2;
        Intrinsics.checkExpressionValueIsNotNull(service, "ServiceManager.get().get…ava).also { appLog = it }");
        return iAppLog2;
    }

    public static IExceptionMonitor LIZIZ() {
        IExceptionMonitor iExceptionMonitor = LJ;
        if (iExceptionMonitor != null) {
            return iExceptionMonitor;
        }
        Object service = ServiceManager.get().getService(IExceptionMonitor.class);
        IExceptionMonitor iExceptionMonitor2 = (IExceptionMonitor) service;
        LJ = iExceptionMonitor2;
        Intrinsics.checkExpressionValueIsNotNull(service, "ServiceManager.get().get…{ exceptionMonitor = it }");
        return iExceptionMonitor2;
    }

    public static IStore LIZJ() {
        IStore iStoreLIZIZ;
        IStore iStore = LIZIZ;
        if (iStore != null) {
            return iStore;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IStore.class, false);
        if (serviceFromMap != null) {
            iStoreLIZIZ = (IStore) serviceFromMap;
        } else {
            iStoreLIZIZ = KevaStoreImpl.LIZIZ();
        }
        LIZIZ = iStoreLIZIZ;
        Intrinsics.checkExpressionValueIsNotNull(iStoreLIZIZ, "ServiceManager.get().get…java).also { store = it }");
        return iStoreLIZIZ;
    }

    public static ILogger LIZLLL() {
        ILogger iLoggerLIZLLL;
        ILogger iLogger = LIZ;
        if (iLogger != null) {
            return iLogger;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILogger.class, false);
        if (serviceFromMap != null) {
            iLoggerLIZLLL = (ILogger) serviceFromMap;
        } else {
            iLoggerLIZLLL = AlogLoggerImpl.LIZLLL();
        }
        LIZ = iLoggerLIZLLL;
        Intrinsics.checkExpressionValueIsNotNull(iLoggerLIZLLL, "ServiceManager.get().get…ava).also { logger = it }");
        return iLoggerLIZLLL;
    }
}
