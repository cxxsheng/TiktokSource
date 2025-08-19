package Y;

import X.AbstractC322250CdQ;
import X.C0CSI;
import X.C0CSJ;
import X.C0D44;
import X.C347070DcM;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS394S0100000_7 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS394S0100000_7 aCallableS394S0100000_7) {
        try {
            C0D44 c0d44 = C0D44.LIZ;
            AbstractC322250CdQ abstractC322250CdQ = (AbstractC322250CdQ) aCallableS394S0100000_7.l0;
            synchronized (c0d44) {
                if (abstractC322250CdQ instanceof C0CSI) {
                    Iterator<C0CSJ> it = C0D44.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ((C0CSI) abstractC322250CdQ);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.apt.ActionPathTracker$record$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS394S0100000_7 aCallableS394S0100000_7) {
        try {
            ECEventService eCEventService = ECEventService.INSTANCE;
            String str = ((C347070DcM) aCallableS394S0100000_7.l0).LIZ;
            Map mapEmptyMap = ((C347070DcM) aCallableS394S0100000_7.l0).LIZIZ;
            if (!(mapEmptyMap instanceof Map)) {
                mapEmptyMap = null;
            }
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            eCEventService.logV3(str, new JSONObject(mapEmptyMap));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.ev.ECBaseEvent$post$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("post event failed: ");
            sb.append(((C347070DcM) aCallableS394S0100000_7.l0).LIZ);
            StringBuilderCache.release(sb);
            return 0;
        }
    }

    public ACallableS394S0100000_7(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
