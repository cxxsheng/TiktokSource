package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0tv6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1688050tv6 extends C1688000tv1 {
    public final C1688220tvN q = new InterfaceC1688340tvZ() { // from class: X.0tvN
        @Override // X.InterfaceC1688340tvZ
        public final Float LJIIIZ() {
            return null;
        }

        @Override // X.InterfaceC1688340tvZ
        public final boolean LJFF() {
            if (C1688500tvp.LIZIZ()) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC1688340tvZ
        public final String LIZ(Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            return CardUIUtilsKt.LJIIIZ(aweme);
        }

        @Override // X.InterfaceC1688340tvZ
        public final void LIZLLL(Aweme aweme, TextView textView) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
        }
    };
    public final C1687300ttt r = new C1687300ttt(null, !C1688500tvp.LIZIZ(), 7);

    @Override // X.C1688000tv1
    public final C1687300ttt LJJJI() {
        return this.r;
    }

    @Override // X.C1688000tv1
    public final InterfaceC1688340tvZ LJJJIL() {
        return this.q;
    }

    @Override // X.C1688000tv1
    public final void LJJJJ() {
        super.LJJJJ();
        LJIJ().LJIIJ(new InterfaceC1687060ttV() { // from class: X.0hxd
            @Override // X.InterfaceC1687060ttV
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.InterfaceC1687060ttV
            public final boolean LIZ() {
                DuxWindowAdaptManager.INSTANCE.getClass();
                if (DuxWindowAdaptManager.LJI(null).LIZJ >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 600, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                    return true;
                }
                return false;
            }
        }, "landscapeSwitchConfigKey");
    }

    public boolean LJJJJI() {
        return !C2384211IEu.LIZIZ.LJIIJ(LJIJ().c.getContext());
    }

    @Override // X.C1688000tv1, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C1688430tvi.LIZIZ(aweme) && LJJJJI()) {
            return true;
        }
        return false;
    }

    @Override // X.C1688000tv1, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public /* bridge */ /* synthetic */ InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewGroup) {
        return LJIIZILJ(context, viewGroup);
    }

    @Override // X.C1688000tv1
    /* renamed from: LJJJ */
    public InterfaceC1688460tvl LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        LJJJJ();
        return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d2601);
    }
}
