package Y;

import X.C1014560cOp;
import X.C1993907kk;
import X.C965320b7P;
import X.C970620bFx;
import X.C970630bFy;
import X.C970640bFz;
import android.app.Application;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.LogReaper;
import com.ss.android.common.applog.ValleyFillingFrequencyConfig;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;

/* loaded from: classes17.dex */
public class AObjectS31S0000000_23 implements Function0 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public AObjectS31S0000000_23(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS31S0000000_23 aObjectS31S0000000_23) {
        return new PthreadTimer("ValleyFillingFrequency");
    }

    public static final Object invoke$1(AObjectS31S0000000_23 aObjectS31S0000000_23) {
        return new TransmitTimerTask() { // from class: X.0cNY
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    LIZ();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public static void LIZ() {
                LogReaper logReaper;
                LogReaper logReaper2;
                Long lLIZ = C1013760cNX.LIZ();
                if (lLIZ == null) {
                    if (C1013760cNX.LIZLLL != null) {
                        AppLog appLog = AppLog.getInstance(ApplicationHolder.getApplication());
                        if (appLog != null && (logReaper2 = appLog.mLogReaper) != null) {
                            logReaper2.setBatchEventInterval(((Number) C1013760cNX.LIZJ.getValue()).longValue());
                        }
                        C1013760cNX.LIZLLL = null;
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(lLIZ, C1013760cNX.LIZLLL)) {
                    return;
                }
                AppLog appLog2 = AppLog.getInstance(ApplicationHolder.getApplication());
                if (appLog2 != null && (logReaper = appLog2.mLogReaper) != null) {
                    logReaper.setBatchEventInterval(lLIZ.longValue());
                }
                C1013760cNX.LIZLLL = lLIZ;
            }
        };
    }

    public static final Object invoke$10(AObjectS31S0000000_23 aObjectS31S0000000_23) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
    }

    public static final Object invoke$11(AObjectS31S0000000_23 aObjectS31S0000000_23) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
    }

    public static final Object invoke$7(AObjectS31S0000000_23 aObjectS31S0000000_23) {
        return SerialDescriptorsKt.buildClassSerialDescriptor("kotlinx.datetime.DayBased", new SerialDescriptor[0], new AObjectS117S0000000_23(2));
    }

    public static final Object invoke$8(AObjectS31S0000000_23 aObjectS31S0000000_23) {
        return SerialDescriptorsKt.buildClassSerialDescriptor("kotlinx.datetime.MonthBased", new SerialDescriptor[0], new AObjectS117S0000000_23(3));
    }

    public static final Object invoke$9(AObjectS31S0000000_23 aObjectS31S0000000_23) {
        return SerialDescriptorsKt.buildClassSerialDescriptor("kotlinx.datetime.TimeBased", new SerialDescriptor[0], new AObjectS117S0000000_23(4));
    }

    public static final Object invoke$2(AObjectS31S0000000_23 aObjectS31S0000000_23) {
        SharedPreferences sharedPreferences;
        Application application = ApplicationHolder.getApplication();
        if (application != null) {
            sharedPreferences = KevaSpAopHook.getSharedPreferences(application, "applog_stats", 0);
        } else {
            sharedPreferences = null;
        }
        long j = 60;
        if (sharedPreferences != null) {
            j = sharedPreferences.getLong("batch_event_interval", 60L);
        }
        return Long.valueOf(j);
    }

    public static final Object invoke$3(AObjectS31S0000000_23 aObjectS31S0000000_23) {
        Object valueSafely = ABManager.getInstance().getValueSafely(true, "valley_filling_frequency_config", 31744, ValleyFillingFrequencyConfig.class, C1014560cOp.LIZ);
        if (valueSafely == null) {
            return new ValleyFillingFrequencyConfig(false, null);
        }
        return valueSafely;
    }

    public static final Object invoke$4(AObjectS31S0000000_23 aObjectS31S0000000_23) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1993907kk c1993907kk = C965320b7P.LIZ;
        Object valueSafely = settingsManager.getValueSafely("enable_device_register_opt", C1993907kk.class, c1993907kk);
        if (valueSafely != null) {
            return valueSafely;
        }
        return c1993907kk;
    }

    public static final Object invoke$5(AObjectS31S0000000_23 aObjectS31S0000000_23) {
        return new SealedClassSerializer("kotlinx.datetime.DateTimeUnit.DateBased", Reflection.getOrCreateKotlinClass(DateTimeUnit.DateBased.class), new KClass[]{Reflection.getOrCreateKotlinClass(DateTimeUnit.DayBased.class), Reflection.getOrCreateKotlinClass(DateTimeUnit.MonthBased.class)}, new KSerializer[]{C970630bFy.LIZ, C970640bFz.LIZ});
    }

    public static final Object invoke$6(AObjectS31S0000000_23 aObjectS31S0000000_23) {
        return new SealedClassSerializer("kotlinx.datetime.DateTimeUnit", Reflection.getOrCreateKotlinClass(DateTimeUnit.class), new KClass[]{Reflection.getOrCreateKotlinClass(DateTimeUnit.DayBased.class), Reflection.getOrCreateKotlinClass(DateTimeUnit.MonthBased.class), Reflection.getOrCreateKotlinClass(DateTimeUnit.TimeBased.class)}, new KSerializer[]{C970630bFy.LIZ, C970640bFz.LIZ, C970620bFx.LIZ});
    }
}
