package X;

import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener;
import com.bytedance.ott.cast.entity.play.OnCastPlayResultInfo;
import com.bytedance.ott.cast.entity.play.PlayMediaInfo;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener;
import com.ss.android.ugc.aweme.projectscreen_api.init.live.LiveCastBusinessConvertUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264921DeB implements ICastSourceUIPlayerListener {
    public ILiveCastSourceUIPlayerListener a;

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlayCommandSuccess() {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onComplete() {
        this.a.onComplete();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onLoading() {
        this.a.onLoading();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPaused() {
        this.a.onPaused();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlay() {
        this.a.onPlay();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onStopPlay() {
        this.a.onStopPlay();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onCastPlayResult(OnCastPlayResultInfo onCastPlayResultInfo) {
        ICastSourceUIPlayerListener.DefaultImpls.onCastPlayResult(this, onCastPlayResultInfo);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onDeviceParamsUpdate(String str) {
        ICastSourceUIPlayerListener.DefaultImpls.onDeviceParamsUpdate(this, str);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onReceiveMediaInfoChanged(PlayMediaInfo playMediaInfo) {
        ICastSourceUIPlayerListener.DefaultImpls.onReceiveMediaInfoChanged(this, playMediaInfo);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onSwitchDecodeTypeResult(int i) {
        ICastSourceUIPlayerListener.DefaultImpls.onSwitchDecodeTypeResult(this, i);
    }

    public C2264921DeB(ILiveCastSourceUIPlayerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onResolutionChanged(ResolutionInfo resolutionInfo) {
        this.a.onResolutionChanged(LiveCastBusinessConvertUtil.LIZ(resolutionInfo));
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlayerDeviceChanged(ICastSourceUIDevice changedDevice) {
        Intrinsics.checkNotNullParameter(changedDevice, "changedDevice");
        ILiveCastSourceUIDevice iLiveCastSourceUIDeviceLIZIZ = LiveCastBusinessConvertUtil.LIZIZ(changedDevice);
        if (iLiveCastSourceUIDeviceLIZIZ != null) {
            this.a.onPlayerDeviceChanged(iLiveCastSourceUIDeviceLIZIZ);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPositionUpdate(long j, long j2) {
        this.a.onPositionUpdate(j, j2);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlayError(int i, int i2, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.a.onPlayError(i, i2, errorMsg);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onVideoSwitched(String str, String str2, boolean z, int i) {
        ICastSourceUIPlayerListener.DefaultImpls.onVideoSwitched(this, str, str2, z, i);
    }
}
