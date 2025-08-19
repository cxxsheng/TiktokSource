package X;

import com.bytedance.android.livesdkapi.livetrace.ILiveCloudGameTraceMonitor;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.live.Live;

/* renamed from: X.12Iw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19775912Iw implements InterfaceC19776012Ix {
    public final ILiveCloudGameTraceMonitor LIZ;

    public C19775912Iw() {
        ILiveCloudGameTraceMonitor cloudGameTraceMonitor;
        ILiveService service = Live.getService();
        if (service != null) {
            cloudGameTraceMonitor = service.getCloudGameTraceMonitor();
        } else {
            cloudGameTraceMonitor = null;
        }
        this.LIZ = cloudGameTraceMonitor;
    }
}
