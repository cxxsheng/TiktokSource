package X;

import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertPathValidatorException;

/* renamed from: X.0FQJ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FQJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(boolean z) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(Boolean.valueOf(z), "is_success");
        C1866710yZG.LJFF("show_light_interaction_anim", c1849320y7D.builder());
    }

    public static int LIZ(Throwable th) {
        if (th instanceof SocketTimeoutException) {
            return -100001;
        }
        if (th instanceof UnknownHostException) {
            return -100002;
        }
        if (th instanceof ConnectException) {
            return -100003;
        }
        if (th instanceof CertPathValidatorException) {
            return -100004;
        }
        if (th instanceof SocketException) {
            return -100005;
        }
        return 0;
    }

    public static void LIZJ(long j, boolean z) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(Boolean.valueOf(z), "is_success");
        c1849320y7D.LJIJJLI(j, "cost");
        C1866710yZG.LJFF("get_strategy_config_result", c1849320y7D.builder());
    }

    public static void LIZIZ(long j, Throwable th, boolean z) {
        int i;
        int i2;
        int statusCode = 0;
        if (th != null) {
            if (th instanceof IllegalArgumentException) {
                i2 = 1;
                statusCode = -1;
            } else if (LIZ(th) != 0) {
                statusCode = LIZ(th);
                i2 = 2;
            } else if (th instanceof ApiServerException) {
                statusCode = ((ApiException) th).getErrorCode();
                i2 = 4;
            } else if (th instanceof NetworkNotAvailabeException) {
                statusCode = ((NetworkNotAvailabeException) th).getCronetInternalErrorCode();
                i2 = 5;
            } else if (th instanceof CronetIOException) {
                CronetIOException cronetIOException = (CronetIOException) th;
                if (cronetIOException.getStatusCode() == 0) {
                    statusCode = cronetIOException.getCronetInternalErrorCode();
                    i2 = 6;
                } else {
                    statusCode = cronetIOException.getStatusCode();
                    i2 = 3;
                }
            } else {
                i2 = 99;
            }
            i = statusCode;
            statusCode = i2;
        } else {
            i = 0;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(Boolean.valueOf(z), "is_success");
        c1849320y7D.LJIJJLI(j, "cost");
        c1849320y7D.LJIL(statusCode, "status_code");
        c1849320y7D.LJIL(i, "error_code");
        C1866710yZG.LJFF("fetch_resource_info_result", c1849320y7D.builder());
    }
}
