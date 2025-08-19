package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.ss.videoarch.strategy.network.VeLSNetworkManager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Gua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434810Gua {
    public static String LIZ(String str) {
        if (TextUtils.equals(str, "RTMPlayer")) {
            return new VeLSNetworkManager().GetRTMPlayer();
        }
        if (TextUtils.equals(str, "LivePlayerSettings")) {
            return new VeLSNetworkManager().GetLivePlayerSettings();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("strategyName", str);
            String str2 = (String) LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(0, 51, "", jSONObject);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getStrategyConfigByName:");
            sb.append(str);
            sb.append(", config:");
            sb.append(str2);
            MyLog.i("PlayerStrategyConfig", StringBuilderCache.release(sb));
            return str2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.con1.PlayerStrategyConfig", "gstr3conbna", "org/json/JSONException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void LIZIZ(Object obj, JSONObject jSONObject) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObject.get(next) instanceof JSONObject) {
                    LIZIZ(obj.getClass().getDeclaredField(next).get(obj), (JSONObject) jSONObject.get(next));
                } else {
                    LIZJ(obj, jSONObject.get(next), next);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.con1.PlayerStrategyConfig", "parseConfigObject", "java/lang/Exception", ProfileManager.VERSION);
            MyLog.w("PlayerStrategyConfig", "parseConfigObject ex=");
        }
    }

    public static void LIZJ(Object obj, Object obj2, String str) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            Type genericType = declaredField.getGenericType();
            if ((genericType instanceof ParameterizedType) && ((ParameterizedType) genericType).getActualTypeArguments()[0] != null) {
                declaredField.setAccessible(true);
                Object obj3 = declaredField.get(obj);
                Method method = obj3.getClass().getMethod("setConfig", Object.class, Integer.TYPE);
                if (obj2 instanceof Double) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj3, new Object[]{Float.valueOf(BigDecimal.valueOf(((Double) obj2).doubleValue()).floatValue()), 8});
                    return;
                } else if (obj2 instanceof BigDecimal) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj3, new Object[]{Float.valueOf(((BigDecimal) obj2).floatValue()), 8});
                    return;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj3, new Object[]{obj2, 8});
                    return;
                }
            }
            if (obj2 instanceof Double) {
                declaredField.set(obj, Float.valueOf(BigDecimal.valueOf(((Double) obj2).doubleValue()).floatValue()));
            } else if (obj2 instanceof BigDecimal) {
                declaredField.set(obj, Float.valueOf(((BigDecimal) obj2).floatValue()));
            } else {
                declaredField.set(obj, obj2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.con1.PlayerStrategyConfig", "setConfigFieldValue", "java/lang/Exception", ProfileManager.VERSION);
            MyLog.d("PlayerStrategyConfig", "set config ex");
        }
    }
}
