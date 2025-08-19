package com.bytedance.android.atm.impl.model;

import X.C463360HzX;
import com.bytedance.android.atm.api.model.trackconfig.AtpConfigResponse;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.atm.impl.model.AtmTrackConfigHandler$loadLocalGeckoFile$1$response$1", f = "AtmTrackConfigHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AtmTrackConfigHandler$loadLocalGeckoFile$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AtpConfigResponse>, Object> {
    public int label;
    public final /* synthetic */ AtmTrackConfigHandler$loadLocalGeckoFile$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AtmTrackConfigHandler$loadLocalGeckoFile$1$response$1(AtmTrackConfigHandler$loadLocalGeckoFile$1 atmTrackConfigHandler$loadLocalGeckoFile$1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = atmTrackConfigHandler$loadLocalGeckoFile$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new AtmTrackConfigHandler$loadLocalGeckoFile$1$response$1(this.this$0, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AtpConfigResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InputStream inputStreamOpen = this.this$0.$context.getAssets().open("atpRules.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "context.assets.open(FILE_NAME)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            if (!(inputStreamReader instanceof BufferedReader)) {
                inputStreamReader = new BufferedReader(inputStreamReader, 8192);
            }
            return GsonProtectorUtils.fromJson(C463360HzX.LIZ, inputStreamReader, AtpConfigResponse.class);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
