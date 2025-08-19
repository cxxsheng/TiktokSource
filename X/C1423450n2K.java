package X;

import com.bytedance.android.live.browser.jsbridge.base.CheckEffectInUsedResultModel;

/* renamed from: X.0n2K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423450n2K extends AbstractC1412160mk7<C1423460n2L, CheckEffectInUsedResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0n2M] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r10, com.bytedance.ies.web.jsbridge2.CallContext r11) {
        /*
            r9 = this;
            X.0n2L r10 = (X.C1423460n2L) r10
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r1 = r10.LIZIZ()
            java.lang.String r0 = X.C1431860nFt.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lcc
            java.lang.String r0 = X.C1431860nFt.LJFF
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lcc
            java.lang.String r5 = r10.LIZIZ()
        L24:
            if (r5 != 0) goto L28
            java.lang.String r5 = ""
        L28:
            java.lang.String r0 = r10.LIZ()
            r2 = 0
            if (r0 == 0) goto Lc8
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto Lc8
            long r7 = r0.longValue()
        L3a:
            int r0 = r5.length()
            r4 = 1
            if (r0 == 0) goto Ld0
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 == 0) goto Ld0
            X.04YG r1 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r6 = 0
            r0 = 3
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r1, r6, r2, r0)
            if (r0 != 0) goto Lac
            X.0WAJ r1 = X.C1566205xx.LIZ
            java.lang.Class<com.bytedance.android.live.broadcast.api.IBroadcastService> r0 = com.bytedance.android.live.broadcast.api.IBroadcastService.class
            java.lang.Object r0 = r1.LIZIZ(r0)
            com.bytedance.android.live.broadcast.api.IBroadcastService r0 = (com.bytedance.android.live.broadcast.api.IBroadcastService) r0
            if (r0 == 0) goto Laa
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r1 = r0.getPreviewLiveMode()
        L5f:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
            if (r1 != r0) goto Lac
        L63:
            com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type r1 = com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type.DEFAULT
        L65:
            java.util.List<java.lang.String> r0 = com.bytedance.android.live.effect.api.LiveEffectContext.LJII
            com.bytedance.android.live.effect.api.LiveEffectContext r0 = X.C1435400nLb.LIZ(r1)
            com.bytedance.android.live.effect.api.ILiveEffectComposerManager r0 = r0.LIZ()
            java.util.List r0 = r0.getCurrentSticker(r5)
            java.util.Iterator r3 = r0.iterator()
        L77:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r0 = r3.next()
            com.bytedance.android.livesdkapi.depend.model.Sticker r0 = (com.bytedance.android.livesdkapi.depend.model.Sticker) r0
            long r1 = r0.getId()
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 != 0) goto L77
        L8b:
            com.bytedance.android.live.browser.jsbridge.base.CheckEffectInUsedResultModel r2 = new com.bytedance.android.live.browser.jsbridge.base.CheckEffectInUsedResultModel
            r2.<init>()
            com.bytedance.android.live.browser.jsbridge.base.CheckEffectInUsedResultModel$Code r0 = com.bytedance.android.live.browser.jsbridge.base.CheckEffectInUsedResultModel.Code.Success
            r2.LIZ(r0)
            X.0n2M r1 = new X.0n2M
            r1.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r1.LIZ(r0)
            r2.LIZIZ(r1)
            r9.finishWithResult(r2)
            return
        La8:
            r4 = 0
            goto L8b
        Laa:
            r1 = r6
            goto L5f
        Lac:
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZ(r2, r6)
            if (r0 == 0) goto Lc5
            X.06eo r0 = r0.isAnchor()
            if (r0 == 0) goto Lc5
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r4) goto Lc5
            goto L63
        Lc5:
            com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type r1 = com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type.LINK
            goto L65
        Lc8:
            r7 = 0
            goto L3a
        Lcc:
            java.lang.String r5 = X.C1431860nFt.LIZJ
            goto L24
        Ld0:
            r9.finishWithFailure()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1423450n2K.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
