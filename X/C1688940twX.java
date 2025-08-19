package X;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.ml.video.panel.BottomEpisodePanelV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0twX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688940twX extends AbstractC1228950hyc implements OnShowHeightChangeListener {
    public final BottomEpisodePanelV2 a;
    public final Activity b;
    public final VideoScalingParams c;
    public final int d;
    public boolean e;
    public final FeedItemFragmentVM f;
    public ValueAnimator g;

    @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
    public final void ps(float f, float f2, float f3) {
    }

    @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
    public final void XH(boolean z) {
        OnShowHeightChangeListener.DefaultImpls.onFullScreenChange(this, z);
    }

    @Override // X.AbstractC1228950hyc
    public final void LIZ(View bottomSheet, float f) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        boolean z = true;
        if (f <= 0.0f) {
            float f2 = this.d;
            onShowHeightChange((1 + f) * f2, f2);
        }
        if (f != -1.0f) {
            z = false;
        }
        this.e = z;
    }

    @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
    public final void onShowHeightChange(float f, float f2) {
        MutableLiveData<VideoScalingParams> mutableLiveData;
        if (this.b == null) {
            return;
        }
        VideoScalingParams videoScalingParams = this.c;
        videoScalingParams.LIZ = f;
        videoScalingParams.LIZIZ = f2;
        videoScalingParams.LIZJ = C14HE.LJIJ;
        videoScalingParams.LJIIIIZZ = true;
        videoScalingParams.LJI = true;
        FeedItemFragmentVM feedItemFragmentVM = this.f;
        if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.d5) != null) {
            mutableLiveData.setValue(videoScalingParams);
        }
    }

    @Override // X.AbstractC1228950hyc
    public final void LIZIZ(View bottomSheet, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        if (i == 5) {
            Activity activity = this.b;
            if ((activity instanceof FragmentActivity) && !activity.isFinishing() && this.a != null) {
                FragmentManager supportFragmentManager = ((FragmentActivity) this.b).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                C850490XHw.LIZJ(supportFragmentManager, this.a);
            }
        }
    }

    public final void LIZJ(final Function1 function1, final boolean z) {
        QLiveData<Boolean> qLiveData;
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(260L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.07vq
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Function1<Boolean, Unit> function12;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                if (z) {
                    C1688940twX c1688940twX = this;
                    float f = c1688940twX.d;
                    c1688940twX.onShowHeightChange(fFloatValue * f, f);
                } else {
                    C1688940twX c1688940twX2 = this;
                    if (!c1688940twX2.e) {
                        float f2 = c1688940twX2.d;
                        c1688940twX2.onShowHeightChange((1 - fFloatValue) * f2, f2);
                    }
                }
                if (fFloatValue == 1.0f && (function12 = function1) != null) {
                    function12.invoke(Boolean.valueOf(z));
                }
            }
        });
        this.g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        FeedItemFragmentVM feedItemFragmentVM = this.f;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.G5) != null) {
            qLiveData.postValue(Boolean.valueOf(z));
        }
    }

    public C1688940twX(VideoItemParams videoItemParams, BottomEpisodePanelV2 bottomEpisodePanelV2) {
        int height;
        C1025120cfr c1025120cfr;
        this.a = bottomEpisodePanelV2;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        this.b = currentActivity;
        this.c = new VideoScalingParams(0.0f, 0.0f, 0, null, 96);
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            this.f = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
        }
        if (currentActivity == null) {
            height = 0;
        } else {
            height = (int) (C850490XHw.LJIIL(currentActivity).getHeight() * 0.7d);
        }
        this.d = height;
    }
}
