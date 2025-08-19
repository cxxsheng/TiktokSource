package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livelinksdk.Client;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$19 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$19(Object obj) {
        super(1, obj, ChorusJsbService.class, "initChorusEncodeConfig", "initChorusEncodeConfig(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        boolean asBoolean;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonElement jsonElement = p0.get("enable");
        if (jsonElement != null) {
            asBoolean = jsonElement.getAsBoolean();
        } else {
            asBoolean = false;
        }
        Client clientLIZ = chorusJsbService.LIZ();
        if (clientLIZ != null) {
            clientLIZ.LLIFFJFJJ("", KtvSettingHelper.LJJ());
        }
        Client clientLIZ2 = chorusJsbService.LIZ();
        if (clientLIZ2 != null) {
            clientLIZ2.LLILLL(asBoolean);
        }
        Client clientLIZ3 = chorusJsbService.LIZ();
        if (clientLIZ3 != null) {
            clientLIZ3.LLLI(asBoolean);
        }
        return new JsonObject();
    }
}
