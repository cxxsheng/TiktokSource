package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.evil.view.TempoScroll;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yjz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1873360yjz extends EvilViewWidget {
    public C1873360yjz() {
        super("scroll-view");
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget, X.AbstractC1868520ycB
    public final void LIZLLL() {
        super.LIZLLL();
        AbstractC1868520ycB.LJI(this, "init-scroll-offset", new InterfaceC1868470yc6() { // from class: X.0ykA
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Double d, NodeHolder holder) {
                double dLIZIZ;
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ != null) {
                    if (d2 != null) {
                        dLIZIZ = C1868950ycs.LIZIZ(d2);
                    } else {
                        dLIZIZ = 0.0d;
                    }
                    tempoScrollLJIIJ.LIZ = dLIZIZ;
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "direction", new InterfaceC1868480yc7() { // from class: X.0ykF
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ != null) {
                    if (str2 == null) {
                        str2 = "horizontal";
                    }
                    tempoScrollLJIIJ.LIZJ(str2);
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "bounces", new InterfaceC1870790yfq<Object>() { // from class: X.0yi3
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Object obj, NodeHolder nodeHolder) {
                Intrinsics.checkNotNullParameter(nodeHolder, "<anonymous parameter 1>");
            }
        });
        AbstractC1868520ycB.LJI(this, "enable-scroll", new InterfaceC1868460yc5() { // from class: X.0ykG
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Boolean bool, NodeHolder holder) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ != null) {
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    tempoScrollLJIIJ.LJIIIIZZ = zBooleanValue;
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "enable-scroll-bar", new InterfaceC1868460yc5() { // from class: X.0ykH
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Boolean bool, NodeHolder holder) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ != null) {
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    tempoScrollLJIIJ.LJIIIZ = zBooleanValue;
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "scroll-bar-offset", new InterfaceC1868470yc6() { // from class: X.0yjx
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Double d, NodeHolder holder) {
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ != null) {
                    if (d2 == null) {
                        d2 = 0;
                    }
                    tempoScrollLJIIJ.LJIIJ = C1868950ycs.LIZIZ(d2);
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "scroll-bar-width", new InterfaceC1868470yc6() { // from class: X.0yjy
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Double d, NodeHolder holder) {
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ != null) {
                    if (d2 == null) {
                        d2 = 8;
                    }
                    tempoScrollLJIIJ.LJIIJJI = C1868950ycs.LIZIZ(d2);
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "scroll-bar-length", new InterfaceC1868470yc6() { // from class: X.0yk3
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Double d, NodeHolder holder) {
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ != null) {
                    if (d2 == null) {
                        d2 = 40;
                    }
                    tempoScrollLJIIJ.LJIIL = C1868950ycs.LIZIZ(d2);
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "scroll-bar-content-length", new InterfaceC1868470yc6() { // from class: X.0yk4
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Double d, NodeHolder holder) {
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ != null) {
                    if (d2 == null) {
                        d2 = 20;
                    }
                    tempoScrollLJIIJ.LJIILLIIL = C1868950ycs.LIZIZ(d2);
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "scroll-bar-radius", new InterfaceC1868470yc6() { // from class: X.0yjw
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Double d, NodeHolder holder) {
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ != null) {
                    if (d2 == null) {
                        d2 = 4;
                    }
                    tempoScrollLJIIJ.LJIILIIL = C1868950ycs.LIZIZ(d2);
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "scroll-bar-color", new InterfaceC1868480yc7() { // from class: X.0yjs
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 == null) {
                    TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                    if (tempoScrollLJIIJ != null) {
                        int i = C1873580ykL.LIZ;
                        tempoScrollLJIIJ.LJIILJJIL = i;
                        tempoScrollLJIIJ.LJIJJ.setColor(i);
                        return;
                    }
                    return;
                }
                TempoScroll tempoScrollLJIIJ2 = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ2 == null) {
                    return;
                }
                int iLIZ = C470930ISa.LIZ(C2404901IyT.LIZ(str2, null));
                tempoScrollLJIIJ2.LJIILJJIL = iLIZ;
                tempoScrollLJIIJ2.LJIJJ.setColor(iLIZ);
            }
        });
        AbstractC1868520ycB.LJI(this, "scroll-bar-content-color", new InterfaceC1868480yc7() { // from class: X.0yjt
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 == null) {
                    TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                    if (tempoScrollLJIIJ != null) {
                        int i = C1873580ykL.LIZIZ;
                        tempoScrollLJIIJ.LJIILL = i;
                        tempoScrollLJIIJ.LJIJJLI.setColor(i);
                        return;
                    }
                    return;
                }
                TempoScroll tempoScrollLJIIJ2 = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ2 == null) {
                    return;
                }
                int iLIZ = C470930ISa.LIZ(C2404901IyT.LIZ(str2, null));
                tempoScrollLJIIJ2.LJIILL = iLIZ;
                tempoScrollLJIIJ2.LJIJJLI.setColor(iLIZ);
            }
        });
        LJII("onScroll", new InterfaceC1868530ycC() { // from class: X.0ykC
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, final Function0<Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ != null) {
                    tempoScrollLJIIJ.LJIIZILJ = new InterfaceC1873650ykS() { // from class: X.0ykN
                        @Override // X.InterfaceC1873650ykS
                        public final void invoke() {
                            function.invoke();
                        }
                    };
                }
            }
        });
        LJII("onScrollEnd", new InterfaceC1868530ycC() { // from class: X.0ykD
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, final Function0<Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ != null) {
                    tempoScrollLJIIJ.LJIJ = new InterfaceC1873660ykT() { // from class: X.0ykO
                        @Override // X.InterfaceC1873660ykT
                        public final void invoke() {
                            function.invoke();
                        }
                    };
                }
            }
        });
        LJII("onScrollToBounce", new InterfaceC1868530ycC() { // from class: X.0ykE
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, final Function0<Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ != null) {
                    tempoScrollLJIIJ.LJIJI = new InterfaceC1873670ykU() { // from class: X.0ykP
                        @Override // X.InterfaceC1873670ykU
                        public final void invoke() {
                            function.invoke();
                        }
                    };
                }
            }
        });
        LJII("onClick", new InterfaceC1868530ycC() { // from class: X.0yk2
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoScroll tempoScrollLJIIJ = C1873360yjz.LJIIJ(this.LIZ, holder);
                if (tempoScrollLJIIJ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tempoScrollLJIIJ.LJ, new ACListenerS40S0100000_2(function, 1108));
                }
            }
        });
    }

    @Override // X.AbstractC1868520ycB
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1873080yjX(context, this);
    }

    public static TempoScroll LJIIJ(C1873360yjz c1873360yjz, NodeHolder nodeHolder) {
        c1873360yjz.getClass();
        if (nodeHolder instanceof C1873080yjX) {
            return ((C1873080yjX) nodeHolder).LJIIJ;
        }
        return null;
    }
}
