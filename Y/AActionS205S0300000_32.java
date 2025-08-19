package Y;

import X.C1620950sAs;
import X.C1622610sDY;
import X.InterfaceC1611180rv7;
import X.InterfaceC1622870sDy;
import com.bytedance.android.live.context.LiveExpRoomContext;
import com.bytedance.android.livesdk.arch.task.TbTaskFlower;
import com.bytedance.keva.Keva;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public class AActionS205S0300000_32 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$0(AActionS205S0300000_32 aActionS205S0300000_32) {
        ((Disposable) aActionS205S0300000_32.l0).dispose();
        ((LiveExpRoomContext) aActionS205S0300000_32.l1).h.remove((InterfaceC1611180rv7) aActionS205S0300000_32.l2);
        Keva keva = C1620950sAs.LIZ;
        C1620950sAs.LIZLLL((InterfaceC1611180rv7) aActionS205S0300000_32.l2);
    }

    public static final void run$1(AActionS205S0300000_32 aActionS205S0300000_32) {
        ((TbTaskFlower) aActionS205S0300000_32.l0).LIZLLL((InterfaceC1622870sDy) aActionS205S0300000_32.l1, C1622610sDY.LIZIZ);
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aActionS205S0300000_32.l2).element;
        if (disposable != null) {
            ((TbTaskFlower) aActionS205S0300000_32.l0).LIZJ.remove(disposable);
        }
    }

    public AActionS205S0300000_32(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
