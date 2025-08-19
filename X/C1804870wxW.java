package X;

import O.O;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wxW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1804870wxW {
    public static final C1804870wxW LIZ = new C1804870wxW();

    public final void onEvent(String safeApiName, TokenCert tokenCert, BPEAException e) {
        String strRelease;
        Intrinsics.checkNotNullParameter(safeApiName, "safeApiName");
        Intrinsics.checkNotNullParameter(e, "e");
        Object[] objArr = new Object[1];
        Integer numValueOf = Integer.valueOf(e.getErrorCode());
        String errorMsg = e.getErrorMsg();
        String token = null;
        if (tokenCert != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(", customInfo:");
            sb.append(tokenCert.customInfo());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = null;
        }
        objArr[0] = O.C("onBPEAException, errNo:", numValueOf, ", errMsg:", errorMsg, strRelease);
        BdpLogger.e(safeApiName, objArr);
        BdpAppEvent.Builder builder = BdpAppEvent.builder("mp_bpea_api_no_cert", null, null);
        builder.kv("safe_api_name", safeApiName);
        if (tokenCert != null) {
            token = tokenCert.getToken();
        }
        builder.kv("cert_name", token);
        builder.build().flush();
    }
}
