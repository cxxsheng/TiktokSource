package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "此类已废弃，请使用下方标识")
/* renamed from: X.0Vds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C806650Vds extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C806650Vds(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "bindPhone";
    }

    @Subscribe
    public final void onEvent(C803820VYj event) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put("type", "bindPhone");
                if (TextUtils.isEmpty(event.LIZ)) {
                    i = 0;
                } else {
                    i = 1;
                }
                jSONObject2.put("code", i);
                if (!TextUtils.isEmpty(event.LIZIZ)) {
                    jSONObject2.put("_raw", event.LIZIZ);
                }
                jSONObject.put("args", jSONObject2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.bin7", "oe", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            sendEvent("H5_nativeEvent", jSONObject);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.br.com.bin7", "oe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        EventBusWrapper.register(this);
        C815780Vsb.LIZIZ(getContext(), params);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        iReturn.onRawSuccess(jSONObject);
    }
}
