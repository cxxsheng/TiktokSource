package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1Hp3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373581Hp3 {
    public final Map<C2372751Hni<?>, C2373621Hp7> LIZ = new LinkedHashMap();
    public C2373841HpT LIZIZ;

    public final C2373621Hp7 LIZLLL(C2372751Hni<?> c2372751Hni) {
        C2373621Hp7 c2373621Hp7 = (C2373621Hp7) ((LinkedHashMap) this.LIZ).get(c2372751Hni);
        if (c2373621Hp7 == null) {
            C2373621Hp7 c2373621Hp72 = new C2373621Hp7(c2372751Hni);
            this.LIZ.put(c2372751Hni, c2373621Hp72);
            return c2373621Hp72;
        }
        return c2373621Hp7;
    }

    public final C2373571Hp2 LIZ(C2373051HoC c2373051HoC) {
        int i;
        C2373621Hp7 c2373621Hp7LIZLLL = LIZLLL(c2373051HoC.LIZ);
        if (!c2373621Hp7LIZLLL.LJIIIIZZ.containsKey(c2373051HoC)) {
            if (!c2373051HoC.LIZJ.equals("<init>") && !c2373051HoC.LIZJ.equals("<clinit>")) {
                i = 1;
            } else {
                i = 65537;
            }
            C2373691HpE c2373691HpE = new C2373691HpE(c2373051HoC, i);
            c2373621Hp7LIZLLL.LJIIIIZZ.put(c2373051HoC, c2373691HpE);
            return c2373691HpE.LIZJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("already declared: ");
        sb.append(c2373051HoC);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final void LIZIZ(C2372841Hnr c2372841Hnr, Object obj) {
        C2373621Hp7 c2373621Hp7LIZLLL = LIZLLL(c2372841Hnr.LIZ);
        if (!c2373621Hp7LIZLLL.LJII.containsKey(c2372841Hnr)) {
            c2373621Hp7LIZLLL.LJII.put(c2372841Hnr, new C2373701HpF(c2372841Hnr, obj));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("already declared: ");
            sb.append(c2372841Hnr);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    public static ClassLoader LIZJ(File file, File file2, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = null;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.BaseDexClassLoader");
            return (ClassLoader) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.DexClassLoader").getConstructor(String.class, String.class, String.class, ClassLoader.class).newInstance(file.getPath(), file2.getAbsolutePath(), null, classLoader);
        } catch (ClassNotFoundException e) {
            throw new UnsupportedOperationException("load() requires a Dalvik VM", e);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InstantiationException unused2) {
            throw new AssertionError();
        } catch (NoSuchMethodException unused3) {
            throw new AssertionError();
        } catch (InvocationTargetException e2) {
            throw new RuntimeException(e2.getCause());
        }
    }
}
