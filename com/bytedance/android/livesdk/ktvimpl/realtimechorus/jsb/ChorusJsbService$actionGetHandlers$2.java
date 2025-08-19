package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionGetHandlers$2 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionGetHandlers$2(Object obj) {
        super(1, obj, ChorusJsbService.class, "getVoiceSimilarScore", "getVoiceSimilarScore(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0076 A[PHI: r3
      0x0076: PHI (r3v1 java.lang.Integer) = (r3v0 java.lang.Integer), (r3v4 java.lang.Integer) binds: [B:16:0x0073, B:8:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject invoke(com.google.gson.JsonObject r6) {
        /*
            r5 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r5.receiver
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService r0 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService) r0
            com.bytedance.android.livelinksdk.Client r1 = r0.LIZ()
            r4 = 0
            if (r1 == 0) goto L72
            com.ss.bytertc.engine.audio.ISimilaritySingScoringManager r0 = r1.LLJJJJLIIL()
            if (r0 == 0) goto L72
            int r0 = r0.getAverageScore()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L1e:
            com.ss.bytertc.engine.audio.ISimilaritySingScoringManager r0 = r1.LLJJJJLIIL()
            if (r0 == 0) goto L76
            int r0 = r0.getTotalScore()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L2c:
            com.ss.bytertc.engine.audio.ISimilaritySingScoringManager r0 = r1.LLJJJJLIIL()
            if (r0 == 0) goto L3a
            int r0 = r0.getLastScore()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L3a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getVoiceSimilarScore, averageScore: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", totalScore: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", lastScore: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0PAB.LIZ(r0)
            com.google.gson.JsonObject r1 = new com.google.gson.JsonObject
            r1.<init>()
            java.lang.String r0 = "averageScore"
            r1.addProperty(r0, r3)
            java.lang.String r0 = "totalScore"
            r1.addProperty(r0, r2)
            java.lang.String r0 = "lastScore"
            r1.addProperty(r0, r4)
            return r1
        L72:
            r3 = r4
            if (r1 == 0) goto L76
            goto L1e
        L76:
            r2 = r4
            if (r1 == 0) goto L3a
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService$actionGetHandlers$2.invoke(com.google.gson.JsonObject):com.google.gson.JsonObject");
    }
}
