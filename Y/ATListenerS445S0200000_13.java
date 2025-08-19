package Y;

import X.InterfaceC581890MlE;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentViewContainerUI;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.SelectableTextViewModel;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ATListenerS445S0200000_13 implements View.OnTouchListener {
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

    public ATListenerS445S0200000_13(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final boolean onTouch$0(ATListenerS445S0200000_13 aTListenerS445S0200000_13, View v, MotionEvent event) {
        CellInteract cellInteract;
        boolean zOnTouch = ((View.OnTouchListener) aTListenerS445S0200000_13.l0).onTouch(v, event);
        InterfaceC581890MlE interact = ((ContentViewContainerUI) aTListenerS445S0200000_13.l1).getInteract();
        if ((interact instanceof CellInteract) && (cellInteract = (CellInteract) interact) != null) {
            Intrinsics.checkNotNull(v);
            Intrinsics.checkNotNull(event);
            Intrinsics.checkNotNullParameter(v, "v");
            Intrinsics.checkNotNullParameter(event, "event");
            View.OnTouchListener onTouchListener = cellInteract.F;
            if (onTouchListener != null) {
                onTouchListener.onTouch(v, event);
            }
        }
        if (event.getAction() == 1) {
            ((ContentViewContainerUI) aTListenerS445S0200000_13.l1).checkSelection();
        }
        return zOnTouch;
    }

    public static final boolean onTouch$1(ATListenerS445S0200000_13 aTListenerS445S0200000_13, View view, MotionEvent motionEvent) {
        SelectableTextViewModel selectableTextViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        boolean zOnTouch = ((View.OnTouchListener) aTListenerS445S0200000_13.l0).onTouch(view, motionEvent);
        View.OnTouchListener onTouchListener = ((ContentViewContainer) aTListenerS445S0200000_13.l1).LJ;
        if (onTouchListener != null) {
            onTouchListener.onTouch(view, motionEvent);
        }
        if (motionEvent.getAction() == 1 && (selectableTextViewModel = (SelectableTextViewModel) ((ContentViewContainer) aTListenerS445S0200000_13.l1).LIZJ.getValue()) != null && (mutableLiveData = selectableTextViewModel.b) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        return zOnTouch;
    }
}
