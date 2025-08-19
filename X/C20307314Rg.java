package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;

/* renamed from: X.14Rg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20307314Rg {
    public static boolean LIZIZ;
    public static Class<?> LIZJ;
    public static Method LIZLLL;
    public static Method LJ;
    public static Method LJFF;
    public static Method LJI;
    public static Method LJII;
    public final Object LIZ;

    public final void LIZ(int i, int i2) {
        try {
            Method method = LJI;
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invoke userEnableTimeoutMs with handle ");
                sb.append(i);
                sb.append(" and timeout ");
                sb.append(i2);
                StringBuilderCache.release(sb);
                C2371831HmE.LIZJ("MTKPerfService");
            }
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception ");
            sb2.append(e);
            StringBuilderCache.release(sb2);
            C2371831HmE.LIZIZ("MTKPerfService");
        }
    }

    public final void LIZIZ(int i, int i2, int i3, int i4) {
        try {
            Method method = LJFF;
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), -1, -1});
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invoke userRegScnConfig with handle ");
                sb.append(i);
                sb.append(" and cmd ");
                sb.append(i2);
                StringBuilderCache.release(sb);
                C2371831HmE.LIZJ("MTKPerfService");
            }
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception ");
            sb2.append(e);
            StringBuilderCache.release(sb2);
            C2371831HmE.LIZIZ("MTKPerfService");
        }
    }

    public final int LIZJ() {
        try {
            Method method = LJ;
            if (method != null) {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[0])).intValue();
            }
            return -1;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception ");
            sb.append(e);
            StringBuilderCache.release(sb);
            C2371831HmE.LIZIZ("MTKPerfService");
            return -1;
        }
    }

    public final int LIZLLL(int i) {
        try {
            Method method = LIZLLL;
            if (method != null) {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[]{Integer.valueOf(i)})).intValue();
            }
            return -1;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception ");
            sb.append(e);
            StringBuilderCache.release(sb);
            C2371831HmE.LIZIZ("MTKPerfService");
            return -1;
        }
    }

    public C20307314Rg(Context context) {
        this.LIZ = null;
        synchronized (C20307314Rg.class) {
            if (!LIZIZ) {
                try {
                    C2371831HmE.LIZ("MTKPerfService");
                    LIZJ = C627002Px.LIZ("com.mediatek.perfservice.PerfServiceWrapper");
                    C2371831HmE.LIZ("MTKPerfService");
                    Class cls = Integer.TYPE;
                    LIZLLL = C627002Px.LIZJ(LIZJ, "userGetCapability", cls);
                    C2371831HmE.LIZ("MTKPerfService");
                    LJ = C627002Px.LIZJ(LIZJ, "userRegScn", new Class[0]);
                    C2371831HmE.LIZ("MTKPerfService");
                    LJFF = C627002Px.LIZJ(LIZJ, "userRegScnConfig", cls, cls, cls, cls, cls, cls);
                    C2371831HmE.LIZ("MTKPerfService");
                    C627002Px.LIZJ(LIZJ, "userEnable", cls);
                    C2371831HmE.LIZ("MTKPerfService");
                    LJI = C627002Px.LIZJ(LIZJ, "userEnableTimeoutMs", cls, cls);
                    C2371831HmE.LIZ("MTKPerfService");
                    LJII = C627002Px.LIZJ(LIZJ, "userDisable", cls);
                    LIZIZ = true;
                    C2371831HmE.LIZJ("MTKPerfService");
                } catch (Exception e) {
                    LIZIZ = false;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PerfService() : Exception_1 = ");
                    sb.append(e);
                    StringBuilderCache.release(sb);
                    C2371831HmE.LIZIZ("MTKPerfService");
                }
            }
        }
        try {
            Class<?> cls2 = LIZJ;
            if (cls2 != null) {
                this.LIZ = C627002Px.LIZIZ(cls2, Context.class).newInstance(context);
            }
        } catch (Exception e2) {
            try {
                this.LIZ = C627002Px.LIZIZ(LIZJ, new Class[0]).newInstance(new Object[0]);
            } catch (Exception unused) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MTKPerfService() : Exception_4 = ");
                sb2.append(e2);
                StringBuilderCache.release(sb2);
                C2371831HmE.LIZIZ("MTKPerfService");
            }
        }
    }
}
