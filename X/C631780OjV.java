package X;

import android.os.Bundle;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.ai.api.anchor.IVideoCallback;
import com.bytedance.android.live.broadcast.stream.CaptureImageUploadController;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.filter.VideoCatcher;
import io.reactivex.Observable;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631780OjV extends CaptureImageUploadController {
    public long LJIIJJI;
    public final int LJIIL = (int) (this.LJIIJ * 1000);
    public final C631790OjW LJIILIIL = C631800OjX.LIZ.getValue();

    @Override // com.bytedance.android.live.broadcast.stream.CaptureImageUploadController
    public final Bundle LIZIZ() {
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 1);
        bundle.putBoolean("outputPixelBufferOrigin", true);
        bundle.putBoolean("outputPixelBufferWithEffect", true);
        bundle.putInt("frameCount", 1);
        bundle.putBoolean("keepVideoCatcherAlive", true);
        return bundle;
    }

    @Override // com.bytedance.android.live.broadcast.stream.CaptureImageUploadController
    public final Observable<Long> LIZJ() {
        int iLIZ = this.LJIILIIL.LIZ();
        if (this.LJIIL % iLIZ != 0) {
            ALogger.w("CaptureImageUploadController2", "invalid capture interval time, may affect 2 seconds audit task");
        }
        Observable<Long> observableLIZLLL = C1631590sS2.LIZLLL(iLIZ, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableLIZLLL, "interval(...)");
        return observableLIZLLL;
    }

    @Override // com.bytedance.android.live.broadcast.stream.CaptureImageUploadController
    public final boolean LIZ() {
        InterfaceC912590ZkM featureManager;
        if (!this.LJIILIIL.LIZLLL()) {
            return true;
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            featureManager = iFeatureService.getFeatureManager();
            if (featureManager != null && ((Number) featureManager.getFeature("show_flash_shop_type", -1)).intValue() == 1) {
                return false;
            }
        } else {
            featureManager = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = 0;
        if (featureManager != null) {
            jLongValue = ((Number) featureManager.getFeature("cmd_screenshot_live_room_time", 0L)).longValue();
        }
        if (jCurrentTimeMillis - jLongValue > this.LJIILIIL.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.stream.CaptureImageUploadController
    public final void LIZLLL(boolean z, VideoCatcher catcher, long j) {
        IVideoCallback iVideoCallbackVideoCallback;
        Intrinsics.checkNotNullParameter(catcher, "catcher");
        if (this.LJIIIZ > 1 && j - this.LJIIJJI >= this.LJIIL) {
            this.LJIIJJI = j;
            super.LIZLLL(z, catcher, j);
        }
        if (z) {
            try {
                ByteBuffer pixelBuffer = catcher.getPixelBuffer();
                IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                if (iAiService != null && (iVideoCallbackVideoCallback = iAiService.videoCallback()) != null) {
                    iVideoCallbackVideoCallback.onVideoFrameReceived(pixelBuffer, catcher.getWidth(), catcher.getHeight(), j);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.str7.cap9", "stcon2det1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("CaptureImageUploadController2", e);
            }
        }
    }
}
