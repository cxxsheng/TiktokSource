package com.bytedance.android.atm.impl.model;

import X.C21426418mR;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.atm.api.model.trackconfig.AtpConfig;
import com.bytedance.android.atm.api.model.trackconfig.AtpConfigResponse;
import com.bytedance.android.atm.api.model.trackconfig.Meta;
import com.bytedance.android.atm.impl.utils.TrackConfigSource;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.atm.impl.model.AtmTrackConfigHandler$loadLocalGeckoFile$1", f = "AtmTrackConfigHandler.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class AtmTrackConfigHandler$loadLocalGeckoFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AtmTrackConfigHandler$loadLocalGeckoFile$1(Context context, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new AtmTrackConfigHandler$loadLocalGeckoFile$1(this.$context, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String version;
        Meta meta;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String atmConfigJson = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AtmTrackConfigHandler$loadLocalGeckoFile$1$response$1 atmTrackConfigHandler$loadLocalGeckoFile$1$response$1 = new AtmTrackConfigHandler$loadLocalGeckoFile$1$response$1(this, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, atmTrackConfigHandler$loadLocalGeckoFile$1$response$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AtpConfigResponse response = (AtpConfigResponse) obj;
        Intrinsics.checkNotNullExpressionValue(response, "response");
        C21426418mR.LJ(response, true, Boxing.boxBoolean(false), null, Boxing.boxBoolean(true));
        String str = AtmTrackConfigHandler.LIZ;
        AtpConfig data = response.getData();
        if (data != null && (meta = data.getMeta()) != null) {
            version = meta.getVersion();
        } else {
            version = null;
        }
        if (!AtmTrackConfigHandler.LIZJ(version)) {
            return Unit.INSTANCE;
        }
        TrackConfigSource trackConfigSource = TrackConfigSource.Local;
        Intrinsics.checkNotNullParameter(trackConfigSource, "<set-?>");
        C21426418mR.LIZ = trackConfigSource;
        AtpConfig data2 = response.getData();
        if (data2 != null) {
            atmConfigJson = data2.getAtmConfigJson();
        }
        AtmTrackConfigHandler.LIZLLL(atmConfigJson);
        return Unit.INSTANCE;
    }
}
