package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qFD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1546760qFD {
    public final JSONObject LIZ = new JSONObject();

    public final boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZ.optLong(key) != 0) {
            return true;
        }
        return false;
    }

    public long LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        long jOptLong = this.LIZ.optLong(key);
        if (jOptLong == 0) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get null metric: ");
            sb.append(key);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.W, "Monitor-Timeline");
            return -1L;
        }
        return jOptLong;
    }

    public final void LIZJ(Long l, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZ.optLong(key) != 0) {
            if (!IConditionCallKt.enableALogMemoryLeakFix()) {
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("redundancy record: ");
                sb.append(key);
                sb.append(", ");
                sb.append(l);
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.W, "Monitor-Timeline");
                return;
            }
            return;
        }
        LIZLLL(l, key);
    }

    public final void LIZLLL(Long l, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        if (l == null) {
            BulletLogger.INSTANCE.printLog("record with null metric: " + key + ", " + l, LogLevel.W, "Monitor-Timeline");
            return;
        }
        try {
            this.LIZ.put(key, l.longValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.mon.ti.MetricMap", "recordWithOverride", "java/lang/Exception", ProfileManager.VERSION);
            BulletLogger.INSTANCE.printLog("record exception: key=" + key + ", msg=" + e.getMessage(), LogLevel.W, "Monitor-Timeline");
        }
    }
}
