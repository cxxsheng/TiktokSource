package X;

import com.bytedance.android.ec.model.clientai.SimpleFeatureQuery;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1H0X, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1H0X {
    void batchGetFeatureAsync(List<SimpleFeatureQuery> list, Function1<? super JSONObject, Unit> function1);

    JSONObject batchGetFeatureSync(List<SimpleFeatureQuery> list);

    void getSingleDictFeatureAsync(String str, String str2, Function1<? super JSONObject, Unit> function1, JSONObject jSONObject);

    JSONObject getSingleDictFeatureSync(String str, String str2, JSONObject jSONObject);

    void getSingleNumericFeatureAsync(String str, String str2, Function1<? super Number, Unit> function1, JSONObject jSONObject);

    Number getSingleNumericFeatureSync(String str, String str2, JSONObject jSONObject);

    void getSingleSeqFeatureAsync(String str, String str2, Function1<? super JSONArray, Unit> function1, JSONObject jSONObject);

    JSONArray getSingleSeqFeatureSync(String str, String str2, JSONObject jSONObject);

    void getSingleStringFeatureAsync(String str, String str2, Function1<? super String, Unit> function1, JSONObject jSONObject);

    String getSingleStringFeatureSync(String str, String str2, JSONObject jSONObject);

    void init();

    void mockAppLogEvent(String str, JSONObject jSONObject);

    boolean queryClientAIReady(String str, Function1<? super Boolean, Unit> function1);

    boolean queryEcomClientAIReady(String str, Function1<? super Boolean, Unit> function1);

    void registerFeatureUpdateCallback(String str, String str2, Function1<Object, Unit> function1);

    void unregisterFeatureUpdateCallback(String str, String str2, Function1<Object, Unit> function1);

    boolean updateCustomSimpleFeature(String str, float f, String str2, boolean z);

    boolean updateCustomSimpleFeature(String str, String str2, String str3, boolean z);

    boolean updateCustomSimpleFeature(String str, JSONArray jSONArray, String str2, boolean z);

    boolean updateCustomSimpleFeature(String str, JSONObject jSONObject, String str2, boolean z);

    boolean updateCustomUserFeature(String str, String str2, float f);

    boolean updateCustomUserFeature(String str, String str2, String str3);

    boolean updateCustomUserFeature(String str, String str2, JSONObject jSONObject);
}
