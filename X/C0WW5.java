package X;

import android.content.ClipData;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WW5, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WW5 extends BaseStatefulMethod<JSONObject, JSONObject> {
    public final TokenCert a = TokenCert.Companion.with("bpea-bpea-live_fetchClipBoard_jsb_fetch_clip_board");

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) throws JSONException {
        TokenCert tokenCertWith;
        ClipData.Item itemAt;
        CharSequence charSequenceCoerceToText;
        String string;
        JSONObject params = jSONObject;
        String str = "";
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String strOptString = params.optString("token", "");
            if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                tokenCertWith = TokenCert.Companion.with(strOptString);
            } else {
                tokenCertWith = this.a;
            }
            Context context2 = context.getContext();
            Object systemService = context2.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            JSONObject jSONObject2 = new JSONObject();
            ClipData clipDataLIZ = C0W7F.LIZ(tokenCertWith);
            if (clipDataLIZ != null && (itemAt = clipDataLIZ.getItemAt(0)) != null && (charSequenceCoerceToText = itemAt.coerceToText(context2)) != null && (string = charSequenceCoerceToText.toString()) != null) {
                str = string;
            }
            jSONObject2.put(MiPushMessage.KEY_CONTENT, str);
            finishWithResult(jSONObject2);
            Intrinsics.checkNotNull(context2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.fet29", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            finishWithFailure(e);
        }
    }
}
