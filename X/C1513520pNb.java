package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.utils.RifleEventCenter;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513520pNb extends BaseBridgeMethod {
    public final String a;

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    public C1513520pNb(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        this.a = "broadcast";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("broadcastMethod params:");
            sb.append(jSONObject);
            StringBuilderCache.release(sb);
            C0KZV.LIZ("BroadcastMethod");
            RifleEventCenter.LIZLLL.getClass();
            C1515000pPz.LIZ().LIZ(EventType.BROADCAST, new C1543970qAi(jSONObject, 2));
            iReturn.onSuccess("");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.br.BroadcastMethod", "h", "org/json/JSONException", ProfileManager.VERSION);
            iReturn.onFailed(-1, "");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
