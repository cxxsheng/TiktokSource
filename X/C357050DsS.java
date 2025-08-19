package X;

import com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenDurationMonitor;
import com.bytedance.android.shopping.collect.monitor.fps.CollectYataFpsMonitor;
import com.bytedance.android.shopping.collect.repo.model.CollectParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0DsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357050DsS {
    public static final Map<String, C357050DsS> LJII = new LinkedHashMap();
    public final CollectParams LIZ;
    public boolean LIZIZ;
    public CollectYataFirstScreenDurationMonitor LIZJ;
    public C352090DkS LIZLLL;
    public CollectYataFpsMonitor LJ;
    public String LJFF;
    public String LJI;

    public final Map<String, String> LIZ() {
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("EVENT_PAGE_TECHNOLOGY", "YATA_Android");
        pairArr[1] = TuplesKt.to("page_name", "collect_list_page");
        pairArr[2] = TuplesKt.to("previous_page", this.LIZ.getPreviousPage());
        String session_id = this.LIZ.getSession_id();
        if (session_id == null) {
            session_id = "";
        }
        pairArr[3] = TuplesKt.to("session_id", session_id);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public C357050DsS(CollectParams collectParams) {
        this.LIZ = collectParams;
    }
}
