package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpService;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.12JH, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12JH implements IDownloadHttpService {
    public C12JG<C12JK> LIZ;
    public C12JK LIZIZ;

    @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpService
    public final IDownloadHttpConnection downloadWithConnection(int i, String str, List<HttpHeader> list) {
        HashMap map = new HashMap();
        if (list != null) {
            for (HttpHeader httpHeader : list) {
                map.put(httpHeader.getName(), httpHeader.getValue());
            }
        }
        map.put("Accept-Encoding", "identity");
        C19778912Ka c19778912KaD30 = ((InterfaceC1430390nDW) C1486680ogJ.LIZ(InterfaceC1430390nDW.class)).d30(i, str, map);
        this.LIZ = c19778912KaD30;
        C12JK c12jk = (C12JK) c19778912KaD30.LIZ();
        this.LIZIZ = c12jk;
        if (c12jk == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.LIZIZ.getHeaders() != null) {
            for (String str2 : this.LIZIZ.getHeaders().keySet()) {
                arrayList.add(new Header(str2, this.LIZIZ.getHeaders().get(str2)));
            }
        }
        final Response response = new Response(str, this.LIZIZ.getStatusCode(), this.LIZIZ.getReason(), arrayList, new TypedInput() { // from class: X.12JJ
            @Override // com.bytedance.retrofit2.mime.TypedInput
            public final InputStream in() {
                return new ByteArrayInputStream(this.LIZ.LIZIZ.getBody());
            }

            @Override // com.bytedance.retrofit2.mime.TypedInput
            public final long length() {
                return this.LIZ.LIZIZ.getBody().length;
            }

            @Override // com.bytedance.retrofit2.mime.TypedInput
            public final String mimeType() {
                return this.LIZ.LIZIZ.getMimeType();
            }
        });
        final InputStream inputStreamIn = new TypedInput() { // from class: X.12JI
            @Override // com.bytedance.retrofit2.mime.TypedInput
            public final InputStream in() {
                return new ByteArrayInputStream(this.LIZ.LIZIZ.getBody());
            }

            @Override // com.bytedance.retrofit2.mime.TypedInput
            public final long length() {
                return this.LIZ.LIZIZ.getBody().length;
            }

            @Override // com.bytedance.retrofit2.mime.TypedInput
            public final String mimeType() {
                return this.LIZ.LIZIZ.getMimeType();
            }
        }.in();
        return new IDownloadHttpConnection() { // from class: X.12JF
            @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpConnection
            public final void end() {
            }

            @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpConnection
            public final InputStream getInputStream() {
                return inputStreamIn;
            }

            @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection
            public final int getResponseCode() {
                return response.getStatus();
            }

            @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection
            public final void cancel() {
                C12JG<C12JK> c12jg = this.LIZJ.LIZ;
                if (c12jg != null) {
                    try {
                        c12jg.cancel();
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.do.RetrofitDownloadHttpService$3", "can1", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }

            @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection
            public final String getResponseHeaderField(String str3) {
                C12JH c12jh = this.LIZJ;
                List<Header> headers = response.getHeaders();
                c12jh.getClass();
                if (headers != null && !TextUtils.isEmpty(str3)) {
                    for (Header header : headers) {
                        if (str3.equalsIgnoreCase(header.getName())) {
                            return header.getValue();
                        }
                    }
                    return null;
                }
                return null;
            }
        };
    }
}
