package X;

import android.os.Build;
import com.bytedance.mira.core.PluginClassLoader;
import com.bytedance.mira.hook.delegate.MiraClassLoader;
import com.bytedance.mira.log.MiraLogger;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0HsH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C458860HsH extends PluginClassLoader {
    public static final List<String> LIZ;

    public ClassLoader LIZ() {
        return MiraClassLoader.getHostClassLoader();
    }

    @Override // com.bytedance.mira.core.PluginClassLoader
    public final ClassLoader getInnerClassloader() {
        return LIZ();
    }

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        arrayList.add("QIKU");
    }

    @Override // com.bytedance.mira.core.PluginClassLoader
    public final Class<?> findClassFromCurrent(String str) {
        return super.findClass(str);
    }

    @Override // com.bytedance.mira.core.PluginClassLoader, java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        String str2 = Build.MANUFACTURER;
        if (str2 != null) {
            if (((ArrayList) LIZ).contains(str2.toUpperCase())) {
                try {
                    Class<?> clsFindClass = findClass(str);
                    if (clsFindClass != null) {
                        return clsFindClass;
                    }
                } catch (ClassNotFoundException e) {
                    MiraLogger.LIZIZ("PluginClassLoader", "UCK QIKU:error", e);
                }
            }
        }
        return super.loadClass(str, z);
    }

    public C458860HsH(String str, String str2, String str3, ClassLoader classLoader) throws NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(str, str2, str3, classLoader);
        try {
            C02TL.LJ(C02TL.LIZIZ(this, "pathList"), "definingContext", LIZ());
            MiraLogger.LIZ(null, "hook pathList definingContext success");
        } catch (IllegalAccessException e) {
            MiraLogger.LIZIZ(null, "hook pathList definingContext fail", e);
        }
    }
}
