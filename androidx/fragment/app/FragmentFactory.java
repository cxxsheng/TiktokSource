package androidx.fragment.app;

import androidx.collection.RenamedSimpleArrayMap;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes46.dex */
public class FragmentFactory {
    public static final RenamedSimpleArrayMap<ClassLoader, RenamedSimpleArrayMap<String, Class<?>>> LIZ = new RenamedSimpleArrayMap<>();

    public static Class<?> LIZ(ClassLoader classLoader, String str) {
        RenamedSimpleArrayMap<ClassLoader, RenamedSimpleArrayMap<String, Class<?>>> renamedSimpleArrayMap = LIZ;
        RenamedSimpleArrayMap<String, Class<?>> renamedSimpleArrayMap2 = renamedSimpleArrayMap.get(classLoader);
        if (renamedSimpleArrayMap2 == null) {
            renamedSimpleArrayMap2 = new RenamedSimpleArrayMap<>();
            renamedSimpleArrayMap.put(classLoader, renamedSimpleArrayMap2);
        }
        Class<?> cls = renamedSimpleArrayMap2.get(str);
        if (cls == null) {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, false, classLoader);
            renamedSimpleArrayMap2.put(str, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        }
        return cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Class, java.lang.Class<? extends androidx.fragment.app.Fragment>] */
    public static Class<? extends Fragment> LIZIZ(ClassLoader classLoader, String str) {
        String strLIZ = "Unable to instantiate fragment ";
        try {
            strLIZ = LIZ(classLoader, str);
            return strLIZ;
        } catch (ClassCastException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(str);
            sb.append(": make sure class is a valid subclass of Fragment");
            throw new Fragment.InstantiationException(StringBuilderCache.release(sb), e);
        } catch (ClassNotFoundException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLIZ);
            sb2.append(str);
            sb2.append(": make sure class name exists");
            throw new Fragment.InstantiationException(StringBuilderCache.release(sb2), e2);
        }
    }

    public Fragment instantiate(ClassLoader classLoader, String str) {
        try {
            return LIZIZ(classLoader, str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (IllegalAccessException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to instantiate fragment ");
            sb.append(str);
            sb.append(": make sure class name exists, is public, and has an empty constructor that is public");
            throw new Fragment.InstantiationException(StringBuilderCache.release(sb), e);
        } catch (InstantiationException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Unable to instantiate fragment ");
            sb2.append(str);
            sb2.append(": make sure class name exists, is public, and has an empty constructor that is public");
            throw new Fragment.InstantiationException(StringBuilderCache.release(sb2), e2);
        } catch (NoSuchMethodException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Unable to instantiate fragment ");
            sb3.append(str);
            sb3.append(": could not find Fragment constructor");
            throw new Fragment.InstantiationException(StringBuilderCache.release(sb3), e3);
        } catch (InvocationTargetException e4) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Unable to instantiate fragment ");
            sb4.append(str);
            sb4.append(": calling Fragment constructor caused an exception");
            throw new Fragment.InstantiationException(StringBuilderCache.release(sb4), e4);
        }
    }
}
