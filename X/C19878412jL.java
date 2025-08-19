package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import retrofit2.Converter;

/* renamed from: X.12jL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19878412jL {
    public static final C19878412jL LIZ;

    public int LIZIZ() {
        return 1;
    }

    public Executor LIZJ() {
        return null;
    }

    public int LJ() {
        return 0;
    }

    public boolean LJI(Method method) {
        return false;
    }

    public List<? extends Converter.Factory> LIZLLL() {
        return Collections.emptyList();
    }

    static {
        C19878412jL c19878412jL;
        try {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Build");
                c19878412jL = new C19878412jL() { // from class: X.12jN
                    @Override // X.C19878412jL
                    public final Executor LIZJ() {
                        return new Executor() { // from class: X.07jD
                            public final TransmitHandler a;

                            {
                                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                QmiHandler.setName2(transmitHandler, "Platform$Android$MainThreadExecutor_<init>_handler");
                                this.a = transmitHandler;
                            }

                            @Override // java.util.concurrent.Executor
                            public final void execute(Runnable runnable) {
                                this.a.post(runnable);
                            }
                        };
                    }

                    @Override // X.C19878412jL
                    public final int LIZIZ() {
                        if (Build.VERSION.SDK_INT >= 24) {
                            return 2;
                        }
                        return 1;
                    }

                    @Override // X.C19878412jL
                    public final int LJ() {
                        if (Build.VERSION.SDK_INT >= 24) {
                            return 1;
                        }
                        return 0;
                    }

                    @Override // X.C19878412jL
                    public final List<? extends Converter.Factory> LIZLLL() {
                        if (Build.VERSION.SDK_INT >= 24) {
                            return Collections.singletonList(C19879512jW.LIZ);
                        }
                        return Collections.emptyList();
                    }

                    @Override // X.C19878412jL
                    public final boolean LJI(Method method) {
                        if (Build.VERSION.SDK_INT < 24) {
                            return false;
                        }
                        return method.isDefault();
                    }

                    @Override // X.C19878412jL
                    public final List<? extends AbstractC1637480sbX> LIZ(Executor executor) {
                        if (executor != null) {
                            C1637470sbW c1637470sbW = new C1637470sbW(executor);
                            if (Build.VERSION.SDK_INT >= 24) {
                                return Arrays.asList(C1637460sbV.LIZ, c1637470sbW);
                            }
                            return Collections.singletonList(c1637470sbW);
                        }
                        throw new AssertionError();
                    }
                };
            } catch (ClassNotFoundException unused) {
                c19878412jL = new C19878412jL();
            }
        } catch (ClassNotFoundException unused2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("java.util.Optional");
            c19878412jL = new C19878412jL() { // from class: X.12jM
                @Override // X.C19878412jL
                public final int LIZIZ() {
                    return 2;
                }

                @Override // X.C19878412jL
                public final int LJ() {
                    return 1;
                }

                @Override // X.C19878412jL
                public final List<? extends Converter.Factory> LIZLLL() {
                    return Collections.singletonList(C19879512jW.LIZ);
                }

                @Override // X.C19878412jL
                public final boolean LJI(Method method) {
                    return method.isDefault();
                }

                @Override // X.C19878412jL
                public final List<? extends AbstractC1637480sbX> LIZ(Executor executor) {
                    ArrayList arrayList = new ArrayList(2);
                    arrayList.add(C1637460sbV.LIZ);
                    arrayList.add(new C1637470sbW(executor));
                    return Collections.unmodifiableList(arrayList);
                }

                @Override // X.C19878412jL
                public final Object LJFF(Method method, Class<?> cls, Object obj, Object... objArr) throws NoSuchMethodException, SecurityException {
                    Constructor declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
                    declaredConstructor.setAccessible(true);
                    return ((MethodHandles.Lookup) declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
                }
            };
        }
        LIZ = c19878412jL;
    }

    public List<? extends AbstractC1637480sbX> LIZ(Executor executor) {
        return Collections.singletonList(new C1637470sbW(executor));
    }

    public Object LJFF(Method method, Class<?> cls, Object obj, Object... objArr) {
        throw new UnsupportedOperationException();
    }
}
