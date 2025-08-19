package X;

import android.os.Looper;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iS2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247190iS2 {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static volatile InterfaceC1247340iSH LIZJ;
    public static final C1247190iS2 LIZLLL = new C1247190iS2();

    public static void LIZIZ(long j, PrivacyEventLegacy privacyEventLegacy) {
        int i;
        long jNanoTime = (System.nanoTime() - j) / 1000;
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        if (ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) == ThreadMethodProxy.currentThread()) {
            i = 1;
        } else {
            i = 0;
        }
        C1247720iSt c1247720iStLIZLLL = C1247720iSt.LIZLLL("timon_pipeline_apm");
        c1247720iStLIZLLL.LIZ("ActionInvokerEntrance.invoke", "EventName");
        c1247720iStLIZLLL.LIZ(Integer.valueOf(i), "MainThread");
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        c1247720iStLIZLLL.LIZ(Boolean.valueOf(heliosEnvImpl.LJIIL.LJIJJLI()), "optimize_enable");
        c1247720iStLIZLLL.c.put("ActionInvokerEntrance.invoke", Long.valueOf(jNanoTime));
        c1247720iStLIZLLL.LIZ(Integer.valueOf(privacyEventLegacy.K), "api_id");
        C1247580iSf.LIZIZ(c1247720iStLIZLLL);
    }

    @JvmStatic
    public static final Pair<Boolean, Object> LIZ(Object obj, Object obj2, Object[] objArr, int i, String str, boolean z, int i2, String str2, String str3) {
        InterfaceC1247340iSH interfaceC1247340iSH;
        Object objNewInstance;
        long jNanoTime = System.nanoTime();
        C1247190iS2 c1247190iS2 = LIZLLL;
        PrivacyEventLegacy privacyEventLegacyLIZ = null;
        if (LIZJ == null && LIZ) {
            synchronized (c1247190iS2) {
                if (LIZJ == null) {
                    try {
                        objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.helios.sdk.ActionInvokeEntranceImpl").newInstance();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.hel2.sd.ActionInvokerEntrance", "checkEnvReady", "java/lang/Throwable", ProfileManager.VERSION);
                        if (!LIZIZ) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            LIZ = false;
                            interfaceC1247340iSH = null;
                        } else {
                            throw th;
                        }
                    }
                    if (objNewInstance != null) {
                        interfaceC1247340iSH = (InterfaceC1247340iSH) objNewInstance;
                        LIZJ = interfaceC1247340iSH;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.sdk.ActionInvokeEntranceDef");
                    }
                }
            }
        }
        InterfaceC1247340iSH interfaceC1247340iSH2 = LIZJ;
        if (interfaceC1247340iSH2 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
            Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
            if (!heliosEnvImpl.LJFF()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("triggerAction: not enabled, return id=");
                sb.append(i);
                sb.append(" calledTime=");
                sb.append(jCurrentTimeMillis);
                C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", StringBuilderCache.release(sb));
                return new Pair<>(Boolean.FALSE, null);
            }
            HeliosEnvImpl heliosEnvImpl2 = HeliosEnvImpl.get();
            Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl2, "HeliosEnvImpl.get()");
            if (heliosEnvImpl2.LJIIL.LJIJ().contains(Integer.valueOf(i))) {
                return new Pair<>(Boolean.FALSE, null);
            }
            if (HeliosEnvImpl.get().LJIIZILJ(i)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("this event only support binder: id=");
                sb2.append(i);
                C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", StringBuilderCache.release(sb2));
                return new Pair<>(Boolean.FALSE, null);
            }
            PrivacyEventLegacy privacyEventLegacyCreatePrivacyEvent = interfaceC1247340iSH2.createPrivacyEvent(obj, obj2, objArr, i, str, jCurrentTimeMillis, z, str2, str3);
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        interfaceC1247340iSH2.actionInvoke(privacyEventLegacyCreatePrivacyEvent);
                        if (privacyEventLegacyCreatePrivacyEvent != null) {
                            LIZIZ(jNanoTime, privacyEventLegacyCreatePrivacyEvent);
                        }
                    }
                } else {
                    Pair<Boolean, Object> pairActionIntercept = interfaceC1247340iSH2.actionIntercept(privacyEventLegacyCreatePrivacyEvent);
                    if (!((Boolean) pairActionIntercept.first).booleanValue()) {
                        if (privacyEventLegacyCreatePrivacyEvent != null) {
                            privacyEventLegacyLIZ = privacyEventLegacyCreatePrivacyEvent.LIZ();
                        }
                        interfaceC1247340iSH2.actionInvoke(privacyEventLegacyLIZ);
                    }
                    if (privacyEventLegacyCreatePrivacyEvent != null) {
                        LIZIZ(jNanoTime, privacyEventLegacyCreatePrivacyEvent);
                    }
                    return pairActionIntercept;
                }
            } else {
                Pair<Boolean, Object> pairActionIntercept2 = interfaceC1247340iSH2.actionIntercept(privacyEventLegacyCreatePrivacyEvent);
                if (privacyEventLegacyCreatePrivacyEvent != null) {
                    LIZIZ(jNanoTime, privacyEventLegacyCreatePrivacyEvent);
                }
                return pairActionIntercept2;
            }
        }
        return new Pair<>(Boolean.FALSE, null);
    }
}
