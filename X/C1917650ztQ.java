package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ztQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1917650ztQ<T> {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final T LIZJ;
    public final transient boolean LIZLLL;

    static {
        new Object() { // from class: X.0ztS
        };
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final T LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1917650ztQ() {
        this(1, null, null, false);
    }

    public Map<String, Object> LIZ(Map<String, Object> defaultValue) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        T t2 = this.LIZJ;
        if (t2 instanceof Map) {
            map = (Map) t2;
        } else {
            map = null;
        }
        if (!this.LIZLLL && map != null) {
            return map;
        }
        Integer numValueOf = Integer.valueOf(this.LIZ);
        if (numValueOf != null && defaultValue.get("code") == null) {
            defaultValue.put("code", numValueOf);
        }
        String str = this.LIZIZ;
        if (str != null && defaultValue.get("msg") == null) {
            defaultValue.put("msg", str);
        }
        T t3 = this.LIZJ;
        if (t3 != null && defaultValue.get("data") == null) {
            defaultValue.put("data", t3);
        }
        return defaultValue;
    }

    public C1917650ztQ(int i, String str, T t2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = t2;
        this.LIZLLL = z;
    }
}
