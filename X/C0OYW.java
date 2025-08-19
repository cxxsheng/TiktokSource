package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0OYW, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OYW {

    @Serialized("lw_reconnect_close_abr_drop_frame")
    public int lwReconnectCloseAbrDropFrame;

    @Serialized("lw_reconnect_enable_request_Iframe")
    public int lwReconnectEnableRequestIFrame;

    @Serialized("enable_lw_reconnect")
    public boolean enableLWReconnect = true;

    @Serialized("lw_reconnect_drop_frame_thresh")
    public int lwReconnectDropFrameThresh = 3000;

    @Serialized("lw_reconnect_enable_drop_frame")
    public int lwReconnectEnableDropFrame = 1;

    @Serialized("lw_reconnect_open_timeout")
    public int lwReconnectOpenTimeout = 3000;

    @Serialized("lightWeightReconnectMaxExecTime")
    public int lightWeightReconnectMaxExecTime = 3000;

    @Serialized("lightWeightReconnectRetryThreshold")
    public int lightWeightReconnectRetryThreshold = 100;

    @Serialized("lw_reconnect_request_Iframe_thresh")
    public int lwReconnectRequestIFrameThresh = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    public final boolean LIZ() {
        return this.enableLWReconnect;
    }

    public final int LIZIZ() {
        return this.lwReconnectCloseAbrDropFrame;
    }

    public final int LIZJ() {
        return this.lwReconnectDropFrameThresh;
    }

    public final int LIZLLL() {
        return this.lwReconnectEnableDropFrame;
    }

    public final int LJ() {
        return this.lwReconnectEnableRequestIFrame;
    }

    public final int LJFF() {
        return this.lwReconnectOpenTimeout;
    }

    public final int LJI() {
        return this.lwReconnectRequestIFrameThresh;
    }
}
