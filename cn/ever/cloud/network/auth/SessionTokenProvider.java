package cn.ever.cloud.network.auth;

import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.network.auth.DependToken;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.error.ClientError;
import cn.ever.cloud.utils.error.ErrorCode;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.HashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes6.dex */
public final class SessionTokenProvider implements DependToken, ITokenProvider {
    public final CoroutineScope scope;
    public DependToken.SessionToken sessionToken;
    public final DependToken tokenGetterDelegate;
    public final UserId userId;
    public final SharedFlow<UserInconsistentEvent> userInconsistentEvent;
    public final MutableSharedFlow<UserInconsistentEvent> userInconsistentFlow;

    @Override // cn.ever.cloud.network.auth.ITokenProvider
    public UserId getUserId() {
        return this.userId;
    }

    @Override // cn.ever.cloud.network.auth.ITokenProvider
    public Flow<UserInconsistentEvent> onUserInconsistentEvent() {
        return this.userInconsistentEvent;
    }

    @Override // cn.ever.cloud.network.auth.ITokenProvider
    public synchronized void onTokenExceeded() {
        getNewToken();
    }

    @Override // cn.ever.cloud.network.auth.ITokenProvider
    public Map<String, String> getTokenMap() {
        HashMap map = new HashMap();
        DependToken.SessionToken newToken = this.sessionToken;
        if (newToken == null) {
            newToken = getNewToken();
        }
        map.put("x-everphoto-token", newToken.getNewSessionToken());
        map.put("x-ep-thirdparty-uid", this.userId.getThirdPartyUid());
        String thirdPartySecUid = this.userId.getThirdPartySecUid();
        if (thirdPartySecUid != null) {
            map.put("x-ep-thirdparty-sec-uid", thirdPartySecUid);
        }
        map.put("x-ep-uid", String.valueOf(this.userId.getEpUid()));
        return map;
    }

    @Override // cn.ever.cloud.network.auth.DependToken
    public synchronized DependToken.SessionToken getNewToken() {
        DependToken.SessionToken newToken;
        LogHelper.INSTANCE.i("SessionTokenProvider", "getNewToken");
        newToken = this.tokenGetterDelegate.getNewToken();
        if (!(!Intrinsics.areEqual(newToken.getUserId().getThirdPartyUid(), this.userId.getThirdPartyUid()))) {
            if (newToken.getUserId().getEpUid() == this.userId.getEpUid()) {
                if (!StringsKt__StringsKt.isBlank(newToken.getNewSessionToken())) {
                    this.sessionToken = newToken;
                } else {
                    ClientError clientError = ClientError.Companion.toClientError(ErrorCode.CLIENT_AUTH_EMPTY_TOKEN);
                    BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass3(newToken, clientError, null), 3, null);
                    throw clientError;
                }
            } else {
                ClientError clientError2 = ClientError.Companion.toClientError(ErrorCode.CLIENT_AUTH_EP_UID_MISMATCH);
                BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(newToken, clientError2, null), 3, null);
                throw clientError2;
            }
        } else {
            ClientError clientError3 = ClientError.Companion.toClientError(ErrorCode.CLIENT_AUTH_UID_MISMATCH);
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(newToken, clientError3, null), 3, null);
            throw clientError3;
        }
        return newToken;
    }

    @DebugMetadata(c = "cn.ever.cloud.network.auth.SessionTokenProvider$getNewToken$1", f = "SessionTokenProvider.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.network.auth.SessionTokenProvider$getNewToken$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ClientError $error;
        public final /* synthetic */ DependToken.SessionToken $sessionToken;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DependToken.SessionToken sessionToken, ClientError clientError, Continuation continuation) {
            super(2, continuation);
            this.$sessionToken = sessionToken;
            this.$error = clientError;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return SessionTokenProvider.this.new AnonymousClass1(this.$sessionToken, this.$error, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
                MutableSharedFlow<UserInconsistentEvent> mutableSharedFlow = SessionTokenProvider.this.userInconsistentFlow;
                UserInconsistentEvent userInconsistentEvent = new UserInconsistentEvent(this.$sessionToken.getUserId(), SessionTokenProvider.this.userId, this.$error);
                this.label = 1;
                if (mutableSharedFlow.emit(userInconsistentEvent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.network.auth.SessionTokenProvider$getNewToken$2", f = "SessionTokenProvider.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.network.auth.SessionTokenProvider$getNewToken$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ClientError $error;
        public final /* synthetic */ DependToken.SessionToken $sessionToken;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DependToken.SessionToken sessionToken, ClientError clientError, Continuation continuation) {
            super(2, continuation);
            this.$sessionToken = sessionToken;
            this.$error = clientError;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return SessionTokenProvider.this.new AnonymousClass2(this.$sessionToken, this.$error, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
                MutableSharedFlow<UserInconsistentEvent> mutableSharedFlow = SessionTokenProvider.this.userInconsistentFlow;
                UserInconsistentEvent userInconsistentEvent = new UserInconsistentEvent(this.$sessionToken.getUserId(), SessionTokenProvider.this.userId, this.$error);
                this.label = 1;
                if (mutableSharedFlow.emit(userInconsistentEvent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.network.auth.SessionTokenProvider$getNewToken$3", f = "SessionTokenProvider.kt", i = {}, l = {BaseNotice.CREATOR}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.network.auth.SessionTokenProvider$getNewToken$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ClientError $error;
        public final /* synthetic */ DependToken.SessionToken $sessionToken;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(DependToken.SessionToken sessionToken, ClientError clientError, Continuation continuation) {
            super(2, continuation);
            this.$sessionToken = sessionToken;
            this.$error = clientError;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return SessionTokenProvider.this.new AnonymousClass3(this.$sessionToken, this.$error, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
                MutableSharedFlow<UserInconsistentEvent> mutableSharedFlow = SessionTokenProvider.this.userInconsistentFlow;
                UserInconsistentEvent userInconsistentEvent = new UserInconsistentEvent(this.$sessionToken.getUserId(), SessionTokenProvider.this.userId, this.$error);
                this.label = 1;
                if (mutableSharedFlow.emit(userInconsistentEvent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public SessionTokenProvider(UserId userId, DependToken tokenGetterDelegate, CoroutineScope scope, String str) {
        DependToken.SessionToken sessionToken;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(tokenGetterDelegate, "tokenGetterDelegate");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.userId = userId;
        this.tokenGetterDelegate = tokenGetterDelegate;
        this.scope = scope;
        if (str != null) {
            sessionToken = new DependToken.SessionToken(userId, str);
        } else {
            sessionToken = null;
        }
        this.sessionToken = sessionToken;
        MutableSharedFlow<UserInconsistentEvent> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(0, 1, BufferOverflow.DROP_OLDEST);
        this.userInconsistentFlow = MutableSharedFlow;
        this.userInconsistentEvent = FlowKt.asSharedFlow(MutableSharedFlow);
    }
}
