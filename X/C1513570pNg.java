package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.AbsMonitorDepend;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.0pNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513570pNg extends BaseBridgeMethod {
    public final String a;

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    public C1513570pNg(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        this.a = "reportSlardarMonitor";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) {
        try {
            String strOptString = jSONObject.optString("eventName");
            if (strOptString != null && strOptString.length() > 0) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                IMonitorDepend iMonitorDepend = null;
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("metrics");
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("category");
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                    if (jSONObjectOptJSONObject2 != null || jSONObjectOptJSONObject3 != null || jSONObjectOptJSONObject4 != null) {
                        IMonitorDepend iMonitorDepend2 = C1544500qBZ.LIZJ;
                        if (iMonitorDepend2 instanceof AbsMonitorDepend) {
                            iMonitorDepend = iMonitorDepend2;
                        }
                        AbsMonitorDepend absMonitorDepend = (AbsMonitorDepend) iMonitorDepend;
                        if (absMonitorDepend != null) {
                            absMonitorDepend.monitorEvent(strOptString, jSONObjectOptJSONObject2, jSONObjectOptJSONObject3, jSONObjectOptJSONObject4);
                            iReturn.onSuccess("");
                            return;
                        } else {
                            iReturn.onFailed(-1, "no implementation");
                            return;
                        }
                    }
                }
                iReturn.onFailed(-1, "params is empty");
                return;
            }
            iReturn.onFailed(-1, "eventName is empty");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.br.sen60", "h", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception: ");
            sb.append(th.getMessage());
            iReturn.onFailed(-1, StringBuilderCache.release(sb));
        }
    }
}
