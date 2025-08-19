package Y;

import X.C1019130cWC;
import X.C1019150cWE;
import X.C1021060cZJ;
import X.C1022020car;
import X.C990410bls;
import android.net.Uri;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.touch.DismissReason;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ACallableS12S0310000_23 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS12S0310000_23 aCallableS12S0310000_23) {
        ((C990410bls) aCallableS12S0310000_23.l0).LIZJ((Uri) aCallableS12S0310000_23.l1, aCallableS12S0310000_23.z3, (Throwable) aCallableS12S0310000_23.l2);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS12S0310000_23 aCallableS12S0310000_23) {
        DismissReason dismissReason;
        Function2 function2 = (Function2) aCallableS12S0310000_23.l0;
        if (function2 != null) {
            C1021060cZJ c1021060cZJ = (C1021060cZJ) aCallableS12S0310000_23.l1;
            if (((C1022020car) aCallableS12S0310000_23.l2).LIZ) {
                dismissReason = DismissReason.UserClicked;
            } else if (aCallableS12S0310000_23.z3) {
                dismissReason = DismissReason.UserAction;
            } else {
                dismissReason = DismissReason.Timeout;
            }
            function2.invoke(c1021060cZJ, dismissReason);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$2(ACallableS12S0310000_23 aCallableS12S0310000_23) throws JSONException {
        String channel;
        String message;
        JSONObject jSONObject = new JSONObject();
        UpdatePackage updatePackage = (UpdatePackage) aCallableS12S0310000_23.l1;
        C1019130cWC c1019130cWC = (C1019130cWC) aCallableS12S0310000_23.l0;
        boolean z = aCallableS12S0310000_23.z3;
        Throwable th = (Throwable) aCallableS12S0310000_23.l2;
        if (updatePackage == null || (channel = updatePackage.getChannel()) == null) {
            channel = c1019130cWC.LIZIZ;
        }
        jSONObject.put("channel", channel);
        jSONObject.put("failed", z);
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        jSONObject.put("failedMsg", message);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C1019130cWC) aCallableS12S0310000_23.l0).LIZIZ);
        sb.append("_getGeckoUpdateResult");
        EventCenter.enqueueEvent(new Event(StringBuilderCache.release(sb), System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS12S0310000_23 aCallableS12S0310000_23) throws JSONException {
        String channel;
        String message;
        JSONObject jSONObject = new JSONObject();
        UpdatePackage updatePackage = (UpdatePackage) aCallableS12S0310000_23.l1;
        C1019150cWE c1019150cWE = (C1019150cWE) aCallableS12S0310000_23.l0;
        boolean z = aCallableS12S0310000_23.z3;
        Throwable th = (Throwable) aCallableS12S0310000_23.l2;
        if (updatePackage == null || (channel = updatePackage.getChannel()) == null) {
            channel = c1019150cWE.LIZIZ;
        }
        jSONObject.put("channel", channel);
        jSONObject.put("failed", z);
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        jSONObject.put("failedMsg", message);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C1019150cWE) aCallableS12S0310000_23.l0).LIZIZ);
        sb.append("_getGeckoUpdateResult");
        EventCenter.enqueueEvent(new Event(StringBuilderCache.release(sb), System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
        return Unit.INSTANCE;
    }

    public ACallableS12S0310000_23(Object obj, Object obj2, boolean z, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z3 = z;
        this.l2 = obj3;
    }
}
