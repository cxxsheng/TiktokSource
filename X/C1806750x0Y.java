package X;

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

/* renamed from: X.0x0Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1806750x0Y implements ICnCall<NetResult<ShareInfoModel>, Object> {
    public final /* synthetic */ InterfaceC1807170x1E LIZ;
    public final /* synthetic */ AbstractC1806690x0S LIZIZ;

    public C1806750x0Y(AbstractC1806690x0S abstractC1806690x0S, InterfaceC1807170x1E interfaceC1807170x1E) {
        this.LIZIZ = abstractC1806690x0S;
        this.LIZ = interfaceC1807170x1E;
    }

    @Override // com.bytedance.bdp.appbase.chain.ICnCall
    public final Object call(NetResult<ShareInfoModel> netResult, Flow flow) {
        NetResult<ShareInfoModel> netResult2 = netResult;
        if (netResult2.data != null) {
            this.LIZIZ.LJIIIIZZ.LIZ("success", null);
            InterfaceC1807170x1E interfaceC1807170x1E = this.LIZ;
            if (interfaceC1807170x1E != null) {
                final ShareInfoModel shareInfoModel = this.LIZIZ.LJIILJJIL;
                final C1807000x0x c1807000x0x = (C1807000x0x) interfaceC1807170x1E;
                BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0x0l
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AtomicBoolean atomicBoolean = c1807000x0x.LIZJ.LJIIJ;
                        if (atomicBoolean != null) {
                            atomicBoolean.set(true);
                        }
                        shareInfoModel.isPictureToken = true;
                        BdpShareService bdpShareService = (BdpShareService) BdpManager.getInst().getService(BdpShareService.class);
                        C1807000x0x c1807000x0x2 = c1807000x0x;
                        bdpShareService.openShareDialog(c1807000x0x2.LIZ, shareInfoModel, c1807000x0x2.LIZIZ, true);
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
                InterfaceC1807170x1E interfaceC1807170x1E2 = this.LIZ;
                if (interfaceC1807170x1E2 != null) {
                    C1807000x0x c1807000x0x2 = (C1807000x0x) interfaceC1807170x1E2;
                    AtomicBoolean atomicBoolean = c1807000x0x2.LIZJ.LJIIJ;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(true);
                    }
                    c1807000x0x2.LIZJ.LJIIIIZZ.LIZ("fail", "showPictureTokenShareDialog fail");
                    return null;
                }
            } else {
                this.LIZIZ.LJIIIIZZ.LIZ("fail", errorInfo.msg);
                this.LIZIZ.LJFF(netResult2.errInfo);
                this.LIZIZ.LJIILL();
                InterfaceC1807170x1E interfaceC1807170x1E3 = this.LIZ;
                if (interfaceC1807170x1E3 != null) {
                    C1807000x0x c1807000x0x3 = (C1807000x0x) interfaceC1807170x1E3;
                    AtomicBoolean atomicBoolean2 = c1807000x0x3.LIZJ.LJIIJ;
                    if (atomicBoolean2 != null) {
                        atomicBoolean2.set(true);
                    }
                    c1807000x0x3.LIZJ.LJIIIIZZ.LIZ("fail", "showPictureTokenShareDialog fail");
                    return null;
                }
            }
        }
        return null;
    }
}
