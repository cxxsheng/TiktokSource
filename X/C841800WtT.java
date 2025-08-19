package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.cukaie.closet.InternalException;
import com.bytedance.cukaie.closet.internal.ReflectiveClosetFactory;
import com.bytedance.cukaie.closet.internal.SharedPreferencesStoreProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0WtT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841800WtT {
    public static final Map<Class<?>, InterfaceC841810WtU> LIZIZ = new LinkedHashMap();
    public final C0UDJ LIZ;

    public C841800WtT() {
        this(0);
    }

    public C841800WtT(C0UDJ c0udj) {
        this.LIZ = c0udj;
    }

    public /* synthetic */ C841800WtT(int i) {
        this(new SharedPreferencesStoreProvider());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T LIZ(Context context, Class<T> cls) throws NoSuchMethodException, SecurityException {
        InterfaceC841810WtU interfaceC841810WtU;
        Constructor<T> declaredConstructor;
        InterfaceC841810WtU reflectiveClosetFactory;
        String canonicalName;
        String name;
        boolean z;
        boolean z2;
        Map<Class<?>, InterfaceC841810WtU> map = LIZIZ;
        synchronized (map) {
            interfaceC841810WtU = (InterfaceC841810WtU) ((LinkedHashMap) map).get(cls);
        }
        if (interfaceC841810WtU == null) {
            try {
                canonicalName = cls.getCanonicalName();
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.cukaie.closet.CukaieCloset", "resolveGeneratedFactoryConstructor", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.cukaie.closet.CukaieCloset", "resolveGeneratedFactoryConstructor", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                throw new RuntimeException(e2);
            }
            if (canonicalName != null) {
                Package r0 = cls.getPackage();
                if (r0 == null || (name = r0.getName()) == null) {
                    name = "";
                }
                if (name.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    canonicalName = canonicalName.substring(name.length() + 1);
                    Intrinsics.checkExpressionValueIsNotNull(canonicalName, "(this as java.lang.String).substring(startIndex)");
                }
                String strLIZ = C439280H4h.LIZ(canonicalName);
                if (name.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    strLIZ = name + '.' + strLIZ;
                }
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strLIZ, true, cls.getClassLoader());
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                    declaredConstructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(new Class[0]);
                    Intrinsics.checkExpressionValueIsNotNull(declaredConstructor, "generatedClass.getDeclaredConstructor()");
                    if (!declaredConstructor.isAccessible()) {
                        declaredConstructor.setAccessible(true);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<out com.bytedance.cukaie.closet.internal.ClosetFactory>");
                }
            } else {
                declaredConstructor = null;
            }
            if (declaredConstructor != null) {
                try {
                    reflectiveClosetFactory = (InterfaceC841810WtU) declaredConstructor.newInstance(new Object[0]);
                    Intrinsics.checkExpressionValueIsNotNull(reflectiveClosetFactory, "try {\n                  …tion(e)\n                }");
                } catch (IllegalAccessException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.cukaie.closet.CukaieCloset", "resolveClosetFactory", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    throw new InternalException(e3);
                } catch (InstantiationException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.cukaie.closet.CukaieCloset", "resolveClosetFactory", "java/lang/InstantiationException", ProfileManager.VERSION);
                    throw new InternalException(e4);
                } catch (NoSuchMethodException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.cukaie.closet.CukaieCloset", "resolveClosetFactory", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                    throw new InternalException(e5);
                } catch (InvocationTargetException e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.cukaie.closet.CukaieCloset", "resolveClosetFactory", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                    throw new InternalException(e6);
                }
            } else {
                reflectiveClosetFactory = new ReflectiveClosetFactory(cls);
            }
            new Ref.ObjectRef();
            Map<Class<?>, InterfaceC841810WtU> map2 = LIZIZ;
            synchronized (map2) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
                Object obj = linkedHashMap.get(cls);
                if (obj == 0) {
                    linkedHashMap.put(cls, reflectiveClosetFactory);
                } else {
                    reflectiveClosetFactory = obj;
                }
                interfaceC841810WtU = reflectiveClosetFactory;
            }
        }
        return (T) interfaceC841810WtU.createCloset(this.LIZ.provider(context, interfaceC841810WtU.closetName()));
    }
}
