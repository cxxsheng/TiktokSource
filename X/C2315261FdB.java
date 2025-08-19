package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.effectplatform.EpABConfig;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FdB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315261FdB {
    public static volatile Method LIZLLL;
    public static volatile Class<?> LJ;
    public static final C2315261FdB LIZ = new C2315261FdB();
    public static final ConcurrentHashMap<String, ArrayList<String>> LIZIZ = new ConcurrentHashMap<>();
    public static List<String> LIZJ = new ArrayList();
    public static volatile boolean LJFF = true;

    public static String[] LIZ(String[] strArr) {
        EpABConfig.INSTANCE.getClass();
        if (EpABConfig.LJIILJJIL && strArr != null && strArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                String str = strArr[i];
                i++;
                if (!LIZJ.contains(C2314831FcU.LIZLLL(str))) {
                    arrayList.add(str);
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        return strArr;
    }

    public static String[] LIZIZ(String[] strArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        if (LJ == null || LIZLLL == null) {
            LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.RequirementResourceMapper");
            Class<?> cls = LJ;
            if (cls == null) {
                declaredMethod = null;
            } else {
                declaredMethod = cls.getDeclaredMethod("peekResourcesNeededByRequirements", String[].class);
            }
            LIZLLL = declaredMethod;
            Method method = LIZLLL;
            if (method != null) {
                method.setAccessible(true);
            }
        }
        Method method2 = LIZLLL;
        if (method2 != null) {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, new Object[]{strArr});
        }
        return (String[]) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
    }

    public static String[] LIZJ(String[] strArr) throws Exception {
        try {
            return LIZIZ(strArr);
        } catch (InvocationTargetException e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.alg.RequirementResourceMapper", "peekEffectSdkRequirementsWrap", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            Throwable targetException = e.getTargetException();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(targetException);
            if (targetException instanceof UnsatisfiedLinkError) {
                throw targetException;
            }
            Intrinsics.checkNotNullExpressionValue(targetException, "targetException");
            throw new Exception(Intrinsics.stringPlus("Effect SDK try failed - ", C444680HPb.LIZ(4, targetException)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b A[Catch: all -> 0x00b5, TRY_LEAVE, TryCatch #2 {, blocks: (B:16:0x001e, B:18:0x0024, B:21:0x002a, B:45:0x008b, B:46:0x0093, B:48:0x009b, B:55:0x00a4, B:56:0x00ac, B:57:0x00ad, B:58:0x00b4), top: B:115:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a4 A[Catch: all -> 0x00b5, TRY_ENTER, TryCatch #2 {, blocks: (B:16:0x001e, B:18:0x0024, B:21:0x002a, B:45:0x008b, B:46:0x0093, B:48:0x009b, B:55:0x00a4, B:56:0x00ac, B:57:0x00ad, B:58:0x00b4), top: B:115:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fb  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String[] LIZLLL(java.lang.String[] r10, com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2315261FdB.LIZLLL(java.lang.String[], com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter, java.lang.Object):java.lang.String[]");
    }
}
