package X;

import android.net.Uri;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.feed.utils.MomentResizeUtil;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedImageView;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.MomentBaseCoverPresenter$loadCover$1$1;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.MomentBaseCoverPresenter$loadCover$1$2;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mRI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1400490mRI extends MomentSyncPresenter {
    public MomentRoundedImageView n;

    public abstract void a0(int i);

    public abstract void b0(Throwable th);

    public AbstractC1400490mRI() {
        super(0);
    }

    public float Z() {
        return MomentUtilsInnerKt.LJ();
    }

    public void c0() {
        ViewParent parent;
        VerticalViewPager verticalViewPagerLJFF = this.d.mFeedContext.feedViewPagerContext().LJFF();
        View view = this.f;
        View view2 = null;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        MomentResizeUtil.LJ(view2, verticalViewPagerLJFF, this.a.LJI);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (MomentRoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dx__res_0x7f0a1da6);
        float fZ = Z();
        MomentRoundedImageView momentRoundedImageView = this.n;
        if (momentRoundedImageView != null) {
            momentRoundedImageView.setRadius(fZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void bind(VideoItemParams videoItemParams) {
        int iLJIJ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        Integer numValueOf = Integer.valueOf(videoItemParams.LJIJ());
        if (numValueOf != null && numValueOf.intValue() == 0) {
            C1403690mWS.LJII = interfaceC1400690mRc;
        }
        MomentRoundedImageView momentRoundedImageView = this.n;
        if (momentRoundedImageView != null) {
            momentRoundedImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        MomentRoundedImageView momentRoundedImageView2 = this.n;
        if (momentRoundedImageView2 != null) {
            momentRoundedImageView2.setVisibility(0);
        }
        InterfaceC1400690mRc interfaceC1400690mRc2 = this.a.LJI;
        if (interfaceC1400690mRc2 != null) {
            if (!(interfaceC1400690mRc2 instanceof InterfaceC1400710mRe)) {
                interfaceC1400690mRc2 = null;
            }
            InterfaceC1400710mRe interfaceC1400710mRe = (InterfaceC1400710mRe) interfaceC1400690mRc2;
            if (interfaceC1400710mRe != null) {
                Uri uriLJIJI = interfaceC1400710mRe.LJIJI(IMomentPost.SCENE.HIGH_RES);
                if (uriLJIJI == null) {
                    uriLJIJI = Uri.EMPTY;
                }
                Uri uriLJIJI2 = interfaceC1400710mRe.LJIJI(IMomentPost.SCENE.LOW_RES);
                if (uriLJIJI2 == null) {
                    uriLJIJI2 = Uri.EMPTY;
                }
                MomentRoundedImageView momentRoundedImageView3 = this.n;
                VideoItemParams videoItemParams2 = this.h;
                if (videoItemParams2 != null) {
                    iLJIJ = videoItemParams2.LJIJ();
                } else {
                    iLJIJ = -1;
                }
                C1400980mS5.LIZJ(momentRoundedImageView3, uriLJIJI2, uriLJIJI, iLJIJ, false, "_moment_feed", this.j, "", new MomentBaseCoverPresenter$loadCover$1$1(this), new MomentBaseCoverPresenter$loadCover$1$2(this), null, null, new ALambdaS860S0100000_29(this, 178));
            }
        }
        c0();
    }
}
