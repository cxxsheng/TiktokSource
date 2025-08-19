package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* renamed from: X.0Oxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640570Oxg {

    @Serialized("enable_push_stream_switch_after_server_mix_stream")
    public boolean enablePushStreamSwitchAfterServerMixStream;

    @Serialized("interactClientMixUseingOriginalFrame")
    public int interactClientMixUseingOriginalFrame;

    @Serialized("interactUsingRtcClientMix")
    public boolean interactUsingRtcClientMix;

    @Serialized("mixOnClient")
    public JSONObject mixOnClient;

    @Serialized("interactServerMixUsingBFrame")
    public int interactServerMixUsingBFrame = 1;

    @Serialized("interactMixSyncClientAudioLengthMs")
    public int interactMixSyncClientAudioLengthMs = 10;

    @Serialized("interactMixSyncQueueLengthMs")
    public int interactMixSyncQueueLengthMs = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    @Serialized("enableSingleChorusFixedAVSync")
    public boolean enableSingleChorusFixedAVSync = true;

    @Serialized("singleChorusRenderSinkMaxSize")
    public int singleChorusRenderSinkMaxSize = 2;

    @Serialized("singleChorusAuxMaxDelay")
    public int singleChorusAuxMaxDelay = CameraPositionSearchWaitTime.DEFAULT;
}
