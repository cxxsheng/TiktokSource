package com.bytedance.android.ec.common.impl.sku.monitor;

import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuInfoResponseDTO;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.api.LogPbData;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuApiMonitor {
    public static void LIZ(SkuViewModel viewModel, SkuInfoResponseDTO skuInfoResponseDTO, Throwable th) {
        String message;
        String string;
        String imprId;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(viewModel, 0);
        try {
            if (skuInfoResponseDTO != null && th == null) {
                if (skuInfoResponseDTO.getStatusCode() != 0) {
                    Pair[] pairArr = new Pair[5];
                    pairArr[0] = new Pair("api_path", "/live/promotion/common_skus/");
                    pairArr[1] = new Pair(PushMessageHelper.ERROR_TYPE, ProfileManager.VERSION);
                    LogPbData logPb = skuInfoResponseDTO.getLogPb();
                    if (logPb == null || (imprId = logPb.getImprId()) == null) {
                        imprId = "";
                    }
                    pairArr[2] = new Pair("log_id", imprId);
                    pairArr[3] = new Pair("status_code", String.valueOf(skuInfoResponseDTO.getStatusCode()));
                    pairArr[4] = new Pair("error_desc", skuInfoResponseDTO.getStatusMsg());
                    aLambdaS941S0100000_4.invoke("api_request_error_event", pairArr);
                    ILogger.DefaultImpls.w$default(ECLogService.INSTANCE.tag("live_api_request_error"), pairArr.toString(), null, 2, null);
                    return;
                }
                return;
            }
            Pair[] pairArr2 = new Pair[3];
            pairArr2[0] = new Pair("api_path", "/live/promotion/common_skus/");
            pairArr2[1] = new Pair(PushMessageHelper.ERROR_TYPE, "0");
            String str = "response is null";
            if (th == null) {
                message = "response is null";
            } else {
                message = th.getMessage();
            }
            pairArr2[2] = new Pair("error_desc", message);
            aLambdaS941S0100000_4.invoke("api_request_error_event", pairArr2);
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("live_api_request_error");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(pairArr2);
            sb.append(" Throwable: ");
            if (th != null && (string = th.toString()) != null) {
                str = string;
            }
            sb.append(str);
            ILogger.DefaultImpls.w$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.com.im.sk.mon.sku23", "moapireer", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th2, "api request error monitor has an exception");
        }
    }
}
