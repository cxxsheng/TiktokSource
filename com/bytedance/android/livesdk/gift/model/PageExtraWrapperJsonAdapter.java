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
public final class PageExtraWrapperJsonAdapter implements JsonDeserializer<PageExtraWapper>, JsonSerializer<PageExtraWapper> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(PageExtraWapper pageExtraWapper, Type typeOfSrc, JsonSerializationContext context) {
        PageExtraWapper src = pageExtraWapper;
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
    public final PageExtraWapper deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        PageExtraWapper pageExtraWapper;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PageExtraWapper pageExtraWapper2 = new PageExtraWapper((PageExtra) context.deserialize(json, PageExtra.class), null, json.getAsJsonObject());
            Result.m1866constructorimpl(pageExtraWapper2);
            pageExtraWapper = pageExtraWapper2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.mo.PageExtraWrapperJsonAdapter", "des2", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            pageExtraWapper = objCreateFailure;
        }
        if (Result.m1872isFailureimpl(pageExtraWapper)) {
            return null;
        }
        return pageExtraWapper;
    }
}
