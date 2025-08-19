package X;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import org.json.JSONObject;

/* renamed from: X.0IMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469500IMn {
    public final HandlerC469160ILf LIZ;
    public String LIZIZ = "";
    public InterfaceC469150ILe LIZJ;
    public final TTVNetClient LIZLLL;

    public final void LIZ(Error error) {
        sendMessage(obtainMessage(1, error));
    }

    public C469500IMn(TTVNetClient tTVNetClient) {
        final Looper looperLJIIJJI = TTHelper.LJIIJJI();
        TransmitHandler transmitHandler = new TransmitHandler(this, looperLJIIJJI) { // from class: X.0ILf
            public final WeakReference<C469500IMn> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                InterfaceC469150ILe interfaceC469150ILe;
                try {
                    StackCarrier.replay(message);
                    C469500IMn c469500IMn = this.r.get();
                    if (c469500IMn != null && (interfaceC469150ILe = c469500IMn.LIZJ) != null) {
                        int i = message.what;
                        if (i != 1) {
                            if (i == 2) {
                                interfaceC469150ILe.LIZ(null, (String) message.obj);
                            }
                        } else {
                            interfaceC469150ILe.LIZ((Error) message.obj, null);
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                this.r = new WeakReference<>(this);
            }
        };
        QmiHandler.setName2(transmitHandler, "SubInfoFetcher_<init>_mHandler");
        this.LIZ = (HandlerC469160ILf) transmitHandler;
        if (tTVNetClient == null) {
            this.LIZLLL = new TTHTTPNetwork();
        } else {
            this.LIZLLL = tTVNetClient;
        }
    }

    public final void LIZIZ(String str) {
        this.LIZIZ = str;
        try {
            new URL(str).getHost();
        } catch (MalformedURLException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.fet.sub27", "feti", "java/net/MalformedURLException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (TextUtils.isEmpty(this.LIZIZ)) {
            LIZ(new Error("kTTVideoErrorDomainSubFetchingInfo", -9930, "sub ApiString empty"));
        } else {
            this.LIZLLL.startTask(this.LIZIZ, new TTVNetClient.CompletionListener() { // from class: X.0IMo
                @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
                public final void onCompletion(JSONObject jSONObject, Error error) {
                    if (error != null) {
                        this.LIZ.getClass();
                    }
                    if (jSONObject == null && error != null) {
                        this.LIZ.LIZ(error);
                        return;
                    }
                    C469500IMn c469500IMn = this.LIZ;
                    synchronized (c469500IMn) {
                        if (jSONObject == null) {
                            return;
                        }
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("sub jsonObject:");
                            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            TTVideoEngineLog.d("SubInfoFetcher", StringBuilderCache.release(sb));
                        }
                        int iOptInt = jSONObject.optInt("code");
                        String strOptString = jSONObject.optString("message");
                        String strOptString2 = jSONObject.optString("trace_id");
                        if (iOptInt != 200) {
                            Error error2 = new Error("kTTVideoErrorDomainSubFetchingInfo", -9932, iOptInt, strOptString);
                            error2.parameters.put("log_id", strOptString2);
                            c469500IMn.LIZ(error2);
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        if (jSONObjectOptJSONObject == null) {
                            c469500IMn.LIZ(new Error("kTTVideoErrorDomainSubFetchingInfo", -9931, "sub fetched info Result is empty"));
                            return;
                        }
                        c469500IMn.LIZ.sendMessage(c469500IMn.LIZ.obtainMessage(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)));
                    }
                }
            });
        }
    }
}
