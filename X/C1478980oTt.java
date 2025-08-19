package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478980oTt {
    public static final AnonymousClass1814 LIZ(C1478990oTu c1478990oTu) {
        boolean z;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(c1478990oTu, "<this>");
        try {
            String str = c1478990oTu.LIZIZ;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            String str2 = "";
            if (z) {
                jSONObject = new JSONObject();
            } else {
                String str3 = c1478990oTu.LIZIZ;
                if (str3 == null) {
                    str3 = "";
                }
                jSONObject = new JSONObject(str3);
            }
            String strOptString = jSONObject.optString("merchant_id", "");
            String strOptString2 = jSONObject.optString(Constants.APP_ID, "");
            String strOptString3 = jSONObject.optString("product_id", "");
            String strOptString4 = jSONObject.optString("sdk_params", "");
            String str4 = c1478990oTu.LIZ;
            if (str4 != null) {
                str2 = str4;
            }
            Intrinsics.checkNotNull(strOptString);
            Intrinsics.checkNotNull(strOptString2);
            Intrinsics.checkNotNull(strOptString3);
            Intrinsics.checkNotNull(strOptString4);
            return new AnonymousClass1814(str2, strOptString, strOptString2, strOptString3, strOptString4);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.wal.mo.OrderDataKt", "toOrderData", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("order data error: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                ALogger.e("WalletPay", StringBuilderCache.release(sb));
            }
            AnonymousClass1814 anonymousClass1814 = new AnonymousClass1814("", "", "", "", "");
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = anonymousClass1814;
            }
            return (AnonymousClass1814) objCreateFailure;
        }
    }
}
