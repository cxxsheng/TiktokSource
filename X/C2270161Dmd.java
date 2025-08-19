package X;

import O.O;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Dmd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270161Dmd {
    public static final boolean LIZ;
    public static final Object LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static Boolean LJ;
    public static Boolean LJFF;

    public static double LIZLLL(long j) {
        double d = j;
        return j > 0 ? d / 1000000.0d : d;
    }

    public static boolean LJIIIZ() {
        if (LJFF == null) {
            LJFF = Boolean.valueOf(TextUtils.equals(BdpAppInfoUtil.getInstance().getChannel(), "local_test"));
        }
        return LJFF.booleanValue();
    }

    static {
        boolean zDebug;
        if (!LJIIIZ()) {
            zDebug = false;
        } else if ("com.bytedance.miniapp.app".equals(BdpBaseApp.getApplication().getPackageName())) {
            zDebug = true;
        } else {
            zDebug = DebugUtil.debug();
        }
        LIZ = zDebug;
        LIZIZ = new Object();
        LIZJ = 0;
        LIZLLL = 0;
        LJ = null;
        LJFF = null;
    }

    public static boolean LJIIJ(String str) {
        if (str != null && str.trim().length() != 0) {
            return false;
        }
        return true;
    }

    public static <T> void LJIJI(Class<T> cls) {
        if (cls.isInterface()) {
            if (cls.getInterfaces().length <= 1) {
                return;
            } else {
                throw new IllegalArgumentException("API interfaces must only extend ipc interfaces.");
            }
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    public static Class<?> LJIJJ(Object obj) {
        if (obj != null) {
            Class<?>[] interfaces = obj.getClass().getInterfaces();
            if (interfaces.length == 1) {
                Class<?> cls = interfaces[0];
                if (cls.isAnnotationPresent(RemoteInterface.class)) {
                    return cls;
                }
                throw new IllegalArgumentException("Interface doesn't has @RemoteInterface annotation.");
            }
            throw new IllegalArgumentException("Remote object must extend just one interface.");
        }
        throw new NullPointerException("Object to (un)register must not be null.");
    }

    public static String LIZJ(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(th.getClass().getName());
        sb.append(": ");
        sb.append(th.getMessage());
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        sb2.append('\n');
        StackTraceElement[] stackTrace = th.getStackTrace();
        int iMin = Math.min(stackTrace.length, 5);
        for (int i = 0; i < iMin; i++) {
            sb2.append("\tat ");
            sb2.append(stackTrace[i]);
            sb2.append('\n');
        }
        return sb2.toString();
    }

    public static Object LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create new instance of class '");
        sb.append(str);
        sb.append("' catch error");
        String strRelease = StringBuilderCache.release(sb);
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).newInstance();
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.ip.ipc1", "cobjfclana", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            BdpLogger.e("IPC_Utils", strRelease, LIZJ(e));
            return null;
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.bdp.ip.ipc1", "cobjfclana", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            BdpLogger.e("IPC_Utils", strRelease, LIZJ(e2));
            return null;
        } catch (InstantiationException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.bdp.ip.ipc1", "cobjfclana", "java/lang/InstantiationException", ProfileManager.VERSION);
            BdpLogger.e("IPC_Utils", strRelease, LIZJ(e3));
            return null;
        }
    }

    public static String LJFF(Class<?> cls) {
        if (cls == Boolean.class) {
            return "boolean";
        }
        if (cls == Byte.class) {
            return "byte";
        }
        if (cls == Character.class) {
            return "char";
        }
        if (cls == Short.class) {
            return "short";
        }
        if (cls == Integer.class) {
            return "int";
        }
        if (cls == Long.class) {
            return "long";
        }
        if (cls == Float.class) {
            return "float";
        }
        if (cls == Double.class) {
            return "double";
        }
        if (cls == Void.class) {
            return "void";
        }
        if (cls == String.class) {
            return "String";
        }
        if (cls == JSONObject.class) {
            return "JSON";
        }
        if (cls == JSONArray.class) {
            return "JSONArray";
        }
        if (cls == Bundle.class) {
            return "Bundle";
        }
        return cls.getSimpleName();
    }

    public static Class<?> LJI(Type type) {
        if (type != null) {
            if (type instanceof Class) {
                return (Class) type;
            }
            if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                if (rawType instanceof Class) {
                    return (Class) rawType;
                }
                throw new IllegalArgumentException();
            }
            if (type instanceof GenericArrayType) {
                return Array.newInstance(LJI(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
            }
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                return LJI(((WildcardType) type).getUpperBounds()[0]);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected a Class, ParameterizedType, or GenericArrayType, but <");
            sb.append(type);
            sb.append("> is of type ");
            sb.append(type.getClass().getName());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        throw new NullPointerException("type == null");
    }

    public static boolean LJIIIIZZ(Type type) {
        String name;
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (LJIIIIZZ(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            return LJIIIIZZ(((GenericArrayType) type).getGenericComponentType());
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return true;
        }
        if (type == null) {
            name = "null";
        } else {
            name = type.getClass().getName();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected a Class, ParameterizedType, or GenericArrayType, but <");
        sb.append(type);
        sb.append("> is of type ");
        sb.append(name);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static String LJIJ(Method method) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(method.getName());
        sb.append('(');
        Class<?>[] parameterTypes = method.getParameterTypes();
        StringBuilder sb2 = new StringBuilder();
        int length = parameterTypes.length;
        if (length == 0) {
            string = sb2.toString();
        } else {
            sb2.append(LJFF(parameterTypes[0]));
            for (int i = 1; i < length; i++) {
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(LJFF(parameterTypes[i]));
            }
            string = sb2.toString();
        }
        sb.append(string);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(int r22) {
        /*
            android.app.Application r1 = com.bytedance.bdp.appbase.BdpBaseApp.getApplication()
            java.lang.String r0 = "activity"
            java.lang.Object r8 = r1.getSystemService(r0)
            android.app.ActivityManager r8 = (android.app.ActivityManager) r8
            r1 = 101303(0x18bb7, float:1.41956E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8)
            r12 = 0
            if (r0 != 0) goto L88
            java.lang.Object[] r9 = new java.lang.Object[r12]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8, r9)
            if (r0 != 0) goto L88
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/util/List;"
            r11.<init>(r12, r0)
            r0 = 2109524331(0x7dbcc96b, float:3.1367586E37)
            r11.setHashTokenValue(r0)
            r11.psm = r12
            r5 = 101303(0x18bb7, float:1.41956E-40)
            java.lang.String r6 = "android/app/ActivityManager"
            java.lang.String r7 = "getRunningAppProcesses"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L70
            java.lang.String r6 = "android/app/ActivityManager"
            java.lang.String r7 = "getRunningAppProcesses"
            java.lang.Object r10 = r1.getReturnValue()
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r3 = r1.getReturnValue()
            java.util.List r3 = (java.util.List) r3
        L56:
            r2 = 1
            r4 = r22
            if (r3 == 0) goto L8d
            java.util.Iterator r1 = r3.iterator()
        L5f:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L8d
            java.lang.Object r0 = r1.next()
            android.app.ActivityManager$RunningAppProcessInfo r0 = (android.app.ActivityManager.RunningAppProcessInfo) r0
            int r0 = r0.pid
            if (r4 != r0) goto L5f
            return r2
        L70:
            java.util.List r3 = r8.getRunningAppProcesses()
            java.lang.String r15 = "android/app/ActivityManager"
            java.lang.String r16 = "getRunningAppProcesses"
            r21 = 1
            r13 = r4
            r14 = r5
            r17 = r8
            r18 = r9
            r19 = r3
            r20 = r11
            r13.postInvoke(r14, r15, r16, r17, r18, r19, r20, r21)
            goto L56
        L88:
            java.util.List r3 = r8.getRunningAppProcesses()
            goto L56
        L8d:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cannot find processID of '"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = "', currentProcessInfo size="
            r1.append(r0)
            if (r3 != 0) goto Lb2
            r0 = 0
        La3:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r12] = r0
            java.lang.String r0 = "IPC_Utils"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r2)
            return r12
        Lb2:
            int r0 = r3.size()
            goto La3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2270161Dmd.LIZIZ(int):boolean");
    }

    public static byte LJII(Class<?> cls) {
        if (cls != Byte.TYPE && cls != Byte.class) {
            if (cls != Short.TYPE && cls != Short.class) {
                if (cls != Integer.TYPE && cls != Integer.class) {
                    if (cls != Long.TYPE && cls != Long.class) {
                        if (cls != Float.TYPE && cls != Float.class) {
                            if (cls != Double.TYPE && cls != Double.class) {
                                if (cls != Boolean.TYPE && cls != Boolean.class) {
                                    if (cls != Character.TYPE && cls != Character.class) {
                                        if (cls == byte[].class) {
                                            return (byte) 9;
                                        }
                                        if (cls == short[].class) {
                                            return (byte) 10;
                                        }
                                        if (cls == int[].class) {
                                            return (byte) 11;
                                        }
                                        if (cls == long[].class) {
                                            return (byte) 12;
                                        }
                                        if (cls == float[].class) {
                                            return (byte) 13;
                                        }
                                        if (cls == double[].class) {
                                            return (byte) 14;
                                        }
                                        if (cls == boolean[].class) {
                                            return (byte) 15;
                                        }
                                        if (cls == char[].class) {
                                            return (byte) 16;
                                        }
                                        if (cls == String.class) {
                                            return (byte) 17;
                                        }
                                        if (cls == String[].class) {
                                            return (byte) 18;
                                        }
                                        if (cls == CharSequence.class) {
                                            return (byte) 19;
                                        }
                                        if (cls == CharSequence[].class) {
                                            return (byte) 20;
                                        }
                                        if (cls != null) {
                                            if (Parcelable.class.isAssignableFrom(cls)) {
                                                return (byte) 21;
                                            }
                                            if (Parcelable[].class.isAssignableFrom(cls)) {
                                                return (byte) 22;
                                            }
                                            if (List.class.isAssignableFrom(cls)) {
                                                return (byte) 23;
                                            }
                                            if (Map.class.isAssignableFrom(cls)) {
                                                return (byte) 24;
                                            }
                                        }
                                        if (cls == JSONObject.class) {
                                            return (byte) 25;
                                        }
                                        if (cls == JSONArray.class) {
                                            return (byte) 26;
                                        }
                                        return (byte) 0;
                                    }
                                    return (byte) 8;
                                }
                                return (byte) 7;
                            }
                            return (byte) 6;
                        }
                        return (byte) 5;
                    }
                    return (byte) 4;
                }
                return (byte) 3;
            }
            return (byte) 2;
        }
        return (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01cc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.reflect.Method r13) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2270161Dmd.LIZ(java.lang.reflect.Method):void");
    }

    public static void LJIIJJI(Context context, String str) {
        BdpLogger.e("IPC_BdpIPC", str);
        if (LJIIIZ() && LIZ) {
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            if (str == null) {
                str = "";
            }
            toastUtils.showToast(context, str, 1);
        }
    }

    public static Pair<String, String> LJIIZILJ(Class<?> cls, boolean z) {
        String name;
        String name2;
        RemoteInterface remoteInterface = (RemoteInterface) cls.getAnnotation(RemoteInterface.class);
        if (z) {
            name = cls.getSimpleName();
        } else {
            name = cls.getName();
        }
        if (remoteInterface != null && !remoteInterface.implementClass().isAssignableFrom(Void.class)) {
            name2 = remoteInterface.implementClass().getName();
        } else {
            name2 = "";
        }
        return Pair.create(name, name2);
    }

    public static void LJIIL(String str, String str2, String str3, String str4) {
        BdpLogger.e("IPC_Utils", str4);
        LJIILJJIL("method_define_invalid", str, str2, str3);
    }

    public static void LJIILJJIL(final String str, final String str2, final String str3, final String str4) {
        Runnable runnable = new Runnable() { // from class: X.0Hxu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str5;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                Application application = BdpBaseApp.getApplication();
                boolean zCheckProcessExist = ProcessUtil.checkProcessExist(application, application.getPackageName());
                try {
                    jSONObject.put(PushMessageHelper.ERROR_TYPE, str);
                    jSONObject.put("target_class", str2);
                    jSONObject.put("method_name", str3);
                    if (zCheckProcessExist) {
                        str5 = "true";
                    } else {
                        str5 = "false";
                    }
                    jSONObject.put("is_main_process_alive", str5);
                    jSONObject.put("exception_type", str4);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp.ip.IpcUtils$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("IPC_Utils", "monitorError catch json exception", e);
                }
                BdpLogger.e("IPC_Utils", O.C("#monitorError error_type=", str, " target_class=", str2, " method_name=", str3, " exception_type=", str4, " is_main_process_alive=", Boolean.valueOf(zCheckProcessExist)));
                BdpAppMonitor.event(null, "mp_ipc_error", jSONObject, jSONObject2, new JSONObject());
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static void LJIILL(String str, boolean z, long j, long j2, long j3, long j4) throws JSONException {
        LJIILLIIL(str, z, true, j, -1L, j2, j3, j4, -1L);
    }

    public static void LJIILIIL(final long j, final long j2, final String str, final String str2, final String str3, final boolean z, final boolean z2, final boolean z3) {
        if (Math.random() > 0.1d) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.0Hxt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str4;
                Object obj;
                Object obj2;
                if (C2270161Dmd.LJ == null) {
                    C2270161Dmd.LJ = Boolean.valueOf(ProcessUtil.isMainProcess(BdpBaseApp.getApplication()));
                }
                boolean zBooleanValue = C2270161Dmd.LJ.booleanValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("calling monitorBindResult, target=");
                sb.append(str);
                sb.append(", bindSuccess=");
                sb.append(str2);
                sb.append(", scene=");
                sb.append(str3);
                sb.append(", duration=");
                sb.append(j);
                sb.append(", use=");
                sb.append(z);
                sb.append(", firstBind=");
                sb.append(z2);
                sb.append(", targetAlive=");
                sb.append(z3);
                sb.append(", mainProcess=");
                sb.append(zBooleanValue);
                sb.append(", bindTimeFromLaunch=");
                sb.append(j2 / 1000.0d);
                sb.append("s");
                BdpLogger.i("IPC_Utils_monitor", StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("target_process", str);
                    jSONObject.put("get_binder_scene", str3);
                    jSONObject.put("bind_success", str2);
                    if (zBooleanValue) {
                        str4 = "main";
                    } else {
                        str4 = "child";
                    }
                    jSONObject.put("current_process", str4);
                    String str5 = "true";
                    if (z) {
                        obj = "true";
                    } else {
                        obj = "false";
                    }
                    jSONObject.put("whether_to_use", obj);
                    if (z2) {
                        obj2 = "true";
                    } else {
                        obj2 = "false";
                    }
                    jSONObject.put("first_time_bind", obj2);
                    if (!z3) {
                        str5 = "false";
                    }
                    jSONObject.put("target_process_alive", str5);
                    jSONObject2.put("duration", j);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp.ip.IpcUtils$4", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("IPC_Utils", "monitor bind result catch error", e);
                }
                BdpAppMonitor.event(null, "mp_ipc_bind_result", jSONObject, jSONObject2, new JSONObject());
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019 A[Catch: all -> 0x01a1, TryCatch #0 {, blocks: (B:6:0x0008, B:7:0x000e, B:9:0x0019, B:11:0x0023), top: B:50:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILLIIL(java.lang.String r18, boolean r19, boolean r20, long r21, long r23, long r25, long r27, long r29, long r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2270161Dmd.LJIILLIIL(java.lang.String, boolean, boolean, long, long, long, long, long, long):void");
    }
}
