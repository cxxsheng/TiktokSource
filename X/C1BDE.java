package X;

import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BDE, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BDE implements InterfaceC2206271BGk {
    public final DetailPagePanelParams LIZ;
    public final int LIZIZ;
    public int LIZJ;

    @Override // X.InterfaceC2206271BGk
    public final void LIZ(int i) {
        Map<Integer, Integer> map = (Map) ((LinkedHashMap) this.LIZ.v).get(Integer.valueOf(this.LIZIZ));
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(Integer.valueOf(this.LIZJ), Integer.valueOf(i));
        this.LIZ.v.put(Integer.valueOf(this.LIZIZ), map);
    }

    public C1BDE(DetailPagePanelParams params, int i) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        this.LIZIZ = i;
        this.LIZJ = -1;
    }
}
