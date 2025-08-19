package Y;

import X.C1460720o0R;
import X.C1465310o7q;
import X.C1465830o8g;
import X.C1465850o8i;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase;
import com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class ACListenerS61S1200000_30 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS61S1200000_30 aCListenerS61S1200000_30, DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        dialogInterface.dismiss();
        StartLiveWidgetBase startLiveWidgetBase = (StartLiveWidgetBase) aCListenerS61S1200000_30.l1;
        Context context = startLiveWidgetBase.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ApiServerException apiServerException = (ApiServerException) aCListenerS61S1200000_30.l2;
        String str = aCListenerS61S1200000_30.s0;
        if (str == null) {
            str = "";
        }
        startLiveWidgetBase.Rh(context, apiServerException, str);
    }

    public static final void onClick$1(ACListenerS61S1200000_30 aCListenerS61S1200000_30, DialogInterface dialogInterface, int i) {
        Long lValueOf;
        C1465310o7q.LJFF("AudiencePluginManager", "audience confirmed, switch game");
        dialogInterface.dismiss();
        C1460720o0R c1460720o0R = C1460720o0R.LIZ;
        C1465850o8i c1465850o8i = ((AudiencePluginManager) aCListenerS61S1200000_30.l1).f5714m;
        String str = null;
        if (c1465850o8i != null) {
            lValueOf = Long.valueOf(c1465850o8i.LIZIZ);
        } else {
            lValueOf = null;
        }
        C1465850o8i c1465850o8i2 = ((AudiencePluginManager) aCListenerS61S1200000_30.l1).f5714m;
        if (c1465850o8i2 != null) {
            str = c1465850o8i2.LJ;
        }
        c1460720o0R.LIZJ(lValueOf, str, Long.valueOf(((C1465830o8g) aCListenerS61S1200000_30.l2).LJFF), ((C1465830o8g) aCListenerS61S1200000_30.l2).LJIIIIZZ, false);
        AudiencePluginManager.LJIJ((AudiencePluginManager) aCListenerS61S1200000_30.l1, (C1465830o8g) aCListenerS61S1200000_30.l2, aCListenerS61S1200000_30.s0);
    }

    public ACListenerS61S1200000_30(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
