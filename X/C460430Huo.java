package X;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;

/* renamed from: X.0Huo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460430Huo {
    public String LIZ;
    public InputStream LIZIZ;
    public final C460450Huq LIZJ;
    public final String LIZLLL;

    public C460430Huo(C460450Huq c460450Huq, String str) {
        this.LIZJ = c460450Huq;
        this.LIZLLL = str;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [X.0Hup] */
    public final void LIZ() throws IOException {
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        C460450Huq c460450Huq = this.LIZJ;
        try {
            try {
                if (c460450Huq == null) {
                    return;
                }
                try {
                    try {
                        try {
                            URL urlLIZ = c460450Huq.LIZ();
                            if ("https".equals(urlLIZ.getProtocol().toLowerCase())) {
                                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(urlLIZ);
                                final String str = this.LIZLLL;
                                httpsURLConnection.setSSLSocketFactory(new Object(str) { // from class: X.0Hup
                                    public SSLContext LIZ;
                                    public final String LIZIZ;

                                    {
                                        this.LIZIZ = str;
                                    }

                                    public final boolean equals(Object obj) {
                                        return obj != null && obj.getClass().equals(C460440Hup.class);
                                    }

                                    public final int hashCode() {
                                        return C460440Hup.class.hashCode();
                                    }

                                    public final SSLContext LIZ() throws NoSuchAlgorithmException, IOException, KeyManagementException {
                                        if (this.LIZ == null) {
                                            final String str2 = this.LIZIZ;
                                            try {
                                                SSLContext sSLContext = SSLContext.getInstance("TLS");
                                                sSLContext.init(null, new TrustManager[]{new X509TrustManager(str2) { // from class: X.0Hut
                                                    public final X509TrustManager LIZ;
                                                    public final X509TrustManagerExtensions LIZIZ;
                                                    public final String LIZJ;

                                                    {
                                                        this.LIZJ = str2;
                                                        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                                                        trustManagerFactory.init((KeyStore) null);
                                                        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                                                        if (trustManagers.length == 0) {
                                                            throw new NoSuchAlgorithmException("no trust manager found");
                                                        }
                                                        X509TrustManager x509TrustManager = (X509TrustManager) trustManagers[0];
                                                        this.LIZ = x509TrustManager;
                                                        if (Build.VERSION.SDK_INT > 23) {
                                                            this.LIZIZ = new X509TrustManagerExtensions(x509TrustManager);
                                                        }
                                                    }

                                                    @Override // javax.net.ssl.X509TrustManager
                                                    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str3) throws CertificateException {
                                                        X509TrustManager x509TrustManager = this.LIZ;
                                                        if (x509TrustManager != null) {
                                                            x509TrustManager.checkClientTrusted(x509CertificateArr, str3);
                                                        }
                                                    }

                                                    @Override // javax.net.ssl.X509TrustManager
                                                    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str3) throws CertificateException {
                                                        X509TrustManagerExtensions x509TrustManagerExtensions;
                                                        if (Build.VERSION.SDK_INT <= 23 || (x509TrustManagerExtensions = this.LIZIZ) == null) {
                                                            X509TrustManager x509TrustManager = this.LIZ;
                                                            if (x509TrustManager != null) {
                                                                x509TrustManager.checkServerTrusted(x509CertificateArr, str3);
                                                            }
                                                        } else {
                                                            x509TrustManagerExtensions.checkServerTrusted(x509CertificateArr, str3, "");
                                                        }
                                                        try {
                                                            X500Principal issuerX500Principal = x509CertificateArr[0].getIssuerX500Principal();
                                                            ArrayList arrayList = new ArrayList(0);
                                                            arrayList.add(".*(GeoTrust|VeriSign|Symantec|GlobalSign|CFCA|Entrust|Thawte|DigiCert).*");
                                                            if (!TextUtils.isEmpty(this.LIZJ)) {
                                                                arrayList.add(this.LIZJ);
                                                            }
                                                            for (int i = 0; i < arrayList.size(); i++) {
                                                                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) arrayList.get(i), 2).matcher(issuerX500Principal.getName()).matches()) {
                                                                    X500Principal subjectX500Principal = x509CertificateArr[0].getSubjectX500Principal();
                                                                    ArrayList arrayList2 = new ArrayList(0);
                                                                    arrayList2.add(".*CN=.*(\\.cup\\.com\\.cn|\\.95516\\.com|\\.chinaunionpay\\.com|\\.unionpay\\.com|\\.unionpaysecure\\.com|\\.95516\\.net)(,.*|$)");
                                                                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                                                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) arrayList2.get(i2), 2).matcher(subjectX500Principal.getName()).matches()) {
                                                                            return;
                                                                        }
                                                                    }
                                                                    throw new CertificateException();
                                                                }
                                                            }
                                                            throw new CertificateException();
                                                        } catch (Exception unused) {
                                                            throw new CertificateException();
                                                        }
                                                    }

                                                    @Override // javax.net.ssl.X509TrustManager
                                                    public final X509Certificate[] getAcceptedIssuers() {
                                                        return this.LIZ.getAcceptedIssuers();
                                                    }
                                                }}, null);
                                                this.LIZ = sSLContext;
                                            } catch (Exception e) {
                                                throw new IOException(e.getMessage());
                                            }
                                        }
                                        return this.LIZ;
                                    }
                                }.LIZ().getSocketFactory());
                                httpURLConnection = httpsURLConnection;
                            } else {
                                httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(urlLIZ);
                            }
                            this.LIZJ.getClass();
                            httpURLConnection.setRequestMethod("POST");
                            httpURLConnection.setReadTimeout(60000);
                            httpURLConnection.setConnectTimeout(30000);
                            httpURLConnection.setInstanceFollowRedirects(true);
                            httpURLConnection.setUseCaches(false);
                            this.LIZJ.getClass();
                            this.LIZJ.getClass();
                            httpURLConnection.setDoOutput(true);
                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
                            outputStreamWriter.write(this.LIZJ.LIZIZ);
                            outputStreamWriter.flush();
                            outputStreamWriter.close();
                            httpURLConnection.connect();
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
                                InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                                this.LIZIZ = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
                                if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                                    this.LIZ = C460410Hum.LIZIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                }
                            } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) != 401 && GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) != 404) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
                            }
                            inputStream = this.LIZIZ;
                        } catch (SSLHandshakeException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            inputStream = this.LIZIZ;
                            if (inputStream == null) {
                                return;
                            }
                        }
                    } catch (IOException e2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        inputStream = this.LIZIZ;
                        if (inputStream == null) {
                            return;
                        }
                    }
                } catch (IllegalStateException e3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    inputStream = this.LIZIZ;
                    if (inputStream == null) {
                        return;
                    }
                } catch (Exception e4) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    inputStream = this.LIZIZ;
                    if (inputStream == null) {
                        return;
                    }
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable th) {
                try {
                    InputStream inputStream2 = this.LIZIZ;
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                } catch (Exception unused) {
                }
                throw th;
            }
        } catch (Exception unused2) {
        }
    }
}
