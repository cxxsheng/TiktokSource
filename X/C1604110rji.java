package X;

import Y.AConsumerS283S0200000_32;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.common.utility.Lists;
import io.reactivex.Observable;

/* renamed from: X.0rji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604110rji implements InterfaceC1604230rju {
    public static void LIZIZ(InterfaceC1604430rkE interfaceC1604430rkE, BaseEnterUserMessage baseEnterUserMessage) {
        Observable observableJust = Observable.just(0);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableJust.compose(new C945080aal()).subscribe(new AConsumerS283S0200000_32(interfaceC1604430rkE, baseEnterUserMessage, 7));
    }

    @Override // X.InterfaceC1604230rju
    public final boolean LIZ(final C1604100rjh c1604100rjh, final BaseEnterUserMessage baseEnterUserMessage) {
        IMemberMessage.IEffectConfigBean iEffectConfigBean;
        if (baseEnterUserMessage != null && (iEffectConfigBean = baseEnterUserMessage.LJIIJ) != null && iEffectConfigBean.getText() != null) {
            IText text = iEffectConfigBean.getText();
            if (!Lists.isEmpty(C1596160rWt.LIZLLL(text))) {
                ALogger.d("TextParseInterceptor", "intercept message due to downloading img");
                new C1604760rkl().LIZ(C1596160rWt.LIZLLL(text), new InterfaceC1604780rkn() { // from class: X.0rjj
                    @Override // X.InterfaceC1604780rkn
                    public final void LIZ() {
                        ALogger.e("TextParseInterceptor", "download image failed");
                        C1604110rji c1604110rji = this.LIZJ;
                        InterfaceC1604430rkE interfaceC1604430rkE = c1604100rjh;
                        BaseEnterUserMessage baseEnterUserMessage2 = baseEnterUserMessage;
                        c1604110rji.getClass();
                        C1604110rji.LIZIZ(interfaceC1604430rkE, baseEnterUserMessage2);
                    }

                    @Override // X.InterfaceC1604780rkn
                    public final void LIZIZ() {
                        ALogger.d("TextParseInterceptor", "download image success");
                        C1604110rji c1604110rji = this.LIZJ;
                        InterfaceC1604430rkE interfaceC1604430rkE = c1604100rjh;
                        BaseEnterUserMessage baseEnterUserMessage2 = baseEnterUserMessage;
                        c1604110rji.getClass();
                        C1604110rji.LIZIZ(interfaceC1604430rkE, baseEnterUserMessage2);
                    }

                    @Override // X.InterfaceC1604780rkn
                    public final void LIZJ() {
                        ALogger.e("TextParseInterceptor", "download image timeout");
                        C1604110rji c1604110rji = this.LIZJ;
                        InterfaceC1604430rkE interfaceC1604430rkE = c1604100rjh;
                        BaseEnterUserMessage baseEnterUserMessage2 = baseEnterUserMessage;
                        c1604110rji.getClass();
                        C1604110rji.LIZIZ(interfaceC1604430rkE, baseEnterUserMessage2);
                    }
                });
                return true;
            }
        }
        return c1604100rjh.LIZ(baseEnterUserMessage);
    }
}
