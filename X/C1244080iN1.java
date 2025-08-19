package X;

import com.bytedance.bpea.checker.condition.condition.ConditionEnum;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0iN1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244080iN1 {
    public static final Map<String, Class<? extends AbstractC1244110iN4>> LIZ;
    public static final Map<String, InterfaceC1244050iMy> LIZIZ;
    public static final C1244080iN1 LIZJ = new C1244080iN1();

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        LIZIZ = new ConcurrentHashMap();
        linkedHashMap.put(ConditionEnum.CONFIG.getValue(), C1244100iN3.class);
        linkedHashMap.put(ConditionEnum.PLACEHOLDER.getValue(), C1244130iN6.class);
        linkedHashMap.put(ConditionEnum.INVALID.getValue(), C1244120iN5.class);
        linkedHashMap.put(ConditionEnum.ENTRY_VERIFY.getValue(), C1244090iN2.class);
    }

    public final InterfaceC1244050iMy LIZ(String str) {
        Map<String, InterfaceC1244050iMy> map = LIZIZ;
        InterfaceC1244050iMy interfaceC1244050iMy = (InterfaceC1244050iMy) ((ConcurrentHashMap) map).get(str);
        if (interfaceC1244050iMy != null) {
            return interfaceC1244050iMy;
        }
        JSONObject jSONObject = new JSONObject(str);
        Class cls = (Class) ((LinkedHashMap) LIZ).get(JSONObjectProtectorUtils.getString(jSONObject, "type"));
        if (cls != null) {
            InterfaceC1244050iMy interfaceC1244050iMy2 = (InterfaceC1244050iMy) cls.newInstance();
            AbstractC1244110iN4 abstractC1244110iN4 = (AbstractC1244110iN4) interfaceC1244050iMy2;
            abstractC1244110iN4.LIZ = jSONObject;
            abstractC1244110iN4.LIZIZ(jSONObject.optJSONObject("params"));
            ((ConcurrentHashMap) map).put(str, interfaceC1244050iMy2);
            return interfaceC1244050iMy2;
        }
        return interfaceC1244050iMy;
    }
}
