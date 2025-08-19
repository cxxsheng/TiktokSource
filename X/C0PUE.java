package X;

import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RealTimeChorusMidiWidget;

/* renamed from: X.0PUE, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PUE implements C0PYX {
    public final /* synthetic */ RealTimeChorusMainViewWidget LIZ;

    public C0PUE(RealTimeChorusMainViewWidget realTimeChorusMainViewWidget) {
        this.LIZ = realTimeChorusMainViewWidget;
    }

    @Override // X.C0PYX
    public final void LIZ(long j) {
        RealTimeChorusMidiWidget realTimeChorusMidiWidget = this.LIZ.K;
        if (realTimeChorusMidiWidget != null) {
            realTimeChorusMidiWidget.Jg(Long.valueOf(j));
        }
        this.LIZ.o3 = j;
    }
}
