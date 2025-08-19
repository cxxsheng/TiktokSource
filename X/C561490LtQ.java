package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertPathValidatorException;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0LtQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C561490LtQ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static int LIZIZ(Throwable th) {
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

    public C561490LtQ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SLO_");
        sb.append(tag);
        this.LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(tag);
        sb2.append("_trigger");
        this.LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(tag);
        sb3.append("_result");
        this.LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(tag);
        sb4.append("_module");
        this.LIZLLL = StringBuilderCache.release(sb4);
    }

    public final void LJ(InterfaceC561500LtR error, Map<String, ? extends Object> map, String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(error, "error");
        String str3 = this.LIZLLL;
        int statusCode = error.getStatusCode();
        int errorCode = error.getErrorCode();
        String errorDesc = error.getErrorDesc();
        if (str2 == null) {
            str2 = "";
        }
        LIZJ(statusCode, errorCode, str3, errorDesc, str2, map);
    }

    public final void LJFF(InterfaceC561500LtR error, Map<String, ? extends Object> map, String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(error, "error");
        String str3 = this.LIZJ;
        int statusCode = error.getStatusCode();
        int errorCode = error.getErrorCode();
        String errorDesc = error.getErrorDesc();
        if (str2 == null) {
            str2 = "";
        }
        LIZJ(statusCode, errorCode, str3, errorDesc, str2, map);
    }

    public static Map LIZ(long j, long j2, long j3, long j4, long j5) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("network_response_timestamp", Long.valueOf(j2)), TuplesKt.to("network_deserialize_timestamp", Long.valueOf(j3)), TuplesKt.to("network_check_data_timestamp", Long.valueOf(j4)), TuplesKt.to("network_save_data_timestamp", Long.valueOf(j5)));
        if (j > 0) {
            mapMutableMapOf.put("network_request_timestamp", Long.valueOf(j));
        }
        return mapMutableMapOf;
    }

    public final void LIZJ(int i, int i2, String str, String str2, String str3, Map map) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", i2);
            jSONObject.put("error_desc", str2);
            jSONObject.put("error_extra", str3);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
            ALog.d(this.LIZ, "monitor, event=" + str + ", status=" + i + ", category=" + jSONObject);
            ApmAgent.monitorStatusAndEvent(str, i, jSONObject, null, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.mon.bas199", "mo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
