package Y;

import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class AObjectS155S0300000_28 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS155S0300000_28 aObjectS155S0300000_28) {
        HpSpecactDecoupleHelper hpSpecactDecoupleHelper = (HpSpecactDecoupleHelper) aObjectS155S0300000_28.l0;
        AbsFragment absFragment = (AbsFragment) aObjectS155S0300000_28.l1;
        FrameLayout frameLayout = (FrameLayout) aObjectS155S0300000_28.l2;
        hpSpecactDecoupleHelper.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HpSpecactDecoupleHelper_lambda$mfOnViewCreated$5");
        transmitHandler.post(new ARunnableS84S0300000_28(hpSpecactDecoupleHelper, absFragment, frameLayout, 2));
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "HpSpecactDecoupleHelper_lambda$mfOnViewCreated$5");
        transmitHandler2.postDelayed(new ARunnableS161S0200000_28(absFragment, hpSpecactDecoupleHelper, 8), PageSessionHandleDelay.DEFAULT);
        return null;
    }

    public static final Object invoke$0(AObjectS155S0300000_28 aObjectS155S0300000_28) {
        HpSpecactDecoupleHelper hpSpecactDecoupleHelper = (HpSpecactDecoupleHelper) aObjectS155S0300000_28.l0;
        AbsFragment absFragment = (AbsFragment) aObjectS155S0300000_28.l1;
        FrameLayout frameLayout = (FrameLayout) aObjectS155S0300000_28.l2;
        hpSpecactDecoupleHelper.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HpSpecactDecoupleHelper_lambda$mfOnViewCreated$2");
        transmitHandler.post(new ARunnableS84S0300000_28(hpSpecactDecoupleHelper, absFragment, frameLayout, 3));
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "HpSpecactDecoupleHelper_lambda$mfOnViewCreated$2");
        transmitHandler2.postDelayed(new ARunnableS161S0200000_28(absFragment, hpSpecactDecoupleHelper, 9), PageSessionHandleDelay.DEFAULT);
        return 0;
    }

    public AObjectS155S0300000_28(HpSpecactDecoupleHelper hpSpecactDecoupleHelper, AbsFragment absFragment, FrameLayout frameLayout, int i) {
        this.$t = i;
        this.l0 = hpSpecactDecoupleHelper;
        this.l1 = absFragment;
        this.l2 = frameLayout;
    }
}
