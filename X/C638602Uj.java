package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import dalvik.system.DexFile;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: X.02Uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C638602Uj {
    public static final HashMap<String, Class> LIZ = new HashMap<>();
    public static final ArrayList<DexFile> LIZIZ = new ArrayList<>();
    public static final String LIZJ = System.getProperty("java.vm.version", "");

    public static boolean LJI() {
        try {
            String str = LIZJ;
            if (str != null && str.length() >= 1) {
                if (Integer.parseInt(String.valueOf(str.charAt(0))) >= 2) {
                    return true;
                }
                return false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.PatchUtils", "isART", "java/lang/Exception", ProfileManager.VERSION);
        }
        return true;
    }

    public static String LIZ(String str) {
        int length = str.length();
        if (length > 1) {
            if (str.charAt(0) == 'L') {
                int i = length - 1;
                if (str.charAt(i) == ';') {
                    return str.substring(1, i).replace('/', '.');
                }
            }
            return str.replace('/', '.');
        }
        return str;
    }

    public static String LIZIZ(Constructor constructor) {
        StringBuilder sb = new StringBuilder("(");
        for (Class<?> cls : constructor.getParameterTypes()) {
            String strLJFF = LJFF(cls);
            if (!TextUtils.isEmpty(strLJFF)) {
                sb.append(strLJFF);
            }
        }
        sb.append(")");
        sb.append(LIZLLL(Void.TYPE));
        return sb.toString();
    }

    public static String LIZJ(Method method) {
        StringBuilder sb = new StringBuilder("(");
        for (Class<?> cls : method.getParameterTypes()) {
            String strLJFF = LJFF(cls);
            if (!TextUtils.isEmpty(strLJFF)) {
                sb.append(strLJFF);
            }
        }
        sb.append(")");
        sb.append(LJFF(method.getReturnType()));
        return sb.toString();
    }

    public static String LIZLLL(Class<?> cls) {
        if (Boolean.TYPE.equals(cls)) {
            return "Z";
        }
        if (Byte.TYPE.equals(cls)) {
            return "B";
        }
        if (Character.TYPE.equals(cls)) {
            return "C";
        }
        if (Short.TYPE.equals(cls)) {
            return "S";
        }
        if (Integer.TYPE.equals(cls)) {
            return "I";
        }
        if (Long.TYPE.equals(cls)) {
            return "J";
        }
        if (Float.TYPE.equals(cls)) {
            return "F";
        }
        if (Double.TYPE.equals(cls)) {
            return "D";
        }
        if (Void.TYPE.equals(cls)) {
            return "V";
        }
        return null;
    }

    public static String LJFF(Class<?> cls) {
        if (cls.isPrimitive()) {
            return LIZLLL(cls);
        }
        if (cls.isArray()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(LJFF(cls.getComponentType()));
            return StringBuilderCache.release(sb);
        }
        String strReplace = cls.getName().replace('.', '/');
        if (strReplace.length() > 0 && strReplace.charAt(0) != '[') {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("L");
            sb2.append(strReplace);
            sb2.append(";");
            return StringBuilderCache.release(sb2);
        }
        return strReplace;
    }

    public static String LJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("L");
        sb.append(str.replaceAll("\\.", "_"));
        sb.append("_");
        sb.append(str2.replaceAll("<", "_i_").replaceAll(">", "_i_"));
        return StringBuilderCache.release(sb);
    }

    public static Class LJII(String str, DexFile dexFile) throws ClassNotFoundException {
        Class clsLoadClass = dexFile.loadClass(str, C638602Uj.class.getClassLoader());
        if (clsLoadClass != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(clsLoadClass.getName(), false, clsLoadClass.getClassLoader());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load additional class :");
            sb.append(str);
            C2331381G7p.LIZJ("hotfix", StringBuilderCache.release(sb));
            LIZ.put(clsLoadClass.getName(), clsLoadClass);
            return clsLoadClass;
        }
        throw new ClassNotFoundException(str);
    }
}
