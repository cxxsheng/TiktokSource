package com.bytedance.android.live.effect.sticker.viewmodel;

import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1$stickerList$1", f = "StickerDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class StickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1$stickerList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<Sticker>>, Object> {
    public final /* synthetic */ EffectCategoryResponse $response;
    public int label;
    public final /* synthetic */ StickerDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1$stickerList$1(StickerDataViewModel stickerDataViewModel, EffectCategoryResponse effectCategoryResponse, Continuation<? super StickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1$stickerList$1> continuation) {
        super(2, continuation);
        this.this$0 = stickerDataViewModel;
        this.$response = effectCategoryResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1$stickerList$1(this.this$0, this.$response, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<Sticker>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<Effect> listEmptyList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StickerDataViewModel stickerDataViewModel = this.this$0;
            String tabKey = LiveStickerDialog.Companion.SpecialTabType.FAVORITE.getTabKey();
            StickerDataViewModel stickerDataViewModel2 = this.this$0;
            EffectCategoryResponse effectCategoryResponse = this.$response;
            if (effectCategoryResponse == null || (listEmptyList = effectCategoryResponse.getTotalEffects()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            return stickerDataViewModel.al1(tabKey, stickerDataViewModel2.Zk1(listEmptyList));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
