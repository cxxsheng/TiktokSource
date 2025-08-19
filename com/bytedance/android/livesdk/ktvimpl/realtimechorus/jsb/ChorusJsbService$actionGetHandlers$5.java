package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.config.LiveKtvRealtimeChorusDynamicSettingConfig;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.bytertc.engine.NetworkTimeInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionGetHandlers$5 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionGetHandlers$5(Object obj) {
        super(1, obj, ChorusJsbService.class, "getNtpTime", "getNtpTime(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        long jCurrentTimeMillis;
        NetworkTimeInfo networkTimeInfoLLIIIZ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonObject jsonObject = new JsonObject();
        Client clientLIZ = chorusJsbService.LIZ();
        if (clientLIZ != null && (networkTimeInfoLLIIIZ = clientLIZ.LLIIIZ()) != null) {
            jCurrentTimeMillis = networkTimeInfoLLIIIZ.timestamp;
        } else {
            jCurrentTimeMillis = 0;
        }
        if (((LiveKtvRealtimeChorusDynamicSettingConfig) KtvSettingHelper.LJLLI.getValue()).getEnableLocalNtpTime() && jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = LiveNtpUtil.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNtpTime, use local ntp time: ");
            sb.append(jCurrentTimeMillis);
            ALogger.i("ChorusJsbService", StringBuilderCache.release(sb));
        }
        jsonObject.addProperty("ntp_time", Long.valueOf(jCurrentTimeMillis));
        jsonObject.addProperty("current_time", Long.valueOf(System.currentTimeMillis()));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getNtpTime, ntp: ");
        sb2.append(jCurrentTimeMillis);
        ALogger.i("ChorusJsbService", StringBuilderCache.release(sb2));
        return jsonObject;
    }
}
