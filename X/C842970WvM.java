package X;

import Y.ACListenerS57S0100000_20;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.PlayerLayerVisibilityDispatcherVM;
import com.bytedance.ies.ugc.aweme.classroom.course.video.speed.PlaySpeedMode;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0WvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842970WvM extends AbstractC843410Ww4 implements InterfaceC2362161HRz {

    /* renamed from: m, reason: collision with root package name */
    public PlaySpeedMode f2408m = PlaySpeedMode.ONE;
    public final ViewModelLazy n = new ViewModelLazy(Reflection.getOrCreateKotlinClass(PlayerLayerVisibilityDispatcherVM.class), new ALambdaS851S0100000_20((QPresenter) this, 202), AFLambdaS318S0000000_20.get$arr$(85), 0);

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ != null) {
            interfaceC843780WwfLIZIZ.LIZ(this);
        }
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        float currentSpeed;
        InterfaceC842820Wv7 videoStateInquirer;
        Query queryFind = getQuery().find(R.id.bp_);
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ != null && (videoStateInquirer = interfaceC843780WwfLIZIZ.getVideoStateInquirer()) != null) {
            currentSpeed = videoStateInquirer.getCurrentSpeed();
        } else {
            currentSpeed = 1.0f;
        }
        PlaySpeedMode.Companion.getClass();
        this.f2408m = C842980WvN.LIZJ(currentSpeed);
        queryFind.image(C842980WvN.LIZIZ(getQContext().context(), this.f2408m));
        queryFind.clickListener(new ACListenerS57S0100000_20(this, 44));
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ2 = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ2 != null) {
            interfaceC843780WwfLIZIZ2.LJIILIIL(this);
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRenderStart(InterfaceC842820Wv7 interfaceC842820Wv7, String str, FirstFrameEvent firstFrameEvent) {
        C844740WyD.LIZIZ(interfaceC842820Wv7, firstFrameEvent);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
        String strLJ;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        PlaySpeedMode.Companion.getClass();
        PlaySpeedMode playSpeedModeLIZJ = C842980WvN.LIZJ(f2);
        if (playSpeedModeLIZJ.getSpeedValue() != this.f2408m.getSpeedValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.bp_);
            this.f2408m = playSpeedModeLIZJ;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DuxImageView) {
                ((AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setImageDrawable(C842980WvN.LIZIZ(getQContext().context(), playSpeedModeLIZJ));
                return;
            }
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DuxTextView)) {
                return;
            }
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            float speedValue = playSpeedModeLIZJ.getSpeedValue();
            if (C842980WvN.LIZ(speedValue, 0.75f)) {
                strLJ = C842950WvK.LJ(R.string.__res_0x7f11146c);
            } else if (C842980WvN.LIZ(speedValue, 1.0f)) {
                strLJ = C842950WvK.LJ(R.string.__res_0x7f111468);
            } else if (C842980WvN.LIZ(speedValue, 1.25f)) {
                strLJ = C842950WvK.LJ(R.string.__res_0x7f111467);
            } else if (C842980WvN.LIZ(speedValue, 1.5f)) {
                strLJ = C842950WvK.LJ(R.string.__res_0x7f111465);
            } else if (C842980WvN.LIZ(speedValue, 2.0f)) {
                strLJ = C842950WvK.LJ(R.string.__res_0x7f11146a);
            } else {
                strLJ = C842950WvK.LJ(R.string.__res_0x7f111468);
            }
            textView.setText(strLJ);
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        return false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }
}
