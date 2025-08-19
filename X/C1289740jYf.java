package X;

import com.bytedance.apm.agent.instrumentation.transaction.TransactionState;
import com.bytedance.apm.util.UrlUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import org.apache.http.conn.ConnectTimeoutException;

/* renamed from: X.0jYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289740jYf {
    public static void LIZJ(TransactionState transactionState, Exception exc) {
        if (exc instanceof UnknownHostException) {
            transactionState.LJFF(-10);
            return;
        }
        if (!(exc instanceof SocketTimeoutException) && !(exc instanceof ConnectTimeoutException)) {
            if (exc instanceof ConnectException) {
                transactionState.LJFF(-12);
                return;
            }
            if (exc instanceof MalformedURLException) {
                transactionState.LJFF(-13);
                return;
            } else if (exc instanceof SSLException) {
                transactionState.LJFF(-14);
                return;
            } else {
                transactionState.LJFF(-1);
                return;
            }
        }
        transactionState.LJFF(-11);
    }

    public static void LIZ(TransactionState transactionState, HttpURLConnection httpURLConnection) {
        String string = httpURLConnection.getURL().toString();
        if (transactionState.LJIIIZ == null) {
            transactionState.LJIIIZ = string;
        }
        String strSanitizeUrl = UrlUtils.sanitizeUrl(string);
        if (strSanitizeUrl != null) {
            if (transactionState.LIZJ()) {
                C1289770jYi c1289770jYi = TransactionState.LJIIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setUrl is called on TransactionState in ");
                sb.append(transactionState.LJIIJ);
                sb.append(" state");
                StringBuilderCache.release(sb);
                c1289770jYi.LIZIZ();
            } else {
                transactionState.LIZ = strSanitizeUrl;
            }
        }
        transactionState.LIZJ = System.currentTimeMillis();
        if (!transactionState.LIZJ()) {
            transactionState.LIZIZ = "";
            return;
        }
        C1289770jYi c1289770jYi2 = TransactionState.LJIIL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setCarrier is called on TransactionState in ");
        sb2.append(transactionState.LJIIJ);
        sb2.append(" state");
        StringBuilderCache.release(sb2);
        c1289770jYi2.LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.apm.agent.instrumentation.transaction.TransactionState r5, java.net.HttpURLConnection r6) {
        /*
            java.lang.String r4 = "1"
            java.lang.String r3 = "inspectAndInstrumentResponse"
            java.lang.String r2 = "c.b.apm.agent.instrumentation.TransactionStateUtil"
            int r0 = r6.getContentLength()
            if (r0 < 0) goto L10
            long r0 = (long) r0
            r5.LIZLLL(r0)
        L10:
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(r6)     // Catch: java.io.IOException -> L15 java.lang.NullPointerException -> L1c
            goto L23
        L15:
            r1 = move-exception
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            goto L22
        L1c:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NullPointerException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        L22:
            r1 = 0
        L23:
            boolean r0 = r5.LIZIZ()
            if (r0 == 0) goto L51
            int r0 = r5.LJ
            if (r0 != 0) goto L31
            if (r1 == 0) goto L31
            r5.LJ = r1
        L31:
            X.0jYi r2 = com.bytedance.apm.agent.instrumentation.transaction.TransactionState.LJIIL
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setStatusCode(...) called on TransactionState in "
            r1.append(r0)
            com.bytedance.apm.agent.instrumentation.transaction.TransactionState$State r0 = r5.LJIIJ
            java.lang.String r0 = r0.toString()
            r1.append(r0)
            java.lang.String r0 = " state"
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZIZ()
            return
        L51:
            r5.LJ = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1289740jYf.LIZIZ(com.bytedance.apm.agent.instrumentation.transaction.TransactionState, java.net.HttpURLConnection):void");
    }
}
