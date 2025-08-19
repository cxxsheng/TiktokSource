package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.crossplatform.platform.webview.JsbNetworkApiImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.ALambdaS365S0300000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0paN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521440paN extends BaseStatelessMethod<JSONObject, JSONObject> {
    public JsbNetworkApiImpl a;
    public final TransmitHandler b;

    public C1521440paN() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OpenConfigMethod_<init>_mainHandler");
        this.b = transmitHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new JsbNetworkApiImpl();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        if (!TextUtils.isEmpty(context.getUrl())) {
            objectRef.element = Uri.parse(context.getUrl()).getHost();
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("web_url", context.getUrl());
        String str2 = (String) objectRef.element;
        if (str2 != null) {
            str = str2;
        }
        eventJsonBuilderNewBuilder.addValuePair("host", str);
        eventJsonBuilderNewBuilder.addValuePair("stage", "open_jsb_auth");
        TerminalMonitor.monitorStatusRate("open_jsb_OpenConfig_invoke", 0, eventJsonBuilderNewBuilder.build());
        JsbNetworkApiImpl jsbNetworkApiImpl = this.a;
        if (jsbNetworkApiImpl != null) {
            jsbNetworkApiImpl.LIZ(params, new ALambdaS365S0300000_31(this, (C1521440paN) objectRef, (Ref.ObjectRef<String>) context, (CallContext) 1));
            return null;
        }
        return null;
    }
}
