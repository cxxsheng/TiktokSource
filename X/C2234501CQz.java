package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.view.InflateType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.ViewInflateLancet;

/* renamed from: X.1CQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2234501CQz {
    public static C1CR0 LIZ = null;
    public static boolean LIZIZ = true;

    public static View LIZ(Context context, int i) {
        return LIZIZ(context, i, null, false, -1);
    }

    public static void LIZJ(Context context, int i, ViewGroup viewGroup) {
        LIZIZ(context, i, viewGroup, true, -1);
    }

    public static View LIZIZ(Context context, int i, ViewGroup viewGroup, boolean z, int i2) {
        boolean z2;
        if (!C2234391CQo.LIZIZ) {
            if ((context.getApplicationInfo().flags & 2) == 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            C2234391CQo.LIZ = z2;
            C2234391CQo.LIZIZ = true;
        }
        if (!LIZIZ) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, z);
        }
        C1CR1 c1cr1 = C2233731COa.LIZ.get(i);
        if (c1cr1 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("layout id :");
            sb.append(Integer.toHexString(i));
            sb.append(" does not match any inflator, inflate with android.view.LayoutInflater");
            StringBuilderCache.release(sb);
            C1CR0 c1cr0 = LIZ;
            if (c1cr0 != null) {
                String hexString = Integer.toHexString(i);
                Integer.toHexString(i2);
                c1cr0.LIZJ(hexString);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, z);
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            InflateType inflateType = InflateType.x2c;
            ViewInflateLancet.onInflateStart(i, inflateType);
            try {
                View viewLIZ = c1cr1.LIZ(context, viewGroup, z);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                ViewInflateLancet.onInfateEnd(viewLIZ, i, inflateType, jElapsedRealtime2, context);
                ViewInflateLancet.report("x2c", i, jElapsedRealtime2, context);
                ViewInflateLancet.postInflate(viewLIZ, i);
                C1CR0 c1cr02 = LIZ;
                if (c1cr02 == null) {
                    return viewLIZ;
                }
                String hexString2 = Integer.toHexString(i);
                Integer.toHexString(i2);
                c1cr02.LIZIZ(hexString2);
                return viewLIZ;
            } catch (Throwable th) {
                ViewInflateLancet.onInfateEnd(null, i, InflateType.x2c, SystemClock.elapsedRealtime() - jElapsedRealtime, context);
                throw th;
            }
        } catch (Throwable th2) {
            C1CR0 c1cr03 = LIZ;
            if (c1cr03 != null) {
                String hexString3 = Integer.toHexString(i);
                Integer.toHexString(i2);
                c1cr03.LIZ(hexString3);
            }
            if (!C2234391CQo.LIZ) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, z);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the inflator with id: ");
            sb2.append(i);
            sb2.append(" inflated failed ");
            sb2.append(th2.getMessage());
            sb2.append(" , inflate with android.view.LayoutInflater");
            StringBuilderCache.release(sb2);
            throw new IllegalStateException(th2);
        }
    }
}
