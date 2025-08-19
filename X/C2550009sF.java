package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.sensor_data.model.ScreenShotCheatDetectRequest;
import com.bytedance.android.live.broadcast.bgbroadcast.game.sensor_data.model.ScreenShotCheatDetectRequest__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09sF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2550009sF {
    public static ScreenShotCheatDetectRequest LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ScreenShotCheatDetectRequest screenShotCheatDetectRequest = new ScreenShotCheatDetectRequest();
        ScreenShotCheatDetectRequest__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ScreenShotCheatDetectRequest__ProtoDecoder.meta_data;
        if (dataNode.contains(interfaceC21252217zR)) {
            screenShotCheatDetectRequest.data = (String) dataNode.get(interfaceC21252217zR);
        }
        return screenShotCheatDetectRequest;
    }
}
