package com.bytedance.android.ec.common.api;

import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.ECPopProductInfo;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public interface IGetExplainPromotion {
    void getExplainCardPromotion(String str, boolean z, Pair<Long, Long> pair, ECPopProductInfo eCPopProductInfo, String str2, Map<String, String> map, Function1<? super ECCurrentPromotion, Unit> function1);
}
