package X;

import com.bytedance.android.live.browser.jsbridge.base.AbsGetLiveNtpTimeMethod;
import com.bytedance.android.live.browser.jsbridge.base.GetLiveNtpTimeResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QFR, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QFR extends AbsGetLiveNtpTimeMethod<JsonObject, GetLiveNtpTimeResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        long jCurrentTimeMillis = LiveNtpUtil.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("param: ");
        sb.append(params);
        sb.append(", currentServerTime: ");
        sb.append(jCurrentTimeMillis);
        ALogger.i("GetLiveNtpTimeMethod", StringBuilderCache.release(sb));
        GetLiveNtpTimeResultModel getLiveNtpTimeResultModel = new GetLiveNtpTimeResultModel();
        getLiveNtpTimeResultModel.setCode(GetLiveNtpTimeResultModel.Code.Success);
        GetLiveNtpTimeResultModel.GetLiveNtpTimeData getLiveNtpTimeData = new GetLiveNtpTimeResultModel.GetLiveNtpTimeData();
        getLiveNtpTimeData.setCurrentTime(Long.valueOf(jCurrentTimeMillis));
        getLiveNtpTimeResultModel.setData(getLiveNtpTimeData);
        finishWithResult(getLiveNtpTimeResultModel);
    }
}
