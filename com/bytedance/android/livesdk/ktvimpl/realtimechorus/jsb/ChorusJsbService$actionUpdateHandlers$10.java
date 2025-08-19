package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0PAB;
import com.bytedance.android.livelinksdk.Client;
import com.google.gson.JsonObject;
import com.ss.bytertc.engine.audio.ISimilaritySingScoringManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$10 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$10(Object obj) {
        super(1, obj, ChorusJsbService.class, "closeVoiceSimilarScore", "closeVoiceSimilarScore(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        ISimilaritySingScoringManager iSimilaritySingScoringManagerLLJJJJLIIL;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Client clientLIZ = ((ChorusJsbService) this.receiver).LIZ();
        if (clientLIZ != null && (iSimilaritySingScoringManagerLLJJJJLIIL = clientLIZ.LLJJJJLIIL()) != null) {
            iSimilaritySingScoringManagerLLJJJJLIIL.stopSingScoring();
        }
        C0PAB.LIZ("closeVoiceSimilarScore");
        return new JsonObject();
    }
}
