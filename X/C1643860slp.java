package X;

import com.bytedance.android.livesdk.gift.model.IGiftTopic;
import com.bytedance.android.livesdk.gift.model.IScrollPageNameInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0slp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643860slp implements C07VH {
    public final Map<Long, List<IGiftTopic>> a = new LinkedHashMap();
    public final Map<Long, Map<Long, String>> b = new LinkedHashMap();
    public List<? extends IScrollPageNameInfo> c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final List<IGiftTopic> LIZ(long j) {
        List<IGiftTopic> list = (List) ((LinkedHashMap) this.a).get(Long.valueOf(j));
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public final String LIZIZ(long j, long j2) {
        Map map = (Map) ((LinkedHashMap) this.b).get(Long.valueOf(j));
        if (map != null) {
            return (String) map.get(Long.valueOf(j2));
        }
        return null;
    }
}
