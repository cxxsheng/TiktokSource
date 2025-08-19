package X;

/* renamed from: X.0xLT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1819720xLT {
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore r8, java.lang.String r9, java.lang.String r10, com.bytedance.android.xr.group.room.StateResult r11) {
        /*
            java.lang.String r0 = "liveCore"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "userId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "roomId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "stateResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            int[] r1 = X.C0UMX.LIZ
            int r0 = r11.ordinal()
            r1 = r1[r0]
            r7 = 1
            if (r1 == r7) goto L2f
            r0 = 2
            if (r1 == r0) goto L2c
            r0 = 3
            if (r1 != r0) goto L26
            return
        L26:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L2c:
            com.bytedance.android.xr.xrsdk_api.model.DynamicResolutionOptType r4 = com.bytedance.android.xr.xrsdk_api.model.DynamicResolutionOptType.REVERSE
            goto L31
        L2f:
            com.bytedance.android.xr.xrsdk_api.model.DynamicResolutionOptType r4 = com.bytedance.android.xr.xrsdk_api.model.DynamicResolutionOptType.DOWNGRADE_TO_LOWEST
        L31:
            com.bytedance.android.xr.group.room.StateResult r0 = com.bytedance.android.xr.group.room.StateResult.DOWNGRADE
            if (r11 != r0) goto Lba
            kotlin.Lazy r1 = com.bytedance.android.xr.business.ab.XrDowngradeVideoStreamReceiverExp.LIZIZ
            java.lang.Object r0 = r1.getValue()
            X.084M r0 = (X.C084M) r0
            int r0 = r0.LIZJ()
            if (r0 <= 0) goto Lba
            java.lang.Object r0 = r1.getValue()
            X.084M r0 = (X.C084M) r0
            int r0 = r0.LIZ()
            if (r0 <= 0) goto Lba
            java.lang.Object r0 = r1.getValue()
            java.lang.String r3 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r0)
        L57:
            com.bytedance.android.xr.xrsdk_api.model.DynamicResolutionOptContent r1 = new com.bytedance.android.xr.xrsdk_api.model.DynamicResolutionOptContent
            int r0 = r4.getOptInt()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r1.<init>(r0, r3)
            com.bytedance.android.xr.xrsdk_api.model.XrMsgModel r6 = new com.bytedance.android.xr.xrsdk_api.model.XrMsgModel
            java.lang.String r5 = X.C500380Jd3.LIZ()
            com.bytedance.android.xr.xrsdk_api.model.XrMsgType r0 = com.bytedance.android.xr.xrsdk_api.model.XrMsgType.DYNAMIC_RESOLUTION_OPT
            int r0 = r0.getValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r1)
            r1 = 0
            r6.<init>(r5, r2, r0, r1)
            com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility r0 = r8.getMessageAbility()
            r0.sendRTMMessage(r9, r10, r1, r6)
            com.bytedance.android.xr.xrsdk_api.model.DynamicResolutionOptType r0 = com.bytedance.android.xr.xrsdk_api.model.DynamicResolutionOptType.DOWNGRADE_TO_LOWEST
            if (r4 == r0) goto L87
            r7 = 0
        L87:
            r8.switchStreamSize(r7, r10)
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "send RTMMsg - "
            r1.append(r0)
            java.lang.String r0 = r11.name()
            r1.append(r0)
            java.lang.String r0 = ",optionType->"
            r1.append(r0)
            java.lang.String r0 = r4.name()
            r1.append(r0)
            java.lang.String r0 = ",extra->"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "xr_economy_opt_strategy"
            r2.LJI(r0, r1)
            return
        Lba:
            java.lang.String r3 = ""
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1819720xLT.LIZ(com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore, java.lang.String, java.lang.String, com.bytedance.android.xr.group.room.StateResult):void");
    }
}
