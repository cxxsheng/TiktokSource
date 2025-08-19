package X;

import Y.ARunnableS351S0100000_15;
import Y.ARunnableS366S0100000_30;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BroadcastFullLink;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* renamed from: X.0QJY, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QJY implements InterfaceC637840OtH {
    public final /* synthetic */ C1439560nSJ LIZ;

    @Override // X.InterfaceC637840OtH
    public final void LIZ() {
        MainThreadPostUtils.LIZIZ(new ARunnableS351S0100000_15(this, 7));
        C1439560nSJ c1439560nSJ = this.LIZ;
        if (!c1439560nSJ.I) {
            c1439560nSJ.f3328J = 1;
        } else if (!c1439560nSJ.z) {
            ALogger.d(C1439560nSJ.R, "COMPOSER INIT : camera state is ready(EFFECT_INIT_SUCCESS).");
            c1439560nSJ.r.post(new ARunnableS366S0100000_30(c1439560nSJ, 6));
        }
    }

    public C0QJY(C1439560nSJ c1439560nSJ) {
        this.LIZ = c1439560nSJ;
    }

    @Override // X.InterfaceC637840OtH
    public final void onError(int i, int i2) {
        String str = C1439560nSJ.R;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraState onError status: ");
        sb.append(i);
        sb.append(", ret: ");
        sb.append(i2);
        sb.append(", msg: ");
        sb.append((String) null);
        ALogger.e(str, StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        map.put("sdk_callback_name", "normal_push_stream_occur_error");
        BroadcastFullLink broadcastFullLink = BroadcastFullLink.INSTANCE;
        broadcastFullLink.sdkCallback(LiveTracingMonitor.EventModule.OPEN_LIVE, broadcastFullLink.asArgs(map, i));
    }
}
