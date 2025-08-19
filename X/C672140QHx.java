package X;

import Y.AConsumerS102S0100000_15;
import Y.AConsumerS180S0000000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BroadcastFullLink;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;

/* renamed from: X.0QHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672140QHx implements InterfaceC637840OtH {
    public final /* synthetic */ C672100QHt LIZ;

    @Override // X.InterfaceC637840OtH
    public final void LIZ() {
        if (!this.LIZ.f2015m) {
            ALogger.d("AudioWidget", "COMPOSER INIT : camera state is ready(EFFECT_INIT_SUCCESS).");
            this.LIZ.n = Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15(this, 40), new AConsumerS180S0000000_15(6));
        }
    }

    public C672140QHx(C672100QHt c672100QHt) {
        this.LIZ = c672100QHt;
    }

    @Override // X.InterfaceC637840OtH
    public final void onError(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraState onError status: ");
        sb.append(i);
        sb.append(", ret: ");
        sb.append(i2);
        sb.append(", msg: ");
        sb.append((String) null);
        ALogger.e("ttlive_link_video", StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        map.put("sdk_callback_name", "normal_push_stream_occur_error");
        BroadcastFullLink broadcastFullLink = BroadcastFullLink.INSTANCE;
        broadcastFullLink.sdkCallback(LiveTracingMonitor.EventModule.OPEN_LIVE, broadcastFullLink.asArgs(map, i));
    }
}
