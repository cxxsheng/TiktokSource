package X;

import Y.AObjectS166S0100000_29;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445170nbM implements InterfaceC1445020nb7 {
    public final StartLiveScene a;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public C1445170nbM(StartLiveScene startLiveScene) {
        Intrinsics.checkNotNullParameter(startLiveScene, "startLiveScene");
        this.a = startLiveScene;
        startLiveScene.e.LIZIZ().al1().setValue(0);
        startLiveScene.e.LIZIZ().al1().observe(startLiveScene.c, new AObjectS166S0100000_29(this, 19));
        ((LiveData) startLiveScene.e.LIZIZ().f.getValue()).observe(startLiveScene.c, new AObjectS166S0100000_29(this, 20));
    }

    public final void LIZ(int i, Map<String, String> map) {
        InterfaceC1438010nPo interfaceC1438010nPoLJIILJJIL;
        ILiveCoreExtraCameraListener.ExtraCameraListener extraCameraListener;
        if (i == 5) {
            InterfaceC1445130nbI interfaceC1445130nbI = this.a.f5631m;
            if (interfaceC1445130nbI != null) {
                interfaceC1445130nbI.Q1();
                return;
            }
            return;
        }
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (NewStartLiveFragmentConfig.LIZ(null) && i == 0) {
            return;
        }
        InterfaceC1447900nfl interfaceC1447900nfl = this.a.e.d;
        if (interfaceC1447900nfl != null && (interfaceC1438010nPoLJIILJJIL = interfaceC1447900nfl.LJIILJJIL()) != null) {
            C1445180nbN c1445180nbN = (C1445180nbN) interfaceC1438010nPoLJIILJJIL;
            C2352281Gvn c2352281Gvn = c1445180nbN.LIZ;
            if (c2352281Gvn.b != null && (extraCameraListener = c2352281Gvn.f4935m) != null) {
                extraCameraListener.onStop("onCloseButtonClick", true);
                c1445180nbN.LIZ.b.closeRecording();
            }
        }
        if (i == 6) {
            InterfaceC1445130nbI interfaceC1445130nbI2 = this.a.f5631m;
            if (interfaceC1445130nbI2 != null) {
                interfaceC1445130nbI2.MI(map);
                return;
            }
            return;
        }
        InterfaceC1445130nbI interfaceC1445130nbI3 = this.a.f5631m;
        if (interfaceC1445130nbI3 == null) {
            return;
        }
        interfaceC1445130nbI3.onCloseButtonClick();
    }
}
