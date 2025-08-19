package X;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.room.navi.userinfo_p.presenter.UserInfoTabPresenter;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rwi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612170rwi implements InterfaceC1613660rz7 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final /* synthetic */ UserInfoTabPresenter LIZLLL;

    @Override // X.InterfaceC1613660rz7
    public final ViewGroup getContainer() {
        return this.LIZLLL.f6168m;
    }

    @Override // X.InterfaceC1613660rz7
    public final void LIZ() {
        UIUtils.setViewVisibility(this.LIZLLL.i, 8);
        UIUtils.setViewVisibility(this.LIZLLL.n, 8);
        UIUtils.setViewVisibility(this.LIZLLL.l, 8);
    }

    @Override // X.InterfaceC1613660rz7
    public final void onUnload() {
        UIUtils.setViewVisibility(this.LIZLLL.i, this.LIZ);
        UIUtils.setViewVisibility(this.LIZLLL.n, this.LIZIZ);
        UIUtils.setViewVisibility(this.LIZLLL.l, this.LIZJ);
    }

    @Override // X.InterfaceC1613660rz7
    public final void onShow() {
        IRoom iRoomLIZIZ = this.LIZLLL.LIZIZ();
        if (iRoomLIZIZ != null && iRoomLIZIZ.isVipRoom()) {
            UserInfoTabPresenter userInfoTabPresenter = this.LIZLLL;
            userInfoTabPresenter.getClass();
            MiddlewareLiveLogger.inst().sendLog("livesdk_livevip_exclusive_live_show", userInfoTabPresenter.u, IRoom.class);
        }
        this.LIZLLL.LJIIJJI();
        ViewGroup viewGroup = this.LIZLLL.f6168m;
        if (viewGroup != null) {
            InterfaceC1611510rve.LIZ.getClass();
            final UserInfoTabPresenter userInfoTabPresenter2 = this.LIZLLL;
            viewGroup.setTag(R.id._1en_res_0x7f0ab27b, new InterfaceC1611510rve() { // from class: X.0rwx
                @Override // X.InterfaceC1611510rve
                public final void onShow() {
                    String strLIZ;
                    IRoom iRoomLIZIZ2 = userInfoTabPresenter2.LIZIZ();
                    if (iRoomLIZIZ2 == null || (strLIZ = C266810AQy.LIZ(iRoomLIZIZ2)) == null) {
                        strLIZ = "";
                    }
                    UserInfoTabPresenter.LJIL(strLIZ);
                }
            });
        }
    }

    public C1612170rwi(UserInfoTabPresenter userInfoTabPresenter) {
        int visibility;
        int visibility2;
        this.LIZLLL = userInfoTabPresenter;
        View view = userInfoTabPresenter.i;
        if (view != null) {
            visibility = view.getVisibility();
        } else {
            visibility = 8;
        }
        this.LIZ = visibility;
        TextView textView = userInfoTabPresenter.n;
        if (textView != null) {
            visibility2 = textView.getVisibility();
        } else {
            visibility2 = 8;
        }
        this.LIZIZ = visibility2;
        TextView textView2 = userInfoTabPresenter.l;
        this.LIZJ = textView2 != null ? textView2.getVisibility() : 8;
    }

    @Override // X.InterfaceC1613660rz7
    public final void LIZIZ(Bitmap bitmap, ImageView certImg, IImageModel imageModel) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(certImg, "certImg");
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        if (bitmap.getHeight() != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(certImg, new FrameLayout.LayoutParams(C1621630sBy.LIZJ((int) ((bitmap.getWidth() * 10.0d) / bitmap.getHeight())), C1621630sBy.LIZJ(10)));
        }
    }
}
