package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0BHp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C289860BHp<T> {
    public final String LIZ;
    public final String LIZIZ;
    public T LIZJ;
    public final Type LIZLLL;

    public C289860BHp() {
        throw null;
    }

    public String getName() {
        return this.LIZ;
    }

    public T LIZ() {
        return (T) C289870BHq.LIZIZ(this);
    }

    public void setDefaultValue(T t2) {
        this.LIZJ = t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LIZIZ(T t2) {
        Map<String, Map<String, Object>> map = C289870BHq.LIZ;
        String str = this.LIZIZ;
        if (t2 == 0) {
            C289870BHq.LIZ(str).edit().remove(getName()).apply();
            return;
        }
        Type type = this.LIZLLL;
        if (type == Boolean.class) {
            C289870BHq.LIZ(str).edit().putBoolean(getName(), ((Boolean) t2).booleanValue()).apply();
            return;
        }
        if (type == Integer.class) {
            C289870BHq.LIZ(str).edit().putInt(getName(), ((Integer) t2).intValue()).apply();
            return;
        }
        if (type == Float.class) {
            C289870BHq.LIZ(str).edit().putFloat(getName(), ((Float) t2).floatValue()).apply();
            return;
        }
        if (type == Long.class) {
            C289870BHq.LIZ(str).edit().putLong(getName(), ((Long) t2).longValue()).apply();
        } else if (type == Double.class) {
            C289870BHq.LIZ(str).edit().putString(getName(), String.valueOf(((Double) t2).doubleValue())).apply();
        } else if (type == String.class) {
            C289870BHq.LIZ(str).edit().putString(getName(), (String) t2).apply();
        } else {
            Map map2 = (Map) ((HashMap) C289870BHq.LIZ).get(str);
            if (map2 != null) {
                map2.put(getName(), t2);
            }
            C289870BHq.LIZ(str).edit().putString(getName(), GsonProtectorUtils.toJson(C289870BHq.LIZIZ, t2)).apply();
        }
    }

    public C289860BHp(String str, Type type) {
        this("tt_live_sdk", type, null, str);
    }

    public C289860BHp(String str, T t2) {
        this("tt_live_sdk", t2.getClass(), t2, str);
    }

    public C289860BHp(String str, String str2, T t2) {
        this(str, t2.getClass(), t2, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C289860BHp(String str, Type type, Object obj, String str2) {
        this.LIZIZ = str;
        this.LIZ = str2;
        this.LIZJ = obj;
        this.LIZLLL = type;
        if (obj == 0) {
            if (type != Integer.class && type != Short.class) {
                if (type == Long.class) {
                    this.LIZJ = (T) 0L;
                    return;
                }
                if (type == Double.class) {
                    this.LIZJ = (T) Double.valueOf(0.0d);
                    return;
                } else if (type == Float.class) {
                    this.LIZJ = (T) Float.valueOf(0.0f);
                    return;
                } else {
                    if (type != Boolean.class) {
                        return;
                    }
                    this.LIZJ = (T) Boolean.FALSE;
                    return;
                }
            }
            this.LIZJ = (T) 0;
        }
    }
}
