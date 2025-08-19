package Y;

import X.C06TK;
import X.C07N6;
import X.C0CMU;
import X.C1481430oXq;
import X.C1541905u2;
import X.C1546105ui;
import X.C1576005zX;
import X.C15982067l;
import X.InterfaceC1554805w7;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.LimitTimeShieldController;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.CompatComponentScheduler;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.VSLiveTabWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.functions.Action;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AActionS406S0200000_3 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$10(AActionS406S0200000_3 aActionS406S0200000_3) {
        ((AbsInteractionFragment) aActionS406S0200000_3.l0).lambda$registerAdvanceCSClickGestureBehavior$84((C1541905u2) aActionS406S0200000_3.l1);
    }

    public static final void run$11(AActionS406S0200000_3 aActionS406S0200000_3) {
        ((AbsInteractionFragment) aActionS406S0200000_3.l0).lambda$registerCSGestureBehavior$80((C06TK) aActionS406S0200000_3.l1);
    }

    public static final void run$12(AActionS406S0200000_3 aActionS406S0200000_3) {
        ((AbsInteractionFragment) aActionS406S0200000_3.l0).lambda$registerCSGestureBehavior$82((C15982067l) aActionS406S0200000_3.l1);
    }

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
        }
    }

    public static final void run$0(AActionS406S0200000_3 aActionS406S0200000_3) {
        ((Map) aActionS406S0200000_3.l0).remove((C07N6) aActionS406S0200000_3.l1);
    }

    public static final void run$1(AActionS406S0200000_3 aActionS406S0200000_3) {
        LimitTimeShieldController limitTimeShieldController = (LimitTimeShieldController) aActionS406S0200000_3.l0;
        limitTimeShieldController.LIZLLL((C1481430oXq) aActionS406S0200000_3.l1, limitTimeShieldController.g);
    }

    public static final void run$13(AActionS406S0200000_3 aActionS406S0200000_3) {
        DataCenter dataCenter = ((VSLiveTabWidget) aActionS406S0200000_3.l0).dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver((Observer) aActionS406S0200000_3.l1);
        }
    }

    public static final void run$9(AActionS406S0200000_3 aActionS406S0200000_3) {
        ((C0CMU) aActionS406S0200000_3.l0).LJIIIIZZ((Observer) aActionS406S0200000_3.l1);
    }

    public static final void run$2(AActionS406S0200000_3 aActionS406S0200000_3) {
        DataCenter dataCenter = ((CompatComponentScheduler) aActionS406S0200000_3.l0).LJII;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        dataCenter.removeObserver((AObjectS143S0100000_3) aActionS406S0200000_3.l1);
    }

    public static final void run$3(AActionS406S0200000_3 aActionS406S0200000_3) {
        DataCenter dataCenter = ((CompatComponentScheduler) aActionS406S0200000_3.l0).LJII;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        dataCenter.removeObserver((Observer) aActionS406S0200000_3.l1);
    }

    public static final void run$4(AActionS406S0200000_3 aActionS406S0200000_3) {
        DataCenter dataCenter = ((CompatComponentScheduler) aActionS406S0200000_3.l0).LJII;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        dataCenter.removeObserver((Observer) aActionS406S0200000_3.l1);
    }

    public static final void run$5(AActionS406S0200000_3 aActionS406S0200000_3) {
        ((InterfaceC1554805w7) aActionS406S0200000_3.l0).LIZ();
        C1546105ui.LIZ.LIZIZ((Fragment) aActionS406S0200000_3.l1);
    }

    public static final void run$6(AActionS406S0200000_3 aActionS406S0200000_3) {
        C1576005zX.LIZIZ(((GestureWidget) aActionS406S0200000_3.l0).dataCenter, (C1541905u2) aActionS406S0200000_3.l1);
        ((GestureWidget) aActionS406S0200000_3.l0).f6356m = null;
    }

    public static final void run$7(AActionS406S0200000_3 aActionS406S0200000_3) {
        C1576005zX.LIZIZ(((GestureWidget) aActionS406S0200000_3.l0).dataCenter, (C06TK) aActionS406S0200000_3.l1);
        ((GestureWidget) aActionS406S0200000_3.l0).j = null;
    }

    public static final void run$8(AActionS406S0200000_3 aActionS406S0200000_3) {
        C1576005zX.LIZIZ(((GestureWidget) aActionS406S0200000_3.l0).dataCenter, (C15982067l) aActionS406S0200000_3.l1);
        ((GestureWidget) aActionS406S0200000_3.l0).n = null;
    }

    public AActionS406S0200000_3(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
