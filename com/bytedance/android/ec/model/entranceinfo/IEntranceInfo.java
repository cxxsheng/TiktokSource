package com.bytedance.android.ec.model.entranceinfo;

import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IEntranceInfo {
    void delete(String... strArr);

    void deleteAll(String[] strArr);

    Object get(String str);

    Boolean getBoolean(String str);

    JSONObject getEntranceInfoJsonObject();

    String getEntranceInfoString();

    Integer getInt(String str);

    String getString(String str);

    Iterator<String> keys();

    void merge(IEntranceInfo iEntranceInfo);

    void putAll(Map<String, ? extends Object> map);

    void putAll(JSONObject jSONObject);

    void putAll(Pair<String, ? extends Object>... pairArr);

    void putIf(Map<String, ? extends Object> map, Function2<Object, Object, Boolean> function2);

    void putIf(Pair<String, ? extends Object>[] pairArr, Function2<Object, Object, Boolean> function2);

    void putWithValueFilter(Map<String, ? extends Object> map, Function1<Object, Boolean> function1);

    void putWithValueFilter(Pair<String, ? extends Object>[] pairArr, Function1<Object, Boolean> function1);

    void replace(JSONObject jSONObject);

    String tag();
}
