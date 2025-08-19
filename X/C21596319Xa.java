package X;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.ChapterCoCreatorCompatPadExp;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.VideoScaleType;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScaleServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Xa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21596319Xa extends C1EDE implements OnShowHeightChangeListener {
    public final VideoItemParams a;
    public final Activity b;
    public final VideoScalingParams c;
    public final C21588719Uc d;
    public final int e;
    public boolean f;
    public final FeedItemFragmentVM g;

    @Override // X.C1EDE
    public final void LIZLLL(View bottomSheet, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
    }

    @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
    public final void ps(float f, float f2, float f3) {
    }

    @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
    public final void XH(boolean z) {
        OnShowHeightChangeListener.DefaultImpls.onFullScreenChange(this, z);
    }

    @Override // X.C1EDE
    public final void LIZ(float f) {
        float f2 = this.e;
        onShowHeightChange(f * f2, f2);
    }

    @Override // X.C1EDE
    public final void LIZIZ(float f) {
        if (this.f) {
            return;
        }
        float f2 = this.e;
        onShowHeightChange((1 - f) * f2, f2);
    }

    public C21596319Xa(VideoItemParams videoItemParams) {
        double dLIZIZ;
        double d;
        Integer numValueOf;
        Resources resources;
        C1025120cfr c1025120cfr;
        this.a = videoItemParams;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        this.b = currentActivity;
        this.c = new VideoScalingParams(0.0f, 0.0f, 0, null, 96);
        this.d = new C21588719Uc(0.0f, 0.0f, PanelType.COCREATE);
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            this.g = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
        }
        int i = 0;
        if (currentActivity != null) {
            Resources resources2 = currentActivity.getResources();
            if (resources2 != null && (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, "config_showNavigationBar", "bool", "android"))) != null && numValueOf.intValue() > 0 && (resources = currentActivity.getResources()) != null && resources.getBoolean(numValueOf.intValue())) {
                dLIZIZ = DuxUnitExtensionKt.LIZIZ(currentActivity);
                d = 0.65d;
            } else {
                dLIZIZ = DuxUnitExtensionKt.LIZIZ(currentActivity);
                d = 0.6d;
            }
            i = (int) (dLIZIZ * d);
        }
        this.e = i;
        if (currentActivity != null) {
            DuxUnitExtensionKt.LIZIZ(currentActivity);
        }
    }

    @Override // X.C1EDE
    public final void LIZJ(View bottomSheet, float f) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        boolean z = true;
        if (f <= 0.0f) {
            float f2 = this.e;
            onShowHeightChange((1 + f) * f2, f2);
        }
        if (f != -1.0f) {
            z = false;
        }
        this.f = z;
    }

    @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
    public final void onShowHeightChange(float f, float f2) {
        MutableLiveData<VideoScalingParams> mutableLiveData;
        if (this.b == null) {
            return;
        }
        if (ChapterCoCreatorCompatPadExp.LIZ() && C2219761BnX.LIZ()) {
            return;
        }
        if (GeneralVideoScalingSettings.LIZ()) {
            C21588719Uc c21588719Uc = this.d;
            c21588719Uc.LIZ = f;
            c21588719Uc.LIZIZ = f2;
            c21588719Uc.LIZLLL = C14HE.LJIJ;
            c21588719Uc.LJ = false;
            VideoScaleType videoScaleType = VideoScaleType.BOTTOM;
            Intrinsics.checkNotNullParameter(videoScaleType, "<set-?>");
            c21588719Uc.LJIILLIIL = videoScaleType;
            VideoItemParams videoItemParams = this.a;
            if (videoItemParams != null) {
                VideoScaleServiceImpl.LIZ().startScaleVideo(videoItemParams, this.d);
                return;
            }
            return;
        }
        VideoScalingParams videoScalingParams = this.c;
        videoScalingParams.LIZ = f;
        videoScalingParams.LIZIZ = f2;
        videoScalingParams.LIZJ = C14HE.LJIJ;
        videoScalingParams.LJIILL = true;
        videoScalingParams.LJIIIIZZ = false;
        videoScalingParams.LJI = true;
        FeedItemFragmentVM feedItemFragmentVM = this.g;
        if (feedItemFragmentVM == null || (mutableLiveData = feedItemFragmentVM.d5) == null) {
            return;
        }
        mutableLiveData.setValue(videoScalingParams);
    }
}
