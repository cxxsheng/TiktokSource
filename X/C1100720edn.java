package X;

import com.ss.android.ecom.pigeon.base.utils.PigeonUtils;
import com.ss.android.ecom.pigeon.depend.log.ILogDepend;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0edn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1100720edn {
    public final InterfaceC1100100ecn LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public void LIZJ() throws JSONException {
        ILogDepend logDepend = this.LIZ.getLogDepend();
        if (logDepend != null) {
            String str = this.LIZIZ;
            PigeonUtils pigeonUtils = PigeonUtils.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            pigeonUtils.putAll(jSONObject, (JSONObject) this.LIZLLL.getValue());
            pigeonUtils.putAll(jSONObject, (JSONObject) this.LJ.getValue());
            pigeonUtils.putAll(jSONObject, (JSONObject) this.LJFF.getValue());
            logDepend.onMonitorTeaEvent(str, jSONObject);
        }
    }

    public final void LIZ(Object obj, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        ((JSONObject) this.LJFF.getValue()).put(key, obj);
    }

    public final void LIZIZ(Object obj, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        ((JSONObject) this.LIZLLL.getValue()).put(key, obj);
    }

    public C1100720edn(InterfaceC1100100ecn depContext, String eventName) {
        Intrinsics.checkNotNullParameter(depContext, "depContext");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = depContext;
        this.LIZIZ = eventName;
        this.LIZJ = null;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 100));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(146));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(145));
    }
}
