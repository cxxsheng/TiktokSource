package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;
import java.util.Arrays;

/* renamed from: X.14Rh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20307414Rh {
    public static boolean LIZIZ;
    public static Class<?> LIZJ;
    public static Method LIZLLL;
    public static Method LJ;
    public final Object LIZ;

    public final void LIZ(int i, int... iArr) {
        try {
            Method method = LIZLLL;
            if (method != null) {
                int iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[]{Integer.valueOf(i), iArr})).intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invoke perfLockAcquire result ");
                sb.append(iIntValue);
                sb.append(" for ");
                sb.append(i);
                sb.append(" with ");
                sb.append(Arrays.toString(iArr));
                StringBuilderCache.release(sb);
                C2371831HmE.LIZJ("BoostFramework");
            }
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception ");
            sb2.append(e);
            StringBuilderCache.release(sb2);
            C2371831HmE.LIZIZ("BoostFramework");
        }
    }

    public C20307414Rh(Context context) {
        this.LIZ = null;
        synchronized (C20307414Rh.class) {
            if (!LIZIZ) {
                try {
                    C2371831HmE.LIZ("BoostFramework");
                    LIZJ = C627002Px.LIZ("android.util.BoostFramework");
                    C2371831HmE.LIZ("BoostFramework");
                    LIZLLL = C627002Px.LIZJ(LIZJ, "perfLockAcquire", Integer.TYPE, int[].class);
                    C2371831HmE.LIZ("BoostFramework");
                    LJ = C627002Px.LIZJ(LIZJ, "perfLockRelease", new Class[0]);
                    LIZIZ = true;
                    C2371831HmE.LIZJ("BoostFramework");
                } catch (Exception e) {
                    LIZIZ = false;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BoostFramework() : Exception_1 = ");
                    sb.append(e);
                    StringBuilderCache.release(sb);
                    C2371831HmE.LIZIZ("BoostFramework");
                }
            }
        }
        try {
            Class<?> cls = LIZJ;
            if (cls != null) {
                this.LIZ = C627002Px.LIZIZ(cls, Context.class).newInstance(context);
            }
        } catch (Exception e2) {
            try {
                this.LIZ = C627002Px.LIZIZ(LIZJ, new Class[0]).newInstance(new Object[0]);
            } catch (Exception unused) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BoostFramework() : Exception_3 = ");
                sb2.append(e2);
                StringBuilderCache.release(sb2);
                C2371831HmE.LIZIZ("BoostFramework");
            }
        }
    }
}
