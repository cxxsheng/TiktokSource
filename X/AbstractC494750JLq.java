package X;

import android.util.ArrayMap;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import org.json.JSONArray;

/* renamed from: X.0JLq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC494750JLq {
    public final BdpAppContext LIZ;
    public AbstractC494750JLq LIZIZ;

    public abstract JSONArray LIZ(JSONArray jSONArray, ArrayMap<String, String> arrayMap);

    public AbstractC494750JLq(BdpAppContext bdpAppContext) {
        this.LIZ = bdpAppContext;
    }

    public final JSONArray LIZIZ(JSONArray jSONArray, ArrayMap<String, String> arrayMap) {
        AbstractC494750JLq abstractC494750JLq;
        JSONArray jSONArrayLIZ = LIZ(jSONArray, arrayMap);
        if (jSONArrayLIZ != null && jSONArrayLIZ.length() > 0 && (abstractC494750JLq = this.LIZIZ) != null) {
            return abstractC494750JLq.LIZIZ(jSONArrayLIZ, arrayMap);
        }
        return jSONArrayLIZ;
    }
}
