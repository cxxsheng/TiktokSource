package Y;

import X.C177E;
import X.C210203177m;
import X.C21155417jp;
import X.C21164117lE;
import X.C21165817lV;
import android.content.DialogInterface;
import com.bytedance.android.live.recharge.widget.RechargePanelWidgetComposite;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class ACListenerS262S0200000_43 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public ACListenerS262S0200000_43(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onClick$0(ACListenerS262S0200000_43 aCListenerS262S0200000_43, DialogInterface dialogInterface, int i) {
        C21165817lV c21165817lV = (C21165817lV) aCListenerS262S0200000_43.l0;
        JSONObject jSONObject = (JSONObject) aCListenerS262S0200000_43.l1;
        Intrinsics.checkNotNull(jSONObject);
        Intrinsics.checkNotNull(dialogInterface);
        c21165817lV.LIZJ(jSONObject, dialogInterface);
    }

    public static final void onClick$1(ACListenerS262S0200000_43 aCListenerS262S0200000_43, DialogInterface dialogInterface, int i) {
        C21165817lV c21165817lV = (C21165817lV) aCListenerS262S0200000_43.l0;
        JSONObject jSONObject = (JSONObject) aCListenerS262S0200000_43.l1;
        Intrinsics.checkNotNull(jSONObject);
        Intrinsics.checkNotNull(dialogInterface);
        c21165817lV.LIZJ(jSONObject, dialogInterface);
    }

    public static final void onClick$2(ACListenerS262S0200000_43 aCListenerS262S0200000_43, DialogInterface dialogInterface, int i) {
        C21165817lV c21165817lV = (C21165817lV) aCListenerS262S0200000_43.l0;
        JSONObject jSONObject = (JSONObject) aCListenerS262S0200000_43.l1;
        Intrinsics.checkNotNull(jSONObject);
        Intrinsics.checkNotNull(dialogInterface);
        c21165817lV.LIZJ(jSONObject, dialogInterface);
    }

    public static final void onClick$5(ACListenerS262S0200000_43 aCListenerS262S0200000_43, DialogInterface dialogInterface, int i) {
        RechargePanelWidgetComposite rechargePanelWidgetComposite = (RechargePanelWidgetComposite) aCListenerS262S0200000_43.l0;
        JSONObject jSONObject = (JSONObject) aCListenerS262S0200000_43.l1;
        Intrinsics.checkNotNull(jSONObject);
        Intrinsics.checkNotNull(dialogInterface);
        rechargePanelWidgetComposite.uh(jSONObject, dialogInterface);
    }

    public static final void onClick$6(ACListenerS262S0200000_43 aCListenerS262S0200000_43, DialogInterface dialogInterface, int i) {
        RechargePanelWidgetComposite rechargePanelWidgetComposite = (RechargePanelWidgetComposite) aCListenerS262S0200000_43.l0;
        JSONObject jSONObject = (JSONObject) aCListenerS262S0200000_43.l1;
        Intrinsics.checkNotNull(jSONObject);
        Intrinsics.checkNotNull(dialogInterface);
        rechargePanelWidgetComposite.uh(jSONObject, dialogInterface);
    }

    public static final void onClick$7(ACListenerS262S0200000_43 aCListenerS262S0200000_43, DialogInterface dialogInterface, int i) {
        RechargePanelWidgetComposite rechargePanelWidgetComposite = (RechargePanelWidgetComposite) aCListenerS262S0200000_43.l0;
        JSONObject jSONObject = (JSONObject) aCListenerS262S0200000_43.l1;
        Intrinsics.checkNotNull(jSONObject);
        Intrinsics.checkNotNull(dialogInterface);
        rechargePanelWidgetComposite.uh(jSONObject, dialogInterface);
    }

    public static final void onClick$3(ACListenerS262S0200000_43 aCListenerS262S0200000_43, DialogInterface dialog, int i) {
        C177E c177e = (C177E) aCListenerS262S0200000_43.l0;
        IBattleRival iBattleRival = (IBattleRival) aCListenerS262S0200000_43.l1;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        c177e.q.Fg(7, new AObjectS345S0200000_43(c177e, iBattleRival, 20), false, "leave_for_apply", true);
        dialog.dismiss();
    }

    public static final void onClick$4(ACListenerS262S0200000_43 aCListenerS262S0200000_43, DialogInterface dialogInterface, int i) {
        RechargePanelWidgetComposite rechargePanelWidgetComposite = (RechargePanelWidgetComposite) aCListenerS262S0200000_43.l0;
        Map map = (Map) aCListenerS262S0200000_43.l1;
        C21155417jp.LJIIJJI(0L, "livesdk_recharge_recharge_safe_remind_popup_isee_click", false);
        long jCurrentTimeMillis = System.currentTimeMillis() - rechargePanelWidgetComposite.w;
        rechargePanelWidgetComposite.w = jCurrentTimeMillis;
        C21155417jp.LJIIJJI(jCurrentTimeMillis / 1000, "livesdk_recharge_recharge_safe_remind_popup_duration", true);
        rechargePanelWidgetComposite.a.D = (String) map.get("two_factory_auth_verify_info");
        C21164117lE.LIZ(rechargePanelWidgetComposite.a.F);
        dialogInterface.dismiss();
    }

    public static final void onClick$8(ACListenerS262S0200000_43 aCListenerS262S0200000_43, DialogInterface dialog, int i) {
        C210203177m c210203177m = (C210203177m) aCListenerS262S0200000_43.l0;
        IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo = (IRivalsSearchAnchorInfo) aCListenerS262S0200000_43.l1;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        c210203177m.r.Fg(7, new AObjectS345S0200000_43(c210203177m, iRivalsSearchAnchorInfo, 34), false, "leave_for_apply", true);
        dialog.dismiss();
    }
}
