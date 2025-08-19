package X;

import Y.AObserverS259S0100000_29;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.feed.utils.MomentResizeUtil;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedConstraintLayout;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mLT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396880mLT extends MomentSyncPresenter {
    public MomentRoundedConstraintLayout n;

    public C1396880mLT() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        MomentRoundedConstraintLayout momentRoundedConstraintLayout = (MomentRoundedConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rh1);
        if (momentRoundedConstraintLayout != null) {
            momentRoundedConstraintLayout.setRadius((int) MomentUtilsInnerKt.LJII());
        } else {
            momentRoundedConstraintLayout = null;
        }
        this.n = momentRoundedConstraintLayout;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QLiveData<Integer> doAdaptation;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (doAdaptation = feedItemFragmentVM.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new AObserverS259S0100000_29(this, 126));
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Uri uriLIZIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        MomentResizeUtil.LJFF(this.n, videoItemParams.mFeedContext.feedViewPagerContext().LJFF(), this.a.LJI);
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null) {
            uriLIZIZ = C1402540mUb.LIZIZ(interfaceC1400690mRc);
        } else {
            uriLIZIZ = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(uriLIZIZ);
        lightenImageRequestBuilderLoad.with(getQContext().context());
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0mLR
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1396880mLT c1396880mLT = this.a;
                c1396880mLT.getClass();
                if (bitmap != null) {
                    try {
                        int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, bitmap.getWidth() / 2, 0);
                        C1401650mTA c1401650mTA = c1396880mLT.a.LIZIZ;
                        if (c1401650mTA != null) {
                            c1401650mTA.Zk1(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.sto19.it.q.au.sto37", "gcarbgcol", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        });
    }
}
