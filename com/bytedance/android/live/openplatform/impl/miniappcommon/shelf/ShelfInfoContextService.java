package com.bytedance.android.live.openplatform.impl.miniappcommon.shelf;

import X.AbstractC1465370o7w;
import X.C06KA;
import X.C12M5;
import X.C1470310oFu;
import X.C1474120oM3;
import X.C1637570sbg;
import X.C268930AZc;
import X.C945080aal;
import Y.AConsumerS117S0100000_30;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappcommon.api.MiniAppEntranceApi;
import com.bytedance.android.live.openplatform.impl.miniappcommon.api.response.GetShelfInfoResponse;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ShelfInfoContextService extends AbstractC1465370o7w {
    public static final C1470310oFu Companion = new Object() { // from class: X.0oFu
    };

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShelfInfoContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    public final void requestShelfInfo(Function1<? super GetShelfInfoResponse, Unit> onSuccess, Function1<? super String, Unit> onFail) {
        boolean z;
        Object objCreateFailure;
        String strOptString;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        C268930AZc.LIZJ("ShelfInfoContextService", "request shelf/info");
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        MiniAppEntranceApi miniAppEntranceApi = (MiniAppEntranceApi) C1474120oM3.LIZ().LIZ(MiniAppEntranceApi.class);
        long j = getOpenPlatformContext().f;
        Room room = getOpenPlatformContext().g;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (room != null) {
            JSONObject jSONObject = new JSONObject();
            String requestId = room.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            jSONObject.put("req_id", requestId);
            if (!C06KA.LIZ.getValue().LJIILL()) {
                JSONObject jSONObject2 = new JSONObject();
                String adId = LiveAdLog.inst().getAdId();
                Intrinsics.checkNotNull(adId);
                if (adId.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    jSONObject2.put("aid", adId);
                }
                String creativeId = LiveAdLog.inst().getCreativeId();
                Intrinsics.checkNotNull(creativeId);
                if (creativeId.length() > 0) {
                    jSONObject2.put("cid", creativeId);
                }
                try {
                    objCreateFailure = new JSONObject(LiveAdLog.inst().getLogExtra());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min26.api.min121", "gcliexj", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                JSONObject jSONObject3 = (JSONObject) objCreateFailure;
                if (jSONObject3 != null && (strOptString = jSONObject3.optString("clickid")) != null && strOptString.length() > 0) {
                    jSONObject2.put("clickid", strOptString);
                }
                String logExtra = LiveAdLog.inst().getLogExtra();
                Intrinsics.checkNotNull(logExtra);
                if (logExtra.length() > 0) {
                    jSONObject2.put("log_extra", logExtra);
                }
                jSONObject.put("ad_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        }
        Observable<C12M5<GetShelfInfoResponse>> shelfInfo = miniAppEntranceApi.getShelfInfo(j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = shelfInfo.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30((Function1) onSuccess, (Function1<? super GetShelfInfoResponse, Unit>) onFail, (Function1<? super String, Unit>) 104), 419), new AConsumerS117S0100000_30((Function1) new ALambdaS900S0100000_16(onFail, (Function1<? super Throwable, Unit>) 9), 419));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }
}
