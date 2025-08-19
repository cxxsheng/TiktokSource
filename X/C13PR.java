package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.13PR, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13PR {
    public JsonArray LIZ;
    public JsonArray LIZIZ;
    public JsonObject LIZJ;
    public JsonArray LIZLLL;
    public final List<C13OU> LJ = new ArrayList();

    public final void LIZ(C13OU c13ou) {
        if (!((ArrayList) this.LJ).contains(c13ou)) {
            ((ArrayList) this.LJ).add(c13ou);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add dynamic parser key = ");
            sb.append(c13ou.key());
            C20101313eC.LIZ("DimensionCurveConfig", StringBuilderCache.release(sb));
        }
    }
}
