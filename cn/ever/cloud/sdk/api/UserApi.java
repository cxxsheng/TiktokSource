package cn.ever.cloud.sdk.api;

import cn.ever.cloud.android.component.SdkComponent;
import cn.ever.cloud.android.entity.Storage;
import cn.ever.cloud.network.auth.UserInconsistentEvent;
import cn.ever.cloud.sdk.UserApiDelegate;
import cn.ever.cloud.sdk.entity.EcStorage;
import cn.ever.cloud.sdk.entity.EpUser;
import cn.ever.cloud.sdk.entity.Result;
import cn.ever.cloud.sdk.mapper.MapperKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes6.dex */
public final class UserApi {
    public SdkComponent component;
    public final UserApiDelegate delegate;

    public final Flow<Pair<EpUser, EpUser>> userInconsistent() {
        final Flow<UserInconsistentEvent> flowUserInconsistent = this.delegate.userInconsistent();
        return new Flow<Pair<? extends EpUser, ? extends EpUser>>() { // from class: cn.ever.cloud.sdk.api.UserApi$userInconsistent$$inlined$map$1

            /* renamed from: cn.ever.cloud.sdk.api.UserApi$userInconsistent$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements FlowCollector<UserInconsistentEvent> {
                public final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                public final /* synthetic */ UserApi$userInconsistent$$inlined$map$1 this$0;

                @DebugMetadata(c = "cn.ever.cloud.sdk.api.UserApi$userInconsistent$$inlined$map$1$2", f = "UserApi.kt", i = {}, l = {136}, m = "emit", n = {}, s = {})
                /* renamed from: cn.ever.cloud.sdk.api.UserApi$userInconsistent$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public Object L$2;
                    public Object L$3;
                    public Object L$4;
                    public Object L$5;
                    public Object L$6;
                    public Object L$7;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, UserApi$userInconsistent$$inlined$map$1 userApi$userInconsistent$$inlined$map$1) {
                    this.$this_unsafeFlow$inlined = flowCollector;
                    this.this$0 = userApi$userInconsistent$$inlined$map$1;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object emit(cn.ever.cloud.network.auth.UserInconsistentEvent r8, kotlin.coroutines.Continuation r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof cn.ever.cloud.sdk.api.UserApi$userInconsistent$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L61
                        r5 = r9
                        cn.ever.cloud.sdk.api.UserApi$userInconsistent$$inlined$map$1$2$1 r5 = (cn.ever.cloud.sdk.api.UserApi$userInconsistent$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                        int r2 = r5.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L61
                        int r2 = r2 - r1
                        r5.label = r2
                    L12:
                        java.lang.Object r1 = r5.result
                        java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r5.label
                        r6 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r6) goto L67
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r3 = r7.$this_unsafeFlow$inlined
                        cn.ever.cloud.network.auth.UserInconsistentEvent r8 = (cn.ever.cloud.network.auth.UserInconsistentEvent) r8
                        cn.ever.cloud.utils.LogHelper r2 = cn.ever.cloud.utils.LogHelper.INSTANCE
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "got userInconsistentEvent: "
                        r1.append(r0)
                        r1.append(r8)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "UserApi"
                        r2.i(r0, r1)
                        kotlin.Pair r2 = new kotlin.Pair
                        cn.ever.cloud.network.auth.UserId r0 = r8.getNewUser()
                        cn.ever.cloud.sdk.entity.EpUser r1 = cn.ever.cloud.sdk.mapper.MapperKt.toEpUser(r0)
                        cn.ever.cloud.network.auth.UserId r0 = r8.getOldUser()
                        cn.ever.cloud.sdk.entity.EpUser r0 = cn.ever.cloud.sdk.mapper.MapperKt.toEpUser(r0)
                        r2.<init>(r1, r0)
                        r5.label = r6
                        java.lang.Object r0 = r3.emit(r2, r5)
                        if (r0 != r4) goto L22
                        return r4
                    L61:
                        cn.ever.cloud.sdk.api.UserApi$userInconsistent$$inlined$map$1$2$1 r5 = new cn.ever.cloud.sdk.api.UserApi$userInconsistent$$inlined$map$1$2$1
                        r5.<init>(r9)
                        goto L12
                    L67:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.sdk.api.UserApi$userInconsistent$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Pair<? extends EpUser, ? extends EpUser>> flowCollector, Continuation continuation) {
                Object objCollect = flowUserInconsistent.collect(new AnonymousClass2(flowCollector, this), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }
        };
    }

    public final void setComponent$sdk_douyin_release(SdkComponent sdkComponent) {
        Intrinsics.checkNotNullParameter(sdkComponent, "sdkComponent");
        this.component = sdkComponent;
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.UserApi$storage$2", f = "UserApi.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.UserApi$storage$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super EcStorage>, Object> {
        public final /* synthetic */ boolean $forceFetch;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, Continuation continuation) {
            super(1, continuation);
            this.$forceFetch = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return UserApi.this.new AnonymousClass2(this.$forceFetch, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super EcStorage> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                cn.ever.cloud.android.api.UserApi userApi = UserApi.this.component.userApi();
                boolean z = this.$forceFetch;
                this.label = 1;
                obj = userApi.storage(z, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return MapperKt.toEcStorage((Storage) obj);
        }
    }

    public final Object storage(boolean z, Continuation<? super Result<EcStorage>> continuation) {
        return MapperKt.checkException(new AnonymousClass2(z, null), continuation);
    }

    public UserApi(SdkComponent component, UserApiDelegate delegate) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.component = component;
        this.delegate = delegate;
    }
}
