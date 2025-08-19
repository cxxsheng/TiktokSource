package com.bytedance.android.live.profit.livepet.instance;

import X.C21065817Oz;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final /* synthetic */ class LivePetInstance$appendUrlParams$petConfig$1 extends FunctionReferenceImpl implements Function1<JsonObject, C21065817Oz> {
    public static final LivePetInstance$appendUrlParams$petConfig$1 INSTANCE = new LivePetInstance$appendUrlParams$petConfig$1();

    public LivePetInstance$appendUrlParams$petConfig$1() {
        super(1, C21065817Oz.class, "<init>", "<init>(Lcom/google/gson/JsonObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C21065817Oz invoke(JsonObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new C21065817Oz(p0);
    }
}
