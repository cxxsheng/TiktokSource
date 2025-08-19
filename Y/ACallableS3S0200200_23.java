package Y;

import X.C1019130cWC;
import X.C1019150cWE;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ACallableS3S0200200_23 implements Callable {
    public final int $t;
    public long j2;
    public long j3;
    public Object l0;
    public Object l1;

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

    public static final Object call$0(ACallableS3S0200200_23 aCallableS3S0200200_23) throws JSONException {
        String channel;
        JSONObject jSONObject = new JSONObject();
        UpdatePackage updatePackage = (UpdatePackage) aCallableS3S0200200_23.l1;
        C1019130cWC c1019130cWC = (C1019130cWC) aCallableS3S0200200_23.l0;
        long j = aCallableS3S0200200_23.j2;
        long j2 = aCallableS3S0200200_23.j3;
        if (updatePackage == null || (channel = updatePackage.getChannel()) == null) {
            channel = c1019130cWC.LIZIZ;
        }
        jSONObject.put("channel", channel);
        jSONObject.put("totalResources", j);
        jSONObject.put("loadedResources", j2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C1019130cWC) aCallableS3S0200200_23.l0).LIZIZ);
        sb.append("_getGeckoUpdateProgress");
        EventCenter.enqueueEvent(new Event(StringBuilderCache.release(sb), System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS3S0200200_23 aCallableS3S0200200_23) throws JSONException {
        String channel;
        JSONObject jSONObject = new JSONObject();
        UpdatePackage updatePackage = (UpdatePackage) aCallableS3S0200200_23.l1;
        C1019150cWE c1019150cWE = (C1019150cWE) aCallableS3S0200200_23.l0;
        long j = aCallableS3S0200200_23.j2;
        long j2 = aCallableS3S0200200_23.j3;
        if (updatePackage == null || (channel = updatePackage.getChannel()) == null) {
            channel = c1019150cWE.LIZIZ;
        }
        jSONObject.put("channel", channel);
        jSONObject.put("totalResources", j);
        jSONObject.put("loadedResources", j2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C1019150cWE) aCallableS3S0200200_23.l0).LIZIZ);
        sb.append("_getGeckoUpdateProgress");
        EventCenter.enqueueEvent(new Event(StringBuilderCache.release(sb), System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
        return Unit.INSTANCE;
    }

    public ACallableS3S0200200_23(Object obj, Object obj2, long j, long j2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.j2 = j;
        this.j3 = j2;
    }
}
