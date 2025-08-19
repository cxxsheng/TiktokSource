package X;

import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.02E7, reason: invalid class name */
/* loaded from: classes.dex */
public interface C02E7 {
    <T> T get(Map<String, ? extends Object> map, String str, T t2);

    boolean isFalsyValue(Object obj);

    boolean isNull(Object obj);

    boolean isPositive(Integer num);

    boolean isTruthyValue(Object obj);

    JSONObject parse(String str);

    String transMegaObjectToMegaObjectId(JSONObject jSONObject);
}
