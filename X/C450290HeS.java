package X;

import com.ss.android.message.util.ToolUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0HeS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450290HeS {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final int LIZLLL;

    public C450290HeS(Map<String, String> map) {
        map = map == null ? new HashMap<>() : map;
        this.LIZ = map.get("callback_intent");
        this.LIZIZ = map.get("harmony_listen_method");
        this.LIZLLL = ToolUtils.LJJIJIL(map.get("kill_process_mode"));
        this.LIZJ = ToolUtils.LJJIL(map.get("listen_type"));
    }
}
