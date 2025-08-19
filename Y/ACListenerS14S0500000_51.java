package Y;

import X.C2345821GlN;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.model.response.action.ECDialogAction;
import com.bytedance.android.ec.model.response.action.ECDialogButton;
import com.bytedance.android.ec.model.response.action.ECDialogData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class ACListenerS14S0500000_51 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static final void onClick$0(ACListenerS14S0500000_51 aCListenerS14S0500000_51, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        C2345821GlN c2345821GlN = (C2345821GlN) aCListenerS14S0500000_51.l0;
        final String dialogName = ((ECDialogData) aCListenerS14S0500000_51.l1).getDialogName();
        final Map<String, String> eventParam = ((ECDialogData) aCListenerS14S0500000_51.l1).getEventParam();
        c2345821GlN.getClass();
        AsyncTaskKt.asyncEventWithoutLibra("ECAlertDialogConfirmEvent", new Runnable() { // from class: X.15ep
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str = dialogName;
                if (str == null) {
                    str = "";
                }
                AbstractC621950OKw abstractC621950OKw = new AbstractC621950OKw(str) { // from class: X.15eo
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        Intrinsics.checkNotNullParameter(str, "dialogName");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("livesdk_");
                        sb.append(str);
                        sb.append("_dialog_confirm");
                        super(StringBuilderCache.release(sb));
                    }
                };
                abstractC621950OKw.LJ(eventParam);
                abstractC621950OKw.LJII();
            }
        });
        C2345821GlN c2345821GlN2 = (C2345821GlN) aCListenerS14S0500000_51.l0;
        Context context = (Context) aCListenerS14S0500000_51.l2;
        ECDialogAction action = ((ECDialogButton) aCListenerS14S0500000_51.l3).getAction();
        Object obj = aCListenerS14S0500000_51.l4;
        c2345821GlN2.getClass();
        C2345821GlN.LIZJ(context, action, obj);
    }

    public static final void onClick$1(ACListenerS14S0500000_51 aCListenerS14S0500000_51, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        C2345821GlN c2345821GlN = (C2345821GlN) aCListenerS14S0500000_51.l0;
        final String dialogName = ((ECDialogData) aCListenerS14S0500000_51.l1).getDialogName();
        final Map<String, String> eventParam = ((ECDialogData) aCListenerS14S0500000_51.l1).getEventParam();
        c2345821GlN.getClass();
        AsyncTaskKt.asyncEventWithoutLibra("ECAlertDialogCancelEvent", new Runnable() { // from class: X.15em
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final String str = dialogName;
                if (str == null) {
                    str = "";
                }
                AbstractC621950OKw abstractC621950OKw = new AbstractC621950OKw(str) { // from class: X.15en
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        Intrinsics.checkNotNullParameter(str, "dialogName");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("livesdk_");
                        sb.append(str);
                        sb.append("_dialog_cancel");
                        super(StringBuilderCache.release(sb));
                    }
                };
                abstractC621950OKw.LJ(eventParam);
                abstractC621950OKw.LJII();
            }
        });
        C2345821GlN c2345821GlN2 = (C2345821GlN) aCListenerS14S0500000_51.l0;
        Context context = (Context) aCListenerS14S0500000_51.l2;
        ECDialogAction action = ((ECDialogButton) aCListenerS14S0500000_51.l3).getAction();
        Object obj = aCListenerS14S0500000_51.l4;
        c2345821GlN2.getClass();
        C2345821GlN.LIZJ(context, action, obj);
    }

    public ACListenerS14S0500000_51(C2345821GlN c2345821GlN, ECDialogData eCDialogData, Context context, ECDialogButton eCDialogButton, Object obj, int i) {
        this.$t = i;
        this.l0 = c2345821GlN;
        this.l1 = eCDialogData;
        this.l2 = context;
        this.l3 = eCDialogButton;
        this.l4 = obj;
    }
}
