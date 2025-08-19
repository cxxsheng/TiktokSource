package X;

import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.settings.WebRedirectHttpsConvert;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.0iAK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class CallableC1236210iAK<V> implements Callable {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d = "convert";

    public CallableC1236210iAK(WebView webView, String str, String str2) {
        this.a = webView;
        this.b = str;
        this.c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object objCreateFailure;
        Gson gson = C1242220iK1.LIZ;
        try {
            objCreateFailure = new JSONObject(C1242220iK1.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("hybrid_url", String.valueOf(this.a.getUrl())), TuplesKt.to("container", this.a.getClass().getName()), TuplesKt.to("page", C1281690jLg.LIZ()), TuplesKt.to("request_url", String.valueOf(this.b)), TuplesKt.to("method", this.c), TuplesKt.to("action", this.d))));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.pro13.HttpsConvertProcessor$reportIllegalUrl$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            boolean z = C1236240iAN.LIZ;
            C1236240iAN.LIZIZ((JSONObject) objCreateFailure, Integer.valueOf(((C960130az2) WebRedirectHttpsConvert.LIZIZ.getValue()).LIZJ()), "https_guard_illegal_url");
        }
        return 0;
    }
}
