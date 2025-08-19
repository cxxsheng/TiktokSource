package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareErr;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareDialogCallback;
import com.tt.option.share.ShareInfoModel;

/* renamed from: X.0x0V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1806720x0V implements BdpShareDialogCallback {
    public final /* synthetic */ AbstractC1806690x0S LIZ;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareDialogCallback
    public final void onCancel() {
        this.LIZ.LIZIZ();
        AbstractC1806690x0S abstractC1806690x0S = this.LIZ;
        BdpAppContext bdpAppContext = abstractC1806690x0S.LIZ;
        ShareInfoModel shareInfoModel = abstractC1806690x0S.LJIILJJIL;
        String str = shareInfoModel.innerChannel;
        String str2 = shareInfoModel.from;
        String str3 = shareInfoModel.functionFrom;
        String strLJIIJ = abstractC1806690x0S.LJIIJ("");
        String strLJIIIIZZ = this.LIZ.LJIIIIZZ();
        String strLJIIIZ = this.LIZ.LJIIIZ();
        ShareErr shareErr = ShareErr.SHARE_CANCEL;
        AbstractC1806690x0S abstractC1806690x0S2 = this.LIZ;
        String str4 = abstractC1806690x0S2.LJIILJJIL.shareAppInfo.appId;
        C484580Isf.LIZJ(bdpAppContext, str, str2, str3, "cancel", strLJIIJ, strLJIIIIZZ, strLJIIIZ, shareErr, "", false, str4, abstractC1806690x0S2.LIZ.getAppInfo().getAppId().equals(str4), 0);
    }

    public C1806720x0V(C1806680x0R c1806680x0R) {
        this.LIZ = c1806680x0R;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareDialogCallback
    public final void onSuccess(String str) {
        BdpLogger.i("ApiShareBaseCtrl", "share success from BdpShareDialogCallback");
        this.LIZ.onSuccess(str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareDialogCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onItemClick(java.lang.String r8, boolean r9) {
        /*
            r7 = this;
            X.0x0S r0 = r7.LIZ
            com.tt.option.share.ShareInfoModel r0 = r0.LJIILJJIL
            java.lang.String r0 = r0.shareType
            boolean r0 = android.text.TextUtils.equals(r8, r0)
            if (r0 == 0) goto L1c
            X.0x0S r1 = r7.LIZ
            boolean r0 = r1.LIZJ
            if (r0 != r9) goto L1c
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.LJIIJJI
            if (r0 == 0) goto L1c
            boolean r0 = r0.get()
            if (r0 != 0) goto La6
        L1c:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService> r0 = com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService r0 = (com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService) r0
            boolean r0 = r0.auditShareInfo()
            if (r0 == 0) goto La6
            X.0x0S r2 = r7.LIZ
            long r0 = com.tt.miniapphost.util.TimeMeter.currentMillis()
            r2.LIZLLL = r0
            X.0x0S r0 = r7.LIZ
            com.tt.option.share.ShareInfoModel r0 = r0.LJIILJJIL
            r0.shareType = r8
            boolean r0 = X.AbstractC1806690x0S.LJIIJJI(r0)
            if (r0 == 0) goto L48
            X.0x0S r0 = r7.LIZ
            com.tt.option.share.ShareInfoModel r0 = r0.LJIILJJIL
            r0.innerChannel = r8
        L48:
            X.0x0S r1 = r7.LIZ
            r1.LIZJ = r9
            X.0x1F r6 = r1.LJIIIIZZ
            com.bytedance.bdp.appbase.context.BdpAppContext r5 = r1.LIZ
            r0 = 0
            java.lang.String r4 = r1.LJIIJ(r0)
            X.0x0S r0 = r7.LIZ
            java.lang.String r3 = r0.LJIIIIZZ()
            X.0x0S r0 = r7.LIZ
            long r1 = r0.LIZLLL
            r0.LJIIL()
            r6.LJFF = r4
            r6.LJI = r8
            r6.LJ = r3
            java.lang.String r0 = "inside"
            r6.LJII = r0
            r6.LJIIIIZZ = r1
            r6.LJIIIZ = r5
            X.0x0t r2 = new X.0x0t
            r2.<init>()
            r0 = 1000(0x3e8, double:4.94E-321)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.postMain(r0, r2)
            X.0x0S r0 = r7.LIZ
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.LJIIIZ
            if (r0 == 0) goto L9a
            boolean r0 = r0.get()
            if (r0 == 0) goto L9a
            X.0x0S r1 = r7.LIZ
            X.0x15 r0 = new X.0x15
            r0.<init>()
            r1.LJIILIIL = r0
            X.0x0q r2 = new X.0x0q
            r2.<init>(r1)
            r0 = 6000(0x1770, double:2.9644E-320)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.postMain(r0, r2)
            return
        L9a:
            X.0x0S r0 = r7.LIZ
            r0.getClass()
            X.0x0S r1 = r7.LIZ
            r0 = 0
            r1.LJIILJJIL(r0)
            return
        La6:
            java.lang.String r0 = "chat_mergeIM"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Lb3
            X.0x0S r1 = r7.LIZ
            r0 = 1
            r1.LJI = r0
        Lb3:
            X.0x11 r0 = new X.0x11
            r0.<init>()
            com.bytedance.bdp.appbase.base.thread.BdpThreadUtil.runOnUIThread(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1806720x0V.onItemClick(java.lang.String, boolean):void");
    }
}
