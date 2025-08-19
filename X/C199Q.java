package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commercialize.egg.impl.view.CommerceEggLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.199Q, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C199Q extends C199P {
    public InterfaceC215344199f LJI;
    public long LJII;
    public boolean LJIIIIZZ;

    public final void LIZLLL() {
        InterfaceC215344199f interfaceC215344199f = this.LJI;
        if (interfaceC215344199f != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, interfaceC215344199f.getLayout());
            this.LIZ.setVisibility(8);
            interfaceC215344199f.getLayout().setVisibility(8);
            this.LJI = null;
            InterfaceC1899660zQP interfaceC1899660zQP = this.LIZLLL;
            if (interfaceC1899660zQP != null) {
                interfaceC1899660zQP.hide();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.199b] */
    @Override // X.C199P
    public final void LIZJ() {
        String str;
        View layout;
        C199L c199l = this.LIZJ;
        FrameLayout frameLayout = null;
        if (c199l != null) {
            str = c199l.LIZ;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            if (this.LJI == null) {
                C19CA c19caLIZ = C199V.LIZ.LIZ().LIZ(this.LIZIZ, str);
                this.LJI = c19caLIZ;
                FrameLayout frameLayout2 = this.LIZ;
                if (c19caLIZ != null) {
                    frameLayout = c19caLIZ.LIZIZ;
                    Intrinsics.checkNotNull(frameLayout);
                }
                frameLayout2.addView(frameLayout);
            }
            InterfaceC215344199f interfaceC215344199f = this.LJI;
            if (interfaceC215344199f != 0) {
                InterfaceC1899660zQP interfaceC1899660zQP = this.LIZLLL;
                if (interfaceC1899660zQP != null) {
                    interfaceC1899660zQP.LLZZLLIL(interfaceC215344199f.getLayout(), this.LIZ);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(interfaceC215344199f.getLayout(), new ACListenerS40S0100000_2(this, 1670));
                interfaceC215344199f.LIZ(new C19CN() { // from class: X.199b
                    @Override // X.C19CN
                    public final void LIZ() {
                        InterfaceC1899660zQP interfaceC1899660zQP2 = this.LIZ.LIZLLL;
                        if (interfaceC1899660zQP2 != null) {
                            interfaceC1899660zQP2.LJJJIL();
                        }
                        C199Q c199q = this.LIZ;
                        if (!c199q.LJIIIIZZ) {
                            c199q.LJIIIIZZ = true;
                            c199q.LIZ(null, true);
                        }
                    }

                    @Override // X.C19CN
                    public final void onReceivedError(String str2) {
                        InterfaceC1899660zQP interfaceC1899660zQP2 = this.LIZ.LIZLLL;
                        if (interfaceC1899660zQP2 != null) {
                            interfaceC1899660zQP2.LLIILII();
                        }
                        this.LIZ.LIZ(str2, false);
                    }
                });
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS40S0100000_2(this, 1671));
            this.LIZ.setVisibility(0);
            InterfaceC215344199f interfaceC215344199f2 = this.LJI;
            if (interfaceC215344199f2 != null && (layout = interfaceC215344199f2.getLayout()) != null) {
                layout.setVisibility(0);
            }
            this.LJII = System.currentTimeMillis();
            InterfaceC215344199f interfaceC215344199f3 = this.LJI;
            if (interfaceC215344199f3 != null) {
                this.LJIIIIZZ = false;
                interfaceC215344199f3.LIZIZ();
                return;
            }
            return;
        }
        InterfaceC1899660zQP interfaceC1899660zQP2 = this.LIZLLL;
        if (interfaceC1899660zQP2 != null) {
            interfaceC1899660zQP2.LLIILII();
        }
        LIZ("materialUrl is null", false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C199Q(CommerceEggLayout eggLayout) {
        super(eggLayout);
        Intrinsics.checkNotNullParameter(eggLayout, "eggLayout");
    }
}
