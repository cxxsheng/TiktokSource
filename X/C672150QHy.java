package X;

import android.view.SurfaceView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BroadcastFullLink;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.ILiveStream;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QHy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672150QHy implements C0QJP, ILiveStream.ILiveStreamErrorListener {
    public final C0QK6 a;
    public InterfaceC639450Ovs b;

    @Override // X.C0QJP
    public final void onDestroy() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.setErrorListener(null);
        }
    }

    @Override // X.C0QJP
    public final void LJJLIIIJJIZ(C0PH9 roomDelegate) {
        Intrinsics.checkNotNullParameter(roomDelegate, "roomDelegate");
    }

    public C672150QHy(C0QK6 broadcastStreamScene) {
        Intrinsics.checkNotNullParameter(broadcastStreamScene, "broadcastStreamScene");
        this.a = broadcastStreamScene;
    }

    @Override // X.C0QJP
    public final void LIZIZ(SurfaceView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.c();
        }
    }

    @Override // X.C0QJP
    public final void LIZ(InterfaceC639050OvE controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        InterfaceC639450Ovs liveStream = controller.getLiveStream();
        if (liveStream == null) {
            return;
        }
        this.b = liveStream;
        liveStream.c();
        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.setErrorListener(this);
        }
        Function0<Unit> function0 = this.a.l;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamErrorListener
    public final void onError(int i, int i2, Exception exc) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraState onError status: ");
        sb.append(i);
        sb.append(", ret: ");
        sb.append(i2);
        sb.append(", msg: ");
        ALogger.e("LiveStreamInitManager", StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        map.put("sdk_callback_name", "normal_push_stream_occur_error");
        BroadcastFullLink broadcastFullLink = BroadcastFullLink.INSTANCE;
        broadcastFullLink.sdkCallback(LiveTracingMonitor.EventModule.OPEN_LIVE, broadcastFullLink.asArgs(map, i));
    }
}
