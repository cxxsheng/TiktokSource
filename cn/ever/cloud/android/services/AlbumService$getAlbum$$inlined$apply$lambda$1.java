package cn.ever.cloud.android.services;

import cn.ever.cloud.android.entity.Album;
import cn.ever.cloud.android.entity.Asset;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "cn.ever.cloud.android.services.AlbumService$getAlbum$2$1", f = "AlbumService.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AlbumService$getAlbum$$inlined$apply$lambda$1 extends SuspendLambda implements Function2<Long, Continuation<? super Asset>, Object> {
    public final /* synthetic */ Continuation $continuation$inlined;
    public final /* synthetic */ Album $this_apply;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AlbumService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumService$getAlbum$$inlined$apply$lambda$1(Album album, Continuation continuation, AlbumService albumService, Continuation continuation2) {
        super(2, continuation);
        this.$this_apply = album;
        this.this$0 = albumService;
        this.$continuation$inlined = continuation2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        AlbumService$getAlbum$$inlined$apply$lambda$1 albumService$getAlbum$$inlined$apply$lambda$1 = new AlbumService$getAlbum$$inlined$apply$lambda$1(this.$this_apply, completion, this.this$0, this.$continuation$inlined);
        albumService$getAlbum$$inlined$apply$lambda$1.L$0 = obj;
        return albumService$getAlbum$$inlined$apply$lambda$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Long l, Continuation<? super Asset> continuation) {
        return ((BaseContinuationImpl) create(l, continuation)).invokeSuspend(Unit.INSTANCE);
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
            Long l = (Long) this.L$0;
            AlbumService albumService = this.this$0;
            long albumId = this.$this_apply.getAlbumId();
            this.label = 1;
            obj = albumService.getAssetByLink(albumId, l, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
