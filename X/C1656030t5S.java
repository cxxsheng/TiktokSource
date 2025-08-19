package X;

import Y.AObserverS263S0100000_33;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarOptExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0t5S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656030t5S extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public C1658410t9I f3558m;

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<String> qLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.k) != null) {
            qLiveData3.observe(fragment, new AObserverS263S0100000_33(this, 154));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.h) != null) {
            qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 155));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.j) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 156));
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        Fragment fragment;
        FragmentActivity activity;
        String aid;
        String aid2;
        C1658410t9I c1658410t9I;
        final Bitmap bitmap;
        final ImageView imageView;
        PinchDetailFeedParam pinchDetailFeedParam;
        View videoView;
        Bundle extras;
        Aweme awemeY91;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (activity = fragment.getActivity()) != null) {
            this.f3558m = (C1658410t9I) C1072620duT.LIZ(activity, this.h);
            if (FeedPinchService.INSTANCE.isUnderPinchDependentActivity(activity, this.h)) {
                Aweme aweme = this.j;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                C1658410t9I c1658410t9I2 = this.f3558m;
                if (c1658410t9I2 != null && (awemeY91 = c1658410t9I2.y91()) != null) {
                    aid2 = awemeY91.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid, aid2) && (c1658410t9I = this.f3558m) != null && (bitmap = c1658410t9I.W) != null && (!bitmap.isRecycled())) {
                    View view = getView();
                    if ((view instanceof ImageView) && (imageView = (ImageView) view) != null) {
                        Intent intent = getQContext().activity().getIntent();
                        if (intent != null && (extras = intent.getExtras()) != null) {
                            pinchDetailFeedParam = (PinchDetailFeedParam) extras.getParcelable("pinch_detail_param");
                        } else {
                            pinchDetailFeedParam = null;
                        }
                        if (ChapterSeekBarOptExperiment.LIZ() && (videoView = this.videoItemParams.getFeedPlayerAbility().getVideoView()) != null && pinchDetailFeedParam != null) {
                            pinchDetailFeedParam.f = videoView.getX();
                            pinchDetailFeedParam.g = videoView.getY();
                        }
                        C1656050t5U.LIZIZ(pinchDetailFeedParam, imageView, new Runnable() { // from class: X.0t5Q
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                imageView.setImageBitmap(bitmap);
                                View view2 = this.getView();
                                final C1656030t5S c1656030t5S = this;
                                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0t5R
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1658410t9I c1658410t9I3 = c1656030t5S.f3558m;
                                        if (c1658410t9I3 != null) {
                                            c1658410t9I3.l.setValue(Unit.INSTANCE);
                                        }
                                    }
                                });
                            }
                        });
                    }
                    C1658410t9I c1658410t9I3 = this.f3558m;
                    if (c1658410t9I3 != null) {
                        c1658410t9I3.W = null;
                    }
                }
            }
        }
    }
}
