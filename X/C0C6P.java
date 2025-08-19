package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.HashMap;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0C6P, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C6P {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(LiveMode liveMode) {
        IRoom value;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value2;
        LiveCore.Builder builder;
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        ReadOnlyProperty readOnlyProperty = C0Q6W.s0;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[302])).booleanValue() && liveMode == LiveMode.VIDEO) {
            int videoHeight = 0;
            if ((value != null && (sceneTypeInfo = value.getSceneTypeInfo()) != null && sceneTypeInfo.isLandscapeVerticalRoom() == 1) || (liveStream = C309360Bxj.LJIIJ().getLiveStream()) == null || (value2 = liveStream.getValue()) == null) {
                return;
            }
            LiveCore liveCore = value2.getLiveCore();
            if (liveCore != null && (builder = liveCore.getBuilder()) != null) {
                videoHeight = builder.getVideoHeight();
            }
            int iLIZLLL = C918490Zts.LIZLLL((String) ((HashMap) C0Q6W.t0.getValue(null, kPropertyArr[303])).get(String.valueOf(videoHeight)));
            if (iLIZLLL <= 0 || videoHeight <= 0) {
                return;
            }
            value2.LLFF(iLIZLLL, videoHeight);
        }
    }
}
