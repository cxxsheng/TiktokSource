package X;

import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jsl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302200jsl implements InterfaceC1302190jsk {
    public final /* synthetic */ InitScene LIZ;
    public final /* synthetic */ InterfaceC1302190jsk LIZIZ;

    @Override // X.InterfaceC1302190jsk
    public final void onSuccess() {
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrtcSdkProxy # initXRtcIfNeed_3, call init onSuccess, scene=");
        sb.append(this.LIZ);
        sb.append(" success");
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        InterfaceC1302190jsk interfaceC1302190jsk = this.LIZIZ;
        if (interfaceC1302190jsk != null) {
            interfaceC1302190jsk.onSuccess();
        }
    }

    @Override // X.InterfaceC1302190jsk
    public final void onFailed(int i) {
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrtcSdkProxy # initXRtcIfNeed_4, call init onFailed, scene=");
        sb.append(this.LIZ);
        sb.append(" failed, errorCode=");
        sb.append(i);
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        InterfaceC1302190jsk interfaceC1302190jsk = this.LIZIZ;
        if (interfaceC1302190jsk != null) {
            interfaceC1302190jsk.onFailed(0);
        }
    }

    public C1302200jsl(InitScene initScene, InterfaceC1302190jsk interfaceC1302190jsk) {
        this.LIZ = initScene;
        this.LIZIZ = interfaceC1302190jsk;
    }
}
