package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0C8C;
import X.C0C8G;
import X.C0PAB;
import X.InterfaceC313400CAd;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$22 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$22(Object obj) {
        super(1, obj, ChorusJsbService.class, "startAudioCapture", "startAudioCapture(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        String asString;
        C0C8G c0c8g;
        InterfaceC313400CAd interfaceC313400CAdMw;
        ILinkMediaManager iLinkMediaManagerLIZ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonElement jsonElement = p0.get(MiPushCommandMessage.KEY_REASON);
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            asString = "chorus";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startAudioCapture, reason : ");
        sb.append(asString);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        C0C8C c0c8cLIZIZ = chorusJsbService.LIZIZ();
        if (c0c8cLIZIZ != null && (c0c8g = (C0C8G) c0c8cLIZIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (interfaceC313400CAdMw = c0c8g.mw()) != null && (iLinkMediaManagerLIZ = interfaceC313400CAdMw.LIZ()) != null) {
            iLinkMediaManagerLIZ.LJJJJL(asString);
        }
        return new JsonObject();
    }
}
