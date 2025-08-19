package X;

import android.content.Context;
import android.content.IntentFilter;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.phoneinfo.network.EPNetWorkType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.phoneinfo.network.NetworkChangeObserver;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I84, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I84 extends AbstractC843410Ww4 implements C0I83, InterfaceC2362161HRz {

    /* renamed from: m, reason: collision with root package name */
    public NetworkChangeObserver f1601m;
    public C437860GzV n;

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C842180Wu5.LJIILL(this, this);
        v0();
    }

    public final void v0() {
        NetworkChangeObserver networkChangeObserver = this.f1601m;
        if (networkChangeObserver != null) {
            networkChangeObserver.c.remove(this);
        }
        NetworkChangeObserver networkChangeObserver2 = this.f1601m;
        if (networkChangeObserver2 != null) {
            networkChangeObserver2.c.clear();
            FragmentActivity fragmentActivity = networkChangeObserver2.a;
            C0I81 c0i81 = networkChangeObserver2.b;
            if (c0i81 != null) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(fragmentActivity, c0i81);
                networkChangeObserver2.b = null;
            }
        }
        this.f1601m = null;
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        C842180Wu5.LJIILJJIL(this, this);
    }

    @Override // X.C0I83
    public final void H(EPNetWorkType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        w0(type);
    }

    public final void w0(EPNetWorkType ePNetWorkType) {
        Pair pair;
        if (ePNetWorkType == EPNetWorkType.NETWORK_WIFI) {
            pair = TuplesKt.to(Integer.valueOf(R.drawable.__res_0x7f081045), "WIFI");
        } else {
            pair = TuplesKt.to(Integer.valueOf(R.drawable.__res_0x7f08101a), "流量");
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        String str = (String) pair.getSecond();
        Query queryFind = getQuery().find(R.id.dt_);
        queryFind.image(iIntValue);
        queryFind.view().setContentDescription(str);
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
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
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
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        return false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        EPNetWorkType ePNetWorkType;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (z) {
            Context context = getQContext().context();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                this.f1601m = new NetworkChangeObserver(fragmentActivity);
            }
            NetworkChangeObserver networkChangeObserver = this.f1601m;
            if (networkChangeObserver != null) {
                networkChangeObserver.c.add(this);
            }
            C437860GzV c437860GzV = new C437860GzV(getQContext().context());
            this.n = c437860GzV;
            c437860GzV.LIZIZ = new ALambdaS894S0100000_10(this, 14);
            C437860GzV c437860GzV2 = this.n;
            if (c437860GzV2 != null) {
                c437860GzV2.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(c437860GzV2.LIZ, c437860GzV2.LIZJ, new IntentFilter("android.intent.action.BATTERY_CHANGED")));
            }
            Context context2 = getQContext().context();
            Intrinsics.checkNotNullParameter(context2, "context");
            if (C0I82.LIZIZ(context2)) {
                ePNetWorkType = EPNetWorkType.NETWORK_WIFI;
            } else if (!C0I82.LIZ(context2)) {
                ePNetWorkType = EPNetWorkType.NETWORK_NO;
            } else {
                ePNetWorkType = EPNetWorkType.NETWORK_MOBILE;
            }
            w0(ePNetWorkType);
            return;
        }
        C437860GzV c437860GzV3 = this.n;
        if (c437860GzV3 != null) {
            c437860GzV3.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c437860GzV3.LIZ, c437860GzV3.LIZJ);
        }
        this.n = null;
        v0();
    }
}
