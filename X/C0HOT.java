package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HOT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HOT implements Interceptor {
    public final boolean a;

    public C0HOT(boolean z) {
        this.a = z;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) throws Exception {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        try {
            SsResponse<?> ssResponseProceed = chain.proceed(request);
            Intrinsics.checkNotNull(request);
            Intrinsics.checkNotNull(ssResponseProceed);
            LIZ(request, ssResponseProceed);
            return ssResponseProceed;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.int2.log24", "int", "java/lang/Exception", ProfileManager.VERSION);
            Intrinsics.checkNotNull(request);
            Spm.Companion.getClass();
            Spm spmLIZ = C1614140rzt.LIZ("a100.b4000");
            spmLIZ.result(100);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            spmLIZ.reason(message);
            spmLIZ.addArg(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, request.getPath());
            C928320a9j.LIZ(spmLIZ, "network");
            throw e;
        }
    }

    public final void LIZ(Request request, SsResponse<?> ssResponse) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String string;
        List<Header> listHeaders = ssResponse.headers();
        Intrinsics.checkNotNull(listHeaders);
        String value = null;
        for (Header header : listHeaders) {
            if (Intrinsics.areEqual(header.getName(), "x-tt-logid")) {
                value = header.getValue();
            }
        }
        if (this.a) {
            try {
                Uri uri = Uri.parse(request.getUrl());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                JSONObject jSONObject = new JSONObject();
                if (!queryParameterNames.isEmpty()) {
                    for (String str : queryParameterNames) {
                        jSONObject.put(str, uri.getQueryParameter(str));
                    }
                }
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.int2.log24", "r", "java/lang/Exception", ProfileManager.VERSION);
                e.getLocalizedMessage();
            }
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        int length = 0;
        if (value != null && value.length() != 0) {
            Spm.Companion.getClass();
            Spm spmLIZ = C1614140rzt.LIZ("a100.b4000");
            spmLIZ.result(ssResponse.code());
            spmLIZ.addArg("logid", value);
            spmLIZ.addArg("param", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            spmLIZ.addArg("request_size", Integer.valueOf(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length()));
            Object objBody = ssResponse.body();
            if (objBody != null && (string = objBody.toString()) != null) {
                length = string.length();
            }
            spmLIZ.addArg("response_size", Integer.valueOf(length));
            spmLIZ.addArg(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, request.getPath());
            C928320a9j.LIZ(spmLIZ, "network");
        }
    }
}
