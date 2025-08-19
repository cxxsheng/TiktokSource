package cn.ever.cloud.android.persistence.impl;

import cn.ever.cloud.android.entity.Album;
import cn.ever.cloud.android.entity.Asset;
import cn.ever.cloud.android.persistence.table.DbAlbum;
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
public final class AlbumRepositoryImplKt {

    @DebugMetadata(c = "cn.ever.cloud.android.persistence.impl.AlbumRepositoryImplKt$toAlbum$1", f = "AlbumRepositoryImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.persistence.impl.AlbumRepositoryImplKt$toAlbum$1, reason: invalid class name */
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

    public static final Album toAlbum(DbAlbum toAlbum) {
        Intrinsics.checkNotNullParameter(toAlbum, "$this$toAlbum");
        return new Album(toAlbum.getAlbumId(), toAlbum.getName(), toAlbum.getCreateAt(), toAlbum.getUpdateAt(), toAlbum.isDeleted(), toAlbum.getCoverLink(), toAlbum.getCoverMd5(), new AnonymousClass1(null));
    }

    public static final DbAlbum toDbAlbum(Album toDbAlbum) {
        Intrinsics.checkNotNullParameter(toDbAlbum, "$this$toDbAlbum");
        return new DbAlbum(toDbAlbum.getAlbumId(), toDbAlbum.getName(), toDbAlbum.getCreateAt(), toDbAlbum.getUpdateAt(), toDbAlbum.isDeleted(), toDbAlbum.getCoverLink(), toDbAlbum.getCoverMd5());
    }
}
