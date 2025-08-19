package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$30 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$30(Object obj) {
        super(1, obj, ChorusJsbService.class, "updateMixedStreamConfig", "updateMixedStreamConfig(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a A[PHI: r2
      0x002a: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:14:0x0028, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ca A[PHI: r2 r5
      0x00ca: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:14:0x0028, B:21:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x00ca: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:14:0x0028, B:21:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject invoke(com.google.gson.JsonObject r8) {
        /*
            r7 = this;
            java.lang.Object r4 = r7.receiver
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService r4 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService) r4
            r4.getClass()
            if (r8 == 0) goto Lce
            java.lang.String r0 = "is_accompanist"
            com.google.gson.JsonElement r0 = r8.get(r0)
            if (r0 == 0) goto Lce
            boolean r6 = r0.getAsBoolean()
        L15:
            java.lang.String r5 = ""
            if (r8 == 0) goto L27
            java.lang.String r0 = "sub_room_id"
            com.google.gson.JsonElement r0 = r8.get(r0)
            if (r0 == 0) goto L27
            java.lang.String r2 = r0.getAsString()
            if (r2 != 0) goto L2a
        L27:
            r2 = r5
            if (r8 == 0) goto Lca
        L2a:
            java.lang.String r0 = "lead_singer_rtc_uid"
            com.google.gson.JsonElement r0 = r8.get(r0)
            if (r0 == 0) goto L39
            java.lang.String r0 = r0.getAsString()
            if (r0 == 0) goto L39
            r5 = r0
        L39:
            java.lang.String r0 = "base_stream_start_delay_ms"
            com.google.gson.JsonElement r0 = r8.get(r0)
            if (r0 == 0) goto Lca
            int r3 = r0.getAsInt()
        L45:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateMixedStreamConfig isAccompanist "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " subRoomId "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " leadSingerRtcUid "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0PAB.LIZ(r0)
            X.0PA8 r4 = r4.LIZLLL
            if (r4 == 0) goto Lb9
            X.0PAA r1 = new X.0PAA
            r1.<init>(r5, r6, r2)
            X.0PAK r0 = r4.LIZIZ
            r0.getClass()
            r0.LIZIZ = r1
            X.0CCD r1 = r4.LIZLLL
            if (r1 == 0) goto L82
            X.0Oyg r0 = r1.LIZLLL
            if (r0 == 0) goto L82
            r0.LJIIIIZZ = r5
        L82:
            if (r6 == 0) goto Lc1
            if (r1 == 0) goto La2
            X.0Oyg r1 = r1.LIZLLL
            if (r1 == 0) goto La2
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto Lbf
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto Lbf
            java.lang.String r0 = r0.getIdStr()
        La0:
            r1.LJII = r0
        La2:
            X.0CCD r0 = r4.LIZLLL
            if (r0 == 0) goto Lac
            X.0Oyg r0 = r0.LIZLLL
            if (r0 == 0) goto Lac
            r0.LJIIJJI = r3
        Lac:
            com.bytedance.android.livelinksdk.Client r2 = r4.LIZ()
            if (r2 == 0) goto Lb9
            java.lang.String r1 = r4.LIZJ
            X.0CCD r0 = r4.LIZLLL
            r2.LLJLIL(r1, r0, r3)
        Lb9:
            com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
            r0.<init>()
            return r0
        Lbf:
            r0 = 0
            goto La0
        Lc1:
            if (r1 == 0) goto La2
            X.0Oyg r0 = r1.LIZLLL
            if (r0 == 0) goto La2
            r0.LJII = r2
            goto La2
        Lca:
            r3 = 500(0x1f4, float:7.0E-43)
            goto L45
        Lce:
            r6 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService$actionUpdateHandlers$30.invoke(com.google.gson.JsonObject):com.google.gson.JsonObject");
    }
}
