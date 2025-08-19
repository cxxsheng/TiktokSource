package X;

import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.retrofit2.ttnet.TTNetExceptionStorage;
import com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.IntRange;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10Dx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19253410Dx {
    public static final C19253410Dx LIZ = new C19253410Dx();

    public static JSONObject LIZJ(Throwable th) throws JSONException {
        String strLIZLLL;
        if (th != null && (strLIZLLL = LIZLLL(th)) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_logid", strLIZLLL);
            return jSONObject;
        }
        return null;
    }

    public static int LIZIZ(Throwable th) {
        Integer errorCode;
        if (th instanceof NetworkNotAvailabeException) {
            return -1;
        }
        if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            int statusCode = cronetIOException.getStatusCode();
            if (400 <= statusCode && statusCode < 601) {
                return cronetIOException.getStatusCode();
            }
            return -2;
        }
        if (!(th instanceof FavoritesFolderException) || (errorCode = ((FavoritesFolderException) th).getErrorCode()) == null) {
            return 0;
        }
        return errorCode.intValue();
    }

    public static String LIZLLL(Throwable th) {
        if (th instanceof FavoritesFolderException) {
            FavoritesFolderException favoritesFolderException = (FavoritesFolderException) th;
            if (favoritesFolderException.getErrorCode() != null) {
                IntRange intRange = new IntRange(400, 600);
                Integer errorCode = favoritesFolderException.getErrorCode();
                if (errorCode == null || !intRange.contains(errorCode.intValue())) {
                    String logId = favoritesFolderException.getLogId();
                    if (logId == null) {
                        return "";
                    }
                    return logId;
                }
            }
        }
        if (th instanceof CronetIOException) {
            return ((TTNetExceptionStorage) th).traceCode;
        }
        return null;
    }

    @JvmStatic
    public static final void LJ(Throwable th, boolean z) {
        LIZ.getClass();
        MonitorUtils.monitorEvent("get_listcollection", LIZ(th, z), null, LIZJ(th));
    }

    @JvmStatic
    public static final void LJFF(Throwable th, boolean z) {
        LIZ.getClass();
        MonitorUtils.monitorEvent("collects_create", LIZ(th, z), null, LIZJ(th));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(java.lang.Throwable r6, boolean r7) throws org.json.JSONException {
        /*
            r5 = 0
            java.lang.String r3 = "enter_from"
            java.lang.String r1 = "status"
            if (r7 == 0) goto L19
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            r2.put(r1, r5)
            X.10GE r0 = X.C19252910Ds.LIZ()
            java.lang.String r0 = r0.LIZIZ
            r2.put(r3, r0)
            return r2
        L19:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            r0 = 1
            r2.put(r1, r0)
            X.10GE r0 = X.C19252910Ds.LIZ()
            java.lang.String r0 = r0.LIZIZ
            r2.put(r3, r0)
            X.10Dx r0 = X.C19253410Dx.LIZ
            r0.getClass()
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException
            r4 = 400(0x190, float:5.6E-43)
            if (r0 == 0) goto L71
            r3 = r6
            com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException r3 = (com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException) r3
            java.lang.Integer r0 = r3.getErrorCode()
            if (r0 == 0) goto L71
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            r0 = 600(0x258, float:8.41E-43)
            r1.<init>(r4, r0)
            java.lang.Integer r0 = r3.getErrorCode()
            if (r0 == 0) goto L6f
            int r0 = r0.intValue()
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L6f
        L56:
            r5 = 1
        L57:
            java.lang.String r0 = "error_type"
            r2.put(r0, r5)
            java.lang.String r1 = "error_code"
            int r0 = LIZIZ(r6)
            r2.put(r1, r0)
            java.lang.String r1 = "error_logid"
            java.lang.String r0 = LIZLLL(r6)
            r2.put(r1, r0)
            return r2
        L6f:
            r5 = 2
            goto L57
        L71:
            boolean r0 = r6 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L57
            r0 = r6
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r0 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r0
            int r1 = r0.getStatusCode()
            if (r4 > r1) goto L57
            r0 = 601(0x259, float:8.42E-43)
            if (r1 >= r0) goto L57
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19253410Dx.LIZ(java.lang.Throwable, boolean):org.json.JSONObject");
    }
}
