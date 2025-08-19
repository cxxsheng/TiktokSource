package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.EffectRequest;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.12Mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19785312Mm implements IEffectNetWorker {
    public final IHostNetwork LIZ = (IHostNetwork) ServiceManager.getService(IHostNetwork.class);

    @Override // com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker
    public InputStream execute(EffectRequest effectRequest) {
        InputStream inputStreamDoPost = null;
        if (effectRequest != null && !TextUtils.isEmpty(effectRequest.getHttpMethod())) {
            if ("GET".equals(effectRequest.getHttpMethod())) {
                return LIZ(effectRequest.getUrl(), effectRequest.getHeaders());
            }
            try {
                inputStreamDoPost = this.LIZ.doPost(effectRequest.getUrl(), effectRequest.getContentType(), effectRequest.getHeaders(), effectRequest.getParams());
                return inputStreamDoPost;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.ef.ut.eff13", "dopo", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return inputStreamDoPost;
    }

    public InputStream LIZ(String str, Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null) {
                    arrayList.add(new NameValuePair(entry.getKey(), entry.getValue()));
                }
            }
        }
        try {
            InterfaceC1430280nDL<HttpResponse> interfaceC1430280nDL = this.LIZ.get(str, arrayList);
            if (interfaceC1430280nDL != null) {
                return new ByteArrayInputStream(interfaceC1430280nDL.LIZ().LJ);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ef.ut.eff13", "dog", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
