package com.bytedance.android.livesdk.feed.services;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializer;

/* loaded from: classes35.dex */
public class FeedItemDeserializer implements JsonDeserializer<FeedItem> {
    public final Gson LIZ = GsonHelper.get();

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        if (r2 != 5) goto L13;
     */
    @Override // com.google.gson.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.base.model.feed.FeedItem deserialize(com.google.gson.JsonElement r9, java.lang.reflect.Type r10, com.google.gson.JsonDeserializationContext r11) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r6 = "1"
            java.lang.String r5 = "des2"
            java.lang.String r4 = "c.b.a.li.f.ser.fee133"
            com.google.gson.Gson r1 = r8.LIZ     // Catch: java.lang.Exception -> L82
            java.lang.Class<com.bytedance.android.live.base.model.feed.FeedItem> r0 = com.bytedance.android.live.base.model.feed.FeedItem.class
            java.lang.Object r7 = r1.fromJson(r9, r0)     // Catch: java.lang.Exception -> L82
            com.bytedance.android.live.base.model.feed.FeedItem r7 = (com.bytedance.android.live.base.model.feed.FeedItem) r7     // Catch: java.lang.Exception -> L82
            com.google.gson.JsonObject r3 = r9.getAsJsonObject()     // Catch: java.lang.Exception -> L82
            int r2 = r7.type     // Catch: java.lang.Exception -> L82
            r1 = 1
            if (r2 == r1) goto L71
            r0 = 2
            if (r2 == r0) goto L71
            r0 = 3
            if (r2 == r0) goto L26
            r0 = 4
            if (r2 == r0) goto L71
            r0 = 5
            if (r2 == r0) goto L71
        L25:
            return r7
        L26:
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Exception -> L82
            java.lang.String r0 = "ad"
            com.google.gson.JsonElement r0 = r3.get(r0)     // Catch: java.lang.Exception -> L82
            java.lang.String r0 = r0.getAsString()     // Catch: java.lang.Exception -> L82
            byte[] r0 = android.util.Base64.decode(r0, r1)     // Catch: java.lang.Exception -> L82
            r2.<init>(r0)     // Catch: java.lang.Exception -> L82
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L82
            if (r0 != 0) goto L25
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L82
            r0.<init>(r2)     // Catch: java.lang.Exception -> L82
            r7.adJSONObject = r0     // Catch: java.lang.Exception -> L82
            com.google.gson.Gson r1 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Exception -> L82
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd> r0 = com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd.class
            java.lang.Object r0 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L82
            X.0B2E r0 = (X.C0B2E) r0     // Catch: java.lang.Exception -> L82
            r7.item = r0     // Catch: java.lang.Exception -> L82
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L82
            X.0B2E r0 = r7.item     // Catch: java.lang.Exception -> L82
            com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd r0 = (com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd) r0     // Catch: java.lang.Exception -> L82
            r0.getClass()     // Catch: java.lang.Exception -> L82
            org.json.JSONObject r1 = r7.adJSONObject     // Catch: org.json.JSONException -> L67 java.lang.Exception -> L82
            java.lang.String r0 = "subId"
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L67 java.lang.Exception -> L82
            return r7
        L67:
            r1 = move-exception
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)     // Catch: java.lang.Exception -> L82
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Exception -> L82
            return r7
        L71:
            java.lang.String r0 = "data"
            com.google.gson.JsonElement r1 = r3.get(r0)     // Catch: java.lang.Exception -> L82
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            java.lang.Object r0 = r11.deserialize(r1, r0)     // Catch: java.lang.Exception -> L82
            X.0B2E r0 = (X.C0B2E) r0     // Catch: java.lang.Exception -> L82
            r7.item = r0     // Catch: java.lang.Exception -> L82
            return r7
        L82:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            com.google.gson.JsonParseException r1 = new com.google.gson.JsonParseException
            java.lang.String r0 = "error type"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.services.FeedItemDeserializer.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
    }
}
