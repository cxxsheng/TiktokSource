package Y;

import X.C10LB;
import X.C10LK;
import X.C10LO;
import X.C19410310q2;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.CardEntryEditWrapModel;

/* loaded from: classes33.dex */
public class ATListenerS456S0200000_38 implements View.OnTouchListener {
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

    public ATListenerS456S0200000_38(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final boolean onTouch$0(ATListenerS456S0200000_38 aTListenerS456S0200000_38, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (((C10LB) aTListenerS456S0200000_38.l1).LIZ.getId() != C10LK.LIZ(((C10LO) aTListenerS456S0200000_38.l0).b.LIZLLL).getId()) {
                ConstraintLayout constraintLayout = ((C10LO) aTListenerS456S0200000_38.l0).d;
                constraintLayout.setBackground(ContextCompat.getDrawable(constraintLayout.getContext(), R.drawable.__res_0x7f081fad));
                return false;
            }
            return false;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        }
        if (((C10LB) aTListenerS456S0200000_38.l1).LIZ.getId() == C10LK.LIZ(((C10LO) aTListenerS456S0200000_38.l0).b.LIZLLL).getId()) {
            return false;
        }
        ConstraintLayout constraintLayout2 = ((C10LO) aTListenerS456S0200000_38.l0).d;
        constraintLayout2.setBackground(ContextCompat.getDrawable(constraintLayout2.getContext(), R.drawable.__res_0x7f081fac));
        return false;
    }

    public static final boolean onTouch$1(ATListenerS456S0200000_38 aTListenerS456S0200000_38, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        CardEntryEditWrapModel cardEntryEditWrapModel = ((C19410310q2) aTListenerS456S0200000_38.l0).f;
        if (cardEntryEditWrapModel != null && (numValueOf = Integer.valueOf(cardEntryEditWrapModel.LJ())) != null && numValueOf.intValue() == 1 && motionEvent.getAction() == 0) {
            C19410310q2 c19410310q2 = (C19410310q2) aTListenerS456S0200000_38.l0;
            c19410310q2.b.LLLLLLZZ(c19410310q2);
            if (((CardEntryEditWrapModel) aTListenerS456S0200000_38.l1).LIZ().type == 42) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("type", "move");
                eventMapBuilderNewBuilder.appendParam("function_name", ((CardEntryEditWrapModel) aTListenerS456S0200000_38.l1).LIZ().title);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("change_avatar_expand_service_edit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.adapter.CardEntryEditHolder", "com.ss.android.ugc.aweme.profile.adapter.CardEntryEditHolder$bind$1$1$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "0");
            }
            return true;
        }
        return false;
    }
}
