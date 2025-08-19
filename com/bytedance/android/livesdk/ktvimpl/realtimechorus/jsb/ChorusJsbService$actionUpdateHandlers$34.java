package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0PAB;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$34 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$34(Object obj) {
        super(1, obj, ChorusJsbService.class, "setAudioAlignment", "setAudioAlignment(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        String asString;
        int asInt;
        AudioAlignmentMode audioAlignmentMode;
        Client clientLIZ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonElement jsonElement = p0.get("uid");
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            asString = "";
        }
        JsonElement jsonElement2 = p0.get("mode");
        if (jsonElement2 != null) {
            asInt = jsonElement2.getAsInt();
            if (asInt != 0) {
                audioAlignmentMode = AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_AUDIOMIXING;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAudioAlignment, leaderUid: ");
            sb.append(asString);
            sb.append(", mode: ");
            sb.append(asInt);
            sb.append(", alignmentMode: ");
            sb.append(audioAlignmentMode.value());
            C0PAB.LIZ(StringBuilderCache.release(sb));
            if (asString.length() > 0 && (clientLIZ = chorusJsbService.LIZ()) != null) {
                clientLIZ.LJLLLL(asString, audioAlignmentMode);
            }
            return new JsonObject();
        }
        asInt = 0;
        audioAlignmentMode = AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_OFF;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setAudioAlignment, leaderUid: ");
        sb2.append(asString);
        sb2.append(", mode: ");
        sb2.append(asInt);
        sb2.append(", alignmentMode: ");
        sb2.append(audioAlignmentMode.value());
        C0PAB.LIZ(StringBuilderCache.release(sb2));
        if (asString.length() > 0) {
            clientLIZ.LJLLLL(asString, audioAlignmentMode);
        }
        return new JsonObject();
    }
}
