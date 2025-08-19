package Y;

import X.C2283081EHv;
import X.C2283111EHy;
import X.C2290801Eep;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideLayout;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes46.dex */
public class ATListenerS460S0200000_49 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    /* JADX WARN: Multi-variable type inference failed */
    public ATListenerS460S0200000_49(Object obj, C2283111EHy c2283111EHy, Ref.ObjectRef<OlderGuideLayout> objectRef) {
        this.$t = objectRef;
        this.l0 = obj;
        this.l1 = c2283111EHy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean onTouch$0(ATListenerS460S0200000_49 aTListenerS460S0200000_49, View view, MotionEvent motionEvent) {
        C2283111EHy c2283111EHy = (C2283111EHy) aTListenerS460S0200000_49.l0;
        OlderGuideLayout olderGuideLayout = (OlderGuideLayout) ((Ref.ObjectRef) aTListenerS460S0200000_49.l1).element;
        Intrinsics.checkNotNull(motionEvent);
        View view2 = null;
        if (!c2283111EHy.d) {
            View view3 = c2283111EHy.k;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guideBg");
                view3 = null;
            }
            if (!C2283111EHy.LIZJ(motionEvent, view3)) {
                C2283081EHv.LIZIZ(c2283111EHy.a, c2283111EHy.h, false, true, false, false, 48);
                olderGuideLayout.setPointInClickArea(true);
                return false;
            }
        }
        View view4 = c2283111EHy.j;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideIcon");
        } else {
            view2 = view4;
        }
        boolean zLIZJ = C2283111EHy.LIZJ(motionEvent, view2);
        olderGuideLayout.setPointInClickArea(zLIZJ);
        if (zLIZJ) {
            C2283081EHv.LIZIZ(c2283111EHy.a, c2283111EHy.h, true, false, true, false, 32);
            return false;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            if (c2283111EHy.d && motionEvent.getAction() == 0) {
                olderGuideLayout.setAlpha(0.0f);
            }
        } else {
            C2283081EHv.LIZIZ(c2283111EHy.a, c2283111EHy.h, c2283111EHy.d, false, false, olderGuideLayout.getHasScrolled(), 16);
        }
        if (olderGuideLayout.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS460S0200000_49 aTListenerS460S0200000_49, View view, MotionEvent motionEvent) {
        UIComponent uIComponent;
        CommodityGridData commodityGridData = ((C2290801Eep) aTListenerS460S0200000_49.l0).LIZ;
        if (commodityGridData.LJIIJ && commodityGridData.LJIJI != null && motionEvent.getActionIndex() == 0) {
            boolean z = true;
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 0 && ((C2290801Eep) aTListenerS460S0200000_49.l0).LIZIZ((RecyclerView) aTListenerS460S0200000_49.l1)) {
                    C2290801Eep c2290801Eep = (C2290801Eep) aTListenerS460S0200000_49.l0;
                    c2290801Eep.LIZ.LJJIFFI = true;
                    c2290801Eep.LIZJ = motionEvent.getX();
                    ((RecyclerView) aTListenerS460S0200000_49.l1).requestDisallowInterceptTouchEvent(true);
                    return false;
                }
                C2290801Eep c2290801Eep2 = (C2290801Eep) aTListenerS460S0200000_49.l0;
                if (c2290801Eep2.LIZ.LJJIFFI && c2290801Eep2.LIZJ != -1.0f) {
                    float x = motionEvent.getX();
                    C2290801Eep c2290801Eep3 = (C2290801Eep) aTListenerS460S0200000_49.l0;
                    float f = x - c2290801Eep3.LIZJ;
                    c2290801Eep3.LIZJ = motionEvent.getX();
                    C2290801Eep c2290801Eep4 = (C2290801Eep) aTListenerS460S0200000_49.l0;
                    if (c2290801Eep4.LIZLLL == 1 && c2290801Eep4.LIZIZ((RecyclerView) aTListenerS460S0200000_49.l1)) {
                        C2290801Eep c2290801Eep5 = (C2290801Eep) aTListenerS460S0200000_49.l0;
                        ListViewHolder listViewHolderLIZ = c2290801Eep5.LIZ((RecyclerView) aTListenerS460S0200000_49.l1);
                        float f2 = -f;
                        c2290801Eep5.getClass();
                        if (listViewHolderLIZ != null && (uIComponent = listViewHolderLIZ.getUIComponent()) != null && f2 != 0.0f) {
                            if (f2 <= 0.0f) {
                                z = false;
                            }
                            c2290801Eep5.LIZJ(z);
                            uIComponent.setWidth((int) Math.max(Math.min(uIComponent.getWidth() + f2 + f2, c2290801Eep5.LIZ.LJJI), 0.0f));
                            listViewHolderLIZ.itemView.requestLayout();
                        }
                    }
                }
                return false;
            }
            C2290801Eep c2290801Eep6 = (C2290801Eep) aTListenerS460S0200000_49.l0;
            c2290801Eep6.LIZ.LJJIFFI = false;
            c2290801Eep6.LIZJ = -1.0f;
        }
        return false;
    }
}
