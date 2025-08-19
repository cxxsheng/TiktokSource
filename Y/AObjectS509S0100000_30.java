package Y;

import X.C1450390njm;
import X.C1451060nkr;
import X.C1451070nks;
import X.C1476950oQc;
import X.C1485350oeA;
import X.C1486070ofK;
import X.C1486420oft;
import X.C1621630sBy;
import X.InterfaceC1450130njM;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.accessibility.AccessibilityUploadManager;
import com.bytedance.android.live.broadcast.bgbroadcast.game.audioplayback.AudioPlayBackCaptureManager;
import com.bytedance.android.live.broadcast.bgbroadcast.game.volume.VolumeDetector;
import com.bytedance.android.live.revenuelink.connect.ConnectDataContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AObjectS509S0100000_30 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS509S0100000_30 aObjectS509S0100000_30) {
        ((C1450390njm) aObjectS509S0100000_30.l0).Ig();
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS509S0100000_30 aObjectS509S0100000_30) {
        ((C1476950oQc) aObjectS509S0100000_30.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS509S0100000_30 aObjectS509S0100000_30) {
        ((C1476950oQc) aObjectS509S0100000_30.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS509S0100000_30 aObjectS509S0100000_30) {
        ((Function0) aObjectS509S0100000_30.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS509S0100000_30 aObjectS509S0100000_30) {
        C1450390njm c1450390njm = (C1450390njm) aObjectS509S0100000_30.l0;
        c1450390njm.d = true;
        InterfaceC1450130njM interfaceC1450130njM = c1450390njm.f3343m;
        if (interfaceC1450130njM != null) {
            interfaceC1450130njM.onPause("anchor_pause");
            return null;
        }
        return null;
    }

    public static final Object invoke$6(AObjectS509S0100000_30 aObjectS509S0100000_30) {
        C1486070ofK c1486070ofK = (C1486070ofK) aObjectS509S0100000_30.l0;
        if (c1486070ofK.LIZIZ == null) {
            c1486070ofK.LIZIZ = new C1485350oeA(c1486070ofK.LIZ.user());
            return null;
        }
        return null;
    }

    public static final Object invoke$8(AObjectS509S0100000_30 aObjectS509S0100000_30) {
        DataCenter dataCenter = ((C1486420oft) aObjectS509S0100000_30.l0).dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return new ConnectDataContext(dataCenter);
    }

    public static final Object invoke$0(AObjectS509S0100000_30 aObjectS509S0100000_30) {
        C1451060nkr c1451060nkr = (C1451060nkr) aObjectS509S0100000_30.l0;
        c1451060nkr.getClass();
        Intent intent = new Intent(c1451060nkr.c, (Class<?>) ((IHostApp) ServiceManager.getService(IHostApp.class)).getHostActivity(6));
        intent.addFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(C1621630sBy.LJI(), intent);
        return null;
    }

    public static final Object invoke$1(AObjectS509S0100000_30 aObjectS509S0100000_30) {
        ((C1451060nkr) aObjectS509S0100000_30.l0).f3354t = Boolean.TRUE;
        C1451070nks.LIZ();
        AccessibilityUploadManager accessibilityUploadManager = AccessibilityUploadManager.LIZ;
        AccessibilityUploadManager.LIZ();
        VolumeDetector.LIZJ();
        AudioPlayBackCaptureManager.LIZLLL(((C1451060nkr) aObjectS509S0100000_30.l0).d);
        ((C1451060nkr) aObjectS509S0100000_30.l0).o.clear();
        ((C1451060nkr) aObjectS509S0100000_30.l0).o.add("6");
        ((C1451060nkr) aObjectS509S0100000_30.l0).o.add(GeckoXAdapter.DEFAULT_BUCKET_ID);
        ((C1451060nkr) aObjectS509S0100000_30.l0).p.clear();
        ((C1451060nkr) aObjectS509S0100000_30.l0).p.add("2");
        return null;
    }

    public AObjectS509S0100000_30(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AObjectS509S0100000_30(C1451060nkr c1451060nkr, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = c1451060nkr;
        } else {
            this.l0 = c1451060nkr;
        }
    }
}
