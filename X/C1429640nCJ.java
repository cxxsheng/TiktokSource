package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0nCJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429640nCJ {
    public final Map<String, C1429670nCM> LIZ = new ConcurrentHashMap();
    public final List<C1429670nCM> LIZIZ = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0nCH] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0nCE] */
    public final void LIZ(String str, C1429630nCI c1429630nCI) {
        Uri uri;
        if (str == null || TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null) {
            return;
        }
        C1429670nCM c1429670nCM = (C1429670nCM) ((ConcurrentHashMap) this.LIZ).get(uri.getHost());
        if (c1429670nCM == null) {
            return;
        }
        final String queryParameter = uri.getQueryParameter("action_callback");
        final InterfaceC1429600nCF interfaceC1429600nCF = c1429630nCI;
        if (c1429630nCI == null) {
            interfaceC1429600nCF = c1429630nCI;
            if (!TextUtils.isEmpty(str)) {
                interfaceC1429600nCF = new InterfaceC1429600nCF<Object>(queryParameter) { // from class: X.0nCL
                    public final String LIZ;

                    @Override // X.InterfaceC1429600nCF
                    public final void LIZ(Throwable th) {
                    }

                    @Override // X.InterfaceC1429600nCF
                    public final void onSuccess(Object obj) {
                        if (TextUtils.isEmpty(this.LIZ)) {
                            try {
                                this.LIZIZ.LIZ(this.LIZ, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.act1.act42", "osu", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }

                    {
                        this.LIZ = queryParameter;
                    }
                };
            }
        }
        ((ArrayList) this.LIZIZ).add(c1429670nCM);
        ?? r1 = c1429670nCM.LIZ;
        if (interfaceC1429600nCF == null) {
            r1.LIZLLL(str, null);
            ((ArrayList) this.LIZIZ).remove(c1429670nCM);
        } else {
            r1.LIZLLL(str, new AbstractC1429610nCG(interfaceC1429600nCF) { // from class: X.0nCH
            });
        }
    }
}
