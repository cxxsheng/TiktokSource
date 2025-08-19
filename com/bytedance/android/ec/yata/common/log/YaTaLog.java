package com.bytedance.android.ec.yata.common.log;

import X.C363580E7d;
import com.bytedance.android.ec.yata.common.init.IYataSdkConfig;
import com.bytedance.android.ec.yata.common.init.YataSDK;
import com.bytedance.android.ec.yata.common.utils.YataThreadExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS136S1200000_7;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class YaTaLog {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static final YaTaLog INSTANCE = new YaTaLog();
    public static boolean LJ = true;

    public static IYataLogInterface LJFF() {
        YataSDK.INSTANCE.getClass();
        IYataSdkConfig iYataSdkConfigLIZ = YataSDK.LIZ();
        if (iYataSdkConfigLIZ != null) {
            return iYataSdkConfigLIZ.log();
        }
        return null;
    }

    public final void setEnableAssert(boolean z) {
        LIZIZ = z;
    }

    public final void setEnableOpenLog(boolean z) {
        LIZ = z;
    }

    public static void LJIIIIZZ(Function0 function0) throws JSONException {
        IYataLogInterface iYataLogInterfaceLog;
        YataSDK.INSTANCE.getClass();
        if (YataSDK.LIZIZ()) {
            JSONObject jSONObject = (JSONObject) function0.invoke();
            if (jSONObject.opt("biz_code") == null) {
                String str = C363580E7d.LIZ;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("biz_code", str);
            }
            IYataSdkConfig iYataSdkConfigLIZ = YataSDK.LIZ();
            if (iYataSdkConfigLIZ != null && (iYataLogInterfaceLog = iYataSdkConfigLIZ.log()) != null) {
                iYataLogInterfaceLog.LIZJ(jSONObject);
            }
        }
    }

    @Deprecated(message = "废弃，不要直接使用", replaceWith = @ReplaceWith(expression = "YaTaLog.assertBaseDataType", imports = {}))
    public static Pair LJIIJJI(Map map) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                YaTaLog yaTaLog = INSTANCE;
                Object value = entry.getValue();
                yaTaLog.getClass();
                Pair pairLJIIJ = LJIIJ(value);
                if (!((Boolean) pairLJIIJ.getFirst()).booleanValue()) {
                    return new Pair(Boolean.FALSE, pairLJIIJ.getSecond());
                }
            }
            return new Pair(Boolean.TRUE, "");
        }
        return new Pair(Boolean.TRUE, "");
    }

    public static Pair LJIIJ(Object obj) {
        Pair pair;
        if (obj != null) {
            if (!(obj instanceof String) && !(obj instanceof Boolean) && !(obj instanceof Number)) {
                if (obj instanceof List) {
                    Iterator it = ((List) obj).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            INSTANCE.getClass();
                            Pair pairLJIIJ = LJIIJ(next);
                            if (!((Boolean) pairLJIIJ.getFirst()).booleanValue()) {
                                pair = new Pair(Boolean.FALSE, pairLJIIJ.getSecond());
                                break;
                            }
                        } else {
                            pair = new Pair(Boolean.TRUE, "");
                            break;
                        }
                    }
                    if (!((Boolean) pair.getFirst()).booleanValue()) {
                        return new Pair(Boolean.FALSE, pair.getSecond());
                    }
                    return new Pair(Boolean.TRUE, "");
                }
                if (obj instanceof Map) {
                    Pair pairLJIIJJI = LJIIJJI((Map) obj);
                    if (!((Boolean) pairLJIIJJI.getFirst()).booleanValue()) {
                        return new Pair(Boolean.FALSE, pairLJIIJJI.getSecond());
                    }
                    return new Pair(Boolean.TRUE, "");
                }
                return new Pair(Boolean.FALSE, obj.getClass().getSimpleName());
            }
            return new Pair(Boolean.TRUE, "");
        }
        return new Pair(Boolean.TRUE, "");
    }

    public static void LIZJ(String str, Function0 function0) {
        if (LIZ) {
            YataThreadExtKt.LIZIZ(new ALambdaS183S1100000_7(str, function0, 4));
        }
    }

    public static void LJI(String str, Function0 function0) {
        if (LIZ) {
            YataThreadExtKt.LIZIZ(new ALambdaS183S1100000_7(str, function0, 5));
        }
    }

    public static void LJIIIZ(String str, Function0 function0) {
        if (LIZ) {
            YataThreadExtKt.LIZIZ(new ALambdaS183S1100000_7(str, function0, 6));
        }
    }

    public static void LJII(Function0 function0, Throwable th) {
        if (LIZJ) {
            YataSDK.INSTANCE.getClass();
            if (YataSDK.LIZIZ()) {
                YataThreadExtKt.LIZJ(new ALambdaS532S0200000_7(function0, th, 15));
            }
        }
    }

    public final void d(String str, Function0<String> function0) {
        if (LIZ) {
            YataSDK.INSTANCE.getClass();
            if (YataSDK.LIZIZ()) {
                YataThreadExtKt.LIZIZ(new ALambdaS183S1100000_7(str, function0, 3));
            }
        }
    }

    public static void LIZ(String str, Map map) {
        if (LIZIZ) {
            YataSDK.INSTANCE.getClass();
            if (YataSDK.LIZIZ()) {
                Pair pairLJIIJJI = LJIIJJI(map);
                if (!((Boolean) pairLJIIJJI.getFirst()).booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SDK内部不支持该数据类型");
                    sb.append((String) pairLJIIJJI.getSecond());
                    sb.append("  触发场景:");
                    sb.append(str);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public static void LIZIZ(String str, String str2) {
        if (LIZIZ) {
            YataSDK.INSTANCE.getClass();
            if (YataSDK.LIZIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(' ');
                sb.append(str2);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(' ');
        sb2.append(str2);
        LJ(str, str2, new Exception(StringBuilderCache.release(sb2)));
    }

    public static void LIZLLL(String str, Function0 function0, Throwable th) {
        if (LIZ) {
            YataThreadExtKt.LIZIZ(new ALambdaS136S1200000_7(str, function0, th, 1));
        }
    }

    public static void LJ(String str, String str2, Throwable th) {
        IYataLogInterface iYataLogInterfaceLJFF;
        if (LJ && (iYataLogInterfaceLJFF = LJFF()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(' ');
            sb.append(str2);
            iYataLogInterfaceLJFF.ensureNotReachHere(th, StringBuilderCache.release(sb));
        }
        LIZLLL(str, new ALambdaS105S1000000_7(str2, 37), th);
    }
}
