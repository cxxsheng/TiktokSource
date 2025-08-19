package X;

import com.bytedance.applog.monitor.exception.ExceptionLevel;
import com.bytedance.applog.monitor.exception.ExceptionScene;
import com.bytedance.applog.monitor.exception.ExceptionType;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: X.14wX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20469814wX {
    public static final C20469814wX LIZJ = new C20469814wX();
    public boolean LIZ;
    public InterfaceC540501wu LIZIZ;

    public final void LIZ(String str) {
        if (!this.LIZ) {
            return;
        }
        LIZJ(ExceptionScene.DataCollection, ExceptionType.CacheOverflow, ExceptionLevel.Fatal, str, null);
    }

    public final void LIZLLL(ExceptionScene exceptionScene) {
        if (!this.LIZ) {
            return;
        }
        LIZJ(exceptionScene, ExceptionType.InterruptionInvalidDid, ExceptionLevel.Notice, "report interrupted due to invalid did.", null);
    }

    public final void LJI(ExceptionScene exceptionScene) {
        if (!this.LIZ) {
            return;
        }
        LIZJ(exceptionScene, ExceptionType.InterruptionTouristMode, ExceptionLevel.Notice, "report interrupted due to tourist mode.", null);
    }

    public final void LIZIZ(ExceptionType exceptionType, String str) {
        if (!this.LIZ) {
            return;
        }
        LIZJ(ExceptionScene.DataCollection, exceptionType, ExceptionLevel.Notice, str, null);
    }

    public final void LJFF(StageEventType stageEventType, JSONArray jSONArray, long j) {
        if (!this.LIZ) {
            return;
        }
        HashMap map = new HashMap();
        map.put("events", jSONArray);
        ExceptionScene exceptionScene = ExceptionScene.DataPackaging;
        ExceptionType exceptionType = ExceptionType.OutOfDataBoundary;
        ExceptionLevel exceptionLevel = ExceptionLevel.Fatal;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stageEventType);
        sb.append(" out of data boundary, pack limit length: ");
        sb.append(j);
        LIZJ(exceptionScene, exceptionType, exceptionLevel, StringBuilderCache.release(sb), map);
    }

    public final void LJ(long j, StageEventType stageEventType, String str, String str2) {
        if (!this.LIZ) {
            return;
        }
        HashMap map = new HashMap();
        map.put("tag", str);
        map.put("params", str2);
        ExceptionScene exceptionScene = ExceptionScene.DataCollection;
        ExceptionType exceptionType = ExceptionType.OutOfDataBoundary;
        ExceptionLevel exceptionLevel = ExceptionLevel.Fatal;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stageEventType);
        sb.append(" out of data boundary, event limit length: ");
        sb.append(j);
        LIZJ(exceptionScene, exceptionType, exceptionLevel, StringBuilderCache.release(sb), map);
    }

    public final void LIZJ(ExceptionScene exceptionScene, ExceptionType exceptionType, ExceptionLevel exceptionLevel, String str, Map<String, ?> map) {
        InterfaceC540501wu interfaceC540501wu;
        if (this.LIZ && (interfaceC540501wu = this.LIZIZ) != null) {
            try {
                interfaceC540501wu.LIZ(exceptionScene, exceptionType, str, map);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.mon.exc8.AppLogExceptionManager", "dispatchException", "java/lang/Throwable", ProfileManager.VERSION);
                C21668519kO.LJIJJ().LJIILL("AppLogExceptionHandler onException failed, ", th, new Object[0]);
            }
        }
    }
}
