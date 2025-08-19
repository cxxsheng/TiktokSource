package X;

import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.router.AbsContainerFragment;
import com.bytedance.classroom.classroom_base.router.annotation.RouterIndicator;
import com.bytedance.classroom.classroom_base.router.annotation.TargetFragment;
import com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam;
import com.bytedance.classroom.hostapi.platform.IHostALog;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostALog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.GenericSignatureFormatError;
import java.lang.reflect.MalformedParameterizedTypeException;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0X0M, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X0M extends AbstractC845050Wyi {
    public static final C0X0M LIZIZ = new C0X0M();
    public static final ConcurrentHashMap<String, RouterIndicator> LIZJ = new ConcurrentHashMap<>();
    public static volatile boolean LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void LIZJ() {
        RouterIndicator routerIndicator;
        if (LIZLLL) {
            return;
        }
        try {
            if (LIZJ.isEmpty()) {
                LIZLLL = true;
                Field[] declaredFields = C0X08.class.getDeclaredFields();
                if (declaredFields != null && declaredFields.length != 0) {
                    Iterator it = ArrayIteratorKt.iterator(declaredFields);
                    while (it.hasNext()) {
                        Field field = (Field) it.next();
                        Intrinsics.checkNotNull(field);
                        if (Modifier.isStatic(field.getModifiers()) && Modifier.isFinal(field.getModifiers()) && (routerIndicator = (RouterIndicator) field.getAnnotation(RouterIndicator.class)) != null) {
                            if (!field.isAccessible()) {
                                field.setAccessible(true);
                            }
                            Object obj = field.get(null);
                            if ((obj instanceof String) && (!StringsKt__StringsKt.isBlank((CharSequence) obj))) {
                                LIZJ.put(obj, routerIndicator);
                            }
                        }
                    }
                }
            }
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.cla.sd.pla.abi.ro.dyn3", "res5rou1pat", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            IHostALog iHostALog = (IHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iHostALog != null) {
                iHostALog.e("ClassroomRouterManager", e);
            }
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cla.sd.pla.abi.ro.dyn3", "res5rou1pat", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            IHostALog iHostALog2 = (IHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iHostALog2 != null) {
                iHostALog2.e("ClassroomRouterManager", e2);
            }
        }
    }

    public static AbsContainerFragment LIZIZ(Class cls, Intent intent) throws NoSuchMethodException, SecurityException {
        TargetFragment targetFragment;
        AbsContainerFragment absContainerFragmentLIZ = null;
        try {
            if (!AbsClassroomRouterParam.class.isAssignableFrom(cls) || (targetFragment = (TargetFragment) cls.getAnnotation(TargetFragment.class)) == null) {
                return null;
            }
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(targetFragment.name());
            if (!AbsContainerFragment.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                return null;
            }
            Intrinsics.checkNotNull(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            absContainerFragmentLIZ = AbstractC845050Wyi.LIZ(intent, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, cls);
            return absContainerFragmentLIZ;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.cla.sd.pla.abi.ro.dyn3", "finfrbrou1cla", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            IBaseHostALog iBaseHostALog = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog != null) {
                iBaseHostALog.e("ClassroomRouterManager", e);
            }
            return absContainerFragmentLIZ;
        } catch (InstantiationException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cla.sd.pla.abi.ro.dyn3", "finfrbrou1cla", "java/lang/InstantiationException", ProfileManager.VERSION);
            IBaseHostALog iBaseHostALog2 = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog2 != null) {
                iBaseHostALog2.e("ClassroomRouterManager", e2);
            }
            return absContainerFragmentLIZ;
        } catch (NoSuchFieldException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cla.sd.pla.abi.ro.dyn3", "finfrbrou1cla", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            IBaseHostALog iBaseHostALog3 = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog3 != null) {
                iBaseHostALog3.e("ClassroomRouterManager", e3);
            }
            return absContainerFragmentLIZ;
        } catch (TypeNotPresentException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.cla.sd.pla.abi.ro.dyn3", "finfrbrou1cla", "java/lang/TypeNotPresentException", ProfileManager.VERSION);
            IBaseHostALog iBaseHostALog4 = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog4 != null) {
                iBaseHostALog4.e("ClassroomRouterManager", e4);
            }
            return absContainerFragmentLIZ;
        } catch (GenericSignatureFormatError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.cla.sd.pla.abi.ro.dyn3", "finfrbrou1cla", "java/lang/reflect/GenericSignatureFormatError", ProfileManager.VERSION);
            IBaseHostALog iBaseHostALog5 = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog5 != null) {
                iBaseHostALog5.e("ClassroomRouterManager", e5);
            }
            return absContainerFragmentLIZ;
        } catch (MalformedParameterizedTypeException e6) {
            CatcherTrace.reportThrowable(e6, "c.b.cla.sd.pla.abi.ro.dyn3", "finfrbrou1cla", "java/lang/reflect/MalformedParameterizedTypeException", ProfileManager.VERSION);
            IBaseHostALog iBaseHostALog6 = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog6 != null) {
                iBaseHostALog6.e("ClassroomRouterManager", e6);
            }
            return absContainerFragmentLIZ;
        }
    }
}
