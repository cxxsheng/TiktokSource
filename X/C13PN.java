package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.13PN, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13PN {
    public JsonObject LIZ;
    public final List<C13OU> LIZIZ = new ArrayList();

    public final void LIZ(C13OU c13ou) {
        if (!((ArrayList) this.LIZIZ).contains(c13ou)) {
            ((ArrayList) this.LIZIZ).add(c13ou);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add dynamic parser key = ");
            sb.append(c13ou.key());
            C20101313eC.LIZ("DimensionFilterConfigV2", StringBuilderCache.release(sb));
        }
    }
}
