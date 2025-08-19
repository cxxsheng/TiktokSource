package X;

import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.lang.reflect.Type;

/* renamed from: X.01Y2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Y2 {
    public Keva LIZ;
    public final String LIZIZ = "ttlive_sdk_keva_cache";

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T LIZ(String str, T t2, Type type) {
        String str2 = this.LIZIZ;
        if (this.LIZ == null) {
            this.LIZ = Keva.getRepo(str2);
        }
        String string = null;
        if (t2 instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) t2).booleanValue();
            Keva keva = this.LIZ;
            if (keva == null) {
                return null;
            }
            return (T) Boolean.valueOf(keva.getBoolean(str, zBooleanValue));
        }
        if (t2 instanceof Integer) {
            int iIntValue = ((Number) t2).intValue();
            Keva keva2 = this.LIZ;
            if (keva2 == null) {
                return null;
            }
            return (T) Integer.valueOf(keva2.getInt(str, iIntValue));
        }
        if (t2 instanceof String) {
            String str3 = (String) t2;
            Keva keva3 = this.LIZ;
            if (keva3 == null) {
                return null;
            }
            return (T) keva3.getString(str, str3);
        }
        if (t2 instanceof Long) {
            long jLongValue = ((Number) t2).longValue();
            Keva keva4 = this.LIZ;
            if (keva4 == null) {
                return null;
            }
            return (T) Long.valueOf(keva4.getLong(str, jLongValue));
        }
        if (t2 instanceof Float) {
            float fFloatValue = ((Number) t2).floatValue();
            Keva keva5 = this.LIZ;
            if (keva5 == null) {
                return null;
            }
            return (T) Float.valueOf(keva5.getFloat(str, fFloatValue));
        }
        if (t2 instanceof Double) {
            double dDoubleValue = ((Number) t2).doubleValue();
            Keva keva6 = this.LIZ;
            if (keva6 == null) {
                return null;
            }
            return (T) Double.valueOf(keva6.getDouble(str, dDoubleValue));
        }
        if (t2 instanceof byte[]) {
            byte[] bArr = (byte[]) t2;
            Keva keva7 = this.LIZ;
            if (keva7 == null) {
                return null;
            }
            return (T) keva7.getBytes(str, bArr);
        }
        Gson gson = new Gson();
        String json = GsonProtectorUtils.toJson(new Gson(), t2);
        Keva keva8 = this.LIZ;
        if (keva8 != null) {
            string = keva8.getString(str, json);
        }
        return (T) GsonProtectorUtils.fromJson(gson, string, type);
    }
}
