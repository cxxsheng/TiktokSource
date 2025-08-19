package X;

import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1F5X, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F5X {
    public static final /* synthetic */ int LJ = 0;
    public final Integer LIZ;
    public final String LIZIZ;
    public final List<C1F5X> LIZJ;
    public final JSONObject LIZLLL;

    public C1F5X() {
        this(null, null, null, new JSONObject());
    }

    public final C2301611EwG LIZ(C1F5P info) {
        int iIntValue;
        C2305261F5d c2305261F5d;
        JSONArray jSONArrayLIZJ;
        Intrinsics.checkNotNullParameter(info, "info");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try match redirect rule: curRuleDetail: ");
        sb.append(this.LIZLLL);
        hybridLogger.i("AnnieXRedirectTag", StringBuilderCache.release(sb), null, null);
        Map<Integer, C1F5V> map = C1F5V.LIZ;
        Integer num = this.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        C1F5V c1f5u = C1F5V.LIZ.get(Integer.valueOf(iIntValue));
        if (c1f5u == null) {
            c1f5u = new C1F5U();
        }
        C2301611EwG c2301611EwG = null;
        if (!c1f5u.LIZ(this)) {
            return null;
        }
        C2305271F5e c2305271F5e = info.LJFF;
        if (c2305271F5e != null && (c2305261F5d = c2305271F5e.LIZ) != null && (jSONArrayLIZJ = c2305261F5d.LIZJ()) != null) {
            jSONArrayLIZJ.put(this.LIZ);
        }
        String str = this.LIZIZ;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            return new C2301611EwG(str);
        }
        List<C1F5X> list = this.LIZJ;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C2301611EwG c2301611EwGLIZ = ((C1F5X) it.next()).LIZ(info);
            if (c2301611EwGLIZ != null) {
                c2301611EwG = c2301611EwGLIZ;
            }
        }
        return c2301611EwG;
    }

    public C1F5X(Integer num, String str, List<C1F5X> list, JSONObject curRuleJSONObject) {
        Intrinsics.checkNotNullParameter(curRuleJSONObject, "curRuleJSONObject");
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = curRuleJSONObject;
    }
}
