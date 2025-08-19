package X;

/* renamed from: X.0n3A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423970n3A extends AbstractC1411580mjB<C1423980n3B, C1413340mm1> {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0mm1, java.lang.Object] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r8, com.bytedance.ies.web.jsbridge2.CallContext r9) {
        /*
            r7 = this;
            X.0n3B r8 = (X.C1423980n3B) r8
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0mm1 r3 = new X.0mm1
            r3.<init>()
            com.google.gson.JsonObject r2 = new com.google.gson.JsonObject
            r2.<init>()
            org.json.JSONObject r5 = X.C1423990n3C.LIZ
            r6 = 1
            if (r5 == 0) goto L52
            java.lang.String r4 = r8.LIZ()
            java.lang.String r1 = r8.LIZIZ()
            java.lang.String r0 = X.C1423990n3C.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L52
            java.lang.String r0 = X.C1423990n3C.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L52
            if (r4 == 0) goto L52
            java.util.Iterator r4 = r5.keys()
            java.lang.String r0 = "keys(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
        L3e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L9c
            java.lang.Object r1 = r4.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r5, r1)
            r2.addProperty(r1, r0)
            goto L3e
        L52:
            com.bytedance.android.livesdk.log.model.LiveAdLog r4 = com.bytedance.android.livesdk.log.model.LiveAdLog.inst()
            com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil r1 = com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil.INSTANCE
            java.lang.String r0 = r4.getCreativeId()
            boolean r0 = r1.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L9c
            java.lang.String r1 = "is_other_channel"
            java.lang.String r0 = r4.getIsOtherChannel()
            r2.addProperty(r1, r0)
            java.lang.String r1 = "creative_id"
            java.lang.String r0 = r4.getCreativeId()
            r2.addProperty(r1, r0)
            java.lang.String r1 = "log_extra"
            java.lang.String r0 = r4.getLogExtra()
            r2.addProperty(r1, r0)
            java.lang.String r1 = "IESLiveEffectAdTrackExtraServiceKey"
            java.lang.String r0 = r4.getIesKey()
            r2.addProperty(r1, r0)
            boolean r0 = r4.isAdxCoinLiveRoom()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "is_ad_coin"
            r2.addProperty(r0, r1)
            java.lang.String r1 = "task_key"
            java.lang.String r0 = r4.getAdxCoinTaskKey()
            r2.addProperty(r1, r0)
        L9c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r3.LIZ(r0)
            r3.LIZIZ(r2)
            r7.finishWithResult(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1423970n3A.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
