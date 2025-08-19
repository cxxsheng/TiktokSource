package X;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.net.InetAddress;
import okhttp3.ttnet.TTNetDns;

/* renamed from: X.1A3T, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A3T implements TTNetDns {
    public static volatile C1A3T LIZ;

    public static String LIZ(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(851585632);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static C1A3T LIZIZ() {
        if (LIZ == null) {
            synchronized (C1A3T.class) {
                if (LIZ == null) {
                    LIZ = new C1A3T();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x024a A[Catch: Exception -> 0x02b9, TryCatch #1 {Exception -> 0x02b9, blocks: (B:109:0x023b, B:110:0x0244, B:112:0x024a, B:114:0x0252, B:116:0x025c, B:117:0x0264, B:121:0x027a, B:122:0x0289, B:131:0x02a5, B:124:0x028d, B:125:0x0290, B:126:0x0293, B:127:0x0296, B:128:0x029b, B:130:0x02a1), top: B:138:0x023b }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x028d A[Catch: Exception -> 0x02b9, TryCatch #1 {Exception -> 0x02b9, blocks: (B:109:0x023b, B:110:0x0244, B:112:0x024a, B:114:0x0252, B:116:0x025c, B:117:0x0264, B:121:0x027a, B:122:0x0289, B:131:0x02a5, B:124:0x028d, B:125:0x0290, B:126:0x0293, B:127:0x0296, B:128:0x029b, B:130:0x02a1), top: B:138:0x023b }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0290 A[Catch: Exception -> 0x02b9, TryCatch #1 {Exception -> 0x02b9, blocks: (B:109:0x023b, B:110:0x0244, B:112:0x024a, B:114:0x0252, B:116:0x025c, B:117:0x0264, B:121:0x027a, B:122:0x0289, B:131:0x02a5, B:124:0x028d, B:125:0x0290, B:126:0x0293, B:127:0x0296, B:128:0x029b, B:130:0x02a1), top: B:138:0x023b }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0293 A[Catch: Exception -> 0x02b9, TryCatch #1 {Exception -> 0x02b9, blocks: (B:109:0x023b, B:110:0x0244, B:112:0x024a, B:114:0x0252, B:116:0x025c, B:117:0x0264, B:121:0x027a, B:122:0x0289, B:131:0x02a5, B:124:0x028d, B:125:0x0290, B:126:0x0293, B:127:0x0296, B:128:0x029b, B:130:0x02a1), top: B:138:0x023b }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0296 A[Catch: Exception -> 0x02b9, TryCatch #1 {Exception -> 0x02b9, blocks: (B:109:0x023b, B:110:0x0244, B:112:0x024a, B:114:0x0252, B:116:0x025c, B:117:0x0264, B:121:0x027a, B:122:0x0289, B:131:0x02a5, B:124:0x028d, B:125:0x0290, B:126:0x0293, B:127:0x0296, B:128:0x029b, B:130:0x02a1), top: B:138:0x023b }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x029b A[Catch: Exception -> 0x02b9, TryCatch #1 {Exception -> 0x02b9, blocks: (B:109:0x023b, B:110:0x0244, B:112:0x024a, B:114:0x0252, B:116:0x025c, B:117:0x0264, B:121:0x027a, B:122:0x0289, B:131:0x02a5, B:124:0x028d, B:125:0x0290, B:126:0x0293, B:127:0x0296, B:128:0x029b, B:130:0x02a1), top: B:138:0x023b }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02a1 A[Catch: Exception -> 0x02b9, TryCatch #1 {Exception -> 0x02b9, blocks: (B:109:0x023b, B:110:0x0244, B:112:0x024a, B:114:0x0252, B:116:0x025c, B:117:0x0264, B:121:0x027a, B:122:0x0289, B:131:0x02a5, B:124:0x028d, B:125:0x0290, B:126:0x0293, B:127:0x0296, B:128:0x029b, B:130:0x02a1), top: B:138:0x023b }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0225 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    @Override // okhttp3.ttnet.TTNetDns
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final okhttp3.ttnet.TTNetDnsResult lookup(java.lang.String r12, int r13) throws java.util.concurrent.ExecutionException, org.json.JSONException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A3T.lookup(java.lang.String, int):okhttp3.ttnet.TTNetDnsResult");
    }
}
