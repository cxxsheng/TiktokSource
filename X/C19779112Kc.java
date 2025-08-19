package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.live.livehostimpl.settings.LiveAPIAbilitySettings;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.12Kc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19779112Kc implements InterfaceC1430280nDL<HttpResponse> {
    public final Call<TypedInput> LIZ;
    public final boolean LIZIZ;

    @Override // X.InterfaceC1430280nDL
    public final void cancel() {
        this.LIZ.cancel();
    }

    @Override // X.InterfaceC1430280nDL
    public final HttpResponse LIZ() {
        TypedInput typedInputBody;
        byte[] byteArray;
        InputStream inputStreamIn;
        String reason;
        try {
            SsResponse<TypedInput> ssResponseExecute = this.LIZ.execute();
            if (ssResponseExecute.body() != null || ssResponseExecute.errorBody() != null) {
                typedInputBody = ssResponseExecute.body();
            } else {
                typedInputBody = null;
            }
            if (typedInputBody == null) {
                byteArray = null;
                inputStreamIn = null;
            } else if (this.LIZIZ) {
                inputStreamIn = typedInputBody.in();
                byteArray = null;
            } else {
                if (typedInputBody instanceof TypedByteArray) {
                    byteArray = ((TypedByteArray) typedInputBody).getBytes();
                } else {
                    InputStream inputStreamIn2 = typedInputBody.in();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    if (inputStreamIn2 != null) {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i = inputStreamIn2.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                }
                inputStreamIn = null;
            }
            String url = "";
            if (ssResponseExecute.raw() != null) {
                reason = ssResponseExecute.raw().getReason();
                url = ssResponseExecute.raw().getUrl();
            } else {
                reason = "no reason";
            }
            List<Header> listHeaders = ssResponseExecute.headers();
            ArrayList arrayList = new ArrayList();
            for (Header header : listHeaders) {
                arrayList.add(new NameValuePair(header.getName(), header.getValue()));
            }
            HttpResponse httpResponse = new HttpResponse();
            httpResponse.setUrl(url);
            httpResponse.setStatusCode(ssResponseExecute.code());
            httpResponse.setReason(reason);
            httpResponse.setHeaders(arrayList);
            httpResponse.setBody(byteArray);
            httpResponse.LJFF = inputStreamIn;
            if (typedInputBody != null) {
                httpResponse.setMimeType(typedInputBody.mimeType());
            }
            if (LiveAPIAbilitySettings.LIZ().LIZ() && LiveAPIAbilitySettings.LIZ().LIZIZ() && ssResponseExecute.raw() != null) {
                httpResponse.LJII = ssResponseExecute.raw().getExtraInfo();
            }
            return httpResponse;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv755", "exe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C1EWF.LIZJ("LiveHostNetwork", null, e);
            if (e instanceof CronetIOException) {
                CronetIOException cronetIOException = (CronetIOException) e;
                try {
                    if (!SettingsManager.getInstance().getBooleanValue("live_rxjavak_onerror_config", true)) {
                        throw new NetworkErrorException(cronetIOException.getStatusCode(), cronetIOException.getMessage());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv3.set1.liv558", "ena", "java/lang/Throwable", ProfileManager.VERSION);
                }
                throw new NetworkErrorException(cronetIOException.getStatusCode(), cronetIOException.getMessage(), cronetIOException.getMessage(), cronetIOException);
            }
            if (e instanceof IOException) {
                throw e;
            }
            throw new IOException(e);
        }
    }

    public C19779112Kc(Call<TypedInput> call, boolean z) {
        this.LIZ = call;
        this.LIZIZ = z;
    }
}
