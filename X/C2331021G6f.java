package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.hotfix.runtime.PatchedClassInfo;
import com.bytedance.hotfix.runtime.PatchesInfo;
import com.bytedance.hotfix.runtime.exception.JavaLoadException;
import com.bytedance.memoryx.StringBuilderCache;
import dalvik.system.DexClassLoader;
import java.lang.reflect.Field;
import java.util.List;

/* renamed from: X.1G6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331021G6f extends AbstractC2331131G6q<C2331071G6k> {
    public C2331071G6k LIZIZ;

    public C2331021G6f(C2331091G6m c2331091G6m) {
        super(c2331091G6m);
    }

    public static Field LIZ(Class cls) {
        Field[] declaredFields = cls.getDeclaredFields();
        if (declaredFields != null && declaredFields.length != 0) {
            C2331081G6l.LIZ(String.format("class in host: %s  fields length = %s.", cls.toString(), String.valueOf(declaredFields.length)));
            for (Field field : declaredFields) {
                if (TextUtils.equals(field.getType().getCanonicalName(), ChangeQuickRedirect.class.getCanonicalName()) && TextUtils.equals(field.getDeclaringClass().getCanonicalName(), cls.getCanonicalName())) {
                    return field;
                }
            }
            return null;
        }
        return null;
    }

    public static void LIZIZ(DexClassLoader dexClassLoader, C2331071G6k c2331071G6k) throws JavaLoadException, IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException {
        List<PatchedClassInfo> patchedClassesInfo = ((PatchesInfo) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(dexClassLoader, c2331071G6k.LJ).newInstance()).getPatchedClassesInfo();
        if (patchedClassesInfo != null && patchedClassesInfo.size() != 0) {
            for (PatchedClassInfo patchedClassInfo : patchedClassesInfo) {
                String strTrim = patchedClassInfo.patchedClassName.trim();
                String strTrim2 = patchedClassInfo.patchClassName.trim();
                if (TextUtils.isEmpty(strTrim)) {
                    C2331081G6l.LJ("JavaLoader", "class name in host is empty, load skipped.");
                } else if (TextUtils.isEmpty(strTrim2)) {
                    C2331081G6l.LJ("JavaLoader", "class name in patch is empty, load skipped.");
                } else {
                    Field fieldLIZ = LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(dexClassLoader, strTrim));
                    if (fieldLIZ == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("can  not find: ChangeQuickRedirect in in class ");
                        sb.append(strTrim);
                        sb.append(", load skipped.");
                        C2331081G6l.LJ("JavaLoader", StringBuilderCache.release(sb));
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("current path: ");
                        sb2.append(strTrim);
                        sb2.append(" find:ChangeQuickRedirect ");
                        sb2.append(strTrim2);
                        C2331081G6l.LIZ(StringBuilderCache.release(sb2));
                        Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(dexClassLoader, strTrim2).newInstance();
                        fieldLIZ.setAccessible(true);
                        fieldLIZ.set(null, objNewInstance);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("changeQuickRedirectField set success ");
                        sb3.append(strTrim2);
                        C2331081G6l.LIZ(StringBuilderCache.release(sb3));
                    }
                }
            }
            c2331071G6k.LJFF = patchedClassesInfo;
            return;
        }
        throw new JavaLoadException("patchedClasses is null or empty");
    }
}
