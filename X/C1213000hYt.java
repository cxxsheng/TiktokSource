package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213000hYt {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final C1212880hYh LIZLLL;
    public final String LJ;
    public String LJFF;
    public String LJI;
    public LifecycleOwner LJII;
    public boolean LJIIIIZZ;
    public JSONObject LJIIIZ;
    public JSONObject LJIIJ;
    public final Map<String, Object> LJIIJJI;
    public final SearchSmartPitayaTrace LJIIL;

    public C1213000hYt(String businessName, String triggerSource, long j, C1212880hYh c1212880hYh, String pitayaTraceId) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(triggerSource, "triggerSource");
        Intrinsics.checkNotNullParameter(pitayaTraceId, "pitayaTraceId");
        this.LIZ = businessName;
        this.LIZIZ = triggerSource;
        this.LIZJ = j;
        this.LIZLLL = c1212880hYh;
        this.LJ = pitayaTraceId;
        this.LJFF = "";
        this.LJI = "default";
        this.LJIIJJI = new LinkedHashMap();
        this.LJIIL = new SearchSmartPitayaTrace(this);
    }
}
