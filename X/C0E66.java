package X;

import com.bytedance.android.ec.yata.chain.event.EventState;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import java.util.Map;

/* renamed from: X.0E66, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E66 {
    public static final /* synthetic */ int LJII = 0;
    public final EventState LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final Throwable LJ;
    public final Map<String, Object> LJFF;
    public final Map<String, Object> LJI;

    static {
        new C0E67();
    }

    public /* synthetic */ C0E66() {
        throw null;
    }

    public C0E66(EventState eventState, boolean z, boolean z2, String str, Throwable th, Map<String, ? extends Object> map, Map<String, Object> map2) {
        this.LIZ = eventState;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = str;
        this.LJ = th;
        this.LJFF = map;
        this.LJI = map2;
        YaTaLog.INSTANCE.getClass();
        YaTaLog.LIZ("YataEventResult.response", map);
    }
}
