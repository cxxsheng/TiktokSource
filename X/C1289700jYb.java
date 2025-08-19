package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.agent.instrumentation.io.StreamCompleteEvent;
import com.bytedance.apm.agent.instrumentation.transaction.TransactionState;
import com.bytedance.apm.logging.DebugLogger;
import com.bytedance.apm.logging.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONException;

/* renamed from: X.0jYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289700jYb extends HttpsURLConnection {
    public static final C1289770jYi LIZJ = C1289830jYo.LIZ;
    public final HttpsURLConnection LIZ;
    public TransactionState LIZIZ;

    @Override // java.net.URLConnection
    public final boolean getAllowUserInteraction() {
        return this.LIZ.getAllowUserInteraction();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final String getCipherSuite() {
        return this.LIZ.getCipherSuite();
    }

    @Override // java.net.URLConnection
    public final int getConnectTimeout() {
        return this.LIZ.getConnectTimeout();
    }

    @Override // java.net.URLConnection
    public final boolean getDefaultUseCaches() {
        return this.LIZ.getDefaultUseCaches();
    }

    @Override // java.net.URLConnection
    public final boolean getDoInput() {
        return this.LIZ.getDoInput();
    }

    @Override // java.net.URLConnection
    public final boolean getDoOutput() {
        return this.LIZ.getDoOutput();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final HostnameVerifier getHostnameVerifier() {
        return this.LIZ.getHostnameVerifier();
    }

    @Override // java.net.HttpURLConnection
    public final boolean getInstanceFollowRedirects() {
        return this.LIZ.getInstanceFollowRedirects();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Certificate[] getLocalCertificates() {
        return this.LIZ.getLocalCertificates();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Principal getLocalPrincipal() {
        return this.LIZ.getLocalPrincipal();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Principal getPeerPrincipal() {
        return this.LIZ.getPeerPrincipal();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final Permission getPermission() {
        return this.LIZ.getPermission();
    }

    @Override // java.net.URLConnection
    public final int getReadTimeout() {
        return this.LIZ.getReadTimeout();
    }

    @Override // java.net.HttpURLConnection
    public final String getRequestMethod() {
        return this.LIZ.getRequestMethod();
    }

    @Override // java.net.URLConnection
    public final Map<String, List<String>> getRequestProperties() {
        return this.LIZ.getRequestProperties();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final SSLSocketFactory getSSLSocketFactory() {
        return this.LIZ.getSSLSocketFactory();
    }

    @Override // java.net.URLConnection
    public final URL getURL() {
        return this.LIZ.getURL();
    }

    @Override // java.net.URLConnection
    public final boolean getUseCaches() {
        return this.LIZ.getUseCaches();
    }

    @Override // java.net.URLConnection
    public final String toString() {
        return this.LIZ.toString();
    }

    @Override // java.net.HttpURLConnection
    public final boolean usingProxy() {
        return this.LIZ.usingProxy();
    }

    @Override // java.net.URLConnection
    public final String getContentEncoding() {
        LIZLLL();
        String contentEncoding = this.LIZ.getContentEncoding();
        LIZIZ();
        return contentEncoding;
    }

    @Override // java.net.URLConnection
    public final int getContentLength() {
        LIZLLL();
        int contentLength = this.LIZ.getContentLength();
        LIZIZ();
        return contentLength;
    }

    @Override // java.net.URLConnection
    public final String getContentType() {
        LIZLLL();
        String contentType = this.LIZ.getContentType();
        LIZIZ();
        return contentType;
    }

    @Override // java.net.URLConnection
    public final long getDate() {
        LIZLLL();
        long date = this.LIZ.getDate();
        LIZIZ();
        return date;
    }

    @Override // java.net.URLConnection
    public final long getExpiration() {
        LIZLLL();
        long expiration = this.LIZ.getExpiration();
        LIZIZ();
        return expiration;
    }

    @Override // java.net.URLConnection
    public final Map<String, List<String>> getHeaderFields() {
        LIZLLL();
        Map<String, List<String>> headerFields = this.LIZ.getHeaderFields();
        LIZIZ();
        return headerFields;
    }

    @Override // java.net.URLConnection
    public final long getIfModifiedSince() {
        LIZLLL();
        long ifModifiedSince = this.LIZ.getIfModifiedSince();
        LIZIZ();
        return ifModifiedSince;
    }

    @Override // java.net.URLConnection
    public final long getLastModified() {
        LIZLLL();
        long lastModified = this.LIZ.getLastModified();
        LIZIZ();
        return lastModified;
    }

    public final void LIZIZ() {
        if (!LIZLLL().LIZIZ()) {
            C1289740jYf.LIZIZ(LIZLLL(), this.LIZ);
        }
    }

    public final TransactionState LIZLLL() {
        if (this.LIZIZ == null) {
            TransactionState transactionState = new TransactionState();
            this.LIZIZ = transactionState;
            C1289740jYf.LIZ(transactionState, this.LIZ);
        }
        return this.LIZIZ;
    }

    @Override // java.net.URLConnection
    public final void connect() throws JSONException, IOException {
        LIZLLL();
        try {
            this.LIZ.connect();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpsURLConnectionExtension", "con9", "java/io/IOException", ProfileManager.VERSION);
            LIZJ(e);
            throw e;
        }
    }

    @Override // java.net.HttpURLConnection
    public final void disconnect() throws JSONException {
        TransactionState transactionState = this.LIZIZ;
        if (transactionState != null && !transactionState.LIZIZ()) {
            LIZ(this.LIZIZ);
        }
        this.LIZ.disconnect();
    }

    @Override // java.net.HttpURLConnection
    public final int getResponseCode() throws JSONException, IOException {
        LIZLLL();
        try {
            int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(this.LIZ);
            LIZIZ();
            return iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpsURLConnectionExtension", "getResponseCode", "java/io/IOException", ProfileManager.VERSION);
            LIZJ(e);
            throw e;
        }
    }

    @Override // java.net.HttpURLConnection
    public final String getResponseMessage() throws JSONException, IOException {
        LIZLLL();
        try {
            String responseMessage = this.LIZ.getResponseMessage();
            LIZIZ();
            return responseMessage;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpsURLConnectionExtension", "getResponseMessage", "java/io/IOException", ProfileManager.VERSION);
            LIZJ(e);
            throw e;
        }
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Certificate[] getServerCertificates() throws JSONException, SSLPeerUnverifiedException {
        try {
            return this.LIZ.getServerCertificates();
        } catch (SSLPeerUnverifiedException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpsURLConnectionExtension", "getServerCertificates", "javax/net/ssl/SSLPeerUnverifiedException", ProfileManager.VERSION);
            LIZJ(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public final Object getContent() throws JSONException, IOException {
        LIZLLL();
        try {
            Object content = this.LIZ.getContent();
            int contentLength = this.LIZ.getContentLength();
            if (contentLength >= 0) {
                TransactionState transactionStateLIZLLL = LIZLLL();
                if (!transactionStateLIZLLL.LIZIZ()) {
                    transactionStateLIZLLL.LIZLLL(contentLength);
                    LIZ(transactionStateLIZLLL);
                }
            }
            return content;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpsURLConnectionExtension", "gcon2", "java/io/IOException", ProfileManager.VERSION);
            LIZJ(e);
            throw e;
        }
    }

    @Override // java.net.HttpURLConnection
    public final InputStream getErrorStream() {
        LIZLLL();
        try {
            return new C1289780jYj(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(this.LIZ), 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpsURLConnectionExtension", "getErrorStream", "java/lang/Exception", ProfileManager.VERSION);
            C1289770jYi c1289770jYi = LIZJ;
            e.toString();
            c1289770jYi.LIZ();
            return GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(this.LIZ);
        }
    }

    @Override // java.net.URLConnection
    public final InputStream getInputStream() throws JSONException, IOException {
        final TransactionState transactionStateLIZLLL = LIZLLL();
        try {
            C1289780jYj c1289780jYj = new C1289780jYj(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(this.LIZ));
            C1289740jYf.LIZIZ(transactionStateLIZLLL, this.LIZ);
            InterfaceC1289820jYn interfaceC1289820jYn = new InterfaceC1289820jYn() { // from class: X.0jYh
                @Override // X.InterfaceC1289820jYn
                public final void LIZIZ(StreamCompleteEvent streamCompleteEvent) throws JSONException {
                    if (!transactionStateLIZLLL.LIZIZ()) {
                        transactionStateLIZLLL.LIZLLL(streamCompleteEvent.getBytes());
                    }
                    this.LIZIZ.LIZJ(streamCompleteEvent.getException());
                }

                @Override // X.InterfaceC1289820jYn
                public final void LIZ(StreamCompleteEvent streamCompleteEvent) throws JSONException {
                    if (!transactionStateLIZLLL.LIZIZ()) {
                        long contentLength = this.LIZIZ.LIZ.getContentLength();
                        long bytes = streamCompleteEvent.getBytes();
                        if (contentLength < 0) {
                            contentLength = bytes;
                        }
                        transactionStateLIZLLL.LIZLLL(contentLength);
                        C1289700jYb c1289700jYb = this.LIZIZ;
                        TransactionState transactionState = transactionStateLIZLLL;
                        c1289700jYb.getClass();
                        C1289700jYb.LIZ(transactionState);
                    }
                }
            };
            C1289810jYm c1289810jYm = c1289780jYj.b;
            synchronized (c1289810jYm.LIZIZ) {
                c1289810jYm.LIZIZ.add(interfaceC1289820jYn);
            }
            return c1289780jYj;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpsURLConnectionExtension", "ginpstr1", "java/io/IOException", ProfileManager.VERSION);
            LIZJ(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public final OutputStream getOutputStream() throws JSONException, IOException {
        final TransactionState transactionStateLIZLLL = LIZLLL();
        try {
            C1289800jYl c1289800jYl = new C1289800jYl(this.LIZ.getOutputStream());
            InterfaceC1289820jYn interfaceC1289820jYn = new InterfaceC1289820jYn() { // from class: X.0jYg
                @Override // X.InterfaceC1289820jYn
                public final void LIZIZ(StreamCompleteEvent streamCompleteEvent) throws JSONException {
                    if (!transactionStateLIZLLL.LIZIZ()) {
                        transactionStateLIZLLL.LJ(streamCompleteEvent.getBytes());
                    }
                    this.LIZIZ.LIZJ(streamCompleteEvent.getException());
                }

                @Override // X.InterfaceC1289820jYn
                public final void LIZ(StreamCompleteEvent streamCompleteEvent) throws JSONException, NumberFormatException {
                    if (!transactionStateLIZLLL.LIZIZ()) {
                        String requestProperty = this.LIZIZ.LIZ.getRequestProperty("content-length");
                        long bytes = streamCompleteEvent.getBytes();
                        if (requestProperty != null) {
                            try {
                                bytes = Long.parseLong(requestProperty);
                            } catch (NumberFormatException e) {
                                CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpsURLConnectionExtension$2", "streamComplete", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            }
                        }
                        transactionStateLIZLLL.LJ(bytes);
                        C1289700jYb c1289700jYb = this.LIZIZ;
                        TransactionState transactionState = transactionStateLIZLLL;
                        c1289700jYb.getClass();
                        C1289700jYb.LIZ(transactionState);
                    }
                }
            };
            C1289810jYm c1289810jYm = c1289800jYl.c;
            synchronized (c1289810jYm.LIZIZ) {
                c1289810jYm.LIZIZ.add(interfaceC1289820jYn);
            }
            return c1289800jYl;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpsURLConnectionExtension", "getOutputStream", "java/io/IOException", ProfileManager.VERSION);
            LIZJ(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public final String getRequestProperty(String str) {
        return this.LIZ.getRequestProperty(str);
    }

    @Override // java.net.URLConnection
    public final void setAllowUserInteraction(boolean z) {
        this.LIZ.setAllowUserInteraction(z);
    }

    @Override // java.net.HttpURLConnection
    public final void setChunkedStreamingMode(int i) {
        this.LIZ.setChunkedStreamingMode(i);
    }

    @Override // java.net.URLConnection
    public final void setConnectTimeout(int i) {
        this.LIZ.setConnectTimeout(i);
    }

    @Override // java.net.URLConnection
    public final void setDefaultUseCaches(boolean z) {
        this.LIZ.setDefaultUseCaches(z);
    }

    @Override // java.net.URLConnection
    public final void setDoInput(boolean z) {
        this.LIZ.setDoInput(z);
    }

    @Override // java.net.URLConnection
    public final void setDoOutput(boolean z) {
        this.LIZ.setDoOutput(z);
    }

    @Override // java.net.HttpURLConnection
    public final void setFixedLengthStreamingMode(int i) {
        this.LIZ.setFixedLengthStreamingMode(i);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.LIZ.setHostnameVerifier(hostnameVerifier);
    }

    @Override // java.net.URLConnection
    public final void setIfModifiedSince(long j) {
        this.LIZ.setIfModifiedSince(j);
    }

    @Override // java.net.HttpURLConnection
    public final void setInstanceFollowRedirects(boolean z) {
        this.LIZ.setInstanceFollowRedirects(z);
    }

    @Override // java.net.URLConnection
    public final void setReadTimeout(int i) {
        this.LIZ.setReadTimeout(i);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.LIZ.setSSLSocketFactory(sSLSocketFactory);
    }

    @Override // java.net.URLConnection
    public final void setUseCaches(boolean z) {
        this.LIZ.setUseCaches(z);
    }

    public C1289700jYb(HttpsURLConnection httpsURLConnection) {
        super(httpsURLConnection.getURL());
        this.LIZ = httpsURLConnection;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int i) {
        LIZLLL();
        String headerField = this.LIZ.getHeaderField(i);
        LIZIZ();
        return headerField;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderFieldKey(int i) {
        LIZLLL();
        String headerFieldKey = this.LIZ.getHeaderFieldKey(i);
        LIZIZ();
        return headerFieldKey;
    }

    @Override // java.net.URLConnection
    public final Object getContent(Class[] clsArr) throws JSONException, IOException {
        LIZLLL();
        try {
            Object content = this.LIZ.getContent(clsArr);
            LIZIZ();
            return content;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpsURLConnectionExtension", "gcon2", "java/io/IOException", ProfileManager.VERSION);
            LIZJ(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String str) {
        LIZLLL();
        String headerField = this.LIZ.getHeaderField(str);
        LIZIZ();
        return headerField;
    }

    @Override // java.net.HttpURLConnection
    public final void setRequestMethod(String str) throws ProtocolException, JSONException {
        try {
            this.LIZ.setRequestMethod(str);
        } catch (ProtocolException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpsURLConnectionExtension", "setRequestMethod", "java/net/ProtocolException", ProfileManager.VERSION);
            LIZJ(e);
            throw e;
        }
    }

    public static void LIZ(TransactionState transactionState) throws JSONException {
        C1289690jYa c1289690jYaLIZ = transactionState.LIZ();
        C1289680jYZ.LIZ(transactionState);
        if (ApmContext.isDebugMode()) {
            String str = DebugLogger.TAG_NET;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addTransactionAndErrorData: ");
            sb.append(c1289690jYaLIZ.toString());
            Logger.d(str, StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ(Exception exc) throws JSONException {
        TransactionState transactionStateLIZLLL = LIZLLL();
        C1289740jYf.LIZJ(transactionStateLIZLLL, exc);
        if (!transactionStateLIZLLL.LIZIZ()) {
            C1289740jYf.LIZIZ(transactionStateLIZLLL, this.LIZ);
            C1289690jYa c1289690jYaLIZ = transactionStateLIZLLL.LIZ();
            C1289680jYZ.LIZ(transactionStateLIZLLL);
            if (ApmContext.isDebugMode()) {
                String str = DebugLogger.TAG_NET;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addTransactionAndErrorData: ");
                sb.append(c1289690jYaLIZ.toString());
                Logger.i(str, StringBuilderCache.release(sb));
            }
        }
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String str, String str2) throws JSONException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(this.LIZ, str, str2);
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String str, String str2) throws JSONException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(this.LIZ, str, str2);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final long getHeaderFieldDate(String str, long j) {
        LIZLLL();
        long headerFieldDate = this.LIZ.getHeaderFieldDate(str, j);
        LIZIZ();
        return headerFieldDate;
    }

    @Override // java.net.URLConnection
    public final int getHeaderFieldInt(String str, int i) {
        LIZLLL();
        int headerFieldInt = this.LIZ.getHeaderFieldInt(str, i);
        LIZIZ();
        return headerFieldInt;
    }
}
