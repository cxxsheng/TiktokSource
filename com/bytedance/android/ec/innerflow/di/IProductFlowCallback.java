package com.bytedance.android.ec.innerflow.di;

import android.content.Context;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public interface IProductFlowCallback {
    void getPromotionApi(int i, Map<String, ? extends Object> map, Function1<? super String, Unit> function1);

    void logFullProductFlowPageShow(Map<String, String> map);

    void logFullProductFlowPageSlide(Map<String, String> map);

    void logShowCartEntranceEvent(Context context, String str, JSONObject jSONObject, String str2);

    void setOnBackPressListener(Function0<Boolean> function0);

    void setTracker(Context context, String str);
}
