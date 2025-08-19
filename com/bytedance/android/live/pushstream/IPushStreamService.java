package com.bytedance.android.live.pushstream;

import X.AbstractC659440Pn1;
import X.C630610Ohc;
import X.C631190OiY;
import X.C641020OyP;
import X.InterfaceC1448240ngJ;
import X.InterfaceC1450130njM;
import X.InterfaceC316240CLb;
import X.InterfaceC316340CLl;
import X.InterfaceC639050OvE;
import X.InterfaceC639450Ovs;
import android.content.Context;
import android.view.SurfaceView;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.Map;
import kotlin.Deprecated;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.pushstream.PushStreamService")
/* loaded from: classes8.dex */
public interface IPushStreamService extends IService {
    InterfaceC316240CLb createFriendRoomAudioFactory(Context context, int i, C631190OiY c631190OiY);

    InterfaceC316240CLb createGuestAudioFactory(Context context);

    Client createGuestClient(Context context, C641020OyP c641020OyP);

    InterfaceC639450Ovs createLiveStreamWithConfig(C630610Ohc c630610Ohc);

    InterfaceC316340CLl createStreamSignHelper(IRoom iRoom);

    AbstractC659440Pn1 getCameraCaptureInst(SurfaceView surfaceView, InterfaceC639450Ovs interfaceC639450Ovs);

    JSONObject getClientDebugInfo();

    Map<String, String> getFpsInfo();

    LiveCore.Builder getLiveCoreBuilder();

    JSONObject getLiveCoreDebugInfo();

    InterfaceC639050OvE getLiveStreamController(Context context);

    InterfaceC639450Ovs getPushLiveStream();

    InterfaceC639450Ovs getRecordLiveStream(Context context);

    double getRenderFps();

    InterfaceC1450130njM getStreamReporter(IRoom iRoom, InterfaceC1448240ngJ interfaceC1448240ngJ);

    AbstractC659440Pn1 getVoiceRoomCameraCaptureInst(SurfaceView surfaceView, InterfaceC639450Ovs interfaceC639450Ovs);

    @Deprecated(message = "主要用来在单独依赖推流的场景中进行so的加载，有依赖livebroadcast-impl时无需调用")
    void init();

    void releaseRecordLiveStream();
}
