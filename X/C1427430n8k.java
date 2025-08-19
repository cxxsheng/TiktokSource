package X;

import com.bytedance.android.live.effect.sticker.PermeateStickerStrategyManager;
import com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427430n8k implements InterfaceC1425360n5P {
    public final /* synthetic */ C1427460n8n LIZ;
    public final /* synthetic */ PermeateStickerStrategyManager LIZIZ;

    @Override // X.InterfaceC1425360n5P
    public final void onFail() {
        C1427460n8n c1427460n8n = this.LIZ;
        PermeateStickerStrategy.InsertEffectReadyStatus insertEffectReadyStatus = PermeateStickerStrategy.InsertEffectReadyStatus.FAIL;
        c1427460n8n.getClass();
        Intrinsics.checkNotNullParameter(insertEffectReadyStatus, "<set-?>");
        c1427460n8n.LIZJ = insertEffectReadyStatus;
        this.LIZIZ.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a6  */
    @Override // X.InterfaceC1425360n5P
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess(long r6) {
        /*
            r5 = this;
            X.0n8n r0 = r5.LIZ
            r0.LIZLLL = r6
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r0 = com.bytedance.android.live.effect.base.setting.LiveEffectSettings.LIVE_EFFECT_ENABLE_PERMEATE_STICKER_STRATEGY_UPGRADE
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r3 = "<set-?>"
            if (r0 == 0) goto Lb3
            com.bytedance.android.live.effect.sticker.PermeateStickerStrategyManager r4 = r5.LIZIZ
            r4.getClass()
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r0 = com.bytedance.android.live.effect.base.setting.LiveEffectSettings.LIVE_ANCHOR_ENABLE_MOCK_DISABLE_EFFECT_PERMEATE_CONSTRAINTS
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto La6
            kotlin.Lazy r0 = r4.LJII
            java.lang.Object r0 = r0.getValue()
            X.0nGU r0 = (X.InterfaceC1432230nGU) r0
            boolean r0 = r0.LJI(r6)
            if (r0 == 0) goto L3f
            java.lang.String r1 = r4.LIZLLL
            java.lang.String r0 = "live_take_detail"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L55
        L3f:
            kotlin.Lazy r0 = r4.LJIIIIZZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.effect.api.ILiveEffectComposerManager r0 = (com.bytedance.android.live.effect.api.ILiveEffectComposerManager) r0
            com.bytedance.android.livesdkapi.depend.model.Sticker r0 = r0.LLLZIIL()
            if (r0 == 0) goto L67
            long r1 = r0.getId()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L67
        L55:
            X.0n8n r1 = r5.LIZ
            com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy$InsertEffectReadyStatus r0 = com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy.InsertEffectReadyStatus.FAIL
            r1.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            r1.LIZJ = r0
        L61:
            com.bytedance.android.live.effect.sticker.PermeateStickerStrategyManager r0 = r5.LIZIZ
            r0.LIZ()
            return
        L67:
            kotlin.Lazy r0 = r4.LJIIIIZZ
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.live.effect.api.ILiveEffectComposerManager r1 = (com.bytedance.android.live.effect.api.ILiveEffectComposerManager) r1
            java.lang.String r0 = X.C1431860nFt.LIZJ
            java.util.List r1 = r1.getCurrentSticker(r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L84:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r2.next()
            com.bytedance.android.livesdkapi.depend.model.Sticker r0 = (com.bytedance.android.livesdkapi.depend.model.Sticker) r0
            long r0 = r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.add(r0)
            goto L84
        L9c:
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            boolean r0 = r4.contains(r0)
            if (r0 != 0) goto L55
        La6:
            X.0n8n r1 = r5.LIZ
            com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy$InsertEffectReadyStatus r0 = com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy.InsertEffectReadyStatus.SUCCESS
            r1.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            r1.LIZJ = r0
            goto L61
        Lb3:
            X.0n8n r1 = r5.LIZ
            com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy$InsertEffectReadyStatus r0 = com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy.InsertEffectReadyStatus.SUCCESS
            r1.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            r1.LIZJ = r0
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1427430n8k.onSuccess(long):void");
    }

    public C1427430n8k(C1427460n8n c1427460n8n, PermeateStickerStrategyManager permeateStickerStrategyManager) {
        this.LIZ = c1427460n8n;
        this.LIZIZ = permeateStickerStrategyManager;
    }
}
