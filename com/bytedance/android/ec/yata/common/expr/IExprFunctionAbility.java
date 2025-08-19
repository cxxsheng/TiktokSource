package com.bytedance.android.ec.yata.common.expr;

import java.util.Map;

/* loaded from: classes53.dex */
public interface IExprFunctionAbility {
    YataExprResult evaluate(String str, Map<String, ? extends Object> map);

    void register(String str, IYataExprFunction iYataExprFunction);
}
