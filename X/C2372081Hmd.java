package X;

import android.ss.com.vboost.CapabilityType;
import android.ss.com.vboost.CustomRequest;
import android.ss.com.vboost.FrequencyLevel;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.JatoListener;
import com.bytedance.common.jato.memory.gcblocker.GcBlocker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallGCHeapLimitExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.1Hmd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372081Hmd {
    public static long LIZ;
    public static long LIZIZ;
    public static final /* synthetic */ int LIZJ = 0;

    public static void LIZIZ() {
        final float fFloatValue = ((Number) MallGCHeapLimitExperiment.LIZ.getValue()).floatValue();
        if (fFloatValue > 0.0f) {
            long j = LIZ;
            if (j >= 0) {
                long j2 = LIZIZ;
                if (j2 >= 0) {
                    if (j2 > 0) {
                        if (j2 > j) {
                            GcBlocker.setHeapSizeLimit(j2);
                            return;
                        }
                        return;
                    }
                    ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0OAt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            long jLongValue;
                            float f = fFloatValue;
                            try {
                                Field declaredField = GcBlocker.class.getDeclaredField("HEAP_SIZE_LIMIT");
                                declaredField.setAccessible(true);
                                Long l = null;
                                Object obj = declaredField.get(null);
                                if (obj instanceof Long) {
                                    l = (Long) obj;
                                }
                                if (l == null) {
                                    jLongValue = -1;
                                } else {
                                    jLongValue = l.longValue();
                                }
                                C2372081Hmd.LIZ = jLongValue;
                                if (l != null && l.longValue() > 0) {
                                    long jMaxMemory = (long) (Runtime.getRuntime().maxMemory() * f);
                                    C2372081Hmd.LIZIZ = jMaxMemory;
                                    if (jMaxMemory > l.longValue()) {
                                        GcBlocker.setHeapSizeLimit(jMaxMemory);
                                    }
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.turbo.TurboUtils$changeGcLimit$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    });
                }
            }
        }
    }

    public static void LIZJ() {
        if (((Number) MallGCHeapLimitExperiment.LIZ.getValue()).floatValue() > 0.0f) {
            long j = LIZ;
            if (j >= 0 && LIZIZ >= 0 && j > 0) {
                GcBlocker.setHeapSizeLimit(j);
            }
        }
    }

    public static void LIZLLL(long j) {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.GPU_FREQ_MIN, FrequencyLevel.LEVEL_9, j));
    }

    public static void LIZ(long j, JatoListener jatoListener) {
        if (!Jato.isInited() || jatoListener != null) {
            Jato.init(C1891780zDh.LIZ(), false, jatoListener, ThreadPoolHelper.getIOExecutor());
        }
        Jato.requestBlockGc(j);
    }
}
