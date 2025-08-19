package com.bytedance.android.live.browser.schema.core;

import X.AbstractC2302801EyB;
import X.C1C0R;
import X.C2302791EyA;
import X.C2305161F4t;
import X.C2305181F4v;
import X.C937270aOA;
import X.C938030aPO;
import X.InterfaceC2305191F4w;
import X.InterfaceC938040aPP;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class RedirectRuleCreator implements InterfaceC2305191F4w {
    public final C1C0R LIZ;
    public final C2305161F4t LIZIZ;

    @Override // X.InterfaceC2305191F4w
    public final C2302791EyA get(String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObjectLIZIZ = this.LIZ.LIZIZ();
        C2302791EyA c2302791EyALIZ = null;
        if (jSONObjectLIZIZ != null) {
            try {
                Object obj = jSONObjectLIZIZ.get(key);
                if (obj != null) {
                    try {
                        c2302791EyALIZ = LIZ(obj, new C2305181F4v(), AFLambdaS358S0000000_6.get$arr$(31));
                        return c2302791EyALIZ;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.sc.co.red12", "g", "org/json/JSONException", ProfileManager.VERSION);
                        C937270aOA.LIZIZ("RedirectRuleCreator", "rule parse error", e);
                        return c2302791EyALIZ;
                    }
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.sc.co.red12", "g", "org/json/JSONException", ProfileManager.VERSION);
                C937270aOA.LIZIZ("RedirectRuleCreator", "get key error", e2);
            }
        }
        return null;
    }

    public RedirectRuleCreator(C1C0R ruleSpec, C2305161F4t strategyRegister) {
        Intrinsics.checkNotNullParameter(ruleSpec, "ruleSpec");
        Intrinsics.checkNotNullParameter(strategyRegister, "strategyRegister");
        this.LIZ = ruleSpec;
        this.LIZIZ = strategyRegister;
    }

    public final C2302791EyA LIZ(Object obj, AbstractC2302801EyB abstractC2302801EyB, Function1<Object, Boolean> function1) throws JSONException {
        AbstractC2302801EyB c938030aPO;
        if (!function1.invoke(obj).booleanValue()) {
            abstractC2302801EyB = new C938030aPO(-1, obj.toString());
        }
        if (obj instanceof String) {
            return new C2302791EyA(abstractC2302801EyB, (String) obj, null);
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj2 = jSONArray.get(i);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                C2302791EyA c2302791EyALIZ = LIZ(obj2, new C2305181F4v(), AFLambdaS353S0000000_1.get$arr$(9));
                if (c2302791EyALIZ != null) {
                    arrayList.add(c2302791EyALIZ);
                }
            }
            return new C2302791EyA(abstractC2302801EyB, null, arrayList);
        }
        if (!(obj instanceof JSONObject)) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        final int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "ruleType");
        if (function1.invoke(obj).booleanValue()) {
            InterfaceC938040aPP interfaceC938040aPP = (InterfaceC938040aPP) ((HashMap) this.LIZIZ.LIZ).get(Integer.valueOf(i2));
            if (interfaceC938040aPP == null || (c938030aPO = interfaceC938040aPP.LIZ(jSONObject)) == null) {
                c938030aPO = new AbstractC2302801EyB(i2) { // from class: X.1F4u
                    @Override // X.AbstractC2302801EyB
                    public final boolean LIZ(JSONObject currentState) {
                        Intrinsics.checkNotNullParameter(currentState, "currentState");
                        return false;
                    }
                };
            }
        } else {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            c938030aPO = new C938030aPO(i2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        Object obj3 = jSONObject.get("location");
        Intrinsics.checkNotNull(obj3);
        return LIZ(obj3, c938030aPO, AFLambdaS358S0000000_6.get$arr$(30));
    }
}
