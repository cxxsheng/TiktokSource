package com.bytedance.android.live.effect.sticker.viewmodel;

import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1$stickerList$1", f = "StickerDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1$stickerList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<Sticker>>, Object> {
    public final /* synthetic */ List<Effect> $effectList;
    public final /* synthetic */ String $tabKey;
    public int label;
    public final /* synthetic */ StickerDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1$stickerList$1(StickerDataViewModel stickerDataViewModel, String str, List<Effect> list, Continuation<? super StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1$stickerList$1> continuation) {
        super(2, continuation);
        this.this$0 = stickerDataViewModel;
        this.$tabKey = str;
        this.$effectList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1$stickerList$1(this.this$0, this.$tabKey, this.$effectList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<Sticker>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StickerDataViewModel stickerDataViewModel = this.this$0;
            return stickerDataViewModel.al1(this.$tabKey, stickerDataViewModel.Zk1(this.$effectList));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
