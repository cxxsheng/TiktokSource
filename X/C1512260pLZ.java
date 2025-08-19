package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.BridgeMethodInfo;
import com.bytedance.sdk.bridge.BridgeParamInfo;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.SubscriberInfo;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.annotation.IBridgeModule;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0pLZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512260pLZ {
    public static final Map<Class<?>, SubscriberInfo> LIZ = new ConcurrentHashMap();

    public static SubscriberInfo LIZIZ(Class<?> cls) {
        try {
            return LIZ(cls);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.annotation.BridgeAnnotationHelper", "getSubscriberInfo", "java/lang/Exception", ProfileManager.VERSION);
            Logger.INSTANCE.e("BridgeAnnotationHelper", O.C("getSubscriberInfo error:", e.getMessage()));
            return null;
        }
    }

    public static SubscriberInfo LIZ(Class<?> cls) throws SecurityException {
        Object objValueOf;
        Class<?> cls2;
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getInfoByReflect - ");
        sb.append(cls.getSimpleName());
        logger.d("BridgeAnnotationHelper", StringBuilderCache.release(sb));
        SubscriberInfo subscriberInfo = new SubscriberInfo();
        LinkedList linkedList = new LinkedList();
        linkedList.add(cls);
        while (!linkedList.isEmpty()) {
            Class cls3 = (Class) linkedList.remove();
            Class<?>[] interfaces = cls3.getInterfaces();
            if (interfaces != null) {
                for (int i = 0; i < interfaces.length; i++) {
                    if (IBridgeModule.class.isAssignableFrom(interfaces[i]) && (cls2 = interfaces[i]) != IBridgeModule.class) {
                        linkedList.add(cls2);
                    }
                }
            }
            Class superclass = cls3.getSuperclass();
            boolean z = true;
            if (superclass != null) {
                String name = superclass.getName();
                if (!name.startsWith("java.") && !name.startsWith("javax.") && !name.startsWith("android.")) {
                    linkedList.add(superclass);
                }
            }
            SubscriberInfo subscriberInfo2 = (SubscriberInfo) ((ConcurrentHashMap) LIZ).get(cls3);
            if (subscriberInfo2 != null) {
                synchronized (subscriberInfo2) {
                    for (BridgeMethodInfo bridgeMethodInfo : subscriberInfo2.getMethodInfos()) {
                        if (!subscriberInfo.hasBridgeMethod(bridgeMethodInfo.getBridgeMethodName())) {
                            subscriberInfo.putMethodInfo(bridgeMethodInfo.getBridgeMethodName(), bridgeMethodInfo);
                        }
                    }
                }
            } else {
                SubscriberInfo subscriberInfo3 = new SubscriberInfo();
                Method[] declaredMethods = cls3.getDeclaredMethods();
                int length = declaredMethods.length;
                int i2 = 0;
                while (i2 < length) {
                    Method method = declaredMethods[i2];
                    BridgeMethod bridgeMethod = (BridgeMethod) method.getAnnotation(BridgeMethod.class);
                    if (bridgeMethod != null) {
                        String strValue = bridgeMethod.value();
                        if (!TextUtils.isEmpty(strValue) && !subscriberInfo.hasBridgeMethod(strValue)) {
                            method.setAccessible(z);
                            String strPrivilege = bridgeMethod.privilege();
                            String strSync = bridgeMethod.sync();
                            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            BridgeParamInfo[] bridgeParamInfoArr = new BridgeParamInfo[parameterAnnotations.length];
                            for (int i3 = 0; i3 < parameterAnnotations.length; i3++) {
                                int i4 = 0;
                                while (true) {
                                    Annotation[] annotationArr = parameterAnnotations[i3];
                                    if (i4 >= annotationArr.length) {
                                        break;
                                    }
                                    Annotation annotation = annotationArr[i4];
                                    if (annotation instanceof BridgeParam) {
                                        BridgeParam bridgeParam = (BridgeParam) annotation;
                                        Class<?> cls4 = parameterTypes[i3];
                                        String strValue2 = bridgeParam.value();
                                        if (cls4 != Integer.TYPE && cls4 != Integer.class) {
                                            if (cls4 == Long.TYPE) {
                                                objValueOf = Long.valueOf(bridgeParam.defaultLong());
                                            } else if (cls4 == Boolean.TYPE) {
                                                objValueOf = Boolean.valueOf(bridgeParam.defaultBoolean());
                                            } else if (cls4 == Double.TYPE) {
                                                objValueOf = Double.valueOf(bridgeParam.defaultDouble());
                                            } else if (cls4 == Float.TYPE) {
                                                objValueOf = Float.valueOf(bridgeParam.defaultFloat());
                                            } else if (cls4 == String.class) {
                                                objValueOf = bridgeParam.defaultString();
                                            } else {
                                                objValueOf = null;
                                            }
                                        } else {
                                            objValueOf = Integer.valueOf(bridgeParam.defaultInt());
                                        }
                                        bridgeParamInfoArr[i3] = new BridgeParamInfo(0, cls4, strValue2, objValueOf, bridgeParam.required());
                                    } else {
                                        if (annotation instanceof BridgeContext) {
                                            bridgeParamInfoArr[i3] = new BridgeParamInfo(1);
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                                if (bridgeParamInfoArr[i3] == null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("Bridge param must be Annotated! Please check the bridge method [");
                                    sb2.append(strValue);
                                    sb2.append("]");
                                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                                }
                            }
                            BridgeMethodInfo bridgeMethodInfo2 = new BridgeMethodInfo(method, strValue, strPrivilege, strSync, bridgeParamInfoArr);
                            subscriberInfo.putMethodInfo(strValue, bridgeMethodInfo2);
                            subscriberInfo3.putMethodInfo(strValue, bridgeMethodInfo2);
                        }
                    }
                    i2++;
                    z = true;
                }
                if (!subscriberInfo3.getMethodInfos().isEmpty()) {
                    ((ConcurrentHashMap) LIZ).put(cls3, subscriberInfo3);
                }
            }
        }
        return subscriberInfo;
    }
}
