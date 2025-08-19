package com.bytedance.android.livesdk.gift.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GiftExtraWrapperJsonAdapter implements JsonDeserializer<GiftExtraWrapper>, JsonSerializer<GiftExtraWrapper> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(GiftExtraWrapper giftExtraWrapper, Type typeOfSrc, JsonSerializationContext context) {
        GiftExtraWrapper src = giftExtraWrapper;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject rawJson = src.getRawJson();
        if (rawJson == null) {
            JsonElement jsonElementSerialize = context.serialize(src.getDecoded());
            Intrinsics.checkNotNullExpressionValue(jsonElementSerialize, "serialize(...)");
            return jsonElementSerialize;
        }
        return rawJson;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.JsonDeserializer
    public final GiftExtraWrapper deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        GiftExtraWrapper giftExtraWrapper;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object objDeserialize = context.deserialize(json, GiftExtraInfo.class);
            Intrinsics.checkNotNullExpressionValue(objDeserialize, "deserialize(...)");
            GiftExtraWrapper giftExtraWrapper2 = new GiftExtraWrapper((GiftExtraInfo) objDeserialize, null, json.getAsJsonObject());
            Result.m1866constructorimpl(giftExtraWrapper2);
            giftExtraWrapper = giftExtraWrapper2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.mo.gif63", "des2", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            giftExtraWrapper = objCreateFailure;
        }
        if (Result.m1872isFailureimpl(giftExtraWrapper)) {
            return null;
        }
        return giftExtraWrapper;
    }
}
