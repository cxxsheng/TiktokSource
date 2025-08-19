package com.bytedance.android.ec.core.event;

import X.InterfaceC342440DNv;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.event.BaseEventContext;
import com.bytedance.android.ec.core.event.eventdumper.EventParamProvider;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class BaseEventContext {
    public final HashMap<String, InterfaceC342440DNv> paramsMap = new HashMap<>();
    public final HashMap<String, String> extraParams = new HashMap<>();

    public final HashMap<String, String> getExtraParams() {
        return this.extraParams;
    }

    public final HashMap<String, InterfaceC342440DNv> getParamsMap() {
        return this.paramsMap;
    }

    public BaseEventContext() throws SecurityException {
        Field[] declaredFields = getClass().getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        for (final Field field : declaredFields) {
            Iterator it = ArrayIteratorKt.iterator(field.getDeclaredAnnotations());
            while (it.hasNext()) {
                Annotation annotation = (Annotation) it.next();
                if (annotation instanceof EventParamProvider) {
                    HashMap<String, InterfaceC342440DNv> map = this.paramsMap;
                    String strValue = ((EventParamProvider) annotation).value();
                    Intrinsics.checkNotNull(field);
                    map.put(strValue, new InterfaceC342440DNv(this, field) { // from class: X.0DSz
                        public final Field LIZ;
                        public final /* synthetic */ BaseEventContext LIZIZ;

                        @Override // X.InterfaceC342440DNv
                        public final Object getValue() {
                            return this.LIZ.get(this.LIZIZ);
                        }

                        {
                            Intrinsics.checkNotNullParameter(field, "field");
                            this.LIZIZ = this;
                            this.LIZ = field;
                            field.setAccessible(true);
                        }
                    });
                }
            }
        }
        Method[] declaredMethods = getClass().getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        for (final Method method : declaredMethods) {
            Iterator it2 = ArrayIteratorKt.iterator(method.getDeclaredAnnotations());
            while (it2.hasNext()) {
                Annotation annotation2 = (Annotation) it2.next();
                if (annotation2 instanceof EventParamProvider) {
                    HashMap<String, InterfaceC342440DNv> map2 = this.paramsMap;
                    String strValue2 = ((EventParamProvider) annotation2).value();
                    Intrinsics.checkNotNull(method);
                    map2.put(strValue2, new InterfaceC342440DNv(this, method) { // from class: X.0DT4
                        public final Method LIZ;
                        public final /* synthetic */ BaseEventContext LIZIZ;

                        @Override // X.InterfaceC342440DNv
                        public final Object getValue() {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ, this.LIZIZ, new Object[0]);
                        }

                        {
                            Intrinsics.checkNotNullParameter(method, "method");
                            this.LIZIZ = this;
                            this.LIZ = method;
                            method.setAccessible(true);
                        }
                    });
                }
            }
        }
    }

    public final void post(String eventName, Map<String, String>... params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        BaseMetricsEvent2 baseMetricsEvent2 = new BaseMetricsEvent2(params, eventName) { // from class: com.bytedance.android.ec.core.event.BaseEventContext.post.1
            {
                super(eventName);
                for (Map<String, String> map : params) {
                    if (map != null) {
                        appendParam(map);
                    }
                }
            }
        };
        baseMetricsEvent2.with(this);
        baseMetricsEvent2.post(null, null);
    }
}
