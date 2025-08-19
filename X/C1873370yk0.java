package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.locallife.tempo2.view.TempoScroll;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yk0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1873370yk0 extends C1872510yic {
    public C1873370yk0() {
        super("scroll-view");
    }

    @Override // X.C1872510yic, X.AbstractC1870310yf4
    public final void LIZLLL() {
        super.LIZLLL();
        AbstractC1870310yf4.LJII(this, "init-scroll-offset", new InterfaceC1870000yeZ() { // from class: X.0ykB
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                double dLIZJ;
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                if (tempoScrollLJIILIIL != null) {
                    if (d2 != null) {
                        dLIZJ = C1870960yg7.LIZJ(d2);
                    } else {
                        dLIZJ = 0.0d;
                    }
                    tempoScrollLJIILIIL.LIZ = dLIZJ;
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "direction", new InterfaceC1870020yeb() { // from class: X.0ykI
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                if (tempoScrollLJIILIIL != null) {
                    if (str2 == null) {
                        str2 = "horizontal";
                    }
                    tempoScrollLJIILIIL.LIZLLL(str2);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "bounces", new InterfaceC1870810yfs() { // from class: X.0yiJ
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Object obj, NodeHolder nodeHolder) {
                Intrinsics.checkNotNullParameter(nodeHolder, "<anonymous parameter 1>");
            }
        });
        AbstractC1870310yf4.LJII(this, "enable-scroll", new InterfaceC1869990yeY() { // from class: X.0ykJ
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                if (tempoScrollLJIILIIL != null) {
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    tempoScrollLJIILIIL.LJIIIIZZ = zBooleanValue;
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "enable-scroll-bar", new InterfaceC1869990yeY() { // from class: X.0ykK
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                if (tempoScrollLJIILIIL != null) {
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    tempoScrollLJIILIIL.LJIIIZ = zBooleanValue;
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "scroll-bar-offset", new InterfaceC1870000yeZ() { // from class: X.0yk6
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                if (tempoScrollLJIILIIL != null) {
                    if (d2 == null) {
                        d2 = 0;
                    }
                    tempoScrollLJIILIIL.LJIIJ = C1870960yg7.LIZJ(d2);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "scroll-bar-width", new InterfaceC1870000yeZ() { // from class: X.0yk7
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                if (tempoScrollLJIILIIL != null) {
                    if (d2 == null) {
                        d2 = 8;
                    }
                    tempoScrollLJIILIIL.LJIIJJI = C1870960yg7.LIZJ(d2);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "scroll-bar-length", new InterfaceC1870000yeZ() { // from class: X.0yk8
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                if (tempoScrollLJIILIIL != null) {
                    if (d2 == null) {
                        d2 = 40;
                    }
                    tempoScrollLJIILIIL.LJIIL = C1870960yg7.LIZJ(d2);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "scroll-bar-content-length", new InterfaceC1870000yeZ() { // from class: X.0yk9
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                if (tempoScrollLJIILIIL != null) {
                    if (d2 == null) {
                        d2 = 20;
                    }
                    tempoScrollLJIILIIL.LJIILLIIL = C1870960yg7.LIZJ(d2);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "scroll-bar-radius", new InterfaceC1870000yeZ() { // from class: X.0yk5
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                if (tempoScrollLJIILIIL != null) {
                    if (d2 == null) {
                        d2 = 4;
                    }
                    tempoScrollLJIILIIL.LJIILIIL = C1870960yg7.LIZJ(d2);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "scroll-bar-color", new InterfaceC1870020yeb() { // from class: X.0yju
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 == null) {
                    TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                    if (tempoScrollLJIILIIL != null) {
                        int i = C1873590ykM.LIZ;
                        tempoScrollLJIILIIL.LJIILJJIL = i;
                        tempoScrollLJIILIIL.LJIJJ.setColor(i);
                        return;
                    }
                    return;
                }
                Integer numLIZIZ = C2404891IyS.LIZIZ(str2);
                if (numLIZIZ == null) {
                    return;
                }
                C1873370yk0 c1873370yk0 = this.LIZ;
                int iIntValue = numLIZIZ.intValue();
                TempoScroll tempoScrollLJIILIIL2 = C1873370yk0.LJIILIIL(c1873370yk0, holder);
                if (tempoScrollLJIILIIL2 == null) {
                    return;
                }
                tempoScrollLJIILIIL2.LJIILJJIL = iIntValue;
                tempoScrollLJIILIIL2.LJIJJ.setColor(iIntValue);
            }
        });
        AbstractC1870310yf4.LJII(this, "scroll-bar-content-color", new InterfaceC1870020yeb() { // from class: X.0yjv
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 == null) {
                    TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                    if (tempoScrollLJIILIIL != null) {
                        int i = C1873590ykM.LIZIZ;
                        tempoScrollLJIILIIL.LJIILL = i;
                        tempoScrollLJIILIIL.LJIJJLI.setColor(i);
                        return;
                    }
                    return;
                }
                Integer numLIZIZ = C2404891IyS.LIZIZ(str2);
                if (numLIZIZ == null) {
                    return;
                }
                C1873370yk0 c1873370yk0 = this.LIZ;
                int iIntValue = numLIZIZ.intValue();
                TempoScroll tempoScrollLJIILIIL2 = C1873370yk0.LJIILIIL(c1873370yk0, holder);
                if (tempoScrollLJIILIIL2 == null) {
                    return;
                }
                tempoScrollLJIILIIL2.LJIILL = iIntValue;
                tempoScrollLJIILIIL2.LJIJJLI.setColor(iIntValue);
            }
        });
        LJIIIIZZ("onScroll", new InterfaceC1870330yf6() { // from class: X.0yk1
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                if (tempoScrollLJIILIIL != null) {
                    tempoScrollLJIILIIL.LJIIZILJ = new InterfaceC1873630ykQ() { // from class: X.0ykq
                        @Override // X.InterfaceC1873630ykQ
                        public final void LIZ(float f, float f2, float f3, float f4, Float f5, Float f6, Float f7, Float f8) {
                            Function1<Map<String, ? extends Object>, Unit> function1 = function;
                            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scrollX", Float.valueOf(f)), TuplesKt.to("scrollY", Float.valueOf(f2)), TuplesKt.to("oldScrollX", Float.valueOf(f3)), TuplesKt.to("oldScrollY", Float.valueOf(f4)));
                            if (f5 != null) {
                                mapMutableMapOf.put("viewWidth", Float.valueOf(f5.floatValue()));
                            }
                            if (f6 != null) {
                                mapMutableMapOf.put("viewHeight", Float.valueOf(f6.floatValue()));
                            }
                            if (f7 != null) {
                                mapMutableMapOf.put("scrollWidth", Float.valueOf(f7.floatValue()));
                            }
                            if (f8 != null) {
                                mapMutableMapOf.put("scrollHeight", Float.valueOf(f8.floatValue()));
                            }
                            function1.invoke(mapMutableMapOf);
                        }
                    };
                }
            }
        });
        LJIIIIZZ("onScrollEnd", new InterfaceC1870330yf6() { // from class: X.0yjq
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                if (tempoScrollLJIILIIL != null) {
                    tempoScrollLJIILIIL.LJIJ = new InterfaceC1873680ykV() { // from class: X.0b4V
                        @Override // X.InterfaceC1873680ykV
                        public final void invoke() {
                            function.invoke(null);
                        }
                    };
                }
            }
        });
        LJIIIIZZ("onScrollToBounce", new InterfaceC1870330yf6() { // from class: X.0yjr
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                if (tempoScrollLJIILIIL != null) {
                    tempoScrollLJIILIIL.LJIJI = new InterfaceC1873690ykW() { // from class: X.0b4W
                        @Override // X.InterfaceC1873690ykW
                        public final void invoke() {
                            function.invoke(null);
                        }
                    };
                }
            }
        });
        LJIIIIZZ("onClick", new InterfaceC1870330yf6() { // from class: X.0yja
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoScroll tempoScrollLJIILIIL = C1873370yk0.LJIILIIL(this.LIZ, holder);
                if (tempoScrollLJIILIIL != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tempoScrollLJIILIIL.LJ, new ACListenerS40S0100000_2(function, (Function1<? super View, Unit>) 1162));
                }
            }
        });
    }

    @Override // X.AbstractC1870310yf4
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1873040yjT(context, this);
    }

    public static TempoScroll LJIILIIL(C1873370yk0 c1873370yk0, NodeHolder nodeHolder) {
        c1873370yk0.getClass();
        if (nodeHolder instanceof C1873040yjT) {
            return ((C1873040yjT) nodeHolder).LJIILJJIL;
        }
        return null;
    }
}
