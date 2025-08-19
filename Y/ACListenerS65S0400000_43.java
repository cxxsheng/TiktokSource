package Y;

import X.C21165917lW;
import X.C21167517lm;
import X.C21167817lp;
import X.InterfaceC21179317ng;
import android.content.DialogInterface;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorPkLaunchDialogNew;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public class ACListenerS65S0400000_43 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    public static final void onClick$0(ACListenerS65S0400000_43 aCListenerS65S0400000_43, DialogInterface dialogInterface, int i) {
        MultiAnchorPkLaunchDialogNew.showSwitchPlayModeDialog$lambda$14((Function0) aCListenerS65S0400000_43.l0, (MultiAnchorPkLaunchDialogNew) aCListenerS65S0400000_43.l1, (PlayMode) aCListenerS65S0400000_43.l2, (PlayMode) aCListenerS65S0400000_43.l3, dialogInterface, i);
    }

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

    public static final void onClick$1(ACListenerS65S0400000_43 aCListenerS65S0400000_43, DialogInterface dialogInterface, int i) {
        C21165917lW c21165917lW = (C21165917lW) aCListenerS65S0400000_43.l0;
        InterfaceC21179317ng interfaceC21179317ng = (InterfaceC21179317ng) aCListenerS65S0400000_43.l1;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aCListenerS65S0400000_43.l2;
        C21167517lm c21167517lm = (C21167517lm) aCListenerS65S0400000_43.l3;
        C21167817lp c21167817lp = interfaceC21179317ng.getOrder().LIZIZ;
        boolean z = booleanRef.element;
        c21165917lW.getClass();
        C21165917lW.LIZJ(c21167817lp, true, z);
        dialogInterface.dismiss();
        interfaceC21179317ng.Pg(c21167517lm.c);
    }

    public ACListenerS65S0400000_43(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
