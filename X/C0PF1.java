package X;

import com.bytedance.android.live.browser.jsbridge.base.LiveGetStreamTimeStampResultModel;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PF1, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PF1 extends C0Q0G<JsonObject, LiveGetStreamTimeStampResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0PF2] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        LiveGetStreamTimeStampResultModel liveGetStreamTimeStampResultModel = new LiveGetStreamTimeStampResultModel();
        liveGetStreamTimeStampResultModel.LIZ(LiveGetStreamTimeStampResultModel.Code.Success);
        ?? r2 = new Object() { // from class: X.0PF2

            @SerializedName("streamTimestamp")
            public String LIZ;

            public final void LIZ(String str) {
                this.LIZ = str;
            }
        };
        r2.LIZ(String.valueOf(LiveNtpUtil.currentTimeMillis()));
        liveGetStreamTimeStampResultModel.LIZIZ(r2);
        finishWithResult(liveGetStreamTimeStampResultModel);
    }
}
