package com.bytedance.android.ec.core.eztf;

import X.C1880980ywH;
import android.content.Context;
import com.bytedance.android.ec.core.vmsdk.module.BaseWorkerBridgeModule;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.utils.WritableMap;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class EZTFBridgeModule extends BaseWorkerBridgeModule {
    public static final C1880980ywH Companion = new Object() { // from class: X.0ywH
    };

    @JSMethod
    public final WritableMap getInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        jSONObject.put("app_id:", eCAppInfoService.getAppId());
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, eCAppInfoService.getAppVersion());
        jSONObject.put("os", 1);
        return toWritableMap(jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EZTFBridgeModule(Context context, Object params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @JSMethod
    public final void log(String message, int i) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            ECLogService.INSTANCE.tag("eztf").v(message);
                            return;
                        } else {
                            ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("eztf"), message, null, 2, null);
                            return;
                        }
                    }
                    ILogger.DefaultImpls.w$default(ECLogService.INSTANCE.tag("eztf"), message, null, 2, null);
                    return;
                }
                ECLogService.INSTANCE.tag("eztf").i(message);
                return;
            }
            ECLogService.INSTANCE.tag("eztf").d(message);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ezt1.ezt2", "l", "java/lang/Exception", ProfileManager.VERSION);
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("eztf");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Worker invoke log error: ");
            sb.append(e);
            ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
        }
    }
}
