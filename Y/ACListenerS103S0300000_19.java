package Y;

import X.C0VI9;
import X.C801500VPl;
import X.C811790VmA;
import X.InterfaceC537170KvI;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import bolts.Task;
import com.ss.android.common.lib.MobClickCombiner;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ACListenerS103S0300000_19 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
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
        }
    }

    public static final void onClick$0(ACListenerS103S0300000_19 aCListenerS103S0300000_19, DialogInterface dialogInterface, int i) {
        Task.callInBackground(new ACallableS54S0300000_19((Activity) aCListenerS103S0300000_19.l1, (C0VI9) aCListenerS103S0300000_19.l2, (C801500VPl) aCListenerS103S0300000_19.l0, 0));
    }

    public static final void onClick$1(ACListenerS103S0300000_19 aCListenerS103S0300000_19, DialogInterface dialogInterface, int i) throws JSONException {
        InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aCListenerS103S0300000_19.l0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("type", "cancel");
        interfaceC537170KvI.onSuccess(jSONObject);
        dialogInterface.dismiss();
        ((C811790VmA) aCListenerS103S0300000_19.l1).LIZIZ("gc_sub_pop_action", (JSONObject) aCListenerS103S0300000_19.l2, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "cancel")));
    }

    public static final void onClick$2(ACListenerS103S0300000_19 aCListenerS103S0300000_19, DialogInterface dialogInterface, int i) {
        MobClickCombiner.onEvent((Activity) aCListenerS103S0300000_19.l0, "force_update_popup", "cancel");
        LocalBroadcastManager.getInstance((Activity) aCListenerS103S0300000_19.l0).sendBroadcast(new Intent("com.ss.android.common.app.action.exit_app"));
        ((Ref.ObjectRef) aCListenerS103S0300000_19.l1).element = null;
        ((Function1) aCListenerS103S0300000_19.l2).invoke(null);
    }

    public ACListenerS103S0300000_19(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj3;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
