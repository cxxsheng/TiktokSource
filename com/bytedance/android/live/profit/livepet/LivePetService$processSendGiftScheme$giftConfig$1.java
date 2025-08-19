package com.bytedance.android.live.profit.livepet;

import X.C17P0;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class LivePetService$processSendGiftScheme$giftConfig$1 extends FunctionReferenceImpl implements Function1<JsonObject, C17P0> {
    public static final LivePetService$processSendGiftScheme$giftConfig$1 INSTANCE = new LivePetService$processSendGiftScheme$giftConfig$1();

    public LivePetService$processSendGiftScheme$giftConfig$1() {
        super(1, C17P0.class, "<init>", "<init>(Lcom/google/gson/JsonObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C17P0 invoke(JsonObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new C17P0(p0);
    }
}
