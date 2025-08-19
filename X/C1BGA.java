package X;

import Y.AObserverS273S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1BGA, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BGA implements QIPresenter {
    public boolean a;
    public View b;
    public final C1BGB c = new Runnable() { // from class: X.1BGB
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZ();
        }
    };

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.a;
    }

    public final void LIZ() {
        ViewGroup viewGroup;
        View view = this.b;
        if (view != null && view.getVisibility() == 0) {
            View view2 = this.b;
            if ((view2 instanceof FrameLayout) && (viewGroup = (ViewGroup) view2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            View view3 = this.b;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        ViewGroup viewGroup;
        View view = this.b;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.c);
        }
        View view2 = this.b;
        if ((view2 instanceof FrameLayout) && (viewGroup = (ViewGroup) view2) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        View view3 = this.b;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        this.a = false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, final View view, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        Activity activity;
        Intent intent;
        final String stringExtra;
        final UrlModel urlModel;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            FeedParam feedParamLJJ = videoItemParams.LJJ();
            if ((feedParamLJJ instanceof RecordInspireDetailFeedParam) && feedParamLJJ != null) {
                Context context = view.getContext();
                if (!(context instanceof Activity) || (activity = (Activity) context) == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("cover_aid")) == null) {
                    return;
                }
                if (Intrinsics.areEqual(videoItemParams.getAweme().getAid(), stringExtra) && intent.getBooleanExtra("cover_scale_in_vh_transition", false)) {
                    this.b = view;
                    Object object = feedParamLJJ.getObject();
                    if (object == null) {
                        object = intent.getSerializableExtra("cover_model_url");
                    }
                    if (object instanceof UrlModel) {
                        urlModel = (UrlModel) object;
                    } else {
                        urlModel = null;
                    }
                    C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
                    if (c1025120cfr != null && c1025120cfr.getFragmentManager() != null) {
                        Intrinsics.checkNotNull(c1025120cfr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
                        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ((QViewModel) new ViewModelProvider(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class));
                        if (feedItemFragmentVM != null) {
                            feedItemFragmentVM.k.observe(c1025120cfr, new AObserverS273S0100000_46(this, 26));
                            feedItemFragmentVM.getHideCover().observe(c1025120cfr, new AObserverS273S0100000_46(this, 27));
                        }
                        IFeedSlidesPhotosVM feedSlidesPhotosVM = PhotosService.LIZIZ.getFeedSlidesPhotosVM(c1025120cfr);
                        if (feedSlidesPhotosVM != null) {
                            feedSlidesPhotosVM.Wh0().LIZ(c1025120cfr, new C03J7(new ALambdaS930S0100000_46(this, 515)), true, AFLambdaS377S0000000_19.get$arr$(33));
                        }
                    }
                    final CoverImageView coverImageView = new CoverImageView(view.getContext());
                    ((ViewGroup) view).addView(coverImageView, 0, new FrameLayout.LayoutParams(-1, -1, 17));
                    view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0GtE
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            Float fValueOf;
                            Integer width;
                            Integer height;
                            int iIntValue;
                            Integer height2;
                            Integer width2;
                            C1BGA c1bga = this.a;
                            int i9 = i3 - i;
                            int i10 = i4 - i2;
                            CoverImageView coverImageView2 = coverImageView;
                            String str = stringExtra;
                            UrlModel urlModel2 = urlModel;
                            c1bga.getClass();
                            Float fValueOf2 = null;
                            if (i9 > 0 && i10 > 0) {
                                fValueOf = Float.valueOf(i9 / i10);
                            } else {
                                fValueOf = null;
                            }
                            Bitmap detailCoverByAid = C2268221DjV.LIZ().LJJJJLI().getDetailCoverByAid(str);
                            int iIntValue2 = 0;
                            if (detailCoverByAid != null && !detailCoverByAid.isRecycled() && detailCoverByAid.getWidth() > 0 && detailCoverByAid.getHeight() > 0) {
                                fValueOf2 = Float.valueOf(detailCoverByAid.getWidth() / detailCoverByAid.getHeight());
                            } else if (urlModel2 != null && (width = urlModel2.getWidth()) != null && width.intValue() > 0 && urlModel2 != null && (height = urlModel2.getHeight()) != null && height.intValue() > 0) {
                                if (urlModel2 != null && (width2 = urlModel2.getWidth()) != null) {
                                    iIntValue = width2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                float f = iIntValue;
                                if (urlModel2 != null && (height2 = urlModel2.getHeight()) != null) {
                                    iIntValue2 = height2.intValue();
                                }
                                fValueOf2 = Float.valueOf(f / iIntValue2);
                            }
                            if (fValueOf != null && fValueOf2 != null && fValueOf2.floatValue() > fValueOf.floatValue() && fValueOf2.floatValue() <= 0.5625f) {
                                coverImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                coverImageView2.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                            } else {
                                coverImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                coverImageView2.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                            }
                            view.removeOnLayoutChangeListener(this);
                        }
                    });
                    view.setVisibility(0);
                    TimonTransmit.android_view_View_postDelayed(view, this.c, 2000L);
                    Bitmap detailCoverByAid = C2268221DjV.LIZ().LJJJJLI().getDetailCoverByAid(stringExtra);
                    if (detailCoverByAid != null && !detailCoverByAid.isRecycled() && detailCoverByAid.getWidth() > 0 && detailCoverByAid.getHeight() > 0) {
                        coverImageView.setImageBitmap(detailCoverByAid);
                    } else {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                        lightenImageRequestBuilderLoad.callerId("RecordInspireFakeCover");
                        lightenImageRequestBuilderLoad.into(coverImageView);
                        lightenImageRequestBuilderLoad.LJII = true;
                        lightenImageRequestBuilderLoad.LIZJ();
                        lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
                        lightenImageRequestBuilderLoad.display();
                    }
                    this.a = true;
                    return;
                }
                view.setVisibility(8);
            }
        }
    }
}
