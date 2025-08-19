package Y;

import X.C0HAM;
import X.C10ZV;
import X.C1124250fFk;
import X.C1146020for;
import X.C19348710g6;
import X.C19356410hL;
import X.InterfaceC19356210hJ;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import com.ss.android.ugc.aweme.profile.model.DialogButtonStruct;
import com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionFollowOther;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ACListenerS110S0300000_38 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void onClick$2(ACListenerS110S0300000_38 aCListenerS110S0300000_38, DialogInterface dialogInterface, int i) {
        ((UserPresenter) aCListenerS110S0300000_38.l0).lambda$showConfirmDialog$0((Context) aCListenerS110S0300000_38.l1, (DialogButtonStruct) aCListenerS110S0300000_38.l2, dialogInterface, i);
    }

    public static final void onClick$3(ACListenerS110S0300000_38 aCListenerS110S0300000_38, DialogInterface dialogInterface, int i) {
        ((UserPresenter) aCListenerS110S0300000_38.l0).lambda$showConfirmDialog$1((Context) aCListenerS110S0300000_38.l1, (DialogButtonStruct) aCListenerS110S0300000_38.l2, dialogInterface, i);
    }

    public static final void onClick$4(ACListenerS110S0300000_38 aCListenerS110S0300000_38, DialogInterface dialogInterface, int i) {
        ((UserPresenter) aCListenerS110S0300000_38.l0).lambda$showConfirmDialog$2((Context) aCListenerS110S0300000_38.l1, (DialogButtonStruct) aCListenerS110S0300000_38.l2, dialogInterface, i);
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
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS110S0300000_38 aCListenerS110S0300000_38, DialogInterface dialogInterface, int i) {
        InterfaceC19356210hJ interfaceC19356210hJ = (InterfaceC19356210hJ) aCListenerS110S0300000_38.l0;
        if (interfaceC19356210hJ != null) {
            interfaceC19356210hJ.LIZ();
        }
        C1124250fFk.LIZ("contact_retry_notify_auth", (C1146020for) aCListenerS110S0300000_38.l1);
        Context context = (Context) aCListenerS110S0300000_38.l2;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        if (!C0HAM.LJFF((Activity) context)) {
            C19356410hL.LIZIZ((Context) aCListenerS110S0300000_38.l2);
        }
    }

    public static final void onClick$1(ACListenerS110S0300000_38 aCListenerS110S0300000_38, DialogInterface dialogInterface, int i) {
        String str = ((String[]) aCListenerS110S0300000_38.l0)[i];
        C19348710g6 c19348710g6LJJJJLL = ((PandaHeaderFunctionFollowOther) aCListenerS110S0300000_38.l1).LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL);
        if (TextUtils.equals(str, c19348710g6LJJJJLL.LJIJJLI)) {
            PandaHeaderFunctionFollowOther pandaHeaderFunctionFollowOther = (PandaHeaderFunctionFollowOther) aCListenerS110S0300000_38.l1;
            View view = (View) aCListenerS110S0300000_38.l2;
            Intrinsics.checkNotNull(view);
            pandaHeaderFunctionFollowOther.LJLJJLL(view);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$5(ACListenerS110S0300000_38 aCListenerS110S0300000_38, DialogInterface dialogInterface, int i) {
        if (TextUtils.equals(((String[]) aCListenerS110S0300000_38.l0)[i], ((C10ZV) aCListenerS110S0300000_38.l2).D.LJIJJLI)) {
            ((C10ZV) aCListenerS110S0300000_38.l2).LJIIJJI((View) aCListenerS110S0300000_38.l1);
        }
        dialogInterface.dismiss();
    }

    public ACListenerS110S0300000_38(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj3;
        this.l1 = obj2;
        this.l2 = obj;
    }
}
