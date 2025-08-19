package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mlZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413060mlZ extends AbstractC1410830mhy<C1413050mlY, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1413050mlY params = (C1413050mlY) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (new SSettingKey<Boolean>() { // from class: X.0mla
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            if (context.getContext() instanceof Activity) {
                String strLIZ = params.LIZ();
                if (strLIZ != null && strLIZ.length() > 0) {
                    String queryParameter = Uri.parse(strLIZ).getQueryParameter("type");
                    if (queryParameter != null && !queryParameter.equals("fullscreen")) {
                        finishWithFailure(new Throwable("new FE page is not fullscreen"));
                        return;
                    } else {
                        C1713006gX.LIZLLL().LIZ().handle(context.getContext(), params.LIZ());
                        UtilityKotlinExtentionsKt.LJIIZILJ(100L, false, true, new ALambdaS555S0200000_30(this, context, 100));
                        return;
                    }
                }
                Context context2 = context.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context2).finish();
                finishWithSuccess();
                return;
            }
            finishWithFailure(new Throwable("context is not activity"));
            return;
        }
        finishWithFailure(new Throwable("客户端关闭了此功能"));
    }
}
