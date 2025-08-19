package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.krouter.IKRouterEnv;
import com.bytedance.kmp.krouter.KRoutePage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0FYF, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FYF {
    public C0FYF() {
        Intrinsics.checkNotNullParameter(new Object() { // from class: X.0FYR
        }, "<this>");
        ReentrantLock reentrantLock = C0FYO.LIZ;
        reentrantLock.lock();
        try {
            if (C0FYO.LIZIZ) {
                return;
            }
            C0FYO.LIZIZ = true;
            try {
                try {
                    IKRouterEnv iKRouterEnv = (IKRouterEnv) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKRouterEnv.class));
                    if (iKRouterEnv != null) {
                        C396140FYj.LIZIZ(new ALambdaS892S0100000_8(iKRouterEnv, 102));
                    }
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("kouter.init.KRouterInitialization");
                    Method[] methods = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethods();
                    Intrinsics.checkNotNullExpressionValue(methods, "clazz.methods");
                    int length = methods.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            Method method = methods[i];
                            if (Intrinsics.areEqual(method.getName(), "init")) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("INSTANCE").get(null), new Object[0]);
                                break;
                            }
                            i++;
                        } else {
                            C373820EeP.LIZIZ(C373820EeP.LIZ, "未找到 init 方法");
                            break;
                        }
                    }
                } catch (ClassNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.b.km.krouter.KRouter_androidKt", "in", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                    C373820EeP c373820EeP = C373820EeP.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("未找到指定的类: ");
                    sb.append(e.getMessage());
                    C373820EeP.LIZIZ(c373820EeP, StringBuilderCache.release(sb));
                } catch (NoSuchFieldException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.km.krouter.KRouter_androidKt", "in", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    C373820EeP c373820EeP2 = C373820EeP.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("未找到指定的字段，可能该类不是单例: ");
                    sb2.append(e2.getMessage());
                    C373820EeP.LIZIZ(c373820EeP2, StringBuilderCache.release(sb2));
                }
            } catch (IllegalAccessException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.km.krouter.KRouter_androidKt", "in", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                C373820EeP c373820EeP3 = C373820EeP.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("无法访问字段或方法: ");
                sb3.append(e3.getMessage());
                C373820EeP.LIZIZ(c373820EeP3, StringBuilderCache.release(sb3));
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.km.krouter.KRouter_androidKt", "in", "java/lang/Exception", ProfileManager.VERSION);
                C373820EeP c373820EeP4 = C373820EeP.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("发生其他错误: ");
                sb4.append(e4.getMessage());
                C373820EeP.LIZIZ(c373820EeP4, StringBuilderCache.release(sb4));
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public static String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String str = C0F90.LIZ.LJJJJZ().get(key);
            if (str == null) {
                return "";
            }
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.km.krouter.KPlatformRoute", "getStringParam", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static void LIZIZ(Function1 function1) {
        Object objNewInstance;
        C0FYQ c0fyq;
        C0FYI c0fyi = new C0FYI();
        function1.invoke(c0fyi);
        C373820EeP c373820EeP = C373820EeP.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("all KRouter uri: ");
        C0FYH c0fyh = C0FYH.LIZ;
        Map<String, Pair<KClass<KRoutePage>, C0FYQ>> map = C0FYH.LIZIZ;
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) map).keySet(), ", ", null, null, 0, null, null, 62, null));
        C373820EeP.LIZ(c373820EeP, StringBuilderCache.release(sb));
        String uri = c0fyi.LIZ;
        Intrinsics.checkNotNullParameter(c0fyh, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!map.containsKey(uri)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("uri: ");
            sb2.append(c0fyi.LIZ);
            sb2.append(" is not KPage, use platform route bridge");
            C373820EeP.LIZ(c373820EeP, StringBuilderCache.release(sb2));
            C0F90.LIZ.LJJJLZIJ(c0fyi.LIZ, c0fyi.LIZIZ, c0fyi.LIZJ, c0fyi.LIZLLL, c0fyi.LJ);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("uri: ");
        sb3.append(c0fyi.LIZ);
        sb3.append(" is KPage, use KRouter");
        C373820EeP.LIZ(c373820EeP, StringBuilderCache.release(sb3));
        String uri2 = c0fyi.LIZ;
        Intrinsics.checkNotNullParameter(uri2, "uri");
        Pair pair = (Pair) ((LinkedHashMap) map).get(uri2);
        KRoutePage kRoutePage = null;
        if (pair != null && (c0fyq = (C0FYQ) pair.getSecond()) != null) {
            objNewInstance = c0fyq.newInstance();
        } else {
            objNewInstance = null;
        }
        if ((objNewInstance instanceof KRoutePage) && (kRoutePage = (KRoutePage) objNewInstance) != null) {
            kRoutePage.LIZ = uri2;
            c0fyi.LIZIZ("krouter-builtin_is_from_kmp_key", true);
            String strValueOf = String.valueOf(System.currentTimeMillis());
            c0fyi.LIZ("builtIn_singleton_paramKey", strValueOf);
            C0FYE.LIZ.put(strValueOf, kRoutePage);
            C0F32 c0f32LJIIIZ = kRoutePage.LJIIIZ();
            Intrinsics.checkNotNullParameter(c0f32LJIIIZ, "<this>");
            c0fyi.LIZIZ("krouter-builtin_immersion_status_bar_key", c0f32LJIIIZ.LIZIZ.LIZ);
            c0f32LJIIIZ.LIZIZ.getClass();
            c0fyi.LIZIZ.put("krouter-builtin_status_bar_color_key", Long.valueOf(0));
            c0f32LJIIIZ.LIZIZ.getClass();
            c0fyi.LIZIZ("krouter-builtin_auto_status_bar_dark_mode_enabled_key", true);
            c0fyi.LIZ("krouter-builtin_transition_type_key", c0f32LJIIIZ.LIZ.LIZ.name());
            c0fyi.LIZIZ.put("krouter-builtin_transition_duration_key", Long.valueOf(c0f32LJIIIZ.LIZ.LIZIZ));
            C0F90.LIZ.LJJJLZIJ(C396140FYj.LIZ.LIZ(), c0fyi.LIZIZ, c0fyi.LIZJ, c0fyi.LIZLLL, c0fyi.LJ);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Platform Page: ");
        sb4.append(kRoutePage);
        sb4.append(" is not found");
        C373820EeP.LIZIZ(c373820EeP, StringBuilderCache.release(sb4));
    }
}
