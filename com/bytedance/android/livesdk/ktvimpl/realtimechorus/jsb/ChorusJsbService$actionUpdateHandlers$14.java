package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$14 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$14(Object obj) {
        super(1, obj, ChorusJsbService.class, "enableNetworkDetection", "enableNetworkDetection(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonObject jsonObject = new JsonObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableNetworkDetection, extraData: ");
        sb.append(p0);
        ALogger.i("ChorusJsbService", StringBuilderCache.release(sb));
        JsonElement jsonElement = p0.get("enable");
        if (jsonElement != null) {
            boolean asBoolean = jsonElement.getAsBoolean();
            Client clientLIZ = chorusJsbService.LIZ();
            if (asBoolean) {
                if (clientLIZ != null) {
                    clientLIZ.LJLJJI((int) KtvSettingHelper.LJIIL().LJIILIIL());
                }
            } else if (clientLIZ != null) {
                clientLIZ.stopNetworkDetection();
                return jsonObject;
            }
        }
        return jsonObject;
    }
}
