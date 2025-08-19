package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertPathValidatorException;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1022360cbP {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1022360cbP(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SLOStatistic_");
        sb.append(scene);
        this.LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(scene);
        sb2.append("_network_trigger");
        this.LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(scene);
        sb3.append("_network_finish");
        this.LIZJ = StringBuilderCache.release(sb3);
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

    public static void LJIIJJI(C1022360cbP c1022360cbP, boolean z) throws JSONException {
        c1022360cbP.LJIIIZ(0, null, z);
    }

    public final void LJIIIIZZ(Map map, boolean z) throws JSONException {
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequestSuccess, retry=");
        sb.append(z);
        ALog.w(str, StringBuilderCache.release(sb));
        String str2 = this.LIZJ;
        getClass();
        LIZJ(str2, 0, 0, "", z, map);
    }

    public final void LJIIIZ(int i, Map map, boolean z) throws JSONException {
        String str = this.LIZIZ;
        getClass();
        LIZJ(str, i, 0, "", z, map);
    }

    public final Pair LJII(Throwable e, Map map, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof IllegalArgumentException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request arg error ");
            sb.append(e.getMessage());
            sb.append(' ');
            sb.append(e);
            sb.append(' ');
            sb.append(e.getClass());
            String errorMessage = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            String str = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onRequestArgError, retry=");
            sb2.append(z);
            sb2.append(", code=");
            sb2.append(-1);
            sb2.append(", ");
            sb2.append(errorMessage);
            ALog.w(str, StringBuilderCache.release(sb2));
            LIZJ(this.LIZJ, 1, -1, errorMessage, z, map);
            return new Pair(new C0XUF(1, -1, errorMessage), "IllegalArgumentException");
        }
        if (LIZ(e) != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("network error, ");
            sb3.append(e.getMessage());
            sb3.append(", ");
            sb3.append(e.getClass());
            sb3.append(' ');
            sb3.append(e);
            return new Pair(LJI(LIZ(e), StringBuilderCache.release(sb3), map, z), "LocalNetworkException");
        }
        if (e instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) e;
            int errorCode = apiServerException.getErrorCode();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("server business error: ");
            sb4.append(apiServerException.getErrorMsg());
            sb4.append(", ");
            sb4.append(e.getClass());
            sb4.append(' ');
            sb4.append(e);
            return new Pair(LJ(errorCode, StringBuilderCache.release(sb4), map, z), "ApiServerException");
        }
        if (e instanceof NetworkNotAvailabeException) {
            int cronetInternalErrorCode = ((NetworkNotAvailabeException) e).getCronetInternalErrorCode();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("network not available ");
            sb5.append(cronetInternalErrorCode);
            sb5.append(' ');
            sb5.append(e.getMessage());
            sb5.append(' ');
            sb5.append(e.getClass());
            sb5.append(' ');
            sb5.append(e);
            return new Pair(LJI(((NetworkNotAvailabeException) e).getCronetInternalErrorCode(), StringBuilderCache.release(sb5), map, z), "NetworkNotAvailabeException");
        }
        if (e instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) e;
            if (cronetIOException.getStatusCode() == 0) {
                int cronetInternalErrorCode2 = cronetIOException.getCronetInternalErrorCode();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("network error code=");
                sb6.append(cronetInternalErrorCode2);
                sb6.append(' ');
                sb6.append(e.getMessage());
                sb6.append(' ');
                sb6.append(e.getClass());
                sb6.append(' ');
                sb6.append(e);
                return new Pair(LJI(cronetInternalErrorCode2, StringBuilderCache.release(sb6), map, z), "CronetInternalError");
            }
            int statusCode = cronetIOException.getStatusCode();
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("server error code=");
            sb7.append(statusCode);
            sb7.append(", cronetCode=");
            sb7.append(cronetIOException.getCronetInternalErrorCode());
            sb7.append(' ');
            sb7.append(e.getMessage());
            sb7.append(' ');
            sb7.append(e);
            sb7.append(' ');
            sb7.append(e.getClass());
            String errorMessage2 = StringBuilderCache.release(sb7);
            Intrinsics.checkNotNullParameter(errorMessage2, "errorMessage");
            String str2 = this.LIZ;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("onServerError, retry=");
            sb8.append(z);
            sb8.append(", code=");
            sb8.append(statusCode);
            sb8.append(", ");
            sb8.append(errorMessage2);
            ALog.w(str2, StringBuilderCache.release(sb8));
            LIZJ(this.LIZJ, 3, statusCode, errorMessage2, z, map);
            return new Pair(new C0XUF(3, statusCode, errorMessage2), "CronetServerError");
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("onRequestError unknown error ");
        sb9.append(e.getMessage());
        sb9.append(' ');
        sb9.append(e);
        return new Pair(LJIILIIL(0, StringBuilderCache.release(sb9), map, z), "UnknownError");
    }

    public final C0XUF LJ(int i, String errorMessage, Map map, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBusinessError, retry=");
        sb.append(z);
        sb.append(", code=");
        sb.append(i);
        sb.append(", ");
        sb.append(errorMessage);
        ALog.w(str, StringBuilderCache.release(sb));
        LIZJ(this.LIZJ, 5, i, errorMessage, z, map);
        return new C0XUF(5, i, errorMessage);
    }

    public final C0XUF LJFF(int i, String errorMessage, Map map, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDataVerifyError, retry=");
        sb.append(z);
        sb.append(", code=");
        sb.append(i);
        sb.append(", ");
        sb.append(errorMessage);
        ALog.w(str, StringBuilderCache.release(sb));
        LIZIZ(6, this.LIZJ, errorMessage, i, map, z);
        return new C0XUF(6, i, errorMessage);
    }

    public final C0XUF LJI(int i, String errorMessage, Map map, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkError, retry=");
        sb.append(z);
        sb.append(", code=");
        sb.append(i);
        sb.append(", ");
        sb.append(errorMessage);
        ALog.w(str, StringBuilderCache.release(sb));
        LIZJ(this.LIZJ, 2, i, errorMessage, z, map);
        return new C0XUF(2, i, errorMessage);
    }

    public final C0XUF LJIIL(int i, String errorMessage, Map map, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnSerializeError, retry=");
        sb.append(z);
        sb.append(", code=");
        sb.append(i);
        sb.append(", ");
        sb.append(errorMessage);
        ALog.w(str, StringBuilderCache.release(sb));
        LIZJ(this.LIZJ, 4, i, errorMessage, z, map);
        return new C0XUF(4, i, errorMessage);
    }

    public final C0XUF LJIILIIL(int i, String errorMessage, Map map, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnknownError, retry=");
        sb.append(z);
        sb.append(", code=");
        sb.append(i);
        sb.append(", ");
        sb.append(errorMessage);
        ALog.w(str, StringBuilderCache.release(sb));
        LIZJ(this.LIZJ, 99, i, errorMessage, z, map);
        return new C0XUF(99, i, errorMessage);
    }

    public static void LIZJ(String str, int i, int i2, String str2, boolean z, Map map) throws JSONException {
        LIZIZ(i, str, str2, i2, map, z);
    }

    public static void LIZIZ(int i, String str, String str2, int i2, Map map, boolean z) throws JSONException {
        int i3;
        Set<Map.Entry> setEntrySet;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", i2);
        jSONObject.put("error_desc", str2);
        jSONObject.put("error_domain", "");
        if (z) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        jSONObject.put("retry", i3);
        jSONObject.put("network_request_timestamp", i2);
        jSONObject.put("network_response_timestamp", i2);
        jSONObject.put("network_deserialize_timestamp", i2);
        jSONObject.put("network_check_data_timestamp", i2);
        jSONObject.put("network_save_data_timestamp", i2);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        ApmAgent.monitorStatusAndEvent(str, i, jSONObject, null, null);
    }
}
