package cn.ever.cloud.android.api.impl;

import cn.ever.cloud.android.api.UserApi;
import cn.ever.cloud.android.entity.Storage;
import cn.ever.cloud.android.exception.BizExceptionKt;
import cn.ever.cloud.android.repo.UserRepository;
import cn.ever.cloud.network.auth.ITokenProvider;
import cn.ever.cloud.network.auth.UserInconsistentEvent;
import cn.ever.cloud.utils.error.ClientError;
import cn.ever.cloud.utils.monitor.MonitorKit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes6.dex */
public final class UserApiImpl implements UserApi {
    public final UserRepository repo;
    public final ITokenProvider tokenProvider;

    @Override // cn.ever.cloud.android.api.UserApi
    public Flow<UserInconsistentEvent> userInconsistent() {
        return this.tokenProvider.onUserInconsistentEvent();
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UserApiImpl$storage$2", f = "UserApiImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.UserApiImpl$storage$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Storage>, Object> {
        public int label;

        public AnonymousClass2(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return UserApiImpl.this.new AnonymousClass2(completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Storage> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float usage;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Storage userStorage = UserApiImpl.this.repo.getUserStorage();
                if (userStorage != null) {
                    float quota = -1.0f;
                    try {
                        usage = ((userStorage.getUsage() / 1024.0f) / 1024.0f) / 1024.0f;
                    } catch (Exception unused) {
                        usage = -1.0f;
                    }
                    try {
                        quota = ((userStorage.getQuota() / 1024.0f) / 1024.0f) / 1024.0f;
                    } catch (Exception unused2) {
                    }
                    MonitorKit.INSTANCE.user("userStorage", Boxing.boxFloat(usage), Boxing.boxFloat(quota));
                    return userStorage;
                }
                throw ClientError.Companion.internal("user storage is null");
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // cn.ever.cloud.android.api.UserApi
    public Object storage(boolean z, Continuation<? super Storage> continuation) {
        return BizExceptionKt.checkException(new AnonymousClass2(null), continuation);
    }

    public UserApiImpl(UserRepository repo, ITokenProvider tokenProvider) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(tokenProvider, "tokenProvider");
        this.repo = repo;
        this.tokenProvider = tokenProvider;
    }
}
