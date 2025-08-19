package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GAT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GAT {
    public static long LIZ = -1;
    public static final /* synthetic */ int LIZIZ = 0;

    public static boolean LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        if (LIZ == -1) {
            LIZ = keva.getLong("commerce_key_send_time", 0L);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - LIZ;
        Object objValueOf = Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        try {
            Object obj = ExperimentEntityUtiilKt.setting("commerce_llm_shopping_ai_session_expire_time", Long.class, objValueOf, Setting.INSTANCE.isSticky());
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            objValueOf = obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.uti.tim35", "get28llsho15ses1exp23tim5", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (jElapsedRealtime <= ((Number) objValueOf).longValue()) {
            return true;
        }
        return false;
    }
}
