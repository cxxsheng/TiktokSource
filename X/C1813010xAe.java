package X;

import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1813010xAe implements InterfaceC1811570x8K {
    public volatile boolean LIZ;
    public InterfaceC1811610x8O LIZIZ;

    @Override // X.InterfaceC1811570x8K
    public final InterfaceC1811610x8O LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1811570x8K
    public final boolean isShowing() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1811570x8K
    public final void release() {
        InterfaceC1811610x8O interfaceC1811610x8O = this.LIZIZ;
        if (interfaceC1811610x8O != null) {
            interfaceC1811610x8O.onRelease();
        }
        this.LIZIZ = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    @Override // X.InterfaceC1811570x8K
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(kotlin.jvm.functions.Function0 r17, boolean r18) {
        /*
            r16 = this;
            java.lang.String r0 = "animateDone"
            r3 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.a
            r0.getClass()
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            r11 = 0
            java.lang.String r1 = "[xr_feed] XrFeedShareManager"
            java.lang.String r0 = "hideGameListPanel"
            r4 = 1
            X.C1822560xQ3.LIZLLL(r2, r11, r1, r0, r4)
            com.bytedance.android.xrsdk.api.host.IXrFeedShareService r7 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.f7389m
            r9 = 0
            if (r7 == 0) goto L6f
            androidx.fragment.app.Fragment r8 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.c
            com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.g
            if (r0 == 0) goto L7b
            com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam r0 = r0.LIZ
            if (r0 == 0) goto L7b
            java.lang.Long r0 = r0.getSharing_user()
            long r5 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            if (r0 == 0) goto L7b
            long r1 = r0.longValue()
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L7b
            com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent$TargetUserType r10 = com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.TargetUserType.Anchor
        L3d:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.b
            if (r0 == 0) goto L4f
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto L4f
            java.lang.String r0 = r0.getRoomId()
            if (r0 == 0) goto L4f
            java.lang.Long r11 = kotlin.text.StringsKt.toLongOrNull(r0)
        L4f:
            com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent$ShareFeedStatus r12 = com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.ShareFeedStatus.GAME
            X.0vxv r0 = X.C1766680vxv.LIZ
            r0.getClass()
            X.0voE r1 = X.C1766680vxv.LIZIZ
            int r0 = r1.LIZIZ()
            if (r0 != r4) goto L79
            r13 = 1
        L5f:
            int r0 = r1.LIZJ()
            if (r0 != r4) goto L77
            r14 = 1
        L66:
            com.bytedance.android.xrsdk.api.host.IXrFeedShareService$XrFeedPanelTabIndex r0 = com.bytedance.android.xrsdk.api.host.IXrFeedShareService.XrFeedPanelTabIndex.GAME
            int r15 = r0.getValue()
            r7.LJIILL(r8, r9, r10, r11, r12, r13, r14, r15)
        L6f:
            r0 = r16
            r0.LIZ = r9
            r3.invoke()
            return
        L77:
            r14 = 0
            goto L66
        L79:
            r13 = 0
            goto L5f
        L7b:
            com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent$TargetUserType r10 = com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.TargetUserType.Audience
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1813010xAe.LIZJ(kotlin.jvm.functions.Function0, boolean):void");
    }

    @Override // X.InterfaceC1811570x8K
    public final void LIZIZ(Function0 animateDone, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(animateDone, "animateDone");
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareSceneManager.LJJJJ();
        this.LIZ = true;
        animateDone.invoke();
        InterfaceC1811610x8O interfaceC1811610x8O = this.LIZIZ;
        if (interfaceC1811610x8O != null) {
            interfaceC1811610x8O.onShow();
        }
    }
}
