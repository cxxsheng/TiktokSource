package Y;

import X.C1007210cCy;
import X.C1913000zlv;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView;
import com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class ATListenerS5S1210000_37 implements View.OnTouchListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            default:
                return false;
        }
    }

    public static final boolean onTouch$0(ATListenerS5S1210000_37 aTListenerS5S1210000_37, View view, MotionEvent ev) {
        if (C1913000zlv.LIZ((View) aTListenerS5S1210000_37.l1) && aTListenerS5S1210000_37.z3) {
            AbsDitoBaseLynxView absDitoBaseLynxView = (AbsDitoBaseLynxView) aTListenerS5S1210000_37.l2;
            String id = aTListenerS5S1210000_37.s0;
            Intrinsics.checkNotNull(ev);
            absDitoBaseLynxView.getClass();
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(ev, "ev");
            IPoiLynxKitDelegate iPoiLynxKitDelegateLJJLIIIJ = absDitoBaseLynxView.LJJLIIIJ();
            if (iPoiLynxKitDelegateLJJLIIIJ != null) {
                iPoiLynxKitDelegateLJJLIIIJ.hitTestV2(id, ev);
                return false;
            }
            return false;
        }
        AbsDitoBaseLynxView absDitoBaseLynxView2 = (AbsDitoBaseLynxView) aTListenerS5S1210000_37.l2;
        String str = aTListenerS5S1210000_37.s0;
        Intrinsics.checkNotNull(ev);
        absDitoBaseLynxView2.LJJLI(str, ev);
        return true;
    }

    public static final boolean onTouch$1(ATListenerS5S1210000_37 aTListenerS5S1210000_37, View view, MotionEvent event) {
        if (C1007210cCy.LIZ((View) aTListenerS5S1210000_37.l1) && aTListenerS5S1210000_37.z3) {
            com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView absDitoBaseLynxView = (com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aTListenerS5S1210000_37.l2;
            String id = aTListenerS5S1210000_37.s0;
            Intrinsics.checkNotNullExpressionValue(event, "event");
            absDitoBaseLynxView.getClass();
            Intrinsics.checkNotNullParameter(id, "id");
            com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate iPoiLynxKitDelegateLJJJLL = absDitoBaseLynxView.LJJJLL();
            if (iPoiLynxKitDelegateLJJJLL != null) {
                iPoiLynxKitDelegateLJJJLL.hitTestV2(id, event);
                return false;
            }
            return false;
        }
        com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView absDitoBaseLynxView2 = (com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aTListenerS5S1210000_37.l2;
        String str = aTListenerS5S1210000_37.s0;
        Intrinsics.checkNotNullExpressionValue(event, "event");
        absDitoBaseLynxView2.LJJJJZ(str, event);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ATListenerS5S1210000_37(Object obj, View view, boolean z, AbsDitoBaseLynxView<LynxDitoModel> absDitoBaseLynxView, String str) {
        this.$t = str;
        this.l1 = obj;
        this.z3 = view;
        this.l2 = z;
        this.s0 = absDitoBaseLynxView;
    }
}
