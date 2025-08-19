package Y;

import X.AbstractC794300Uz3;
import X.C0V2E;
import X.C0V32;
import X.C0V6R;
import X.C0X1W;
import X.InterfaceC789150Uqk;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.subaccount.ChooseAccountActivity;
import com.ss.android.ugc.aweme.account.business.subaccount.ChooseSubAccountFragment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ACallableS1S1110000_19 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS1S1110000_19 aCallableS1S1110000_19) {
        ((InterfaceC789150Uqk) aCallableS1S1110000_19.l1).onSuccess(aCallableS1S1110000_19.s0, aCallableS1S1110000_19.z2);
        return null;
    }

    public static final Object call$0(ACallableS1S1110000_19 aCallableS1S1110000_19) {
        Map<String, String> mapEmptyMap;
        Step stepEV;
        BaseAccountFlowFragment baseAccountFlowFragmentD4 = ((ChooseAccountActivity) aCallableS1S1110000_19.l1).d4();
        if (baseAccountFlowFragmentD4 != null) {
            if (baseAccountFlowFragmentD4 instanceof ChooseSubAccountFragment) {
                C0X1W.LIZ(((ChooseSubAccountFragment) baseAccountFlowFragmentD4).M);
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(aCallableS1S1110000_19.s0).optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                ChooseAccountActivity chooseAccountActivity = (ChooseAccountActivity) aCallableS1S1110000_19.l1;
                boolean z = aCallableS1S1110000_19.z2;
                int iOptInt = jSONObjectOptJSONObject.optInt("error_code");
                if (iOptInt == 0) {
                    chooseAccountActivity.finish();
                } else {
                    String strOptString = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_DESC);
                    if (strOptString == null) {
                        strOptString = "the info is null";
                    }
                    AbstractC794300Uz3<?> abstractC794300Uz3 = C0V32.LIZJ;
                    if (abstractC794300Uz3 == null || (mapEmptyMap = abstractC794300Uz3.LJFF(jSONObjectOptJSONObject)) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    C0V2E.LIZJ(1, mapEmptyMap);
                    if (!z) {
                        Scene scene = Scene.LOGIN;
                        BaseAccountFlowFragment baseAccountFlowFragmentLIZIZ = C0V32.LIZIZ();
                        if (baseAccountFlowFragmentLIZIZ == null || (stepEV = baseAccountFlowFragmentLIZIZ.EV()) == null) {
                            stepEV = Step.CHOOSE_MULTI_ACCOUNT;
                        }
                        C0V6R.LIZLLL(baseAccountFlowFragmentD4, iOptInt, strOptString, scene, stepEV, jSONObjectOptJSONObject, null);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS1S1110000_19(Object obj, String str, boolean z, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.z2 = z;
    }
}
