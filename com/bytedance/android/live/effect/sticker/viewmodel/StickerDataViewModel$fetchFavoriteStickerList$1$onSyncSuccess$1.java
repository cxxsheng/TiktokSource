package com.bytedance.android.live.effect.sticker.viewmodel;

import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerLoadingStatus;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1", f = "StickerDataViewModel.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class StickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ EffectCategoryResponse $response;
    public int label;
    public final /* synthetic */ StickerDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1(StickerDataViewModel stickerDataViewModel, EffectCategoryResponse effectCategoryResponse, Continuation<? super StickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = stickerDataViewModel;
        this.$response = effectCategoryResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1(this.this$0, this.$response, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            StickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1$stickerList$1 stickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1$stickerList$1 = new StickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1$stickerList$1(this.this$0, this.$response, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, stickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1$stickerList$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.n.setValue(obj);
        this.this$0.r.LIZJ(LiveStickerDialog.Companion.SpecialTabType.FAVORITE.getTabKey(), StickerLoadingStatus.Normal);
        return Unit.INSTANCE;
    }
}
