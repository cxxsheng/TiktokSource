package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0OYZ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OYZ {

    @Serialized("enableWaitStrategyCallback")
    public boolean enableWaitStrategyCallback;

    @Serialized("preparedIp")
    public boolean preparedIp;

    @Serialized("strategyNodeOpt")
    public boolean strategyNodeOpt;

    @Serialized("rtmp")
    public int rtmp = UserPublishActiveness.INVALID_VALUE;

    @Serialized("rtmps")
    public int rtmps = UserPublishActiveness.INVALID_VALUE;

    @Serialized("rtmpq")
    public int rtmpq = UserPublishActiveness.INVALID_VALUE;

    @Serialized("waitStrategyCallbackMs")
    public int waitStrategyCallbackMs = 1000;

    public final boolean LIZ() {
        return this.enableWaitStrategyCallback;
    }

    public final boolean LIZIZ() {
        return this.preparedIp;
    }

    public final int LIZJ() {
        return this.rtmp;
    }

    public final int LIZLLL() {
        return this.rtmpq;
    }

    public final int LJ() {
        return this.rtmps;
    }

    public final boolean LJFF() {
        return this.strategyNodeOpt;
    }

    public final int LJI() {
        return this.waitStrategyCallbackMs;
    }
}
