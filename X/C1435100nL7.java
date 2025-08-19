package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.base.BeautifyAdjustPercentBar;
import com.bytedance.android.live.effect.beauty.makeups.LiveMakeupsBeautyFragment;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nL7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435100nL7 {
    public final View LIZ;
    public final Sticker LIZIZ;
    public final C1434790nKc LIZJ;
    public final AdjustPercentBar LIZLLL;

    public C1435100nL7(final LiveMakeupsBeautyFragment liveMakeupsBeautyFragment, View view, Sticker sticker, C1434790nKc composerConfig) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(composerConfig, "composerConfig");
        this.LIZ = view;
        this.LIZIZ = sticker;
        this.LIZJ = composerConfig;
        AdjustPercentBar adjustPercentBar = (AdjustPercentBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qfx);
        this.LIZLLL = adjustPercentBar;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qfy);
        if (view instanceof BeautifyAdjustPercentBar) {
            if (composerConfig.LIZIZ()) {
                ((BeautifyAdjustPercentBar) view).H1(50, -50, 0, false);
            } else {
                ((BeautifyAdjustPercentBar) view).H1(100, 0, 0, true);
            }
            BeautifyAdjustPercentBar beautifyAdjustPercentBar = (BeautifyAdjustPercentBar) view;
            beautifyAdjustPercentBar.D1(C1621630sBy.LJ(R.color.__res_0x7f061ef1), C1621630sBy.LJ(R.color.__res_0x7f061eef), C1621630sBy.LJ(R.color.__res_0x7f061eee));
            beautifyAdjustPercentBar.setOnLevelChangeListener(new InterfaceC1394760mI3() { // from class: X.0nL8
                @Override // X.InterfaceC1394760mI3
                public final void LIZ(int i) {
                }

                @Override // X.InterfaceC1394760mI3
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1394760mI3
                public final void LIZLLL(int i) {
                    List<String> list = LiveEffectContext.LJII;
                    InterfaceC1434040nJP interfaceC1434040nJPLJIIJJI = C1435400nLb.LIZ(liveMakeupsBeautyFragment.h).LIZIZ().LJIIJJI();
                    C1435100nL7 c1435100nL7 = this;
                    interfaceC1434040nJPLJIIJJI.LJIIIIZZ(c1435100nL7.LIZIZ, c1435100nL7.LIZJ, i);
                    C1434230nJi.LIZ(liveMakeupsBeautyFragment.h);
                }
            });
            beautifyAdjustPercentBar.E1(composerConfig.LJ(), true);
            return;
        }
        if (composerConfig.LIZIZ()) {
            adjustPercentBar.LIZLLL(50, -50, 0, false);
        } else {
            adjustPercentBar.LIZLLL(100, 0, 0, true);
        }
        ((AdjustPercentBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qfx)).LIZIZ(C1621630sBy.LJ(R.color.__res_0x7f061ef0), C1621630sBy.LJ(R.color.__res_0x7f061eef), C1621630sBy.LJ(R.color.__res_0x7f061eee));
        adjustPercentBar.setOnLevelChangeListener(new InterfaceC1394760mI3() { // from class: X.0nL9
            @Override // X.InterfaceC1394760mI3
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1394760mI3
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1394760mI3
            public final void LIZLLL(int i) {
                List<String> list = LiveEffectContext.LJII;
                InterfaceC1434040nJP interfaceC1434040nJPLJIIJJI = C1435400nLb.LIZ(liveMakeupsBeautyFragment.h).LIZIZ().LJIIJJI();
                C1435100nL7 c1435100nL7 = this;
                interfaceC1434040nJPLJIIJJI.LJIIIIZZ(c1435100nL7.LIZIZ, c1435100nL7.LIZJ, i);
                C1434230nJi.LIZ(liveMakeupsBeautyFragment.h);
            }
        });
        textView.setText(composerConfig.LJ());
    }
}
