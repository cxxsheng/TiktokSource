package X;

import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.poi.model.PoiJoinActivityResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.15zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20745415zt extends C2244551CmQ<C411670FyM, InterfaceC20745515zu> {
    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        if (this.mView == 0 || this.mModel == 0) {
            return;
        }
        IMusicService iMusicService = (IMusicService) ServiceManagerExt.getOrNull(IMusicService.class);
        if (iMusicService != null) {
            iMusicService.LJFF();
        }
        ((InterfaceC20745515zu) this.mView).wR((PoiJoinActivityResponse) this.mModel.getData());
        if (this.mModel.getData() != null) {
            EventBusWrapper.post(new C1366060lXl(((PoiJoinActivityResponse) this.mModel.getData()).getCouponInfo()));
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        super.onFailed(exc);
        K k = this.mView;
        if (k == 0 || this.mModel == 0) {
            return;
        }
        ((InterfaceC20745515zu) k).h60(exc);
    }
}
