package X;

/* renamed from: X.1Cni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245351Cni {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(androidx.fragment.app.FragmentActivity r7, com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "notificationContent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.Boolean r0 = r8.isCanComment()
            r6 = 1
            if (r0 == 0) goto L4d
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L4d
            java.lang.Integer r2 = r8.getCommentPermission()
            if (r2 == 0) goto L49
            int r0 = r2.intValue()
            if (r0 != r6) goto L33
            r0 = 2131836221(0x7f113d3d, float:1.9305603E38)
        L2b:
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r7, r0)
            r0.show()
            return
        L33:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L3e
            r0 = 2131836222(0x7f113d3e, float:1.9305605E38)
            goto L2b
        L3e:
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L49
            r0 = 2131836223(0x7f113d3f, float:1.9305607E38)
            goto L2b
        L49:
            r0 = 2131836225(0x7f113d41, float:1.930561E38)
            goto L2b
        L4d:
            com.bytedance.android.btm.api.BtmSDK r2 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.model.StartNodeInfo r1 = new com.bytedance.android.btm.api.model.StartNodeInfo
            r1.<init>()
            java.lang.String r0 = "inner_push"
            r1.setType(r0)
            r2.externalEvoke(r1)
            boolean r0 = r8.isImMsgPush()
            java.lang.String r5 = "enter_method"
            r4 = 0
            if (r0 == 0) goto L9b
            java.lang.String r0 = r8.getConversationId()
            if (r0 == 0) goto L9b
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.IMFastReplyEnterHalfChatExp.LIZ(r6)
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = com.ss.android.ugc.aweme.im.IMInternalProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IImShareService r3 = r0.getShareService()
            X.0y58 r2 = new X.0y58
            r2.<init>()
            kotlin.Pair[] r1 = new kotlin.Pair[r6]
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r5, r9)
            r1[r4] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r1)
            r2.LJFF = r0
            com.ss.android.ugc.aweme.im.service.model.UIParams r0 = r2.LIZIZ
            r0.setCanShowDescriptionView(r4)
            java.lang.String r1 = r8.getConversationId()
            r0 = 0
            r3.LJLJJLL(r7, r2, r1, r0)
            return
        L9b:
            X.0y5J r3 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment.Companion
            X.0y58 r2 = new X.0y58
            r2.<init>()
            kotlin.Pair[] r1 = new kotlin.Pair[r6]
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r5, r9)
            r1[r4] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r1)
            r2.LJFF = r0
            com.ss.android.ugc.aweme.im.service.model.UIParams r0 = r2.LIZIZ
            r0.setCanShowDescriptionView(r4)
            X.1Coz r0 = new X.1Coz
            r0.<init>(r2, r8)
            r3.getClass()
            X.C1848140y5J.LIZ(r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2245351Cni.LIZ(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent, java.lang.String):void");
    }
}
