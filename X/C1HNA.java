package X;

import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* renamed from: X.1HNA, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HNA {
    public static Constructor<? extends View> LIZ(Class<?> cls, Class<?>... clsArr) throws SecurityException {
        try {
            Constructor<? extends View> constructor = (Constructor) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class), cls, new Object[]{clsArr});
            if (constructor != null) {
                constructor.setAccessible(true);
            }
            return constructor;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getConstructor(");
            sb.append(cls);
            sb.append(") failed: ");
            sb.append(e.getMessage());
            if (StringBuilderCache.release(sb) != null) {
                C1HNS.LIZ.getClass();
                return null;
            }
            return null;
        }
    }

    public static LayoutInflater.Factory2 LIZIZ(Field field, C1HNM c1hnm) {
        if (field == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                LayoutInflater.Factory2 factory2 = (LayoutInflater.Factory2) field.get(c1hnm);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPrivateFactory[span: ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("]: ");
                sb.append(factory2);
                C1HNS.LIZ(StringBuilderCache.release(sb));
                return factory2;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getPrivateFactory failed: ");
                sb2.append(e.getLocalizedMessage());
                C1HNS.LIZ(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getPrivateFactory[span: ");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb3.append("]: ");
                sb3.append((Object) null);
                C1HNS.LIZ(StringBuilderCache.release(sb3));
                return null;
            }
        } catch (Throwable th) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getPrivateFactory[span: ");
            sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb4.append("]: ");
            sb4.append((Object) null);
            C1HNS.LIZ(StringBuilderCache.release(sb4));
            throw th;
        }
    }
}
