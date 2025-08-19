package X;

import com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareErr;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareDialogCallback;
import com.tt.option.share.ShareInfoModel;

/* renamed from: X.0x0W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1806730x0W implements BdpShareDialogCallback {
    public final /* synthetic */ ApiShareBaseCtrl LIZ;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareDialogCallback
    public final void onCancel() {
        this.LIZ.LIZIZ();
        ApiShareBaseCtrl apiShareBaseCtrl = this.LIZ;
        BdpAppContext bdpAppContext = apiShareBaseCtrl.LIZ;
        ShareInfoModel shareInfoModel = apiShareBaseCtrl.LJIILJJIL;
        String str = shareInfoModel.innerChannel;
        String str2 = shareInfoModel.from;
        String str3 = shareInfoModel.functionFrom;
        String strLJIIJ = apiShareBaseCtrl.LJIIJ("");
        String strLJIIIIZZ = this.LIZ.LJIIIIZZ();
        String strLJIIIZ = this.LIZ.LJIIIZ();
        ShareErr shareErr = ShareErr.SHARE_CANCEL;
        ApiShareBaseCtrl apiShareBaseCtrl2 = this.LIZ;
        String str4 = apiShareBaseCtrl2.LJIILJJIL.shareAppInfo.appId;
        C484580Isf.LIZJ(bdpAppContext, str, str2, str3, "cancel", strLJIIJ, strLJIIIIZZ, strLJIIIZ, shareErr, "", false, str4, apiShareBaseCtrl2.LIZ.getAppInfo().getAppId().equals(str4), 0);
    }

    public C1806730x0W(C1806670x0Q c1806670x0Q) {
        this.LIZ = c1806670x0Q;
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
    public final void onItemClick(java.lang.String r9, boolean r10) {
        /*
            r8 = this;
            com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl r0 = r8.LIZ
            com.tt.option.share.ShareInfoModel r0 = r0.LJIILJJIL
            java.lang.String r0 = r0.shareType
            boolean r0 = android.text.TextUtils.equals(r9, r0)
            if (r0 == 0) goto L1c
            com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl r1 = r8.LIZ
            boolean r0 = r1.LIZJ
            if (r0 != r10) goto L1c
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.LJIIJJI
            if (r0 == 0) goto L1c
            boolean r0 = r0.get()
            if (r0 != 0) goto L98
        L1c:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService> r0 = com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService r0 = (com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService) r0
            boolean r0 = r0.auditShareInfo()
            if (r0 == 0) goto L98
            com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl r2 = r8.LIZ
            long r0 = com.tt.miniapphost.util.TimeMeter.currentMillis()
            r2.LIZLLL = r0
            com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl r1 = r8.LIZ
            com.tt.option.share.ShareInfoModel r0 = r1.LJIILJJIL
            r0.shareType = r9
            r1.LIZJ = r10
            X.0x1F r7 = r1.LJIIIIZZ
            com.bytedance.bdp.appbase.context.BdpAppContext r6 = r1.LIZ
            r0 = 0
            java.lang.String r5 = r1.LJIIJ(r0)
            com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl r0 = r8.LIZ
            java.lang.String r4 = r0.LJIIIIZZ()
            java.lang.String r3 = com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl.LJIJ
            com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl r2 = r8.LIZ
            long r0 = r2.LIZLLL
            r2.LJIIJJI()
            r7.LJFF = r5
            r7.LJI = r9
            r7.LJ = r4
            r7.LJII = r3
            r7.LJIIIIZZ = r0
            r7.LJIIIZ = r6
            X.0x0s r2 = new X.0x0s
            r2.<init>()
            r0 = 1000(0x3e8, double:4.94E-321)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.postMain(r0, r2)
            com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl r0 = r8.LIZ
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.LJIIIZ
            if (r0 == 0) goto L8c
            boolean r0 = r0.get()
            if (r0 == 0) goto L8c
            com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl r1 = r8.LIZ
            X.0x14 r0 = new X.0x14
            r0.<init>()
            r1.LJIILIIL = r0
            X.0x0r r2 = new X.0x0r
            r2.<init>(r1)
            r0 = 6000(0x1770, double:2.9644E-320)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.postMain(r0, r2)
            return
        L8c:
            com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl r0 = r8.LIZ
            r0.getClass()
            com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl r1 = r8.LIZ
            r0 = 0
            r1.LJIILJJIL(r0)
            return
        L98:
            java.lang.String r0 = "chat_mergeIM"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto La5
            com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl r1 = r8.LIZ
            r0 = 1
            r1.LJI = r0
        La5:
            X.0x0z r0 = new X.0x0z
            r0.<init>()
            com.bytedance.bdp.appbase.base.thread.BdpThreadUtil.runOnUIThread(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1806730x0W.onItemClick(java.lang.String, boolean):void");
    }
}
