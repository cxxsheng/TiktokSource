package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.constant.MessageConstant;
import java.lang.reflect.Method;

/* renamed from: X.14Re, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20307114Re {
    public static boolean LIZ;
    public static Class<?> LIZIZ;
    public static Method LIZJ;
    public static Object LIZLLL;

    public static void LIZ(long j) {
        StringBuilder sb;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i == 29) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ, LIZLLL, new Object[]{Integer.valueOf((int) j)});
                sb = StringBuilderCache.get();
                sb.append("invoke listFling result  for ");
                sb.append(j);
            } else {
                if (i != 28 && i != 27 && i != 26) {
                    return;
                }
                int iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ, LIZLLL, new Object[]{Integer.valueOf(MessageConstant.MessageType.MESSAGE_P2P), "canBoost=true|screenOn=1", new int[0]})).intValue();
                sb = StringBuilderCache.get();
                sb.append("invoke uniPerfEvent result ");
                sb.append(iIntValue);
                sb.append(" for ");
                sb.append(j);
            }
            StringBuilderCache.release(sb);
            C2371831HmE.LIZJ("CHRYBoostFramework");
        } catch (Throwable th) {
            th.getMessage();
            C2371831HmE.LJ("cpuboost boost fail:");
        }
    }

    public C20307114Re() {
        synchronized (C20307114Re.class) {
            if (!LIZ) {
                try {
                    int i = Build.VERSION.SDK_INT;
                    if (i == 29) {
                        Class<?> clsLIZ = C627002Px.LIZ("android.scrollerboostmanager.ScrollerBoostManager");
                        LIZIZ = clsLIZ;
                        LIZJ = C627002Px.LIZJ(clsLIZ, "listFling", Integer.TYPE);
                    } else if (i == 28 || i == 27 || i == 26) {
                        Class<?> clsLIZ2 = C627002Px.LIZ("android.iawareperf.UniPerf");
                        LIZIZ = clsLIZ2;
                        LIZJ = C627002Px.LIZJ(clsLIZ2, "uniPerfEvent", Integer.TYPE, String.class, int[].class);
                        C2371831HmE.LIZJ("CHRYBoostFramework");
                    }
                } catch (Exception e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CHRYBoostFramework() : Exception_1 = ");
                    sb.append(e);
                    StringBuilderCache.release(sb);
                    C2371831HmE.LIZIZ("CHRYBoostFramework");
                }
            }
        }
        try {
            if (LIZIZ != null) {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 == 29) {
                    LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C627002Px.LIZJ(LIZIZ, "getInstance", new Class[0]), LIZIZ, new Object[0]);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C627002Px.LIZJ(LIZIZ, "init", new Class[0]), LIZLLL, new Object[0]);
                } else if (i2 == 28 || i2 == 27 || i2 == 26) {
                    LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C627002Px.LIZJ(LIZIZ, "getInstance", new Class[0]), null, new Object[0]);
                } else {
                    return;
                }
                LIZ = true;
            }
        } catch (Exception e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CHRYBoostFramework() : Exception_2 = ");
            sb2.append(e2);
            StringBuilderCache.release(sb2);
            C2371831HmE.LIZIZ("CHRYBoostFramework");
        }
    }
}
