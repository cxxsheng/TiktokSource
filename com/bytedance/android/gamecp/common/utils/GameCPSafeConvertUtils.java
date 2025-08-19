package com.bytedance.android.gamecp.common.utils;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostMonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameCPSafeConvertUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static Boolean LIZIZ(final Object obj) {
        return (Boolean) LIZ("toSafeBoolean", obj, new Function0<Boolean>() { // from class: com.bytedance.android.gamecp.common.utils.GameCPSafeConvertUtils$toSafeBoolean$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean zBooleanValue;
                Object obj2 = obj;
                if (obj2 instanceof Boolean) {
                    zBooleanValue = ((Boolean) obj2).booleanValue();
                } else if (obj2 instanceof Number) {
                    if (!Intrinsics.areEqual(obj2, (Object) 0)) {
                        if (!Intrinsics.areEqual(obj2, (Object) 1)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("toSafeBoolean value=");
                            sb.append(obj);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                        zBooleanValue = true;
                    }
                    zBooleanValue = false;
                } else if (obj2 instanceof String) {
                    if (!Intrinsics.areEqual(obj2, "false")) {
                        if (!Intrinsics.areEqual(obj2, "true")) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("toSafeBoolean value=");
                            sb2.append((String) obj);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                        }
                        zBooleanValue = true;
                    }
                    zBooleanValue = false;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("toSafeBoolean value=");
                    sb3.append(obj);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb3));
                }
                return Boolean.valueOf(zBooleanValue);
            }
        });
    }

    public static Float LIZJ(final Object obj) {
        return (Float) LIZ("toSafeFloat", obj, new Function0<Float>() { // from class: com.bytedance.android.gamecp.common.utils.GameCPSafeConvertUtils$toSafeFloat$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                float fFloatValue;
                Object obj2 = obj;
                if (obj2 instanceof Number) {
                    fFloatValue = ((Number) obj2).floatValue();
                } else if (obj2 instanceof String) {
                    fFloatValue = (float) Double.parseDouble((String) obj2);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("toSafeFloat value=");
                    sb.append(obj);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                return Float.valueOf(fFloatValue);
            }
        });
    }

    public static Integer LIZLLL(final Object obj) {
        return (Integer) LIZ("toSafeInt", obj, new Function0<Integer>() { // from class: com.bytedance.android.gamecp.common.utils.GameCPSafeConvertUtils$toSafeInt$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int iIntValue;
                Object obj2 = obj;
                if (obj2 instanceof Number) {
                    iIntValue = ((Number) obj2).intValue();
                } else if (obj2 instanceof String) {
                    iIntValue = (int) Double.parseDouble((String) obj2);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("toSafeInt value = ");
                    sb.append(obj);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                return Integer.valueOf(iIntValue);
            }
        });
    }

    public static String LJ(Object obj) {
        return (String) LIZ("toSafeString", obj, new ALambdaS846S0100000_15(obj, 2));
    }

    public static Object LIZ(String str, Object obj, Function0 function0) {
        boolean z;
        if (obj != null) {
            try {
                return function0.invoke();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.GameCPSafeConvertUtils", "monitorConvert", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(thM1869exceptionOrNullimpl);
                        sb2.append('\n');
                        sb.append(StringBuilderCache.release(sb2));
                        StackTraceElement[] stackTrace = thM1869exceptionOrNullimpl.getStackTrace();
                        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                        int length = stackTrace.length;
                        int i = 0;
                        int i2 = 0;
                        while (i < length) {
                            StackTraceElement stackTraceElement = stackTrace[i];
                            int i3 = i2 + 1;
                            if (3 <= i2 && i2 < 21) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(stackTraceElement);
                                sb3.append('\n');
                                sb.append(StringBuilderCache.release(sb3));
                            }
                            i++;
                            i2 = i3;
                        }
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("origin_value", String.valueOf(obj));
                        linkedHashMap.put("type", str);
                        linkedHashMap.put("stack_trace", string);
                        HostProxy.getHostService().getLogService().logV3("dygame_tech_type_convert_error", linkedHashMap);
                        IHostMonitorService hostMonitorService = HostProxy.getHostService().getHostMonitorService();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", str);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("origin_value", String.valueOf(obj));
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("stack_trace", string);
                        hostMonitorService.monitorEvent("dygame_tech_type_convert_error", jSONObject, jSONObject2, jSONObject3);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return null;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.g.com.ut.GameCPSafeConvertUtils", "reportSafeConvertError", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        return null;
                    }
                }
                return null;
            }
        }
        return null;
    }
}
