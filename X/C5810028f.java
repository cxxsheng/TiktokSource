package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.028f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5810028f extends C029E implements InterfaceC5809028e {
    public final Map<String, String> LIZIZ;

    @Override // X.InterfaceC5809028e
    public final Map<String, String> getCommonLogParams() {
        return this.LIZIZ;
    }

    @Override // X.C029E, X.C0OLA
    public final void destory() {
        super.destory();
        ((LinkedHashMap) this.LIZIZ).clear();
    }

    @Override // X.InterfaceC5809028e
    public final JSONObject LJJJIL() {
        JSONObject jSONObject = new JSONObject();
        for (String str : ((LinkedHashMap) this.LIZIZ).keySet()) {
            try {
                jSONObject.put(str, ((LinkedHashMap) this.LIZIZ).get(str));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.log3.BlenderCommonLog", "getCommonLogParamsAsJSONObject", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5810028f(WeakReference<C1EGP> blenderContext) {
        super(blenderContext);
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.LIZIZ = new LinkedHashMap();
    }

    @Override // X.InterfaceC5809028e
    public final void LJJJJ(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.putAll(params);
    }
}
