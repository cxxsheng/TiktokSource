package com.byted.cast.linkcommon.cybergarage.xml;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.http.HTTPResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes43.dex */
public abstract class Parser {
    public static final String TAG = "Parser";
    public ContextManager.CastContext mCastContext;
    public CastLogger mLogger;
    public CastMonitor mMonitor;

    public abstract Node parse(InputStream inputStream);

    public Parser(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(this.mCastContext);
    }

    public Node parse(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            Node node = parse(fileInputStream);
            fileInputStream.close();
            return node;
        } catch (Exception e) {
            throw new ParserException(e);
        }
    }

    public Node parse(String str) {
        try {
            return parse(new ByteArrayInputStream(str.getBytes()));
        } catch (Exception e) {
            throw new ParserException(e);
        }
    }

    public Node parse(URL url, ParserType parserType, boolean z) throws ParserException, IOException {
        HttpURLConnection httpURLConnection;
        HTTPResponse hTTPResponsePost;
        String exception;
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
        if (url == null) {
            return null;
        }
        String host = url.getHost();
        int port = url.getPort();
        String path = url.getPath();
        try {
            httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
        } catch (Exception e) {
            e = e;
            httpURLConnection = null;
        }
        try {
            httpURLConnection.setRequestMethod("GET");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Content-Length", "0");
            if (z) {
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.setConnectTimeout(5000);
            } else {
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(10000);
            }
            if (host != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(host);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(port);
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "HOST", StringBuilderCache.release(sb));
            }
            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
            Node node = parse(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
            node.setApplicationUrl(httpURLConnection.getHeaderField("Application-URL"));
            return node;
        } catch (Exception e2) {
            e = e2;
            String message = e.getMessage();
            if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                try {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                } catch (IOException unused) {
                }
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            HTTPRequest hTTPRequest = new HTTPRequest(this.mCastContext);
            hTTPRequest.setMethod("GET");
            hTTPRequest.setURI(path);
            if (z) {
                hTTPResponsePost = hTTPRequest.post(host, port, 5000, 5000);
            } else {
                hTTPResponsePost = hTTPRequest.post(host, port);
            }
            if (!hTTPResponsePost.isSuccessful() && !z) {
                if (hTTPResponsePost.getCommandExecuteStatus() != null && !TextUtils.isEmpty(hTTPResponsePost.getCommandExecuteStatus().getException())) {
                    exception = hTTPResponsePost.getCommandExecuteStatus().getException();
                } else {
                    exception = "";
                }
                this.mMonitor.getSourceMonitor().trackBDDLNAParseUrlFailureInfo(parserType.getTypeName(), url.toString(), message, exception);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("HTTP comunication failed: no answer from peer. Unable to retrive resoure ->");
                sb2.append(url);
                throw new ParserException(StringBuilderCache.release(sb2));
            }
            return parse(new ByteArrayInputStream(new String(hTTPResponsePost.getContent()).getBytes()));
        }
    }

    public int isRequestLocationSuccessBySocket(URL url, boolean z, int i, int i2) throws IOException {
        HTTPResponse hTTPResponsePost;
        if (url == null) {
            this.mLogger.d(TAG, " isRequestLocationSuccessBySocket location is null");
            return 22700004;
        }
        String host = url.getHost();
        int port = url.getPort();
        if (port < 0 || port > 65535) {
            port = 80;
        }
        String path = url.getPath();
        HTTPRequest hTTPRequest = new HTTPRequest(this.mCastContext);
        hTTPRequest.setMethod("GET");
        hTTPRequest.setURI(path);
        if (z) {
            hTTPResponsePost = hTTPRequest.post(host, port, i, i2);
        } else {
            hTTPResponsePost = hTTPRequest.post(host, port, 5000, 5000);
        }
        if (!hTTPResponsePost.isSuccessful()) {
            this.mLogger.d(TAG, " isRequestLocationSuccessBySocket parse false by socket");
            if (hTTPResponsePost.getCommandExecuteStatus() != null && hTTPResponsePost.getCommandExecuteStatus().getPlayErrorCode() != 0) {
                return hTTPResponsePost.getCommandExecuteStatus().getPlayErrorCode();
            }
            if (hTTPResponsePost.getStatusCode() != 0) {
                return hTTPResponsePost.getStatusCode() + 22540000;
            }
            return 22700000;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(new String(hTTPResponsePost.getContent()).getBytes());
        try {
            try {
                parse(byteArrayInputStream);
                this.mLogger.d(TAG, " isRequestLocationSuccessBySocket parse success by socket");
                try {
                    byteArrayInputStream.close();
                    return 0;
                } catch (Exception e) {
                    e.printStackTrace();
                    return 0;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                this.mLogger.d(TAG, " isRequestLocationSuccessBySocket parse false by socket");
                try {
                    byteArrayInputStream.close();
                    return 22700005;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return 22700005;
                }
            }
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
                throw th;
            } catch (Exception e4) {
                e4.printStackTrace();
                throw th;
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0094: IF  (r2 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:104:? (LINE:67567764), block:B:36:0x0094 */
    public int isRequestLocationSuccess(URL url, boolean z, int i, int i2) throws IOException {
        HttpURLConnection httpURLConnection;
        HTTPResponse hTTPResponsePost;
        if (url == null) {
            this.mLogger.d(TAG, " isRequestLocationSuccess location is null");
            return 22700004;
        }
        String host = url.getHost();
        int port = url.getPort();
        if (port < 0 || port > 65535) {
            port = 80;
        }
        String path = url.getPath();
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
                try {
                    httpURLConnection.setRequestMethod("GET");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Content-Length", "0");
                    if (z) {
                        httpURLConnection.setConnectTimeout(i);
                        httpURLConnection.setReadTimeout(i2);
                    } else {
                        httpURLConnection.setConnectTimeout(5000);
                        httpURLConnection.setReadTimeout(5000);
                    }
                    if (host != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(host);
                        sb.append(Constants.COLON_SEPARATOR);
                        sb.append(port);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "HOST", StringBuilderCache.release(sb));
                    }
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                    parse(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                    this.mLogger.d(TAG, " isRequestLocationSuccess parse success by connect");
                    if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                        try {
                            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    httpURLConnection.disconnect();
                    return 0;
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                        try {
                            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    HTTPRequest hTTPRequest = new HTTPRequest(this.mCastContext);
                    hTTPRequest.setMethod("GET");
                    hTTPRequest.setURI(path);
                    if (z) {
                        hTTPResponsePost = hTTPRequest.post(host, port, i, i2);
                    } else {
                        hTTPResponsePost = hTTPRequest.post(host, port, 5000, 5000);
                    }
                    if (!hTTPResponsePost.isSuccessful()) {
                        this.mLogger.d(TAG, " isRequestLocationSuccess parse false by socket");
                        if (hTTPResponsePost.getCommandExecuteStatus() != null && hTTPResponsePost.getCommandExecuteStatus().getPlayErrorCode() != 0) {
                            return hTTPResponsePost.getCommandExecuteStatus().getPlayErrorCode();
                        }
                        if (hTTPResponsePost.getStatusCode() != 0) {
                            return hTTPResponsePost.getStatusCode() + 22540000;
                        }
                        return 22700000;
                    }
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(new String(hTTPResponsePost.getContent()).getBytes());
                    try {
                        try {
                            parse(byteArrayInputStream);
                            this.mLogger.d(TAG, " isRequestLocationSuccess parse success by socket");
                            try {
                                byteArrayInputStream.close();
                                return 0;
                            } catch (Exception e4) {
                                e4.printStackTrace();
                                return 0;
                            }
                        } catch (Exception e5) {
                            e5.printStackTrace();
                            this.mLogger.d(TAG, " isRequestLocationSuccess parse false by socket");
                            try {
                                byteArrayInputStream.close();
                                return 22700005;
                            } catch (Exception e6) {
                                e6.printStackTrace();
                                return 22700005;
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            byteArrayInputStream.close();
                            throw th;
                        } catch (Exception e7) {
                            e7.printStackTrace();
                            throw th;
                        }
                    }
                }
            } finally {
            }
        } catch (Exception e8) {
            e = e8;
            httpURLConnection = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
