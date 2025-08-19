package X;

import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.event.SlcEventHelper;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0zK1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895700zK1 {
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";

    public final Map<String, Object> LIZ(SlcTemplateContext slcTemplateContext) {
        HashMap map = new HashMap();
        SlcEventHelper.INSTANCE.getClass();
        SlcEventHelper.LIZ(slcTemplateContext, map, null, null);
        map.put("error_code", this.LIZ);
        map.put("error_msg", this.LIZIZ);
        map.put("expression", this.LIZJ);
        return map;
    }
}
