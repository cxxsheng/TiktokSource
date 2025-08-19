package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0PAB;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.bytertc.engine.data.StreamIndex;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$21 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$21(Object obj) {
        super(1, obj, ChorusJsbService.class, "setRemoteVideoConfig", "setRemoteVideoConfig(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        String asString;
        int asInt;
        int asInt2;
        int asInt3;
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        Client client;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonElement jsonElement = p0.get("interactId");
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        JsonElement jsonElement2 = p0.get("width");
        if (jsonElement2 != null) {
            asInt = jsonElement2.getAsInt();
        } else {
            asInt = OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        JsonElement jsonElement3 = p0.get("height");
        if (jsonElement3 != null) {
            asInt2 = jsonElement3.getAsInt();
        } else {
            asInt2 = OpenOptimizeTakePhotoMaxH.OPTION_H;
        }
        JsonElement jsonElement4 = p0.get("frame_rate");
        if (jsonElement4 != null) {
            asInt3 = jsonElement4.getAsInt();
        } else {
            asInt3 = 15;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteVideoConfig, width: ");
        sb.append(asInt);
        sb.append(", height: ");
        sb.append(asInt2);
        sb.append(", frameRate: ");
        sb.append(asInt3);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        C0C8C c0c8cLIZIZ = chorusJsbService.LIZIZ();
        if (c0c8cLIZIZ != null && (c0c8g = (C0C8G) c0c8cLIZIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
            client.LLLFFI(asString, StreamIndex.STREAM_INDEX_MAIN, asInt, asInt2, asInt3);
        }
        return new JsonObject();
    }
}
