package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;

/* renamed from: X.0SXJ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SXJ implements InterfaceC1652406Sh {
    public final /* synthetic */ C0SXI LIZ;

    @Override // X.InterfaceC1652406Sh
    public final void LIZ() {
        this.LIZ.LIZLLL.isOnlySeeOne = true;
        LIZJ(0);
    }

    @Override // X.InterfaceC1652406Sh
    public final void LIZIZ() {
        int i;
        this.LIZ.LIZLLL.isSendToMultiUser = true;
        if (IMProxy.get().getShootPublishShare().sendWithNew()) {
            C0SXI c0sxi = this.LIZ;
            if (c0sxi.LJJI != 1 && !c0sxi.LIZJ()) {
                this.LIZ.LIZLLL.getEditContextModel().setVideoType(8);
            } else {
                EditContextModel editContextModel = this.LIZ.LIZLLL.getEditContextModel();
                if (this.LIZ.LJJI == 1) {
                    i = 7;
                } else {
                    i = 9;
                }
                editContextModel.setVideoType(i);
            }
            C727060SXd c727060SXd = this.LIZ.LJIILIIL;
            IImPublishShareService.IPublishShareCallBack iPublishShareCallBack = new IImPublishShareService.IPublishShareCallBack() { // from class: X.0SXQ
                @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService.IPublishShareCallBack
                public final void callBack(Object obj) {
                    C0SXJ c0sxj = this.LIZ;
                    Bundle bundle = (Bundle) obj;
                    if (bundle != null) {
                        VideoPublishEditModelExtKt.LJIILLIIL(bundle, c0sxj.LIZ.LIZLLL);
                        c0sxj.LIZ.LJIIIIZZ();
                    } else {
                        c0sxj.getClass();
                    }
                }
            };
            ((C0S6X) ServiceManager.get().getService(C0S6X.class)).LIZJ(c727060SXd.LIZIZ, VideoPublishEditModelExtKt.LJJJIL(c727060SXd.LIZ), c727060SXd.LIZ.conversationId, iPublishShareCallBack);
            return;
        }
        this.LIZ.LJIIIIZZ();
    }

    public C0SXJ(C0SXI c0sxi) {
        this.LIZ = c0sxi;
    }

    @Override // X.InterfaceC1652406Sh
    public final void LIZJ(int i) {
        C0SXI c0sxi = this.LIZ;
        c0sxi.LIZLLL.isSendToMultiUser = false;
        c0sxi.LJIIIIZZ();
    }
}
