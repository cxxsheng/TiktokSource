package X;

import android.database.Cursor;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0H3P, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H3P {
    public final Map<String, C0H3R> LIZ;

    public C0H3P() {
        HashMap map = new HashMap();
        this.LIZ = map;
        map.put("strategy_log", new C0H3R() { // from class: X.0H3Q
            public static int LIZIZ(Cursor cursor, String str) {
                if (HeliosOptimize.shouldSkip(104503, cursor)) {
                    return cursor.getColumnIndex(str);
                }
                Object[] objArr = {str};
                if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                    return cursor.getColumnIndex(str);
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                extraInfo.setHashTokenValue(-2040276772);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                }
                int columnIndex = cursor.getColumnIndex(str);
                heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                return columnIndex;
            }

            @Override // X.C0H3R
            public final JSONObject LIZ(Cursor cursor) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    int iLIZIZ = LIZIZ(cursor, "strategy_key");
                    if (iLIZIZ >= 0) {
                        jSONObject.put("strategy_key", cursor.getString(iLIZIZ));
                        if (LIZIZ(cursor, "count") >= 0) {
                            jSONObject.put("count", cursor.getFloat(r0));
                        } else {
                            jSONObject.put("count", 0);
                        }
                        if (LIZIZ(cursor, "value_index") >= 0) {
                            jSONObject.put("value_index", cursor.getFloat(r0));
                        } else {
                            jSONObject.put("value_index", 0);
                        }
                        if (LIZIZ(cursor, "cost_time") >= 0) {
                            jSONObject.put("cost_time", cursor.getFloat(r0));
                        } else {
                            jSONObject.put("cost_time", 0);
                        }
                        if (LIZIZ(cursor, "mode") >= 0) {
                            jSONObject.put("mode", cursor.getFloat(r0));
                        } else {
                            jSONObject.put("mode", 0);
                        }
                        if (LIZIZ(cursor, "libraid") >= 0) {
                            jSONObject.put("libraid", cursor.getFloat(r0));
                        } else {
                            jSONObject.put("libraid", 0);
                        }
                        if (LIZIZ(cursor, "strategy_version") >= 0) {
                            jSONObject.put("strategy_version", cursor.getFloat(r0));
                        } else {
                            jSONObject.put("strategy_version", 0);
                        }
                        int iLIZIZ2 = LIZIZ(cursor, "logid");
                        if (iLIZIZ2 >= 0) {
                            jSONObject.put("logid", cursor.getString(iLIZIZ2));
                            return jSONObject;
                        }
                        jSONObject.put("logid", "");
                        return jSONObject;
                    }
                    return jSONObject;
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return jSONObject;
                }
            }
        });
        map.put("feature", new C0H3R() { // from class: X.0H3O
            public static int LIZIZ(Cursor cursor, String str) {
                if (HeliosOptimize.shouldSkip(104503, cursor)) {
                    return cursor.getColumnIndex(str);
                }
                Object[] objArr = {str};
                if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                    return cursor.getColumnIndex(str);
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                extraInfo.setHashTokenValue(-1229750335);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                }
                int columnIndex = cursor.getColumnIndex(str);
                heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                return columnIndex;
            }

            @Override // X.C0H3R
            public final JSONObject LIZ(Cursor cursor) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("feature", cursor.getString(LIZIZ(cursor, "feature")));
                    jSONObject.put("number", cursor.getDouble(LIZIZ(cursor, "number")));
                    jSONObject.put("string", cursor.getString(LIZIZ(cursor, "string")));
                    jSONObject.put("time", cursor.getLong(LIZIZ(cursor, "time")));
                    return jSONObject;
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return jSONObject;
                }
            }
        });
    }
}
