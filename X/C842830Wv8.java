package X;

import Y.ACListenerS43S0100000_6;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wv8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842830Wv8 extends AbstractC843410Ww4 {
    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.a7r);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.a7q);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 9));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS43S0100000_6(this, 10));
    }

    public final void v0(int i) {
        long currentPlayPosition;
        float fMax;
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ;
        InterfaceC842820Wv7 videoStateInquirer2;
        InterfaceC842820Wv7 videoStateInquirer3;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ2 = C842180Wu5.LIZIZ(this);
        long durationMs = 0;
        if (interfaceC843780WwfLIZIZ2 != null && (videoStateInquirer3 = interfaceC843780WwfLIZIZ2.getVideoStateInquirer()) != null) {
            currentPlayPosition = videoStateInquirer3.getCurrentPlayPosition();
        } else {
            currentPlayPosition = 0;
        }
        float f = currentPlayPosition;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ3 = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ3 != null && (videoStateInquirer2 = interfaceC843780WwfLIZIZ3.getVideoStateInquirer()) != null) {
            durationMs = videoStateInquirer2.getDurationMs();
        }
        float f2 = durationMs;
        if (i == 1) {
            fMax = Math.min(f + 15000.0f, f2);
        } else {
            fMax = Math.max(f - 15000.0f, 0.0f);
        }
        float f3 = (fMax / f2) * 100;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ4 = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ4 != null) {
            interfaceC843780WwfLIZIZ4.seek(f3);
        }
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ5 = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ5 != null && (videoStateInquirer = interfaceC843780WwfLIZIZ5.getVideoStateInquirer()) != null && !videoStateInquirer.isPlaying() && (interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this)) != null) {
            interfaceC843780WwfLIZIZ.resume();
        }
        HashMap<String, String> commonParams = o0().Zk1();
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        if (i == 1) {
            C843850Wwm.LIZ("ep_foreward_fifteen_second", c842870WvC.LIZ);
        } else {
            C843850Wwm.LIZ("ep_backward_fifteen_second", c842870WvC.LIZ);
        }
    }
}
