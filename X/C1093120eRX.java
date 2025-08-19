package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.retrofit2.ttnet.TTNetExceptionStorage;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0eRX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093120eRX {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZIZ(Throwable th) throws JSONException {
        String strLIZJ;
        if (th != null && (strLIZJ = LIZJ(th)) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_logid", strLIZJ);
            return jSONObject;
        }
        return null;
    }

    public static String LIZJ(Throwable th) {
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

    public static void LIZLLL(Map map, JSONObject jSONObject) throws JSONException {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
    }

    @JvmStatic
    public static final void LJ(final String enterFrom, final String clickMethod, final Throwable th, final boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: X.0eRV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ApmAgent.monitorEvent("VideoAI_Popup", C1093120eRX.LIZ(enterFrom, th, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel_open", clickMethod)), z), null, C1093120eRX.LIZIZ(th));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(java.lang.String r7, java.lang.Throwable r8, java.util.Map r9, boolean r10) throws org.json.JSONException {
        /*
            java.lang.String r4 = "enter_from"
            java.lang.String r1 = "status"
            r3 = 0
            if (r10 == 0) goto L16
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            r2.put(r1, r3)
            r2.put(r4, r7)
            LIZLLL(r9, r2)
            return r2
        L16:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            r0 = 1
            r2.put(r1, r0)
            r2.put(r4, r7)
            boolean r6 = r8 instanceof com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException
            r5 = 601(0x259, float:8.42E-43)
            r4 = 400(0x190, float:5.6E-43)
            if (r6 == 0) goto L8f
            r7 = r8
            com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException r7 = (com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException) r7
            java.lang.Integer r0 = r7.getErrorCode()
            if (r0 == 0) goto L8f
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            r0 = 600(0x258, float:8.41E-43)
            r1.<init>(r4, r0)
            java.lang.Integer r0 = r7.getErrorCode()
            if (r0 == 0) goto L8d
            int r0 = r0.intValue()
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L8d
        L4a:
            r1 = 1
        L4b:
            java.lang.String r0 = "error_type"
            r2.put(r0, r1)
            boolean r0 = r8 instanceof com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException
            if (r0 == 0) goto L67
            r3 = -1
        L55:
            java.lang.String r0 = "error_code"
            r2.put(r0, r3)
            java.lang.String r1 = LIZJ(r8)
            java.lang.String r0 = "error_logid"
            r2.put(r0, r1)
            LIZLLL(r9, r2)
            return r2
        L67:
            boolean r0 = r8 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L7d
            r1 = r8
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r1 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r1
            int r0 = r1.getStatusCode()
            if (r4 > r0) goto L7b
            if (r0 >= r5) goto L7b
            int r3 = r1.getStatusCode()
            goto L55
        L7b:
            r3 = -2
            goto L55
        L7d:
            if (r6 == 0) goto L55
            r0 = r8
            com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException r0 = (com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException) r0
            java.lang.Integer r0 = r0.getErrorCode()
            if (r0 == 0) goto L55
            int r3 = r0.intValue()
            goto L55
        L8d:
            r1 = 2
            goto L4b
        L8f:
            boolean r0 = r8 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L9f
            r0 = r8
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r0 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r0
            int r0 = r0.getStatusCode()
            if (r4 > r0) goto L9f
            if (r0 >= r5) goto L9f
            goto L4a
        L9f:
            r1 = 0
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1093120eRX.LIZ(java.lang.String, java.lang.Throwable, java.util.Map, boolean):org.json.JSONObject");
    }
}
