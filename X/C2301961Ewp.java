package X;

import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ewp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301961Ewp implements IPoiService.CameraScreenShotListener {
    public final String LIZ;
    public final Function0<String> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    @Override // com.ss.android.ugc.aweme.port.in.IPoiService.CameraScreenShotListener
    public final void onScreenShotMob() {
        CreativeMonitorExperiment.LJII("screenshot_click_video", new ALambdaS934S0100000_50(this, 179));
    }

    public C2301961Ewp(String enterFrom, String shootWay, String creationId, Function0 propId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(propId, "propId");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = enterFrom;
        this.LIZIZ = propId;
        this.LIZJ = shootWay;
        this.LIZLLL = creationId;
    }
}
