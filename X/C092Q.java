package X;

import com.bytedance.ott.cast.entity.play.OnCastPlayResultInfo;
import com.bytedance.ott.cast.entity.play.PlayMediaInfo;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.092Q, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C092Q implements ICastSourceUIPlayerListener {
    public float a;

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onComplete() {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onLoading() {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPaused() {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlay() {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlayError(int i, int i2, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlayerDeviceChanged(ICastSourceUIDevice changedDevice) {
        Intrinsics.checkNotNullParameter(changedDevice, "changedDevice");
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onResolutionChanged(ResolutionInfo resolutionInfo) {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onStopPlay() {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlayCommandSuccess() {
        ICastSourceUIPlayerListener.DefaultImpls.onPlayCommandSuccess(this);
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

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPositionUpdate(long j, long j2) {
        if (CastSourceUIManager.INSTANCE.getCurrentCastingSceneId() == 101 && j > 0) {
            this.a = (j2 / j) * 100.0f;
        }
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onVideoSwitched(String str, String str2, boolean z, int i) {
        ICastSourceUIPlayerListener.DefaultImpls.onVideoSwitched(this, str, str2, z, i);
    }
}
