package com.bytedance.android.atm.impl.model;

import X.C1560670qbe;
import X.C21426418mR;
import X.C21428418ml;
import X.InterfaceC953220ant;
import X.InterfaceC953250anw;
import com.GlobalProxyLancet;
import com.bytedance.android.atm.api.model.trackconfig.AtpConfig;
import com.bytedance.android.atm.api.model.trackconfig.AtpConfigResponse;
import com.bytedance.android.atm.api.model.trackconfig.Meta;
import com.bytedance.android.atm.impl.utils.TrackConfigSource;
import kotlin.Lazy;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.atm.impl.model.AtmTrackConfigHandler$requestDynamicConfigsByNetwork$1", f = "AtmTrackConfigHandler.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class AtmTrackConfigHandler$requestDynamicConfigsByNetwork$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public AtmTrackConfigHandler$requestDynamicConfigsByNetwork$1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new AtmTrackConfigHandler$requestDynamicConfigsByNetwork$1(completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.atm.impl.model.AtmTrackConfigHandler$requestDynamicConfigsByNetwork$1$1", f = "AtmTrackConfigHandler.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.atm.impl.model.AtmTrackConfigHandler$requestDynamicConfigsByNetwork$1$1, reason: invalid class name */
    /* loaded from: classes16.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AtpConfigResponse>, Object> {
        public final /* synthetic */ Ref.ObjectRef $api;
        public final /* synthetic */ Ref.ObjectRef $hostRetrofitDelegate;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Continuation continuation) {
            super(2, continuation);
            this.$api = objectRef;
            this.$hostRetrofitDelegate = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return new AnonymousClass1(this.$api, this.$hostRetrofitDelegate, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AtpConfigResponse> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                AtmTrackConfigApi atmTrackConfigApi = (AtmTrackConfigApi) this.$api.element;
                int i2 = ((InterfaceC953220ant) this.$hostRetrofitDelegate.element).LIZ().LIZ;
                String str = ((InterfaceC953220ant) this.$hostRetrofitDelegate.element).LIZ().LIZIZ;
                this.label = 1;
                obj = atmTrackConfigApi.getAutoTrackConfig(i2, str, 2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, X.0anu] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? LIZ;
        String version;
        Meta meta;
        AtpConfig data;
        String atmConfigJson;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = false;
        String atmConfigJson2 = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            InterfaceC953250anw interfaceC953250anw = C21428418ml.LJFF;
            if (interfaceC953250anw != null && (LIZ = interfaceC953250anw.LIZ(null)) != 0) {
                objectRef.element = LIZ;
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = ((InterfaceC953220ant) objectRef.element).create(AtmTrackConfigApi.class);
                C21426418mR.LJFF(null, Boxing.boxInt(AtmTrackConfigHandler.LJ), false);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(objectRef2, objectRef, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        AtpConfigResponse atpConfigResponse = (AtpConfigResponse) obj;
        C21426418mR.LJ(atpConfigResponse, false, null, Boxing.boxInt(AtmTrackConfigHandler.LJ), null);
        Lazy lazy = AtmTrackConfigHandler.LIZLLL;
        ((C1560670qbe) lazy.getValue()).LIZIZ();
        Integer code = atpConfigResponse.getCode();
        if (code != null && code.intValue() == 0 && (data = atpConfigResponse.getData()) != null && (atmConfigJson = data.getAtmConfigJson()) != null && atmConfigJson.length() > 0) {
            z = true;
        }
        if (!Boxing.boxBoolean(z).booleanValue()) {
            obj = null;
        }
        AtpConfigResponse atpConfigResponse2 = (AtpConfigResponse) obj;
        if (atpConfigResponse2 != null) {
            AtpConfig data2 = atpConfigResponse2.getData();
            if (data2 != null && (meta = data2.getMeta()) != null) {
                version = meta.getVersion();
            } else {
                version = null;
            }
            if (!AtmTrackConfigHandler.LIZJ(version)) {
                return Unit.INSTANCE;
            }
            TrackConfigSource trackConfigSource = TrackConfigSource.Network;
            Intrinsics.checkNotNullParameter(trackConfigSource, "<set-?>");
            C21426418mR.LIZ = trackConfigSource;
            AtpConfig data3 = atpConfigResponse2.getData();
            if (data3 != null) {
                atmConfigJson2 = data3.getAtmConfigJson();
            }
            AtmTrackConfigHandler.LIZLLL(atmConfigJson2);
            ((C1560670qbe) lazy.getValue()).LIZIZ();
        }
        return Unit.INSTANCE;
    }
}
