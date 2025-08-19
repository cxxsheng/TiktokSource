package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.19ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21696819ox {
    public static Map<String, Method> LIZ(Class<?> cls, String str) throws NoSuchMethodException, SecurityException {
        char c;
        int i;
        char c2;
        Method method;
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
            } catch (Exception e) {
                e = e;
                c = 1;
                i = 2;
                c2 = 0;
            }
            try {
                Class<?> clsLIZJ = TTWebContext.getInstance().LIZIZ.LIZJ(str, true);
                if (clsLIZJ == null) {
                    return new HashMap();
                }
                for (Method method2 : cls.getMethods()) {
                    try {
                        String name = method2.getName();
                        Class<?>[] parameterTypes = method2.getParameterTypes();
                        if (parameterTypes.length == 0) {
                            method = clsLIZJ.getMethod(name, new Class[0]);
                        } else if (parameterTypes.length == 1) {
                            method = clsLIZJ.getMethod(name, parameterTypes[0]);
                        } else if (parameterTypes.length == 2) {
                            method = clsLIZJ.getMethod(name, parameterTypes[0], parameterTypes[1]);
                        } else if (parameterTypes.length == 3) {
                            method = clsLIZJ.getMethod(name, parameterTypes[0], parameterTypes[1], parameterTypes[2]);
                        } else if (parameterTypes.length == 4) {
                            method = clsLIZJ.getMethod(name, parameterTypes[0], parameterTypes[1], parameterTypes[2], parameterTypes[3]);
                        } else if (parameterTypes.length == 5) {
                            method = clsLIZJ.getMethod(name, parameterTypes[0], parameterTypes[1], parameterTypes[2], parameterTypes[3], parameterTypes[4]);
                        } else if (parameterTypes.length == 6) {
                            method = clsLIZJ.getMethod(name, parameterTypes[0], parameterTypes[1], parameterTypes[2], parameterTypes[3], parameterTypes[4], parameterTypes[5]);
                        } else if (parameterTypes.length == 7) {
                            method = clsLIZJ.getMethod(name, parameterTypes[0], parameterTypes[1], parameterTypes[2], parameterTypes[3], parameterTypes[4], parameterTypes[5], parameterTypes[6]);
                        } else {
                            method = null;
                        }
                        if (method != null) {
                            try {
                                if (map.containsKey(method2.getName())) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Not support override : ");
                                    sb.append(cls.getName());
                                    sb.append("::");
                                    sb.append(method2.getName());
                                    C21704119q8.LIZLLL("TT_WEBVIEW", StringBuilderCache.release(sb));
                                }
                                map.put(method2.getName(), method);
                            } catch (Exception e2) {
                                e = e2;
                                CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.InterfaceUtils", "ReflectNameToMethod", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str);
                                sb2.append(" NoSuchMethodException: ");
                                sb2.append(method2.getName());
                                C21704119q8.LIZLLL("TT_WEBVIEW", StringBuilderCache.release(sb2));
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Initializing the ");
                sb3.append(cls.getName());
                sb3.append(" nameToMethod map takes ");
                sb3.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                sb3.append(" milliseconds");
                C21704119q8.LIZLLL("TT_WEBVIEW", StringBuilderCache.release(sb3));
                return map;
            } catch (Exception e4) {
                e = e4;
                i = 2;
                c2 = 0;
                c = 1;
                CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.InterfaceUtils", "ReflectNameToMethod", "java/lang/Exception", ProfileManager.VERSION);
                String[] strArr = new String[i];
                strArr[c2] = "TT_WEBVIEW";
                strArr[c] = e.toString();
                C21704119q8.LIZLLL(strArr);
                return map;
            }
        } catch (NoClassDefFoundError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ly.we.uti.InterfaceUtils", "ReflectNameToMethod", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
            C21704119q8.LIZLLL("TT_WEBVIEW", e5.toString());
            return map;
        }
    }
}
