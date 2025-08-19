package X;

import com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.option.share.ShareInfoModel;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0x0X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1806740x0X implements ICnCall<NetResult<ShareInfoModel>, Object> {
    public final /* synthetic */ InterfaceC1807160x1D LIZ;
    public final /* synthetic */ ApiShareBaseCtrl LIZIZ;

    public C1806740x0X(ApiShareBaseCtrl apiShareBaseCtrl, InterfaceC1807160x1D interfaceC1807160x1D) {
        this.LIZIZ = apiShareBaseCtrl;
        this.LIZ = interfaceC1807160x1D;
    }

    @Override // com.bytedance.bdp.appbase.chain.ICnCall
    public final Object call(NetResult<ShareInfoModel> netResult, Flow flow) {
        NetResult<ShareInfoModel> netResult2 = netResult;
        if (netResult2.data != null) {
            this.LIZIZ.LJIIIIZZ.LIZ("success", null);
            InterfaceC1807160x1D interfaceC1807160x1D = this.LIZ;
            if (interfaceC1807160x1D != null) {
                final ShareInfoModel shareInfoModel = this.LIZIZ.LJIILJJIL;
                final C1806990x0w c1806990x0w = (C1806990x0w) interfaceC1807160x1D;
                BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0x0k
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AtomicBoolean atomicBoolean = c1806990x0w.LIZJ.LJIIJ;
                        if (atomicBoolean != null) {
                            atomicBoolean.set(true);
                        }
                        shareInfoModel.isPictureToken = true;
                        BdpShareService bdpShareService = (BdpShareService) BdpManager.getInst().getService(BdpShareService.class);
                        C1806990x0w c1806990x0w2 = c1806990x0w;
                        bdpShareService.openShareDialog(c1806990x0w2.LIZ, shareInfoModel, c1806990x0w2.LIZIZ, true);
                    }
                });
            }
        } else {
            ErrorInfo errorInfo = netResult2.errInfo;
            if (errorInfo.tr != null) {
                C1807180x1F c1807180x1F = this.LIZIZ.LJIIIIZZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get share info exception: ");
                sb.append(netResult2.errInfo.tr.toString());
                c1807180x1F.LIZ("fail", StringBuilderCache.release(sb));
                this.LIZIZ.LJFF(netResult2.errInfo);
                this.LIZIZ.LJIILL();
                InterfaceC1807160x1D interfaceC1807160x1D2 = this.LIZ;
                if (interfaceC1807160x1D2 != null) {
                    C1806990x0w c1806990x0w2 = (C1806990x0w) interfaceC1807160x1D2;
                    AtomicBoolean atomicBoolean = c1806990x0w2.LIZJ.LJIIJ;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(true);
                    }
                    c1806990x0w2.LIZJ.LJIIIIZZ.LIZ("fail", "showPictureTokenShareDialog fail");
                    return null;
                }
            } else {
                this.LIZIZ.LJIIIIZZ.LIZ("fail", errorInfo.msg);
                this.LIZIZ.LJFF(netResult2.errInfo);
                this.LIZIZ.LJIILL();
                InterfaceC1807160x1D interfaceC1807160x1D3 = this.LIZ;
                if (interfaceC1807160x1D3 != null) {
                    C1806990x0w c1806990x0w3 = (C1806990x0w) interfaceC1807160x1D3;
                    AtomicBoolean atomicBoolean2 = c1806990x0w3.LIZJ.LJIIJ;
                    if (atomicBoolean2 != null) {
                        atomicBoolean2.set(true);
                    }
                    c1806990x0w3.LIZJ.LJIIIIZZ.LIZ("fail", "showPictureTokenShareDialog fail");
                    return null;
                }
            }
        }
        return null;
    }
}
