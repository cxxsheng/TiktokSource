package cn.ever.cloud.android.remote;

import cn.ever.cloud.android.entity.Album;
import cn.ever.cloud.android.entity.Asset;
import cn.ever.cloud.network.entity.NPackTag;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NDataMapperKt {

    @DebugMetadata(c = "cn.ever.cloud.android.remote.NDataMapperKt$toAlbum$1", f = "NDataMapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.remote.NDataMapperKt$toAlbum$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Long, Continuation<? super Asset>, Object> {
        public int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return new AnonymousClass1(completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Long l, Continuation<? super Asset> continuation) {
            return ((BaseContinuationImpl) create(l, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static final Album toAlbum(NPackTag toAlbum) {
        Intrinsics.checkNotNullParameter(toAlbum, "$this$toAlbum");
        return new Album(toAlbum.getId(), toAlbum.getDisplayName(), toAlbum.getCreatedAtUtc(), toAlbum.getModifiedTimeUtc(), toAlbum.getDeleted(), toAlbum.getCoverLink(), toAlbum.getCoverMd5(), new AnonymousClass1(null));
    }
}
