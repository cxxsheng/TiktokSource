package Y;

import X.C1415620mph;
import X.C269880Ab9;
import X.C649840PUd;
import X.InterfaceC655010Pfs;
import android.content.DialogInterface;
import com.bytedance.android.live.browser.jsbridge.base.AlertResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.KtvModeOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.card.KtvRoomCardWidget;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public class ACListenerS542S0100000_15 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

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
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS542S0100000_15(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$4(ACListenerS542S0100000_15 aCListenerS542S0100000_15, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS542S0100000_15.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$6(ACListenerS542S0100000_15 aCListenerS542S0100000_15, DialogInterface dialogInterface, int i) {
        Function0 function0 = (Function0) aCListenerS542S0100000_15.l0;
        if (function0 != null) {
            function0.invoke();
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$7(ACListenerS542S0100000_15 aCListenerS542S0100000_15, DialogInterface dialogInterface, int i) {
        Function0 function0 = (Function0) aCListenerS542S0100000_15.l0;
        if (function0 != null) {
            function0.invoke();
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$8(ACListenerS542S0100000_15 aCListenerS542S0100000_15, DialogInterface dialogInterface, int i) {
        Function0 function0 = (Function0) aCListenerS542S0100000_15.l0;
        if (function0 != null) {
            function0.invoke();
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$0(ACListenerS542S0100000_15 aCListenerS542S0100000_15, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        C1415620mph c1415620mph = (C1415620mph) aCListenerS542S0100000_15.l0;
        if (!c1415620mph.a) {
            AlertResultModel alertResultModel = new AlertResultModel();
            alertResultModel.LIZ(AlertResultModel.Code.cancel);
            c1415620mph.finishWithResult(alertResultModel);
        }
    }

    public static final void onClick$1(ACListenerS542S0100000_15 aCListenerS542S0100000_15, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        C1415620mph c1415620mph = (C1415620mph) aCListenerS542S0100000_15.l0;
        if (!c1415620mph.a) {
            AlertResultModel alertResultModel = new AlertResultModel();
            alertResultModel.LIZ(AlertResultModel.Code.action);
            c1415620mph.finishWithResult(alertResultModel);
        }
    }

    public static final void onClick$2(ACListenerS542S0100000_15 aCListenerS542S0100000_15, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        C1415620mph c1415620mph = (C1415620mph) aCListenerS542S0100000_15.l0;
        if (!c1415620mph.a) {
            AlertResultModel alertResultModel = new AlertResultModel();
            alertResultModel.LIZ(AlertResultModel.Code.action);
            c1415620mph.finishWithResult(alertResultModel);
        }
    }

    public static final void onClick$3(ACListenerS542S0100000_15 aCListenerS542S0100000_15, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        C1415620mph c1415620mph = (C1415620mph) aCListenerS542S0100000_15.l0;
        if (!c1415620mph.a) {
            AlertResultModel alertResultModel = new AlertResultModel();
            alertResultModel.LIZ(AlertResultModel.Code.action);
            c1415620mph.finishWithResult(alertResultModel);
        }
    }

    public static final void onClick$5(ACListenerS542S0100000_15 aCListenerS542S0100000_15, DialogInterface dialogInterface, int i) {
        if (((KtvRoomCardWidget) aCListenerS542S0100000_15.l0).r.LIZ.isDestroyed) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMusicCut, but widget is destory");
            sb.append(", invoke class :");
            sb.append(C649840PUd.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        } else {
            KtvModeOrderSongDataContext.f.getClass();
            InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvModeOrderSongDataContext.Companion.LIZ();
            if (interfaceC655010PfsLIZ != null) {
                interfaceC655010PfsLIZ.eh();
            }
        }
        dialogInterface.dismiss();
    }
}
