package Y;

import X.C0TH7;
import X.C0U4E;
import X.C723950SLe;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.LivePublishFragment;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ATListenerS624S0100000_18 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS624S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$1(ATListenerS624S0100000_18 aTListenerS624S0100000_18, View view, MotionEvent motionEvent) {
        C723950SLe.LIZ(((ImagesPublishFragment) aTListenerS624S0100000_18.l0).getActivity());
        return false;
    }

    public static final boolean onTouch$2(ATListenerS624S0100000_18 aTListenerS624S0100000_18, View view, MotionEvent motionEvent) {
        C723950SLe.LIZ(((LivePublishFragment) aTListenerS624S0100000_18.l0).getActivity());
        return false;
    }

    public static final boolean onTouch$3(ATListenerS624S0100000_18 aTListenerS624S0100000_18, View view, MotionEvent motionEvent) {
        C723950SLe.LIZ(((C0TH7) aTListenerS624S0100000_18.l0).getActivity());
        return false;
    }

    public static final boolean onTouch$0(ATListenerS624S0100000_18 aTListenerS624S0100000_18, View view, MotionEvent motionEvent) {
        C723950SLe.LIZ(((XiguaPublishFragment) aTListenerS624S0100000_18.l0).getActivity());
        ((XiguaPublishFragment) aTListenerS624S0100000_18.l0).xV().clearFocus();
        return false;
    }

    public static final boolean onTouch$4(ATListenerS624S0100000_18 aTListenerS624S0100000_18, View view, MotionEvent motionEvent) {
        Function1<MotionEvent, Boolean> function1 = ((InfiniTemplateListScene) aTListenerS624S0100000_18.l0).getUiActions().LIZLLL;
        Intrinsics.checkNotNull(motionEvent);
        return function1.invoke(motionEvent).booleanValue();
    }

    public static final boolean onTouch$5(ATListenerS624S0100000_18 aTListenerS624S0100000_18, View view, MotionEvent motionEvent) {
        C0U4E c0u4e = (C0U4E) aTListenerS624S0100000_18.l0;
        if (motionEvent.getAction() == 0) {
            c0u4e.h.setAlpha(0.5f);
            return false;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        }
        c0u4e.h.setAlpha(1.0f);
        return false;
    }
}
