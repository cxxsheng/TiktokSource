package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv4.data.FindSameSource;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Ccw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321950Ccw implements InterfaceC321340Cbx {
    public final /* synthetic */ C321940Ccv LIZ;

    @Override // X.InterfaceC321340Cbx
    public final C321940Ccv LJIIL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC321340Cbx
    public final InterfaceC321930Ccu LJIILJJIL() {
        return this.LIZ.d;
    }

    @Override // X.InterfaceC321340Cbx
    public final boolean LJIJ() {
        return this.LIZ.w;
    }

    @Override // X.InterfaceC321340Cbx
    public final InterfaceC321310Cbu LJJ() {
        return this.LIZ.p;
    }

    @Override // X.InterfaceC321340Cbx
    public final InterfaceC330310CqQ LLLFZ() {
        return this.LIZ.i;
    }

    @Override // X.InterfaceC321340Cbx
    public final Object LIZ() {
        return this.LIZ.l.invoke();
    }

    @Override // X.InterfaceC321340Cbx
    public final void LIZIZ() {
        InterfaceC318300CSz interfaceC318300CSz = this.LIZ.q;
        if (interfaceC318300CSz != null) {
            interfaceC318300CSz.LIZIZ();
        }
    }

    @Override // X.InterfaceC321340Cbx
    public final boolean LJIIJ() {
        return this.LIZ.f.LIZ();
    }

    @Override // X.InterfaceC321340Cbx
    public final void LJIIZILJ() {
        final C321940Ccv c321940Ccv = this.LIZ;
        TimonTransmit.android_view_View_post(c321940Ccv.a, new Runnable() { // from class: X.0CdH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC327280ClX interfaceC327280ClX;
                AnchorV4VM anchorV4VMInvoke = c321940Ccv.k.invoke();
                if (anchorV4VMInvoke != null && (interfaceC327280ClX = anchorV4VMInvoke.l) != null) {
                    interfaceC327280ClX.renderFinishFirstImageFrame();
                }
            }
        });
    }

    @Override // X.InterfaceC321340Cbx
    public final boolean LJIJI() {
        if (this.LIZ.D != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC321340Cbx
    public final boolean LJII() {
        C335180CyH.LIZ.getClass();
        if (C335180CyH.LIZIZ() && this.LIZ.w) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC321340Cbx
    public final int LJIIIIZZ() {
        C322640Ce3 c322640Ce3Zl1;
        AnchorV4VM anchorV4VMInvoke = this.LIZ.k.invoke();
        if (anchorV4VMInvoke != null && (c322640Ce3Zl1 = anchorV4VMInvoke.zl1()) != null) {
            return c322640Ce3Zl1.LJIIJ;
        }
        return 2;
    }

    @Override // X.InterfaceC321340Cbx
    public final boolean LJIIJJI() {
        C322640Ce3 c322640Ce3Zl1;
        AnchorV4VM anchorV4VMInvoke = this.LIZ.k.invoke();
        if (anchorV4VMInvoke == null || (c322640Ce3Zl1 = anchorV4VMInvoke.zl1()) == null || !c322640Ce3Zl1.LIZLLL) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC321340Cbx
    public final boolean LJIILIIL() {
        C328220Cn3 c328220Cn3Pl1;
        AnchorV4VM anchorV4VMInvoke = this.LIZ.k.invoke();
        if (anchorV4VMInvoke != null && (c328220Cn3Pl1 = anchorV4VMInvoke.pl1()) != null) {
            return c328220Cn3Pl1.LJIILL;
        }
        return false;
    }

    @Override // X.InterfaceC321340Cbx
    public final C329320Cop LJIJJ() {
        AnchorV4VM anchorV4VMInvoke = this.LIZ.k.invoke();
        if (anchorV4VMInvoke != null) {
            return anchorV4VMInvoke.tl1();
        }
        return null;
    }

    @Override // X.InterfaceC321340Cbx
    public final void LJIJJLI() {
        this.LIZ.d.LJIL();
        InterfaceC322340CdZ interfaceC322340CdZ = this.LIZ.o;
        if (interfaceC322340CdZ != null) {
            interfaceC322340CdZ.openShow();
        }
    }

    @Override // X.InterfaceC321340Cbx
    public final Integer getDefaultIndex() {
        Integer num = this.LIZ.E;
        if (num == null || num.intValue() < 0) {
            return null;
        }
        C321940Ccv c321940Ccv = this.LIZ;
        num.intValue();
        return c321940Ccv.E;
    }

    @Override // X.InterfaceC321340Cbx
    public final void LJIILL() {
        this.LIZ.d.LJIILJJIL();
        C0CXE c0cxe = this.LIZ.n;
        if (c0cxe != null) {
            c0cxe.openComment(new StatTagItem(1L, -1L, "", "", -2L, true, "", 0L), 2, 0, null);
        }
    }

    public C321950Ccw(C321940Ccv c321940Ccv) {
        this.LIZ = c321940Ccv;
    }

    @Override // X.InterfaceC321340Cbx
    public final void LJFF(boolean z) {
        C321860Ccn c321860Ccn = this.LIZ.s;
        if (c321860Ccn != null) {
            c321860Ccn.LJFF(z);
        }
    }

    @Override // X.InterfaceC321340Cbx
    public final void LIZJ(float f) {
        InterfaceC318300CSz interfaceC318300CSz;
        if (this.LIZ.f.LIZ() && (interfaceC318300CSz = this.LIZ.q) != null) {
            interfaceC318300CSz.LIZJ(f);
        }
    }

    @Override // X.InterfaceC321340Cbx
    public final void LIZLLL(boolean z) {
        if (z) {
            C337470D4s.LIZJ(3, this.LIZ.b, false);
        } else {
            C337470D4s.LJIIIZ(this.LIZ.b);
        }
    }

    @Override // X.InterfaceC321340Cbx
    public final void LJIL(boolean z) {
        int i;
        C321860Ccn c321860Ccn = this.LIZ.s;
        if (c321860Ccn != null) {
            C321970Ccy c321970Ccy = c321860Ccn.a;
            if (!c321970Ccy.h) {
                TextView textView = c321970Ccy.l;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                textView.setVisibility(i);
            }
        }
    }

    @Override // X.InterfaceC321340Cbx
    public final void LJJI(Function0<Unit> secondFrameAction) {
        C322640Ce3 c322640Ce3Zl1;
        Intrinsics.checkNotNullParameter(secondFrameAction, "secondFrameAction");
        AnchorV4VM anchorV4VMInvoke = this.LIZ.k.invoke();
        if (anchorV4VMInvoke != null && (c322640Ce3Zl1 = anchorV4VMInvoke.zl1()) != null) {
            if (c322640Ce3Zl1.LJIIIZ) {
                secondFrameAction.invoke();
            } else {
                ((ArrayList) c322640Ce3Zl1.LJIIIIZZ).add(secondFrameAction);
            }
        }
    }

    @Override // X.InterfaceC321340Cbx
    public final void LJI(C327290ClY req, FindSameSource source) {
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ.h.LJI(req, source);
    }

    @Override // X.InterfaceC321340Cbx
    public final void LJIILLIIL(int i, Integer num) {
        int id = this.LIZ.a.getId();
        if (C322300CdV.LIZ != id) {
            C322300CdV.LIZ = id;
            C322300CdV.LIZIZ = 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - C322300CdV.LIZIZ >= 500) {
            C322300CdV.LIZIZ = jCurrentTimeMillis;
            this.LIZ.LJIIL(i, false, num);
            C321940Ccv c321940Ccv = this.LIZ;
            System.currentTimeMillis();
            c321940Ccv.getClass();
        }
    }

    @Override // X.InterfaceC321340Cbx
    public final void LJ(String str, InterfaceC321780Ccf interfaceC321780Ccf, Integer num) {
        this.LIZ.h.LJ(str, interfaceC321780Ccf, num);
    }

    @Override // X.InterfaceC321340Cbx
    public final void LJIIIZ(String str, String str2, boolean z) {
        FrameLayout frameLayout;
        int i;
        int i2;
        int i3;
        C321860Ccn c321860Ccn = this.LIZ.s;
        if (c321860Ccn != null) {
            C321970Ccy c321970Ccy = c321860Ccn.a;
            if (c321970Ccy.f1455m == null) {
                Context context = c321970Ccy.getContext();
                if (c321970Ccy.f) {
                    i2 = R.layout.__res_0x7f0d0ce0;
                } else {
                    i2 = R.layout.__res_0x7f0d0cdf;
                }
                View viewInflate = View.inflate(context, i2, null);
                c321970Ccy.f1455m = viewInflate;
                if (c321970Ccy.f) {
                    i3 = 20;
                } else {
                    i3 = 24;
                }
                c321970Ccy.addView(viewInflate, new FrameLayout.LayoutParams(-1, C357840Dtj.LIZIZ(Integer.valueOf(i3))));
            }
            View view = c321970Ccy.f1455m;
            int i4 = 0;
            if (view != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                view.setVisibility(i);
                if (!c321970Ccy.g) {
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yik);
                    if (textView != null) {
                        textView.setText(str);
                        textView.setVisibility(0);
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yik);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yh3);
                if (textView2 != null) {
                    textView2.setText(str2);
                }
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yih);
                if (textView3 != null) {
                    textView3.setText(str2);
                }
            }
            c321970Ccy.LJFF(false);
            if (!c321970Ccy.h) {
                c321970Ccy.l.setVisibility(8);
            }
            C321830Cck c321830Cck = c321860Ccn.b;
            if (c321830Cck != null) {
                if (c321830Cck.f == null) {
                    View viewInflate2 = View.inflate(c321830Cck.getContext(), R.layout.__res_0x7f0d0ce0, null);
                    c321830Cck.f = viewInflate2;
                    c321830Cck.addView(viewInflate2, new FrameLayout.LayoutParams(-1, C357840Dtj.LIZIZ(20)));
                }
                View view2 = c321830Cck.f;
                if (view2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    view2.setVisibility(i4);
                    TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.yik);
                    if (textView4 != null) {
                        textView4.setText(str);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.yh3);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    }
                }
                Integer num = c321830Cck.i;
                if ((num == null || num.intValue() != 0) && (frameLayout = c321830Cck.d) != null) {
                    C0DU9.LJII(frameLayout, z);
                }
            }
        }
    }
}
