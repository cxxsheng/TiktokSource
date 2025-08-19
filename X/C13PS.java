package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.13PS, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13PS {
    public JsonArray LIZ;
    public JsonArray LIZIZ;
    public JsonObject LIZJ;
    public final List<C13OU> LIZLLL = new ArrayList();

    public final void LIZ(C13OU c13ou) {
        if (!((ArrayList) this.LIZLLL).contains(c13ou)) {
            ((ArrayList) this.LIZLLL).add(c13ou);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add dynamic parser key = ");
            sb.append(c13ou.key());
            C20101313eC.LIZ("DimensionFilterConfig", StringBuilderCache.release(sb));
        }
    }
}
