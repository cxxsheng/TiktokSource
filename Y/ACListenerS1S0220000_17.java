package Y;

import X.C0S1H;
import X.C715310Ruw;
import X.C715960Rvz;
import X.InterfaceC716520Rwt;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VEApiComponentProxy;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import kotlin.jvm.internal.ALambdaS87S0110000_17;

/* loaded from: classes10.dex */
public class ACListenerS1S0220000_17 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS1S0220000_17 aCListenerS1S0220000_17, DialogInterface dialogInterface, int i) {
        if (aCListenerS1S0220000_17.z2) {
            ((EditRootScene) aCListenerS1S0220000_17.l0).LLLIIL().hide();
            ((EditRootScene) aCListenerS1S0220000_17.l0).LLLIIL().C60();
            ((EditRootScene) aCListenerS1S0220000_17.l0).LLLLIILL().mTimeEffect = null;
        }
        if (aCListenerS1S0220000_17.z3) {
            VEApiComponentProxy.a.LLZLLLL();
        }
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS1S0220000_17.l1;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$1(ACListenerS1S0220000_17 aCListenerS1S0220000_17, DialogInterface dialogInterface, int i) {
        if (aCListenerS1S0220000_17.z2) {
            C715960Rvz c715960Rvz = (C715960Rvz) aCListenerS1S0220000_17.l0;
            C0S1H c0s1h = (C0S1H) ((InterfaceC716520Rwt) c715960Rvz.q.getValue(c715960Rvz, C715960Rvz.u[2])).Ll().getValue();
            if (c0s1h != null) {
                C715310Ruw.LIZLLL("", c0s1h, new ALambdaS87S0110000_17(true, c715960Rvz, 31));
            }
        }
        if (aCListenerS1S0220000_17.z3) {
            VEApiComponentProxy.a.LLZLLLL();
        }
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS1S0220000_17.l1;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public ACListenerS1S0220000_17(boolean z, Object obj, boolean z2, Object obj2, int i) {
        this.$t = i;
        this.z2 = z;
        this.l0 = obj;
        this.z3 = z2;
        this.l1 = obj2;
    }
}
