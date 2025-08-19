package X;

import android.os.Parcelable;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0wYB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1789160wYB {
    public final RenamedArrayMap<String, Method> LIZ;
    public final RenamedArrayMap<String, Method> LIZIZ;
    public final RenamedArrayMap<String, Class> LIZJ;

    public abstract C1783490wP2 LIZ();

    public abstract boolean LJ();

    public abstract byte[] LJFF();

    public abstract CharSequence LJI();

    public abstract boolean LJII(int i);

    public abstract int LJIIIIZZ();

    public abstract <T extends Parcelable> T LJIIJ();

    public abstract String LJIIJJI();

    public abstract void LJIILIIL(int i);

    public abstract void LJIILJJIL(boolean z);

    public abstract void LJIILL(byte[] bArr);

    public abstract void LJIILLIIL(CharSequence charSequence);

    public abstract void LJIIZILJ(int i);

    public abstract void LJIJI(Parcelable parcelable);

    public abstract void LJIJJ(String str);

    public final <T extends InterfaceC1789180wYD> T LJIIL() throws Throwable {
        String strLJIIJJI = LJIIJJI();
        if (strLJIIJJI == null) {
            return null;
        }
        try {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ(strLJIIJJI), null, new Object[]{LIZ()});
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw e4.getCause();
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public final Class LIZIZ(Class<? extends InterfaceC1789180wYD> cls) {
        Class cls2 = this.LIZJ.get(cls.getName());
        if (cls2 == null) {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
            this.LIZJ.put(cls.getName(), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        }
        return cls2;
    }

    public final Method LIZJ(String str) throws NoSuchMethodException, SecurityException {
        Method method = this.LIZ.get(str);
        if (method == null) {
            System.currentTimeMillis();
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, true, AbstractC1789160wYB.class.getClassLoader()).getDeclaredMethod("read", AbstractC1789160wYB.class);
            this.LIZ.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method LIZLLL(Class cls) throws NoSuchMethodException, SecurityException {
        Method method = this.LIZIZ.get(cls.getName());
        if (method == null) {
            Class clsLIZIZ = LIZIZ(cls);
            System.currentTimeMillis();
            Method declaredMethod = clsLIZIZ.getDeclaredMethod("write", cls, AbstractC1789160wYB.class);
            this.LIZIZ.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJJLI(InterfaceC1789180wYD interfaceC1789180wYD) throws Throwable {
        if (interfaceC1789180wYD == null) {
            LJIJJ(null);
            return;
        }
        try {
            LJIJJ(LIZIZ(interfaceC1789180wYD.getClass()).getName());
            C1783490wP2 c1783490wP2LIZ = LIZ();
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL(interfaceC1789180wYD.getClass()), null, new Object[]{interfaceC1789180wYD, c1783490wP2LIZ});
                c1783490wP2LIZ.LJIL();
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw e4.getCause();
                }
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(interfaceC1789180wYD.getClass().getSimpleName());
            sb.append(" does not have a Parcelizer");
            throw new RuntimeException(StringBuilderCache.release(sb), e5);
        }
    }

    public final void LJIJ(int i, int i2) {
        LJIILIIL(i2);
        LJIIZILJ(i);
    }

    public final int LJIIIZ(int i, int i2) {
        if (!LJII(i2)) {
            return i;
        }
        return LJIIIIZZ();
    }

    public AbstractC1789160wYB(RenamedArrayMap<String, Method> renamedArrayMap, RenamedArrayMap<String, Method> renamedArrayMap2, RenamedArrayMap<String, Class> renamedArrayMap3) {
        this.LIZ = renamedArrayMap;
        this.LIZIZ = renamedArrayMap2;
        this.LIZJ = renamedArrayMap3;
    }
}
