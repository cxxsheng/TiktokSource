package com.alibaba.fastjson.serializer;

import com.GlobalProxyLancet;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;

/* loaded from: classes49.dex */
public class AnnotationSerializer implements ObjectSerializer {
    public static AnnotationSerializer instance = new AnnotationSerializer();
    public static volatile Class sun_AnnotationType;
    public static volatile boolean sun_AnnotationType_error;
    public static volatile Method sun_AnnotationType_getInstance;
    public static volatile Method sun_AnnotationType_members;

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) {
        JSONException jSONException;
        Class<?>[] interfaces = obj.getClass().getInterfaces();
        if (interfaces.length == 1 && interfaces[0].isAnnotation()) {
            Class<?> cls = interfaces[0];
            if (sun_AnnotationType == null && !sun_AnnotationType_error) {
                try {
                    sun_AnnotationType = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.reflect.annotation.AnnotationType");
                } finally {
                }
            }
            if (sun_AnnotationType != null) {
                if (sun_AnnotationType_getInstance == null && !sun_AnnotationType_error) {
                    try {
                        sun_AnnotationType_getInstance = sun_AnnotationType.getMethod("getInstance", Class.class);
                    } finally {
                    }
                }
                if (sun_AnnotationType_members == null && !sun_AnnotationType_error) {
                    try {
                        sun_AnnotationType_members = sun_AnnotationType.getMethod("members", new Class[0]);
                    } finally {
                    }
                }
                if (sun_AnnotationType_getInstance != null && !sun_AnnotationType_error) {
                    try {
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                        try {
                            Map map = (Map) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sun_AnnotationType_members, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sun_AnnotationType_getInstance, null, new Object[]{cls}), new Object[0]);
                            JSONObject jSONObject = new JSONObject(map.size());
                            for (Map.Entry entry : map.entrySet()) {
                                try {
                                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke((Method) entry.getValue(), obj, new Object[0]);
                                } catch (IllegalAccessException | InvocationTargetException unused) {
                                }
                                jSONObject.put((String) entry.getKey(), JSON.toJSON(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke));
                            }
                            jSONSerializer.write(jSONObject);
                            return;
                        } finally {
                        }
                    } finally {
                    }
                }
                throw new JSONException("not support Type Annotation.");
            }
            throw new JSONException("not support Type Annotation.");
        }
    }
}
