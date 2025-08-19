package Y;

import X.C0B94;
import X.C271440Adf;
import android.view.View;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui.AntiAddictionExtraViewCallbackType;
import io.reactivex.functions.Action;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public class AActionS407S0200000_6 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void run$0(AActionS407S0200000_6 aActionS407S0200000_6) {
        View view = (View) aActionS407S0200000_6.l0;
        View view2 = (View) aActionS407S0200000_6.l1;
        int i = C271440Adf.J5;
        if (view != null) {
            view.setImportantForAccessibility(1);
        }
        if (view2 != null) {
            view2.setImportantForAccessibility(1);
        }
    }

    public static final void run$1(AActionS407S0200000_6 aActionS407S0200000_6) {
        View view = (View) aActionS407S0200000_6.l0;
        View view2 = (View) aActionS407S0200000_6.l1;
        if (view != null) {
            view.setImportantForAccessibility(1);
        }
        if (view2 != null) {
            view2.setImportantForAccessibility(1);
        }
    }

    public static final void run$2(AActionS407S0200000_6 aActionS407S0200000_6) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aActionS407S0200000_6.l0;
        if (!booleanRef.element) {
            booleanRef.element = true;
            C0B94 c0b94 = (C0B94) aActionS407S0200000_6.l1;
            if (c0b94 != null) {
                c0b94.LIZ(AntiAddictionExtraViewCallbackType.COUNTDOWN_FINISH);
            }
            Task.callInBackground(new ACallableS1S1000000_6("Oops, Finish by fallback policy timer", 0));
        }
    }

    public AActionS407S0200000_6(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
