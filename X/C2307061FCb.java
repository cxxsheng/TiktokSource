package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.types.DiyPropMobHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1FCb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307061FCb extends C2307091FCe {
    public final Function2<String, String, Unit> LJIIJ;
    public final InterfaceC2307201FCp LJIIJJI;

    @Override // X.C2307091FCe
    public final void LIZ() {
        String str;
        Effect effect;
        InterfaceC2307201FCp interfaceC2307201FCp = this.LJIIJJI;
        if (interfaceC2307201FCp != null) {
            C2307141FCj c2307141FCj = this.LIZLLL;
            if (c2307141FCj == null || (str = c2307141FCj.LJII) == null) {
                str = "";
            }
            String currentInputText = this.LJIIIIZZ;
            Intrinsics.checkNotNullExpressionValue(currentInputText, "currentInputText");
            C2307141FCj c2307141FCj2 = this.LIZLLL;
            if (c2307141FCj2 != null) {
                effect = c2307141FCj2.LJI;
            } else {
                effect = null;
            }
            interfaceC2307201FCp.LJI(effect, str, currentInputText);
        }
    }

    @Override // X.C2307091FCe
    public final void LIZJ(C1457905gU c1457905gU) {
        this.LIZ = c1457905gU;
        c1457905gU.setEffectTextChangeListener(new InterfaceC1457805gT() { // from class: X.1FCi
            @Override // X.InterfaceC1457805gT
            public final void LIZ(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
            }

            @Override // X.InterfaceC1457805gT
            public final void LIZIZ(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                C2307061FCb c2307061FCb = this.LIZ;
                if (c2307061FCb.LJI) {
                    c2307061FCb.LJIIJ.invoke(c2307061FCb.LIZLLL.LJFF, text);
                }
            }
        });
    }

    @Override // X.C2307091FCe
    public final void LIZLLL(final int i, String str) {
        TimonTransmit.android_app_Activity_runOnUiThread(this.LJFF, new Runnable() { // from class: X.1FCa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2307061FCb c2307061FCb = this.a;
                int i2 = c2307061FCb.LIZLLL.LJ;
                c2307061FCb.LJII = i2;
                if (i2 <= 0 && i == 1) {
                    C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                    FragmentActivity fragmentActivity = c2307061FCb.LJFF;
                    C1773190w8Q.LIZLLL(c1773190w8Q, fragmentActivity, fragmentActivity.getResources().getString(R.string.__res_0x7f1173e8)).LIZ();
                } else {
                    C1457905gU c1457905gU = c2307061FCb.LIZ;
                    if (c1457905gU != null) {
                        Intrinsics.checkNotNull(c1457905gU);
                        c1457905gU.setMaxTextCount(this.a.LJII);
                    }
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2307061FCb(FragmentActivity fragmentActivity, C700750RTy c700750RTy, Function2 diyPropUpdateText, DiyPropMobHelper diyPropMobHelper) {
        super(fragmentActivity, c700750RTy);
        Intrinsics.checkNotNullParameter(diyPropUpdateText, "diyPropUpdateText");
        this.LJIIJ = diyPropUpdateText;
        this.LJIIJJI = diyPropMobHelper;
    }
}
