package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0PAB;
import X.C313670CBe;
import X.InterfaceC1162204Zt;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.bytertc.engine.audio.ISimilaritySingScoringManager;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.SimilaritySingScoringConfig;
import com.ss.bytertc.engine.data.SimilaritySingScoringMode;
import com.ss.bytertc.engine.data.StreamIndex;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$9 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$9(Object obj) {
        super(1, obj, ChorusJsbService.class, "openVoiceSimilarScore", "openVoiceSimilarScore(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        int asInt;
        String idStr;
        ISimilaritySingScoringManager iSimilaritySingScoringManagerLLJJJJLIIL;
        String asString;
        IRoom value;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        SimilaritySingScoringConfig similaritySingScoringConfig = new SimilaritySingScoringConfig();
        similaritySingScoringConfig.mode = SimilaritySingScoringMode.SING_SCORING_MODE_SPECTRAL_SIMILARITY;
        JsonElement jsonElement = p0.get("score_interval_ms");
        if (jsonElement != null) {
            asInt = jsonElement.getAsInt();
        } else {
            asInt = 0;
        }
        similaritySingScoringConfig.calculateIntervalMs = asInt;
        InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
        String str = "0";
        if (room == null || (value = room.getValue()) == null || (idStr = value.getIdStr()) == null) {
            idStr = "0";
        }
        JsonElement jsonElement2 = p0.get("interactId");
        if (jsonElement2 != null && (asString = jsonElement2.getAsString()) != null) {
            str = asString;
        }
        RemoteStreamKey remoteStreamKey = new RemoteStreamKey(idStr, str, StreamIndex.STREAM_INDEX_MAIN);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openVoiceSimilarScore, roomId: ");
        sb.append(idStr);
        sb.append(", userId: ");
        sb.append(str);
        sb.append(", Ms: ");
        sb.append(similaritySingScoringConfig.calculateIntervalMs);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        similaritySingScoringConfig.refStream = remoteStreamKey;
        Client clientLIZ = chorusJsbService.LIZ();
        if (clientLIZ != null && (iSimilaritySingScoringManagerLLJJJJLIIL = clientLIZ.LLJJJJLIIL()) != null) {
            iSimilaritySingScoringManagerLLJJJJLIIL.startSingScoring(similaritySingScoringConfig);
        }
        return new JsonObject();
    }
}
