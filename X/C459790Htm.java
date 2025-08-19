package X;

import O.O;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.utils.SCXMonitor;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Htm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459790Htm {
    public static Field LIZIZ(Class cls) throws NoSuchFieldException, SecurityException {
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField("pathList");
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                    return declaredField;
                }
                return declaredField;
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.scx.ut.inj", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static void LIZJ(ClassLoader classLoader) {
        try {
            Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(classLoader);
            Field declaredField2 = obj.getClass().getDeclaredField("dexElements");
            declaredField2.setAccessible(true);
            for (Object obj2 : (Object[]) declaredField2.get(obj)) {
                Field declaredField3 = obj2.getClass().getDeclaredField("dexFile");
                declaredField3.setAccessible(true);
                DexFile dexFile = (DexFile) declaredField3.get(obj2);
                if (dexFile != null) {
                    new StringBuilder();
                    C19802412Tb.LIZ("InjectionUtils", O.C("DexFile: ", dexFile.getName()));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.scx.ut.inj", "pri3dexfil3", "java/lang/Throwable", ProfileManager.VERSION);
            C19802412Tb.LIZJ("InjectionUtils", "printDexFiles  error", th);
        }
    }

    public static Method LIZ(Class cls, Class... clsArr) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = cls.getDeclaredMethod("addDexPath", clsArr);
            if (!Modifier.isPublic(declaredMethod.getModifiers()) || !Modifier.isPublic(cls.getModifiers())) {
                declaredMethod.setAccessible(true);
            }
            return declaredMethod;
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.ut.inj", "gacc4met", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void LJFF(Object obj, String[] strArr) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Field declaredField = obj.getClass().getDeclaredField("nativeLibraryDirectories");
        declaredField.setAccessible(true);
        List list = (List) declaredField.get(obj);
        if (list.size() >= strArr.length) {
            for (int i = 0; i < strArr.length; i++) {
                if (((File) list.get(i)).getPath().equals(strArr[i])) {
                }
            }
            return;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(new File(str));
        }
        list.addAll(0, arrayList);
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (Build.VERSION.SDK_INT < 26) {
                Constructor declaredConstructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.DexPathList$Element").getDeclaredConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
                declaredConstructor.setAccessible(true);
                objArr[i2] = declaredConstructor.newInstance(arrayList.get(i2), Boolean.TRUE, null, null);
            } else {
                Constructor declaredConstructor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.DexPathList$NativeLibraryElement").getDeclaredConstructor(File.class);
                declaredConstructor2.setAccessible(true);
                objArr[i2] = declaredConstructor2.newInstance(arrayList.get(i2));
            }
        }
        Field declaredField2 = obj.getClass().getDeclaredField("nativeLibraryPathElements");
        declaredField2.setAccessible(true);
        Object[] objArr2 = (Object[]) declaredField2.get(obj);
        ArrayList arrayList2 = new ArrayList(objArr2.length + size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList2.add(objArr[i3]);
        }
        for (Object obj2 : objArr2) {
            arrayList2.add(obj2);
        }
        declaredField2.set(obj, arrayList2.toArray(objArr2));
    }

    public static void LJ(C0WO2 c0wo2, String str, String[] strArr) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            C19802412Tb.LIZ("InjectionUtils", "startInjection");
            BaseDexClassLoader baseDexClassLoader = (BaseDexClassLoader) C459790Htm.class.getClassLoader();
            if (baseDexClassLoader == null) {
                SCXMonitor.LIZ("startInjection", "classLoader null");
                return;
            }
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.BaseDexClassLoader").getDeclaredField("pathList");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(baseDexClassLoader);
            LIZLLL(c0wo2, baseDexClassLoader, obj, str);
            LJFF(obj, strArr);
            C19802412Tb.LIZ("InjectionUtils", "After injection: " + baseDexClassLoader);
            LIZJ(baseDexClassLoader);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.ut.inj", "stinj1", "java/lang/Exception", ProfileManager.VERSION);
            SCXMonitor.LIZIZ("startInjection", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0085 A[LOOP:0: B:11:0x0082->B:13:0x0085, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(X.C0WO2 r12, dalvik.system.BaseDexClassLoader r13, java.lang.Object r14, java.lang.String r15) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C459790Htm.LIZLLL(X.0WO2, dalvik.system.BaseDexClassLoader, java.lang.Object, java.lang.String):void");
    }
}
