package X;

import android.app.Application;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.timon.foundation.impl.EventMonitorImp$monitorInstance$2;
import com.bytedance.timon.foundation.interfaces.IEventMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import org.json.JSONObject;

/* renamed from: X.0jVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287960jVn implements IEventMonitor {
    public final Lazy LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;

    @Override // com.bytedance.timon.foundation.interfaces.IEventMonitor
    public final void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        ((SDKMonitor) this.LIZ.getValue()).monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
    }

    @Override // com.bytedance.timon.foundation.interfaces.IEventMonitor
    public final void monitorStatusAndEvent(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        ((SDKMonitor) this.LIZ.getValue()).monitorStatusAndEvent(str, i, jSONObject, jSONObject2, jSONObject3);
    }

    public C1287960jVn(Application application, String str, String str2, int i, String str3, long j) {
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new EventMonitorImp$monitorInstance$2(this, i, str, application));
    }
}
