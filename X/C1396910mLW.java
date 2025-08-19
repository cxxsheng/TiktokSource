package X;

import Y.AConsumerS116S0100000_29;
import Y.AObserverS259S0100000_29;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.view.ViewParent;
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
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mLW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396910mLW extends MomentSyncPresenter {
    public MomentRoundedConstraintLayout n;

    public C1396910mLW() {
        super(0);
    }

    public final void Z() {
        ViewParent parent;
        VerticalViewPager verticalViewPagerLJFF = this.d.mFeedContext.feedViewPagerContext().LJFF();
        MomentRoundedConstraintLayout momentRoundedConstraintLayout = this.n;
        View view = null;
        if (momentRoundedConstraintLayout != null) {
            parent = momentRoundedConstraintLayout.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view = (View) parent;
        }
        MomentResizeUtil.LJ(view, verticalViewPagerLJFF, this.a.LJI);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QLiveData<Integer> doAdaptation;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (doAdaptation = feedItemFragmentVM.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new AObserverS259S0100000_29(this, 41));
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Uri uriLIZIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        Z();
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null) {
            uriLIZIZ = C1402540mUb.LIZIZ(interfaceC1400690mRc);
        } else {
            uriLIZIZ = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(uriLIZIZ);
        lightenImageRequestBuilderLoad.with(getQContext().context());
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0mLX
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1396910mLW c1396910mLW = this.a;
                c1396910mLW.getClass();
                if (bitmap != null) {
                    try {
                        int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, bitmap.getWidth() / 2, 0);
                        MomentRoundedConstraintLayout momentRoundedConstraintLayout = c1396910mLW.n;
                        if (momentRoundedConstraintLayout != null) {
                            momentRoundedConstraintLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.it.q.au.mom30", "gcarbgcol", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    MomentUtilsInnerKt.LJIIJ(c1396910mLW.a.LJI, bitmap).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(c1396910mLW, 164), 37), new AConsumerS116S0100000_29((Function1) AFLambdaS383S0000000_25.get$arr$(279), 37));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        MomentRoundedConstraintLayout momentRoundedConstraintLayout;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View view = this.f;
        if (view != null) {
            momentRoundedConstraintLayout = (MomentRoundedConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rh1);
        } else {
            momentRoundedConstraintLayout = null;
        }
        this.n = momentRoundedConstraintLayout;
        float fLJ = MomentUtilsInnerKt.LJ();
        MomentRoundedConstraintLayout momentRoundedConstraintLayout2 = this.n;
        if (momentRoundedConstraintLayout2 != null) {
            momentRoundedConstraintLayout2.setRadius((int) fLJ);
        }
    }
}
