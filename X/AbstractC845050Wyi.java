package X;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.classroom.classroom_base.router.AbsContainerFragment;
import com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam;
import com.bytedance.classroom.hostapi.platform.IHostALog;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostALog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Wyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC845050Wyi {
    public static final /* synthetic */ int LIZ = 0;

    public static AbsContainerFragment LIZ(Intent intent, Class fragmentClass, Class routerClass) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException {
        Intrinsics.checkNotNullParameter(fragmentClass, "fragmentClass");
        Intrinsics.checkNotNullParameter(routerClass, "routerClass");
        if (!AbsContainerFragment.class.isAssignableFrom(fragmentClass)) {
            return null;
        }
        try {
            Constructor declaredConstructor = routerClass.getDeclaredConstructor(Intent.class);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            AbsClassroomRouterParam absClassroomRouterParam = (AbsClassroomRouterParam) declaredConstructor.newInstance(intent);
            if (absClassroomRouterParam != null && absClassroomRouterParam.checkValid()) {
                try {
                    Object objNewInstance = fragmentClass.newInstance();
                    if (!(objNewInstance instanceof AbsContainerFragment)) {
                        return null;
                    }
                    AbsContainerFragment absContainerFragment = (AbsContainerFragment) objNewInstance;
                    if (absContainerFragment != null) {
                        Bundle arguments = absContainerFragment.getArguments();
                        if (arguments == null) {
                            arguments = new Bundle();
                        }
                        arguments.putSerializable("router_param_instance", absClassroomRouterParam);
                        absContainerFragment.setArguments(arguments);
                        return absContainerFragment;
                    }
                    return absContainerFragment;
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.b.cla.sd.pla.abi.ro.abs5.abs6", "bufr", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    IBaseHostALog iBaseHostALog = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
                    if (iBaseHostALog != null) {
                        iBaseHostALog.e("ClassroomRouterManager", e);
                        return null;
                    }
                    return null;
                } catch (InstantiationException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.cla.sd.pla.abi.ro.abs5.abs6", "bufr", "java/lang/InstantiationException", ProfileManager.VERSION);
                    IBaseHostALog iBaseHostALog2 = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
                    if (iBaseHostALog2 != null) {
                        iBaseHostALog2.e("ClassroomRouterManager", e2);
                        return null;
                    }
                    return null;
                }
            }
        } catch (IllegalAccessException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cla.sd.pla.abi.ro.abs5.abs6", "burou1par", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            IBaseHostALog iBaseHostALog3 = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog3 != null) {
                iBaseHostALog3.e("ClassroomRouterManager", e3);
                return null;
            }
        } catch (IllegalArgumentException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.cla.sd.pla.abi.ro.abs5.abs6", "burou1par", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            IBaseHostALog iBaseHostALog4 = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog4 != null) {
                iBaseHostALog4.e("ClassroomRouterManager", e4);
                return null;
            }
        } catch (InstantiationException e5) {
            CatcherTrace.reportThrowable(e5, "c.b.cla.sd.pla.abi.ro.abs5.abs6", "burou1par", "java/lang/InstantiationException", ProfileManager.VERSION);
            IBaseHostALog iBaseHostALog5 = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog5 != null) {
                iBaseHostALog5.e("ClassroomRouterManager", e5);
                return null;
            }
        } catch (SecurityException e6) {
            CatcherTrace.reportThrowable(e6, "c.b.cla.sd.pla.abi.ro.abs5.abs6", "burou1par", "java/lang/SecurityException", ProfileManager.VERSION);
            IBaseHostALog iBaseHostALog6 = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog6 != null) {
                iBaseHostALog6.e("ClassroomRouterManager", e6);
            }
        } catch (InvocationTargetException e7) {
            CatcherTrace.reportThrowable(e7, "c.b.cla.sd.pla.abi.ro.abs5.abs6", "burou1par", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            IBaseHostALog iBaseHostALog7 = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog7 != null) {
                iBaseHostALog7.e("ClassroomRouterManager", e7);
                return null;
            }
        }
        return null;
    }
}
