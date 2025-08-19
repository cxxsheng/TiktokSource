package com.bytedance.android.live.effect.sticker.viewmodel;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1", f = "StickerDataViewModel.kt", i = {}, l = {205}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Effect> $effectList;
    public final /* synthetic */ String $tabKey;
    public int label;
    public final /* synthetic */ StickerDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1(StickerDataViewModel stickerDataViewModel, String str, List<Effect> list, Continuation<? super StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = stickerDataViewModel;
        this.$tabKey = str;
        this.$effectList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1(this.this$0, this.$tabKey, this.$effectList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r10 = 0
            r5 = 1
            if (r0 == 0) goto Lb7
            if (r0 != r5) goto Ld2
            kotlin.ResultKt.throwOnFailure(r12)
        Lf:
            java.util.List r12 = (java.util.List) r12
            com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel r8 = r11.this$0
            java.lang.String r7 = r11.$tabKey
            com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo r0 = r8.j
            if (r0 == 0) goto Lb4
            com.bytedance.android.livesdkapi.depend.model.Sticker r6 = r0.getSticker()
        L1d:
            r8.getClass()
            java.lang.String r0 = "tabKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "stickerList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r0 = com.bytedance.android.live.effect.base.setting.LiveEffectSettings.LIVE_STICKER_DIALOG_SCHEMA_ENABLE_FORCE_INSERT
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L8e
            com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo r0 = r8.j
            if (r0 == 0) goto Lb2
            java.lang.String r0 = r0.getInsertTabKey()
        L40:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            r9 = 0
            if (r0 == 0) goto La5
            com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo r0 = r8.j
            if (r0 == 0) goto La5
            java.lang.String r0 = r0.LJII
            if (r0 == 0) goto La5
            int r0 = r0.length()
            if (r0 != 0) goto La5
        L55:
            com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo r0 = r8.j
            if (r0 == 0) goto L8e
            boolean r0 = r0.getShouldForceInsert()
            if (r0 != r5) goto L8e
            java.util.Iterator r10 = r12.iterator()
        L63:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r5 = r10.next()
            r0 = r5
            com.bytedance.android.livesdkapi.depend.model.Sticker r0 = (com.bytedance.android.livesdkapi.depend.model.Sticker) r0
            if (r6 == 0) goto L63
            long r3 = r0.getId()
            long r1 = r6.getId()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L63
            if (r5 != 0) goto L8e
        L80:
            if (r6 == 0) goto L8e
            r12.add(r9, r6)
            X.0nGU r1 = r8.fl1()
            java.lang.String r0 = r8.e
            r1.LIZ(r6, r0, r7)
        L8e:
            com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel r0 = r11.this$0
            X.0nH1<java.lang.String, java.util.List<com.bytedance.android.livesdkapi.depend.model.Sticker>> r1 = r0.q
            java.lang.String r0 = r11.$tabKey
            r1.LIZJ(r0, r12)
            com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel r0 = r11.this$0
            X.0nH1<java.lang.String, com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerLoadingStatus> r2 = r0.r
            java.lang.String r1 = r11.$tabKey
            com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerLoadingStatus r0 = com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerLoadingStatus.Normal
            r2.LIZJ(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La5:
            com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo r0 = r8.j
            if (r0 == 0) goto Lab
            java.lang.String r10 = r0.LJII
        Lab:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r10)
            if (r0 == 0) goto L8e
            goto L55
        Lb2:
            r0 = r10
            goto L40
        Lb4:
            r6 = r10
            goto L1d
        Lb7:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.CoroutineDispatcher r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1$stickerList$1 r3 = new com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1$stickerList$1
            com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel r2 = r11.this$0
            java.lang.String r1 = r11.$tabKey
            java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> r0 = r11.$effectList
            r3.<init>(r2, r1, r0, r10)
            r11.label = r5
            java.lang.Object r12 = kotlinx.coroutines.BuildersKt.withContext(r4, r3, r11)
            if (r12 != r6) goto Lf
            return r6
        Ld2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
