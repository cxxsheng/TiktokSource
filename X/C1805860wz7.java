package X;

import com.byted.mgl.merge.service.api.share.BdpShareService;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0wz7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1805860wz7 implements ICnCall<NetResult<ShareInfoModel>, Object> {
    public final /* synthetic */ InterfaceC1806230wzi LIZ;
    public final /* synthetic */ AbstractC1805820wz3 LIZIZ;

    public C1805860wz7(AbstractC1805820wz3 abstractC1805820wz3, InterfaceC1806230wzi interfaceC1806230wzi) {
        this.LIZIZ = abstractC1805820wz3;
        this.LIZ = interfaceC1806230wzi;
    }

    @Override // com.bytedance.bdp.appbase.chain.ICnCall
    public final Object call(NetResult<ShareInfoModel> netResult, Flow flow) {
        NetResult<ShareInfoModel> netResult2 = netResult;
        if (netResult2.data != null) {
            C1805760wyx c1805760wyx = this.LIZIZ.LJIIIIZZ;
            if (c1805760wyx != null) {
                c1805760wyx.LIZ("success", null);
            }
            InterfaceC1806230wzi interfaceC1806230wzi = this.LIZ;
            if (interfaceC1806230wzi != null) {
                final ShareInfoModel shareInfoModel = this.LIZIZ.LJIILJJIL;
                final C1806030wzO c1806030wzO = (C1806030wzO) interfaceC1806230wzi;
                BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wzA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AtomicBoolean atomicBoolean = c1806030wzO.LIZJ.LJIIJ;
                        if (atomicBoolean != null) {
                            atomicBoolean.set(true);
                        }
                        shareInfoModel.isPictureToken = true;
                        BdpShareService bdpShareService = (BdpShareService) BdpManager.getInst().getService(BdpShareService.class);
                        C1806030wzO c1806030wzO2 = c1806030wzO;
                        bdpShareService.openShareDialog(c1806030wzO2.LIZ, shareInfoModel, c1806030wzO2.LIZIZ, true);
                    }
                });
            }
        } else {
            ErrorInfo errorInfo = netResult2.errInfo;
            if (errorInfo.tr != null) {
                C1805760wyx c1805760wyx2 = this.LIZIZ.LJIIIIZZ;
                if (c1805760wyx2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get share info exception: ");
                    sb.append(netResult2.errInfo.tr.toString());
                    c1805760wyx2.LIZ("fail", StringBuilderCache.release(sb));
                }
                this.LIZIZ.LJI(netResult2.errInfo);
                this.LIZIZ.LJIJJ();
                InterfaceC1806230wzi interfaceC1806230wzi2 = this.LIZ;
                if (interfaceC1806230wzi2 != null) {
                    C1806030wzO c1806030wzO2 = (C1806030wzO) interfaceC1806230wzi2;
                    AtomicBoolean atomicBoolean = c1806030wzO2.LIZJ.LJIIJ;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(true);
                    }
                    C1805760wyx c1805760wyx3 = c1806030wzO2.LIZJ.LJIIIIZZ;
                    if (c1805760wyx3 != null) {
                        c1805760wyx3.LIZ("fail", "showPictureTokenShareDialog fail");
                        return null;
                    }
                }
            } else {
                C1805760wyx c1805760wyx4 = this.LIZIZ.LJIIIIZZ;
                if (c1805760wyx4 != null) {
                    c1805760wyx4.LIZ("fail", errorInfo.msg);
                }
                this.LIZIZ.LJI(netResult2.errInfo);
                this.LIZIZ.LJIJJ();
                InterfaceC1806230wzi interfaceC1806230wzi3 = this.LIZ;
                if (interfaceC1806230wzi3 != null) {
                    C1806030wzO c1806030wzO3 = (C1806030wzO) interfaceC1806230wzi3;
                    AtomicBoolean atomicBoolean2 = c1806030wzO3.LIZJ.LJIIJ;
                    if (atomicBoolean2 != null) {
                        atomicBoolean2.set(true);
                    }
                    C1805760wyx c1805760wyx5 = c1806030wzO3.LIZJ.LJIIIIZZ;
                    if (c1805760wyx5 != null) {
                        c1805760wyx5.LIZ("fail", "showPictureTokenShareDialog fail");
                        return null;
                    }
                }
            }
        }
        return null;
    }
}
