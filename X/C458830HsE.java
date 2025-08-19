package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.hook.delegate.DyMiraClassLoader;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mira.plugin.classloader.NativeClassLoaderHelper;
import com.heytap.mcssdk.constant.MessageConstant;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0HsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458830HsE {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static final List<String> LIZJ = new ArrayList();

    public static boolean LIZ() {
        boolean z;
        C457700HqP c457700HqPLIZ = C457700HqP.LIZ();
        synchronized (c457700HqPLIZ) {
            z = c457700HqPLIZ.LIZ;
        }
        return z;
    }

    public static synchronized void LIZIZ() {
        if (LIZ) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("native_classloader");
            try {
                Object objNewInstance = Array.newInstance((Class<?>) String.class, 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NativeClassLoaderManager preload String class and String Array Class , result=success , obj=");
                sb.append(objNewInstance);
                MiraLogger.LIZ("mira/init", StringBuilderCache.release(sb));
            } catch (Throwable th) {
                MiraLogger.LIZIZ("mira/init", "NativeClassLoaderManager preload String class and String Array Class , result=fail", th);
            }
            ArrayList arrayList = (ArrayList) C458010Hqu.LIZIZ().LJI();
            NativeClassLoaderHelper.initPluginSize(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Plugin plugin = (Plugin) it.next();
                ((ArrayList) LIZJ).add(plugin.a);
            }
            NativeClassLoaderHelper.registerClassLoader(Mira.class.getClassLoader(), -1, MessageConstant.MessageType.MESSAGE_APP);
            NativeClassLoaderHelper.registerClassLoader(DyMiraClassLoader.getHostClassLoader(), -1, MessageConstant.MessageType.MESSAGE_NOTIFICATION);
            if (!NativeClassLoaderHelper.startHook()) {
                LIZIZ = false;
                LIZ = true;
            } else {
                LIZIZ = true;
                LIZ = true;
            }
        } catch (Throwable unused) {
            LIZIZ = false;
            LIZ = true;
        }
    }
}
