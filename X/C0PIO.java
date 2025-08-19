package X;

import com.bytedance.android.gamecp.hybrid_impl.jsb.GameCpAnchorPrivacyResultModel;

/* renamed from: X.0PIO, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PIO extends AbstractC667620Q0n<C0PIP, GameCpAnchorPrivacyResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0072 A[PHI: r4
      0x0072: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v2 java.lang.String) binds: [B:15:0x0060, B:17:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r6, com.bytedance.ies.web.jsbridge2.CallContext r7) {
        /*
            r5 = this;
            X.0PIP r6 = (X.C0PIP) r6
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            java.lang.String r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r6)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "gameCpAnchorPrivacy"
            X.C645650PEa.LIZ(r0, r1)
            java.lang.String r0 = r6.LIZ()
            if (r0 == 0) goto L31
            java.lang.String r0 = r6.LIZIZ()
            if (r0 == 0) goto L31
            java.lang.Integer r0 = r6.LIZJ()
            if (r0 != 0) goto L3b
        L31:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "param invalid"
            r1.<init>(r0)
            r5.finishWithFailure(r1)
        L3b:
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLiveService r0 = r0.getLiveService()
            com.bytedance.android.gamecp.host_api.model.Room r1 = r0.LIZJ()
            r4 = 0
            if (r1 == 0) goto Lc6
            java.lang.Long r0 = r1.getRoomId()
            if (r0 == 0) goto Lc6
            java.lang.String r3 = r0.toString()
        L54:
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLiveService r0 = r0.getLiveService()
            boolean r2 = r0.isAnchor()
            if (r1 == 0) goto L72
            java.lang.String r4 = r1.getOwnerUserId()
            java.lang.Boolean r1 = r1.isScreenRecord()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L88
        L72:
            if (r2 == 0) goto L88
            java.lang.String r0 = r6.LIZIZ()
            boolean r0 = android.text.TextUtils.equals(r3, r0)
            if (r0 == 0) goto L88
            java.lang.String r0 = r6.LIZ()
            boolean r0 = android.text.TextUtils.equals(r4, r0)
            if (r0 != 0) goto L95
        L88:
            com.bytedance.android.gamecp.hybrid_impl.jsb.GameCpAnchorPrivacyResultModel r1 = new com.bytedance.android.gamecp.hybrid_impl.jsb.GameCpAnchorPrivacyResultModel
            r1.<init>()
            com.bytedance.android.gamecp.hybrid_impl.jsb.GameCpAnchorPrivacyResultModel$Code r0 = com.bytedance.android.gamecp.hybrid_impl.jsb.GameCpAnchorPrivacyResultModel.Code.Failed
            r1.LIZ(r0)
            r5.finishWithResult(r1)
        L95:
            java.lang.Integer r2 = r6.LIZJ()
            if (r2 == 0) goto Ldf
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto Lc8
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLiveService r0 = r0.getLiveService()
            r0.gamePrivacyMonitorEnsureRelease()
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLiveService r0 = r0.getLiveService()
            r0.pauseLive()
            com.bytedance.android.gamecp.hybrid_impl.jsb.GameCpAnchorPrivacyResultModel r1 = new com.bytedance.android.gamecp.hybrid_impl.jsb.GameCpAnchorPrivacyResultModel
            r1.<init>()
            com.bytedance.android.gamecp.hybrid_impl.jsb.GameCpAnchorPrivacyResultModel$Code r0 = com.bytedance.android.gamecp.hybrid_impl.jsb.GameCpAnchorPrivacyResultModel.Code.Success
            r1.LIZ(r0)
            r5.finishWithResult(r1)
            return
        Lc6:
            r3 = r4
            goto L54
        Lc8:
            int r0 = r2.intValue()
            if (r0 != 0) goto Ldf
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLiveService r1 = r0.getLiveService()
            X.0PHB r0 = new X.0PHB
            r0.<init>()
            r1.LJLJI(r0)
            return
        Ldf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "status must be 1 or 0"
            r1.<init>(r0)
            r5.finishWithFailure(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PIO.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
