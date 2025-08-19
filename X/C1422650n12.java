package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0n12, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422650n12 extends AbstractC1414740moH<C1422660n13, JsonObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String strLIZIZ;
        C1422660n13 params = (C1422660n13) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ2 = params.LIZIZ();
        if (strLIZIZ2 != null && !StringsKt__StringsKt.isBlank(strLIZIZ2)) {
            if (params.LIZ() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                String strLIZ = params.LIZ();
                Intrinsics.checkNotNull(strLIZ);
                try {
                    byte[] bArrDecode = Base64.decode(((String[]) new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(strLIZ, 0).toArray(new String[0]))[1], 0);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray != null && (strLIZIZ = params.LIZIZ()) != null) {
                        C454580HlN.LIZ(context.getContext(), new BitmapDrawable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray), strLIZIZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.ShowToastMethod", "strtbit", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                String strLIZIZ3 = params.LIZIZ();
                if (strLIZIZ3 != null) {
                    C454580HlN.LIZIZ(context.getContext(), strLIZIZ3);
                }
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("code", (Number) 1);
            jsonObject.addProperty("msg", "SUCCESS");
            finishWithResult(jsonObject);
            return;
        }
        finishWithFailure();
    }
}
