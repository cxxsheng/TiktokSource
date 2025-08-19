package X;

import com.bytedance.pia.core.tracing.EventName;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1GC4, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GC4 {

    @SerializedName("id")
    public long LIZ;

    @SerializedName("name")
    public final EventName LIZIZ;

    @SerializedName("ts")
    public final Long LIZJ;

    @SerializedName("args")
    public final Map<String, Object> LIZLLL;

    @GsonUtils.Exclude
    public boolean LJ;
    public final /* synthetic */ C1GCJ LJFF;

    public final void LIZ() {
        C1GCJ c1gcj = this.LJFF;
        c1gcj.getClass();
        ThreadUtil.LIZLLL(new C1GCH(c1gcj, this, true));
    }

    public C1GC4(C1GCJ c1gcj, EventName eventName, long j) {
        this.LJFF = c1gcj;
        this.LIZ = c1gcj.LIZJ.getAndIncrement();
        this.LJ = false;
        this.LIZIZ = eventName;
        this.LIZJ = Long.valueOf(j);
        this.LIZLLL = new HashMap();
    }
}
